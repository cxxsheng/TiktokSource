package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.gift.effect.normal.utils.BitmapTranslateUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.engine.IShortVideoPushManager;
import com.ss.avframework.engine.ShortVideoPushManager;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.IPreMixControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.GLThread;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.utils.TEBundle;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0OvN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639140OvN implements InterfaceC1477200oR1 {
    public final float[] LIZ = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(new Matrix());
    public int LIZIZ;
    public int LIZJ;
    public VideoMixer.VideoMixerDescription LIZLLL;
    public IShortVideoPushManager LJ;
    public Surface LJFF;
    public C627510Occ LJI;
    public C627510Occ LJII;
    public IPreMixControl LJIIIIZZ;
    public Integer LJIIIZ;
    public final WeakReference<InterfaceC639450Ovs> LJIIJ;
    public Integer LJIIJJI;

    @Override // X.InterfaceC1477200oR1
    public final void LIZ(float f, float f2, float f3, float f4, int i, int i2) {
    }

    @Override // X.InterfaceC1477200oR1
    public final void pause() {
    }

    @Override // X.InterfaceC1477200oR1
    public final void resume() {
    }

    public C639140OvN() {
        InterfaceC639450Ovs value;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream = C309360Bxj.LJIIJ().getLiveStream();
        if (liveStream != null) {
            value = liveStream.getValue();
        } else {
            value = null;
        }
        this.LJIIJ = new WeakReference<>(value);
    }

    public static VideoMixer.VideoMixerDescription LIZLLL(C1394005Qx c1394005Qx) {
        float f;
        float f2;
        float f3;
        float f4 = 0.0f;
        if (c1394005Qx != null) {
            f = c1394005Qx.LIZIZ;
            f2 = c1394005Qx.LIZJ;
            f3 = c1394005Qx.LIZLLL;
            f4 = c1394005Qx.LJ;
        } else {
            f = 0.0f;
            f2 = 0.0f;
            f3 = 0.0f;
        }
        float screenWidth = f3 / ScreenUtils.getScreenWidth();
        float screenHeight = f4 / ScreenUtils.getScreenHeight();
        float screenWidth2 = (f / ScreenUtils.getScreenWidth()) + screenWidth;
        float screenHeight2 = (f2 / ScreenUtils.getScreenHeight()) + screenHeight;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLittleWindowDescription ;; littleWindowLeft == ");
        sb.append(screenWidth);
        sb.append(" ;;  littleWindowTop == ");
        sb.append(screenHeight);
        sb.append(" ;; littleWindowRight == ");
        sb.append(screenWidth2);
        sb.append(" ;; littleWindowBottom == ");
        sb.append(screenHeight2);
        ALogger.e("MultiFloatDynamicCastStream", StringBuilderCache.release(sb));
        return new VideoMixer.VideoMixerDescription(screenWidth, screenHeight, screenWidth2, screenHeight2, 0, 32L);
    }

    public static VideoMixer.VideoMixerDescription LJ(C1394005Qx c1394005Qx) {
        VideoMixer.VideoMixerDescription videoMixerDescriptionLIZLLL = LIZLLL(c1394005Qx);
        float fLIZIZ = C1621630sBy.LIZIZ(24.0f);
        float fLIZIZ2 = C1621630sBy.LIZIZ(16.0f);
        float fLIZIZ3 = videoMixerDescriptionLIZLLL.right - (C1621630sBy.LIZIZ(3.0f) / C1621630sBy.LJJI());
        float fLIZIZ4 = videoMixerDescriptionLIZLLL.top + (C1621630sBy.LIZIZ(3.0f) / C1621630sBy.LJIL());
        float screenWidth = fLIZIZ3 - (fLIZIZ / ScreenUtils.getScreenWidth());
        float screenHeight = fLIZIZ4 + (fLIZIZ2 / ScreenUtils.getScreenHeight());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMultiCastAnchorLabelDescription ;; labelLeft == ");
        sb.append(screenWidth);
        sb.append(" ;;  labelTop == ");
        sb.append(fLIZIZ4);
        sb.append(" ;; labelRight == ");
        sb.append(fLIZIZ3);
        sb.append(" ;; labelBottom == ");
        sb.append(screenHeight);
        ALogger.e("MultiFloatDynamicCastStream", StringBuilderCache.release(sb));
        return new VideoMixer.VideoMixerDescription(screenWidth, fLIZIZ4, fLIZIZ3, screenHeight, 4, 32L);
    }

    public final void LJFF(C1394005Qx c1394005Qx) {
        IPreMixControl preMixControl;
        VideoMixer.VideoMixerDescription videoMixerDescriptionLIZLLL = LIZLLL(c1394005Qx);
        IPreMixControl iPreMixControl = this.LJIIIIZZ;
        if (iPreMixControl != null) {
            iPreMixControl.updatePreMixTrackDescription(iPreMixControl.getPreMixOriginVideoTrack(), new VideoMixer.VideoMixerDescription(videoMixerDescriptionLIZLLL.left, videoMixerDescriptionLIZLLL.top, videoMixerDescriptionLIZLLL.right, videoMixerDescriptionLIZLLL.bottom, 3, 32L));
        }
        C627510Occ c627510Occ = this.LJII;
        if (c627510Occ != null) {
            VideoMixer.VideoMixerDescription description = LJ(c1394005Qx);
            Intrinsics.checkNotNullParameter(description, "description");
            LiveCore liveCore = c627510Occ.LIZ;
            if (liveCore != null && (preMixControl = liveCore.getPreMixControl()) != null) {
                preMixControl.updatePreMixTrackDescription(c627510Occ.LJ, description);
            }
        }
        C627510Occ c627510Occ2 = this.LJII;
        if (c627510Occ2 != null) {
            c627510Occ2.LIZ();
        }
    }

    @Override // X.InterfaceC1477200oR1
    public final void LIZJ(boolean z) {
        LiveCore liveCore;
        int iIntValue;
        if (this.LJ != null) {
            ALogger.w("MultiFloatDynamicCastStream", "stopCastStream");
            IShortVideoPushManager iShortVideoPushManager = this.LJ;
            if (iShortVideoPushManager != null) {
                iShortVideoPushManager.releaseSurface(this.LJFF);
            }
            IShortVideoPushManager iShortVideoPushManager2 = this.LJ;
            if (iShortVideoPushManager2 != null) {
                iShortVideoPushManager2.release();
            }
            IPreMixControl iPreMixControl = this.LJIIIIZZ;
            if (iPreMixControl != null) {
                iPreMixControl.enablePreMix(false);
            }
            Integer num = this.LJIIIZ;
            if (num != null) {
                int iIntValue2 = num.intValue();
                IPreMixControl iPreMixControl2 = this.LJIIIIZZ;
                if (iPreMixControl2 != null) {
                    iPreMixControl2.removePreMixTrack(iIntValue2);
                }
            }
            IPreMixControl iPreMixControl3 = this.LJIIIIZZ;
            if (iPreMixControl3 != null) {
                iPreMixControl3.updatePreMixTrackDescription(iPreMixControl3.getPreMixOriginVideoTrack(), this.LIZLLL);
            }
            InterfaceC639450Ovs interfaceC639450Ovs = this.LJIIJ.get();
            if (interfaceC639450Ovs != null && (liveCore = interfaceC639450Ovs.getLiveCore()) != null) {
                TEBundle tEBundle = new TEBundle();
                Integer num2 = this.LJIIJJI;
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = 15;
                }
                tEBundle.setInt("fps", iIntValue);
                liveCore.updateSdkParams(tEBundle);
            }
            C627510Occ c627510Occ = this.LJI;
            if (c627510Occ != null) {
                IPreMixControl iPreMixControl4 = c627510Occ.LJFF;
                if (iPreMixControl4 != null) {
                    iPreMixControl4.enablePreMix(false);
                }
                IPreMixControl iPreMixControl5 = c627510Occ.LJFF;
                if (iPreMixControl5 != null) {
                    iPreMixControl5.removePreMixTrack(c627510Occ.LJ);
                }
                GLThread gLThread = c627510Occ.LIZJ;
                if (gLThread != null) {
                    gLThread.release();
                }
            }
            C627510Occ c627510Occ2 = this.LJII;
            if (c627510Occ2 != null) {
                IPreMixControl iPreMixControl6 = c627510Occ2.LJFF;
                if (iPreMixControl6 != null) {
                    iPreMixControl6.enablePreMix(false);
                }
                IPreMixControl iPreMixControl7 = c627510Occ2.LJFF;
                if (iPreMixControl7 != null) {
                    iPreMixControl7.removePreMixTrack(c627510Occ2.LJ);
                }
                GLThread gLThread2 = c627510Occ2.LIZJ;
                if (gLThread2 != null) {
                    gLThread2.release();
                }
            }
            this.LJI = null;
            this.LJII = null;
            this.LJ = null;
            this.LJIIIIZZ = null;
            this.LJIIIZ = null;
        }
    }

    @Override // X.InterfaceC1477200oR1
    public final void LIZIZ(final C639220OvV castOptions) {
        IInputVideoStream originInputVideoStream;
        int height;
        int width;
        int i;
        IPreMixControl preMixControl;
        Integer numValueOf;
        VideoMixer.VideoMixerDescription videoMixerDescriptionFILL;
        LiveCore liveCore;
        int iIntValue;
        VideoMixer.VideoMixerDescription mixerDescription;
        GLThread gLThread;
        LiveCore liveCore2;
        LiveCore liveCore3;
        LiveCore liveCore4;
        LiveCore liveCore5;
        Intrinsics.checkNotNullParameter(castOptions, "castOptions");
        ALogger.w("MultiFloatDynamicCastStream", "updateCastStream");
        this.LJIIJJI = Integer.valueOf(C314530CEm.LIZIZ(Integer.valueOf(castOptions.LIZ)));
        InterfaceC639450Ovs interfaceC639450Ovs = this.LJIIJ.get();
        if (interfaceC639450Ovs != null && (liveCore5 = interfaceC639450Ovs.getLiveCore()) != null) {
            originInputVideoStream = liveCore5.getOriginInputVideoStream();
        } else {
            originInputVideoStream = null;
        }
        int i2 = castOptions.LJI;
        int i3 = castOptions.LJII;
        int iIntValue2 = 0;
        if (originInputVideoStream != null) {
            height = originInputVideoStream.getHeight();
        } else {
            height = 0;
        }
        this.LIZIZ = height;
        if (originInputVideoStream != null) {
            width = originInputVideoStream.getWidth();
        } else {
            width = 0;
        }
        this.LIZJ = width;
        if (this.LJIIJ.get() != null && i2 != 0 && i3 != 0 && this.LIZIZ != 0 && (i = this.LIZJ) != 0) {
            float f = i / i3;
            float f2 = i2;
            int i4 = (int) (f * f2);
            float screenHeight = (ScreenUtils.getScreenHeight() - i2) / 2.0f;
            float screenHeight2 = screenHeight / ScreenUtils.getScreenHeight();
            float screenHeight3 = (screenHeight + f2) / ScreenUtils.getScreenHeight();
            InterfaceC639450Ovs interfaceC639450Ovs2 = this.LJIIJ.get();
            if (interfaceC639450Ovs2 != null && (liveCore4 = interfaceC639450Ovs2.getLiveCore()) != null) {
                preMixControl = liveCore4.getPreMixControl();
            } else {
                preMixControl = null;
            }
            this.LJIIIIZZ = preMixControl;
            if (preMixControl != null) {
                preMixControl.enablePreMix(true);
            }
            IPreMixControl iPreMixControl = this.LJIIIIZZ;
            if (iPreMixControl != null) {
                numValueOf = Integer.valueOf(iPreMixControl.createPreMixTrack(new VideoMixer.VideoMixerDescription(0.0f, screenHeight2, 1.0f, screenHeight3, 2, 32L)));
            } else {
                numValueOf = null;
            }
            this.LJIIIZ = numValueOf;
            IPreMixControl iPreMixControl2 = this.LJIIIIZZ;
            if (iPreMixControl2 != null) {
                if (numValueOf != null) {
                    iIntValue2 = numValueOf.intValue();
                }
                iPreMixControl2.updatePreMixTrackDescription(iIntValue2, new VideoMixer.VideoMixerDescription(0.0f, screenHeight2, 1.0f, screenHeight3, 2, 32L));
            }
            if (castOptions.LJIIJ != null) {
                if (this.LJI == null) {
                    InterfaceC639450Ovs interfaceC639450Ovs3 = this.LJIIJ.get();
                    if (interfaceC639450Ovs3 != null) {
                        liveCore3 = interfaceC639450Ovs3.getLiveCore();
                    } else {
                        liveCore3 = null;
                    }
                    this.LJI = new C627510Occ(liveCore3, new VideoMixer.VideoMixerDescription(0.0f, 0.0f, 1.0f, 1.0f, 1, 32L));
                }
                final C627510Occ c627510Occ = this.LJI;
                if (c627510Occ != null) {
                    final Bitmap bitmap = castOptions.LJIIJ;
                    GLThread gLThread2 = c627510Occ.LIZJ;
                    if (gLThread2 != null) {
                        gLThread2.post(new Runnable() { // from class: X.0Oce
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                GLES20.glBindTexture(3553, c627510Occ.LIZLLL[0]);
                                GLUtils.texImage2D(3553, 0, bitmap, 0);
                                GLES20.glBindTexture(3553, 0);
                            }
                        });
                    }
                }
            }
            final Context context = castOptions.LJIIIIZZ;
            if (context != null) {
                FrameLayout frameLayout = new FrameLayout(context) { // from class: X.03y7
                    public final View a;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null, 0);
                        Intrinsics.checkNotNullParameter(context, "context");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3ef6, this, true);
                        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                            UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        }
                    }

                    @Override // android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin9.v.LinkCastAnchorInfoView", "com_bytedance_android_live_liveinteract_linkcast_view_LinkCastAnchorInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
                Bitmap bitmapLIZ = BitmapTranslateUtils.LIZ(frameLayout);
                Matrix matrix = new Matrix();
                matrix.postScale(0.5f, -0.5f, 0.0f, 0.0f);
                final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapLIZ, 0, 0, bitmapLIZ.getWidth(), bitmapLIZ.getHeight(), matrix, true);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                UtilityKotlinExtentionsKt.LJIJI(frameLayout);
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                    if (this.LJII == null) {
                        InterfaceC639450Ovs interfaceC639450Ovs4 = this.LJIIJ.get();
                        if (interfaceC639450Ovs4 != null) {
                            liveCore2 = interfaceC639450Ovs4.getLiveCore();
                        } else {
                            liveCore2 = null;
                        }
                        this.LJII = new C627510Occ(liveCore2, LJ(castOptions.LJIIL));
                    }
                    final C627510Occ c627510Occ2 = this.LJII;
                    if (c627510Occ2 != null && (gLThread = c627510Occ2.LIZJ) != null) {
                        gLThread.post(new Runnable() { // from class: X.0Oce
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                GLES20.glBindTexture(3553, c627510Occ2.LIZLLL[0]);
                                GLUtils.texImage2D(3553, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0);
                                GLES20.glBindTexture(3553, 0);
                            }
                        });
                    }
                }
            }
            C1394005Qx c1394005Qx = castOptions.LJIIL;
            if (originInputVideoStream != null && (mixerDescription = originInputVideoStream.getMixerDescription()) != null) {
                videoMixerDescriptionFILL = new VideoMixer.VideoMixerDescription();
                videoMixerDescriptionFILL.copy(mixerDescription);
            } else {
                videoMixerDescriptionFILL = VideoMixer.VideoMixerDescription.FILL();
            }
            this.LIZLLL = videoMixerDescriptionFILL;
            LJFF(c1394005Qx);
            InterfaceC639450Ovs interfaceC639450Ovs5 = this.LJIIJ.get();
            int iIntValue3 = 15;
            if (interfaceC639450Ovs5 != null && (liveCore = interfaceC639450Ovs5.getLiveCore()) != null) {
                TEBundle tEBundle = new TEBundle();
                Integer num = this.LJIIJJI;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 15;
                }
                tEBundle.setInt("fps", iIntValue);
                liveCore.updateSdkParams(tEBundle);
            }
            final Ref.IntRef intRef = new Ref.IntRef();
            Context context2 = castOptions.LJIIIIZZ;
            int i5 = this.LIZJ;
            Integer num2 = this.LJIIJJI;
            if (num2 != null) {
                iIntValue3 = num2.intValue();
            }
            IShortVideoPushManager iShortVideoPushManagerCreateShortVideoPushManager = ShortVideoPushManager.createShortVideoPushManager(context2, i5, i4, iIntValue3, new ShortVideoPushManager.IFrameAvailableListener() { // from class: X.0OvP
                @Override // com.ss.avframework.engine.ShortVideoPushManager.IFrameAvailableListener
                public final void onFrameAvailable(int i6, int i7, int i8, long j) {
                    InterfaceC639450Ovs interfaceC639450Ovs6;
                    LiveCore liveCore6;
                    int iIntValue4;
                    InterfaceC639290Ovc interfaceC639290Ovc = castOptions.LJIIIZ;
                    if (interfaceC639290Ovc != null) {
                        interfaceC639290Ovc.onFrameAvailable(i6, i7, i8, j);
                    }
                    C639140OvN c639140OvN = this;
                    Integer num3 = c639140OvN.LJIIIZ;
                    if (num3 != null) {
                        int iIntValue5 = num3.intValue();
                        IPreMixControl iPreMixControl3 = c639140OvN.LJIIIIZZ;
                        if (iPreMixControl3 != null) {
                            iPreMixControl3.pushVideoFrame(iIntValue5, i6, false, i7, i8, 0, c639140OvN.LIZ, j);
                        }
                    }
                    if (intRef.element != i7 && (interfaceC639450Ovs6 = this.LJIIJ.get()) != null && (liveCore6 = interfaceC639450Ovs6.getLiveCore()) != null) {
                        TEBundle tEBundle2 = new TEBundle();
                        Integer num4 = this.LJIIJJI;
                        if (num4 != null) {
                            iIntValue4 = num4.intValue();
                        } else {
                            iIntValue4 = 15;
                        }
                        tEBundle2.setInt("fps", iIntValue4);
                        liveCore6.updateSdkParams(tEBundle2);
                    }
                    intRef.element = i7;
                }
            });
            Surface surface = iShortVideoPushManagerCreateShortVideoPushManager.getSurface();
            this.LJFF = surface;
            iShortVideoPushManagerCreateShortVideoPushManager.activeSurface(surface, this.LIZJ, i4);
            InterfaceC639290Ovc interfaceC639290Ovc = castOptions.LJIIIZ;
            if (interfaceC639290Ovc != null) {
                interfaceC639290Ovc.setSurface(this.LJFF);
            }
            C627510Occ c627510Occ3 = this.LJI;
            if (c627510Occ3 != null) {
                c627510Occ3.LIZ();
            }
            C627510Occ c627510Occ4 = this.LJII;
            if (c627510Occ4 != null) {
                c627510Occ4.LIZ();
            }
            this.LJ = iShortVideoPushManagerCreateShortVideoPushManager;
        }
    }
}
