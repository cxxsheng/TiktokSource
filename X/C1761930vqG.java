package X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.PixelCopy;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VEGetFrameSettings;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.camera.TECamera;
import com.ss.android.vesdk.constants.VERotation;
import com.ss.android.vesdk.listener.VEGetFrameCallback;
import com.ss.android.vesdk.listener.VERetCallback;

/* renamed from: X.0vqG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1761930vqG {
    public static final int LJFF = VEConfigCenter.getInstance().getValue("ve_enable_rec_pixel_copy_strategy", 0);
    public final Surface LIZ;
    public final Rect LIZIZ;
    public final Surface LIZJ;
    public final Rect LIZLLL;
    public VERotation LJ = VERotation.Rotation_0;

    public static void LIZIZ(Surface surface, Rect rect, Bitmap bitmap, PixelCopyOnPixelCopyFinishedListenerC1756620vhh pixelCopyOnPixelCopyFinishedListenerC1756620vhh, Handler handler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(surface, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC1756620vhh, handler);
            return;
        }
        Object[] objArr = {surface, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC1756620vhh, handler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(surface, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC1756620vhh, handler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Surface;Landroid/graphics/Rect;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(2143775686);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(surface, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC1756620vhh, handler);
    }

    public static int LIZLLL(VEGetFrameSettings vEGetFrameSettings) {
        boolean z;
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Not support pixel copy. Cause by not support(SDK_INT=");
            sb.append(i);
            sb.append(")");
            C1765120vvP.LJIIIIZZ("TESurfacePixelCopy", StringBuilderCache.release(sb));
            return -1;
        }
        if (vEGetFrameSettings.LJIILL) {
            C1765120vvP.LJIIIIZZ("TESurfacePixelCopy", "Not support pixel copy. Cause by need delay.");
            return -1;
        }
        if (vEGetFrameSettings.LIZLLL) {
            C1765120vvP.LJIIIIZZ("TESurfacePixelCopy", "Not support pixel copy. Cause by enable two frame.");
            return -1;
        }
        if (vEGetFrameSettings.LJ == VEGetFrameSettings.VEGetFrameEffectType.NO_EFFECT) {
            z = true;
        } else {
            z = false;
        }
        int i2 = LJFF;
        if (i2 == 2 && !z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Not support pixel copy. Cause by strategy=");
            sb2.append(i2);
            C1765120vvP.LJIIIIZZ("TESurfacePixelCopy", StringBuilderCache.release(sb2));
            return -1;
        }
        if (vEGetFrameSettings.LJIIZILJ != VEGetFrameSettings.VEResultType.TEXTURE) {
            return 0;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Not support pixel copy. Cause by result type=");
        sb3.append(vEGetFrameSettings.LJIIZILJ);
        C1765120vvP.LJIIIIZZ("TESurfacePixelCopy", StringBuilderCache.release(sb3));
        return -1;
    }

    public static void LIZ(VEGetFrameSettings vEGetFrameSettings, Rect rect) {
        float fWidth = (rect.width() * 1.0f) / rect.height();
        VESize vESize = vEGetFrameSettings.LIZIZ;
        float f = (vESize.width * 1.0f) / vESize.height;
        if (fWidth > f) {
            int iHeight = (int) (rect.height() * f);
            int iWidth = rect.left + ((rect.width() - iHeight) / 2);
            rect.left = iWidth;
            rect.right = iWidth + iHeight;
            return;
        }
        int iWidth2 = (int) (rect.width() / f);
        int iHeight2 = rect.top + ((rect.height() - iWidth2) / 2);
        rect.top = iHeight2;
        rect.bottom = iHeight2 + iWidth2;
    }

    public static C1761930vqG LJ(Surface surface, Rect rect, TECamera tECamera) {
        if (LJFF <= 0) {
            C1765120vvP.LJIIIIZZ("TESurfacePixelCopy", "Make copier fail. Cause by PixelCopy is not enable.");
            return null;
        }
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Make copier fail. Cause by not support(SDK_INT=");
            sb.append(i);
            sb.append(")");
            C1765120vvP.LJIIIIZZ("TESurfacePixelCopy", StringBuilderCache.release(sb));
            return null;
        }
        if (surface != null && surface.isValid() && rect != null && !rect.isEmpty() && tECamera != null) {
            C1763750vtC<C1764030vte> capturePipelines = tECamera.getCapturePipelines();
            if (capturePipelines != null && !capturePipelines.LIZLLL()) {
                C1764030vte c1764030vte = capturePipelines.LIZJ().get(0);
                if (c1764030vte == null) {
                    C1765120vvP.LJIIIIZZ("TESurfacePixelCopy", "Make copier fail. Cause by pipeline is empty.");
                    return null;
                }
                SurfaceTexture surfaceTextureLIZ = c1764030vte.LIZ();
                if (surfaceTextureLIZ == null) {
                    C1765120vvP.LJIIIIZZ("TESurfacePixelCopy", "Make copier fail. Cause by origin surfaceTexture is empty.");
                    return null;
                }
                float[] fArr = new float[16];
                surfaceTextureLIZ.getTransformMatrix(fArr);
                float f = fArr[0];
                TEFrameSizei tEFrameSizei = c1764030vte.LIZIZ;
                int iAbs = (int) Math.abs((f * tEFrameSizei.a) + (fArr[4] * tEFrameSizei.b));
                float f2 = fArr[1];
                TEFrameSizei tEFrameSizei2 = c1764030vte.LIZIZ;
                int iAbs2 = (int) Math.abs((f2 * tEFrameSizei2.a) + (fArr[5] * tEFrameSizei2.b));
                Rect rect2 = new Rect(0, 0, iAbs, iAbs2);
                Surface surface2 = new Surface(surfaceTextureLIZ);
                C1765120vvP.LJI("TESurfacePixelCopy", String.format("Origin size %dx%d - > %dx%d", Integer.valueOf(c1764030vte.LIZIZ.a), Integer.valueOf(c1764030vte.LIZIZ.b), Integer.valueOf(iAbs), Integer.valueOf(iAbs2)));
                C1765120vvP.LJI("TESurfacePixelCopy", String.format("TransMatrix: [%f, %f, %f, %f], [%f, %f, %f, %f], [%f, %f, %f, %f], [%f, %f, %f, %f]", Float.valueOf(fArr[0]), Float.valueOf(fArr[1]), Float.valueOf(fArr[2]), Float.valueOf(fArr[3]), Float.valueOf(fArr[4]), Float.valueOf(fArr[5]), Float.valueOf(fArr[6]), Float.valueOf(fArr[7]), Float.valueOf(fArr[8]), Float.valueOf(fArr[9]), Float.valueOf(fArr[10]), Float.valueOf(fArr[11]), Float.valueOf(fArr[12]), Float.valueOf(fArr[13]), Float.valueOf(fArr[14]), Float.valueOf(fArr[15])));
                C1761930vqG c1761930vqG = new C1761930vqG(surface, rect, surface2, rect2);
                TEFrameSizei tEFrameSizei3 = c1764030vte.LIZIZ;
                if (iAbs == tEFrameSizei3.a && iAbs2 == tEFrameSizei3.b) {
                    c1761930vqG.LJ = VERotation.Rotation_90;
                }
                return c1761930vqG;
            }
            C1765120vvP.LJIIIIZZ("TESurfacePixelCopy", "Make copier fail. Cause by pipeline is empty.");
            return null;
        }
        C1765120vvP.LJIIIIZZ("TESurfacePixelCopy", "Make copier fail. Cause by invalid params");
        return null;
    }

    public C1761930vqG(Surface surface, Rect rect, Surface surface2, Rect rect2) {
        this.LIZ = surface;
        this.LIZIZ = rect;
        this.LIZJ = surface2;
        this.LIZLLL = rect2;
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [X.0vhh] */
    public final int LIZJ(final VEGetFrameSettings vEGetFrameSettings, final C1756360vhH c1756360vhH, final VERetCallback vERetCallback, Handler handler) {
        VERotation vERotation;
        final boolean z;
        Surface surface;
        Rect rect;
        boolean z2;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        VERotation vERotation2;
        VERotation vERotation3 = this.LJ;
        VERotation vERotation4 = VERotation.Rotation_90;
        if (vERotation3 != vERotation4 && vERotation3 != (vERotation = VERotation.Rotation_270)) {
            if (Build.VERSION.SDK_INT >= 26) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Get preview frame by pixel copy start. ");
                sb.append(vEGetFrameSettings.LIZIZ.width);
                sb.append("x");
                sb.append(vEGetFrameSettings.LIZIZ.height);
                sb.append(", ");
                sb.append(this.LJ);
                C1765120vvP.LJI("TESurfacePixelCopy", StringBuilderCache.release(sb));
                VEGetFrameSettings.VEGetFrameEffectType vEGetFrameEffectType = vEGetFrameSettings.LJ;
                VEGetFrameSettings.VEGetFrameEffectType vEGetFrameEffectType2 = VEGetFrameSettings.VEGetFrameEffectType.NO_EFFECT;
                if (vEGetFrameEffectType == vEGetFrameEffectType2) {
                    z = true;
                } else {
                    z = false;
                }
                final String str = vEGetFrameSettings.LJIILLIIL;
                if (z) {
                    surface = this.LIZJ;
                    rect = this.LIZLLL;
                    LIZ(vEGetFrameSettings, rect);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.LIZJ);
                    sb2.append(" -> ");
                    sb2.append(rect);
                    C1765120vvP.LIZ("TESurfacePixelCopy", StringBuilderCache.release(sb2));
                    if (surface == null) {
                        C1765120vvP.LJIIIIZZ("TESurfacePixelCopy", "Skip original pixel copy. Cause by surface is null.");
                    }
                } else {
                    this.LJ = VERotation.Rotation_0;
                    surface = this.LIZ;
                    rect = this.LIZIZ;
                    LIZ(vEGetFrameSettings, rect);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(this.LIZIZ);
                    sb3.append(" -> ");
                    sb3.append(rect);
                    C1765120vvP.LIZ("TESurfacePixelCopy", StringBuilderCache.release(sb3));
                }
                if (surface == null) {
                    C1765120vvP.LJIIIIZZ("TESurfacePixelCopy", "Skip pixel copy. Cause by surface/rect is null.");
                    return -1;
                }
                if (vEGetFrameSettings.LJ == vEGetFrameEffectType2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                VESize vESize = vEGetFrameSettings.LIZIZ;
                int i = vESize.width;
                int i2 = vESize.height;
                if (z2 && ((vERotation2 = this.LJ) == vERotation4 || vERotation2 == vERotation)) {
                    i = i2;
                    i2 = i;
                }
                Bitmap bitmap = vEGetFrameSettings.LJJ;
                if (bitmap != null && !bitmap.isRecycled() && vEGetFrameSettings.LJJ.getWidth() == i && vEGetFrameSettings.LJJ.getHeight() == i2) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = vEGetFrameSettings.LJJ;
                } else {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    vEGetFrameSettings.LJJ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                }
                final Surface surface2 = surface;
                final Bitmap bitmap2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                try {
                    LIZIZ(surface, rect, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0vhh
                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                        public final void onPixelCopyFinished(int i3) {
                            int i4;
                            int i5;
                            int i6;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("Get preview frame by pixel copy finish. ret=");
                            sb4.append(i3);
                            sb4.append(", isGetOriginal=");
                            sb4.append(z);
                            C1765120vvP.LJI("TESurfacePixelCopy", StringBuilderCache.release(sb4));
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            VERetCallback vERetCallback2 = vERetCallback;
                            if (i3 == 0) {
                                i4 = 0;
                            } else {
                                i4 = -1;
                            }
                            vERetCallback2.onDone(i4);
                            VEGetFrameSettings vEGetFrameSettings2 = vEGetFrameSettings;
                            InterfaceC1756500vhV interfaceC1756500vhV = vEGetFrameSettings2.LJIIIIZZ;
                            InterfaceC1756390vhK interfaceC1756390vhK = vEGetFrameSettings2.LJII;
                            if (interfaceC1756500vhV != null) {
                                if (i3 == 0) {
                                    Bitmap bitmap3 = bitmap2;
                                    interfaceC1756500vhV.LIZ(bitmap3.getWidth(), bitmap2.getHeight(), bitmap3);
                                } else {
                                    interfaceC1756500vhV.LIZ(0, 0, null);
                                }
                            } else if (interfaceC1756390vhK != null) {
                                if (i3 == 0) {
                                    VERotation vERotation5 = this.LJII.LJ;
                                    if (vERotation5 == VERotation.Rotation_90) {
                                        i5 = 90;
                                    } else if (vERotation5 == VERotation.Rotation_270) {
                                        i5 = 270;
                                    } else {
                                        i5 = 0;
                                    }
                                    VEFrame vEFrameCreateBitmapFrame = VEFrame.createBitmapFrame(bitmap2, i5, 0L);
                                    if (vEFrameCreateBitmapFrame != null) {
                                        i6 = 0;
                                    } else {
                                        i6 = -1;
                                    }
                                    interfaceC1756390vhK.LIZ(vEFrameCreateBitmapFrame, i6);
                                } else {
                                    interfaceC1756390vhK.LIZ(null, -1);
                                }
                            }
                            VEGetFrameCallback vEGetFrameCallback = c1756360vhH;
                            if (vEGetFrameCallback != null) {
                                if (i3 == 0) {
                                    if (!TextUtils.isEmpty(str)) {
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("saveBitmapWithPath file=");
                                        sb5.append(str);
                                        C1765120vvP.LJI("TESurfacePixelCopy", StringBuilderCache.release(sb5));
                                        C1765130vvQ.LIZ(bitmap2, str, Bitmap.CompressFormat.JPEG);
                                    }
                                    c1756360vhH.onGetFrame(VEFrame.createByteBufferFrame(bitmap2, 0L), 0);
                                } else {
                                    vEGetFrameCallback.onGetFrame(null, -1);
                                }
                            }
                            if (z) {
                                surface2.release();
                            }
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("TESurfacePixelCopy callback cost ");
                            sb6.append(System.currentTimeMillis() - jCurrentTimeMillis);
                            C1765120vvP.LJI("VESDKCOST", StringBuilderCache.release(sb6));
                        }
                    }, handler);
                    C1765120vvP.LJI("TESurfacePixelCopy", "Get preview frame by pixel copy end.");
                    return 0;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.ren.TESurfacePixelCopy", "_getPreviewFrame", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Get preview frame fail. Cause by: ");
                    sb4.append(e.toString());
                    C1765120vvP.LJI("TESurfacePixelCopy", StringBuilderCache.release(sb4));
                    return -1;
                }
            }
            return -1;
        }
        C1765120vvP.LJIIIIZZ("TESurfacePixelCopy", "Not support pixel copy. Cause by with rotation");
        return -1;
    }
}
