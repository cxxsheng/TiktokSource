package X;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.util.Pair;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VECameraFrameTime;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VEGetFrameSettings;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VERenderCallbackSettings;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.camera.ICameraPreview;
import com.ss.android.vesdk.camera.TECamera;
import com.ss.android.vesdk.entities.VEPreviewSettings;
import com.ss.android.vesdk.internal.jni.TERecPreviewControlJNI;
import com.ss.android.vesdk.internal.jni.TERecordBusinessJNI;
import com.ss.android.vesdk.listener.VEGetFrameCallback;
import com.ss.android.vesdk.listener.VERetCallback;
import com.ss.android.vesdk.model.VERecPreviewPerfData;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vqW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762090vqW extends AbstractC1762710vrW implements InterfaceC1762380vqz {
    public TECamera b;
    public ICameraPreview c;
    public final Queue<Pair<Integer, Long>> d = new LinkedList();
    public Surface e = null;
    public final TransmitHandler f;
    public VESize g;
    public final Point h;
    public boolean i;
    public final AtomicBoolean j;
    public final AtomicBoolean k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f3735m;
    public final Queue<Integer> n;

    @Override // X.InterfaceC1762380vqz
    public final VERecPreviewPerfData LJ() {
        long j = this.a;
        if (j == 0) {
            return null;
        }
        return TERecPreviewControlJNI.getLastPerformanceData(j);
    }

    @Override // X.InterfaceC1762380vqz
    public final VECameraFrameTime LJI() {
        long j = this.a;
        if (j == 0) {
            return null;
        }
        return TERecPreviewControlJNI.getCameraPerformanceData(j);
    }

    @Override // X.InterfaceC1762380vqz
    public final void LJJII() {
        long j = this.a;
        if (j == 0) {
            return;
        }
        TERecPreviewControlJNI.resetCameraPerformanceData(j);
    }

    @Override // X.AbstractC1762710vrW
    public final void LJJLJLI() {
        LJJLL(false);
        if (this.a != 0) {
            TECamera tECamera = this.b;
            if (tECamera != null) {
                tECamera.destroy();
                this.b = null;
            }
            TERecPreviewControlJNI.nativeDestroy(this.a);
            this.a = 0L;
        }
    }

    public final void LJJZ() {
        while (!this.n.isEmpty()) {
            Integer num = (Integer) ((LinkedList) this.n).poll();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[startCameraCapture] runPendingTaskInGLEnv for ");
            sb.append(num);
            C1765120vvP.LJI("VERecPreviewControl", StringBuilderCache.release(sb));
            if (num != null) {
                if (num.intValue() == 1051) {
                    TECamera tECamera = this.b;
                    if (tECamera != null) {
                        tECamera.start(this.c, false);
                    } else {
                        C1765120vvP.LIZJ("VERecPreviewControl", "[startCameraCapture] mTECameraClient is null");
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[startCameraCapture] unSupported for task:");
                    sb2.append(num);
                    C1765120vvP.LIZJ("VERecPreviewControl", StringBuilderCache.release(sb2));
                }
            }
        }
    }

    @Override // X.InterfaceC1762380vqz
    public final void preventTextureRender(boolean z) {
        TECamera tECamera = this.b;
        if (tECamera != null) {
            tECamera.preventTextureRender(z);
        }
    }

    public final void LJJLL(boolean z) {
        if (VEConfigCenter.getInstance().getValue("ve_enable_post_pending_task_that_require_gl_env", false).booleanValue()) {
            synchronized (this) {
                this.i = z;
                if (!z) {
                    ((LinkedList) this.n).clear();
                } else {
                    LJJZ();
                }
            }
        }
    }

    public C1762090vqW(long j) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VERecPreviewControl_<init>_mMainHandler");
        this.f = transmitHandler;
        this.g = null;
        this.h = new Point(0, 0);
        this.i = false;
        this.j = new AtomicBoolean(false);
        this.k = new AtomicBoolean(false);
        this.l = 0L;
        this.f3735m = 0L;
        this.n = new LinkedList();
        this.b = new TECamera(TERecordBusinessJNI.getCameraHandler(j));
    }

    @Override // X.InterfaceC1762380vqz
    public final int LJJJI(VEPreviewSettings vEPreviewSettings) {
        if (this.a == 0) {
            return -112;
        }
        vEPreviewSettings.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        VESize vESize = vEPreviewSettings.j;
        if (vESize != null) {
            tEBundleObtain.setInt("PreviewWidth", vESize.width);
            tEBundleObtain.setInt("PreviewHeight", vEPreviewSettings.j.height);
        } else {
            tEBundleObtain.setInt("PreviewWidth", 0);
            tEBundleObtain.setInt("PreviewHeight", 0);
        }
        VESize vESize2 = vEPreviewSettings.k;
        if (vESize2 != null) {
            tEBundleObtain.setInt("LayoutWidth", vESize2.width);
            tEBundleObtain.setInt("LayoutHeight", vEPreviewSettings.k.height);
        } else {
            tEBundleObtain.setInt("LayoutWidth", 0);
            tEBundleObtain.setInt("LayoutHeight", 0);
        }
        VESize vESize3 = vEPreviewSettings.l;
        if (vESize3 != null) {
            tEBundleObtain.setInt("CanvasWidth", vESize3.width);
            tEBundleObtain.setInt("CanvasHeight", vEPreviewSettings.l.height);
        } else {
            tEBundleObtain.setInt("CanvasWidth", 0);
            tEBundleObtain.setInt("CanvasHeight", 0);
        }
        tEBundleObtain.setInt("PreviewFitMode", vEPreviewSettings.c.ordinal());
        tEBundleObtain.setInt("PreviewEffect", vEPreviewSettings.f14112t.ordinal());
        tEBundleObtain.setFloat("EffectIntensity", vEPreviewSettings.u);
        tEBundleObtain.setInt("Rotation", vEPreviewSettings.d);
        tEBundleObtain.setInt("EffectRotation", vEPreviewSettings.e);
        tEBundleObtain.setInt("TranslateX", vEPreviewSettings.a);
        tEBundleObtain.setInt("TranslateY", vEPreviewSettings.b);
        tEBundleObtain.setInt("PreviewRotation", vEPreviewSettings.f);
        tEBundleObtain.setLong("BackGroundColor", vEPreviewSettings.g);
        tEBundleObtain.setFloat("PreviewRatio", vEPreviewSettings.h);
        tEBundleObtain.setBool("FlipX", vEPreviewSettings.o);
        tEBundleObtain.setBool("FlipY", vEPreviewSettings.p);
        tEBundleObtain.setBool("AdaptSurfaceSize", vEPreviewSettings.n);
        tEBundleObtain.setFloat("ScaleX", vEPreviewSettings.q);
        tEBundleObtain.setFloat("ScaleY", vEPreviewSettings.r);
        tEBundleObtain.setBool("EnablePreviewPureColorFakeFrame", vEPreviewSettings.s);
        int previewSettings = TERecPreviewControlJNI.setPreviewSettings(this.a, tEBundleObtain.getHandle());
        if (previewSettings == 0) {
            VESize vESize4 = vEPreviewSettings.j;
            if (vESize4 != null && vESize4.isValid()) {
                this.g = vEPreviewSettings.j;
            }
            Point point = this.h;
            point.x = vEPreviewSettings.a;
            point.y = vEPreviewSettings.b;
        }
        tEBundleObtain.recycle();
        return previewSettings;
    }

    @Override // X.InterfaceC1762380vqz
    public final int LJJJJLL(C1761780vq1 c1761780vq1, VERetCallback vERetCallback) {
        long j = this.a;
        if (j == 0) {
            return -112;
        }
        int i = c1761780vq1.LIZIZ;
        if (i == 0) {
            this.e = c1761780vq1.LIZ;
        }
        return TERecPreviewControlJNI.setDisplay(j, i, c1761780vq1.LIZ, vERetCallback);
    }

    @Override // X.InterfaceC1762380vqz
    public final int LJJJJZI(VECameraCapture vECameraCapture, boolean z) {
        this.c = vECameraCapture;
        if (!z) {
            TECamera tECamera = this.b;
            if (tECamera != null) {
                tECamera.start(vECameraCapture, true);
            }
            this.k.set(false);
            this.j.set(false);
            return 0;
        }
        long j = this.a;
        if (j == 0) {
            return -112;
        }
        return TERecPreviewControlJNI.postOnRenderThread(j, 1051, 0, 0.0f, true);
    }

    @Override // X.InterfaceC1762380vqz
    public final void LJIL(VEFrame vEFrame, VEGetFrameSettings vEGetFrameSettings) {
        VEFrame vEFrameCreateByteBufferFrame;
        if (vEGetFrameSettings.LJIILJJIL < 0) {
            vEGetFrameSettings.LJIILJJIL = 0;
        }
        TEBundle tEBundleLIZLLL = C1759740vmj.LIZLLL(vEGetFrameSettings);
        if (vEFrame.getFormat() == VEFrame.ETEPixelFormat.TEPIXEL_FORMAT_JPEG) {
            byte[] jpegData = vEFrame.getJpegData();
            vEFrameCreateByteBufferFrame = VEFrame.createByteBufferFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(jpegData, 0, jpegData.length), vEFrame.getTimeStamp());
        } else {
            vEFrameCreateByteBufferFrame = vEFrame;
        }
        boolean zIsFromFrontCamera = vEFrame.isFromFrontCamera();
        ((LinkedList) this.d).offer(new Pair(Integer.valueOf(zIsFromFrontCamera ? 1 : 0), Long.valueOf(System.currentTimeMillis())));
        VEGetFrameCallback vEGetFrameCallback = new VEGetFrameCallback(this) { // from class: X.0vhc
            public final /* synthetic */ VEGetFrameCallback LIZ;
            public final /* synthetic */ C1762090vqW LIZIZ;

            {
                C1756580vhd c1756580vhd = new VEGetFrameCallback() { // from class: X.0vhd
                    @Override // com.ss.android.vesdk.listener.VEGetFrameCallback
                    public final void onGetFrame(VEFrame vEFrame2, int i) {
                    }
                };
                this.LIZIZ = this;
                this.LIZ = c1756580vhd;
            }

            @Override // com.ss.android.vesdk.listener.VEGetFrameCallback
            public final void onGetFrame(VEFrame vEFrame2, int i) throws JSONException {
                int i2;
                if (!this.LIZIZ.d.isEmpty()) {
                    Pair pair = (Pair) ((LinkedList) this.LIZIZ.d).poll();
                    long jCurrentTimeMillis = System.currentTimeMillis() - ((Long) pair.second).longValue();
                    C1766350vxO.LIZLLL("VERecPreviewControl", "renderFrame cost " + jCurrentTimeMillis + "ms, facing = " + pair.first);
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (vEFrame2 != null) {
                            i2 = 0;
                        } else {
                            i2 = -1;
                        }
                        jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, i2);
                        jSONObject.put("cost", jCurrentTimeMillis);
                        jSONObject.put("cameraFacing", pair.first);
                        C1765520vw3.onEvent("vesdk_event_recorder_render_frame", jSONObject, "business");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.in.api3.VERecPreviewControl$1", "onGetFrame", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                this.LIZ.onGetFrame(vEFrame2, i);
            }
        };
        long j = this.a;
        if (j == 0) {
            tEBundleLIZLLL.recycle();
        } else {
            TERecPreviewControlJNI.renderFrame(j, tEBundleLIZLLL.getHandle(), vEFrameCreateByteBufferFrame, vEGetFrameCallback);
            tEBundleLIZLLL.recycle();
        }
    }

    @Override // X.InterfaceC1762380vqz
    public final int LJJJLZIJ(VERenderCallbackSettings vERenderCallbackSettings, C1762230vqk c1762230vqk) {
        int iOrdinal;
        long j = this.a;
        if (j == 0) {
            return -112;
        }
        if (vERenderCallbackSettings != null && c1762230vqk != null) {
            TEBundle tEBundleObtain = TEBundle.obtain();
            tEBundleObtain.setBool("ShouldFrameRendered", vERenderCallbackSettings.LIZ);
            tEBundleObtain.setInt("Width", 0);
            tEBundleObtain.setInt("Height", 0);
            VEFrame.ETEPixelFormat eTEPixelFormat = vERenderCallbackSettings.LIZIZ;
            if (eTEPixelFormat != null) {
                iOrdinal = eTEPixelFormat.ordinal();
            } else {
                iOrdinal = -1;
            }
            tEBundleObtain.setInt("Format", iOrdinal);
            tEBundleObtain.setInt("RequestFrameStage", vERenderCallbackSettings.LIZJ.ordinal());
            int renderFrameCallback = TERecPreviewControlJNI.setRenderFrameCallback(this.a, tEBundleObtain.getHandle(), c1762230vqk);
            tEBundleObtain.recycle();
            return renderFrameCallback;
        }
        return TERecPreviewControlJNI.setRenderFrameCallback(j, 0L, null);
    }

    @Override // X.InterfaceC1762380vqz
    public final int LJJIIJZLJL(VECameraCapture vECameraCapture, boolean z) {
        if (VEConfigCenter.getInstance().getValue("ve_enable_post_pending_task_that_require_gl_env", false).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[startCameraCapture] camera:");
            sb.append(vECameraCapture);
            sb.append(", currEnvIsGL:");
            sb.append(z);
            C1765120vvP.LJI("VERecPreviewControl", StringBuilderCache.release(sb));
            this.c = vECameraCapture;
            if (z) {
                TECamera tECamera = this.b;
                if (tECamera != null) {
                    tECamera.start(vECameraCapture, false);
                } else {
                    C1765120vvP.LIZJ("VERecPreviewControl", "[startCameraCapture] mTECameraClient is null");
                    return 0;
                }
            } else {
                if (this.a == 0) {
                    return -112;
                }
                if (VEConfigCenter.getInstance().getValue("ve_enable_post_pending_task_that_require_gl_env", false).booleanValue()) {
                    synchronized (this) {
                        if (this.i) {
                            long j = this.a;
                            if (j != 0) {
                                TERecPreviewControlJNI.postOnRenderThread(j, 1051, 0, 0.0f, false);
                            }
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[startCameraCapture] post task:");
                            sb2.append(1051);
                            C1765120vvP.LJI("VERecPreviewControl", StringBuilderCache.release(sb2));
                            ((LinkedList) this.n).offer(1051);
                        }
                    }
                    return 0;
                }
            }
            return 0;
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [X.0vhH, com.ss.android.vesdk.listener.VEGetFrameCallback] */
    @Override // X.InterfaceC1762380vqz
    public final int LJJIJIIJIL(final VEGetFrameSettings vEGetFrameSettings, final VEGetFrameCallback vEGetFrameCallback) {
        VESize vESize;
        VESize vESize2;
        int[] iArrNativeGetSurfaceOriginSize;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (vEGetFrameSettings.LJIILJJIL < 0) {
            vEGetFrameSettings.LJIILJJIL = 0;
        }
        ?? r14 = new VEGetFrameCallback() { // from class: X.0vhH
            @Override // com.ss.android.vesdk.listener.VEGetFrameCallback
            public final void onGetFrame(VEFrame vEFrame, int i) throws JSONException {
                String strRelease;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getPreviewFrame=");
                if (vEFrame != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(vEFrame.getWidth());
                    sb2.append("x");
                    sb2.append(vEFrame.getHeight());
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    strRelease = "null";
                }
                sb.append(strRelease);
                C1765120vvP.LJI("VERecPreviewControl", StringBuilderCache.release(sb));
                try {
                    JSONObject jSONObject = new JSONObject();
                    VESize vESize3 = vEGetFrameSettings.LIZIZ;
                    if (vESize3 != null) {
                        jSONObject.put("width", vESize3.width);
                        jSONObject.put("height", vEGetFrameSettings.LIZIZ.height);
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (vEGetFrameSettings.LIZ.equals(VEGetFrameSettings.VEGetFrameType.NORMAL_GET_FRAME_MODE) || vEGetFrameSettings.LIZ.equals(VEGetFrameSettings.VEGetFrameType.HD_GET_FRAME_MODE)) {
                        jSONObject.put("is_effect", vEGetFrameSettings.LJ.equals(VEGetFrameSettings.VEGetFrameEffectType.NO_EFFECT));
                        jSONObject.put("duration", jCurrentTimeMillis2);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("VESDK_COST getPreviewFrame cost=");
                    sb3.append(jCurrentTimeMillis2);
                    C1765120vvP.LJI("VERecPreviewControl", StringBuilderCache.release(sb3));
                    jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, i);
                    if (VEConfigCenter.getInstance().getValue("ve_enable_report_business", false).booleanValue()) {
                        C1765520vw3.onEvent("vesdk_event_recorder_shot_screen", jSONObject, "business", false, true);
                    } else {
                        C1765520vw3.onEvent("vesdk_event_recorder_shot_screen", jSONObject, "business");
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.in.api3.VERecPreviewControl$3", "onGetFrame", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (vEFrame != null) {
                    HashMap<String, String> map = new HashMap<>();
                    map.put("capture_mode", String.valueOf(vEGetFrameSettings.LIZ.ordinal()));
                    map.put("enable_effect", String.valueOf(vEGetFrameSettings.LJ.ordinal()));
                    map.put("camera_photo_size", vEGetFrameSettings.LIZIZ.toString());
                    map.put("total_cost", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    vEFrame.setMetaData(map);
                }
                VEGetFrameSettings.VEGetFrameEffectType vEGetFrameEffectType = vEGetFrameSettings.LJ;
                if (vEGetFrameEffectType == VEGetFrameSettings.VEGetFrameEffectType.NO_EFFECT) {
                    this.LIZLLL.j.set(false);
                } else if (vEGetFrameEffectType == VEGetFrameSettings.VEGetFrameEffectType.FULL_EFFECT) {
                    this.LIZLLL.k.set(false);
                }
                vEGetFrameCallback.onGetFrame(vEFrame, i);
            }
        };
        Rect rect = null;
        if (this.b != null && C1761930vqG.LIZLLL(vEGetFrameSettings) == 0) {
            Surface surface = this.e;
            long j = this.a;
            if (j != 0 && (iArrNativeGetSurfaceOriginSize = TERecPreviewControlJNI.nativeGetSurfaceOriginSize(j)) != null) {
                vESize = new VESize(iArrNativeGetSurfaceOriginSize[0], iArrNativeGetSurfaceOriginSize[1]);
            } else {
                vESize = new VESize(0, 0);
            }
            if (vESize.isValid() && (vESize2 = this.g) != null && vESize2.isValid()) {
                rect = new Rect();
                VESize vESize3 = this.g;
                int i = vESize3.width;
                int i2 = vESize3.height;
                int i3 = vESize.width;
                float f = i3;
                int i4 = vESize.height;
                float f2 = i4;
                float f3 = (i * 1.0f) / i2;
                if ((f * 1.0f) / f2 > f3) {
                    int i5 = (int) (f2 * f3);
                    int i6 = (i3 - i5) / 2;
                    rect.left = i6;
                    rect.top = 0;
                    rect.right = i6 + i5;
                    rect.bottom = i4;
                } else {
                    int i7 = (int) (f / f3);
                    rect.left = 0;
                    int i8 = (i4 - i7) / 2;
                    rect.top = i8;
                    rect.right = i3;
                    rect.bottom = i8 + i7;
                }
                int i9 = rect.left;
                Point point = this.h;
                int i10 = point.x;
                rect.left = i9 - i10;
                rect.right -= i10;
                int i11 = rect.top;
                int i12 = point.y;
                rect.top = i11 - i12;
                rect.bottom -= i12;
            }
            C1761930vqG c1761930vqGLJ = C1761930vqG.LJ(surface, rect, this.b);
            if (c1761930vqGLJ != 0) {
                Handler handler = TECameraServer.INSTANCE.getHandler();
                VERetCallback vERetCallback = new VERetCallback() { // from class: X.0viA
                    @Override // com.ss.android.vesdk.listener.RetCallback
                    public final void onDone(int i13) {
                    }
                };
                if (handler == null) {
                    handler = this.f;
                }
                if (c1761930vqGLJ.LIZJ(vEGetFrameSettings, r14, vERetCallback, handler) == 0) {
                    return 0;
                }
            }
        }
        if (this.a == 0) {
            return -112;
        }
        TEBundle tEBundleLIZLLL = C1759740vmj.LIZLLL(vEGetFrameSettings);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        VEGetFrameSettings.VEGetFrameEffectType vEGetFrameEffectType = vEGetFrameSettings.LJ;
        if (vEGetFrameEffectType == VEGetFrameSettings.VEGetFrameEffectType.NO_EFFECT) {
            if (this.j.get()) {
                C1765120vvP.LJIIIIZZ("VERecPreviewControl", "last get no-effect frame task not finish");
                if (jCurrentTimeMillis2 - this.l < 2000) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ignore current getPreviewFrame, last task start time = ");
                    sb.append(this.l);
                    sb.append(", currentTime = ");
                    sb.append(jCurrentTimeMillis2);
                    C1765120vvP.LJIIIIZZ("VERecPreviewControl", StringBuilderCache.release(sb));
                    return -1;
                }
            }
            this.j.set(true);
            this.l = jCurrentTimeMillis2;
        } else if (vEGetFrameEffectType == VEGetFrameSettings.VEGetFrameEffectType.FULL_EFFECT) {
            if (this.k.get()) {
                C1765120vvP.LJIIIIZZ("VERecPreviewControl", "last get effect frame task not finish");
                if (jCurrentTimeMillis2 - this.f3735m < 2000) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ignore current getPreviewFrame, last task start time = ");
                    sb2.append(this.f3735m);
                    sb2.append(", currentTime = ");
                    sb2.append(jCurrentTimeMillis2);
                    C1765120vvP.LJIIIIZZ("VERecPreviewControl", StringBuilderCache.release(sb2));
                    return -1;
                }
            }
            this.k.set(true);
            this.f3735m = jCurrentTimeMillis2;
        }
        int previewFrame = TERecPreviewControlJNI.getPreviewFrame(this.a, tEBundleLIZLLL.getHandle(), r14);
        tEBundleLIZLLL.recycle();
        return previewFrame;
    }

    @Override // X.AbstractC1762710vrW, com.ss.android.vesdk.VERecorderCommonCallBack
    public final void onInfo(int i, int i2, double d, String str, Object obj) {
        if (i == 1051) {
            C1765120vvP.LJI("VERecPreviewControl", "[startCameraCapture] TET_RENDER_START_CAMERA is coming");
            TECamera tECamera = this.b;
            if (tECamera != null) {
                tECamera.start(this.c, false);
                return;
            }
            return;
        }
        if (i == 1000) {
            C1766350vxO.LIZLLL("VERecPreviewControl", "TET_RENDER_CREATED");
            LJJLL(true);
            return;
        }
        if (i == 1001) {
            C1766350vxO.LIZLLL("VERecPreviewControl", "TET_RENDER_DESTROYED");
            LJJLL(false);
            TECamera tECamera2 = this.b;
            if (tECamera2 == null) {
                return;
            }
            tECamera2.release();
            return;
        }
        if (i != VEInfo.TE_RECORD_INFO_ENGINE_STOP) {
            return;
        }
        C1766350vxO.LIZLLL("VERecPreviewControl", "TE_RECORD_INFO_ENGINE_STOP");
        C1763970vtY.LJIIIZ(0);
    }
}
