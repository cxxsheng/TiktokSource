package X;

import X.C1821510xOM;
import X.C1821610xOW;
import X.C1822620xQ9;
import Y.ACListenerS73S0100000_36;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.ab.XrFixTouchEffectCntExp;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.group.callback.CallingMemberInfoViewQueryUserCallback;
import com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.view.XrtcViewScene;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.ringtone.XrRingToneInfo;
import com.bytedance.android.xr.ringtone.view.XrRingToneTipView;
import com.bytedance.android.xr.utils.XrDeviceUtils;
import com.bytedance.android.xr.utils.XrViewUtils;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.widget.MayaAsyncImageView;
import com.bytedance.android.xr.widget.OvalClipImageView;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xr.xrsdk_api.model.CallerState;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.RecordState;
import com.bytedance.android.xr.xrsdk_api.model.RingToneInfoData;
import com.bytedance.android.xr.xrsdk_api.model.XrExternalUserInfo;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.avatar.DuxAvatarQueueViewV2WithClip;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.imagepipeline.postprocessors.IterativeBoxBlurPostProcessor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.zoom.XrPageZoomLargeExp;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bytertc.engine.video.EffectTouchType;
import com.ss.bytertc.engine.video.IVideoEffect;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0xOW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821610xOW extends MemberInfoDisplayView {
    public final DuxAvatarQueueViewV2WithClip A;
    public final MayaAsyncImageView B;
    public final FrameLayout C;
    public final XrRingToneTipView D;
    public final int E;
    public List<C1816190xFm> F;
    public final int G;
    public int H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f3764J;
    public final Lazy K;
    public final ViewOnClickListenerC1274804s3 L;
    public final XrRoomInfo s;

    /* renamed from: t, reason: collision with root package name */
    public final Function0<Boolean> f3765t;
    public final Function0<Boolean> u;
    public final InterfaceC1822240xPX v;
    public boolean w;
    public final long x;
    public Map<Integer, View> y;
    public final TextView z;

    public C1821610xOW() {
        throw null;
    }

    public final InterfaceC1822240xPX getCallback() {
        return this.v;
    }

    static {
        new Object() { // from class: X.0xKg
        };
    }

    private final CallingMemberInfoViewQueryUserCallback getQueryUserInfoCallback() {
        return (CallingMemberInfoViewQueryUserCallback) this.K.getValue();
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    public ViewGroup getAvatarContainerView() {
        return (ViewGroup) LJIIIIZZ(R.id.bcf);
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    public ViewGroup getDisplayContainerView() {
        return (ViewGroup) LJIIIIZZ(R.id.qpa);
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    public ViewGroup getTextureContainerView() {
        return (ViewGroup) LJIIIIZZ(R.id._4lq_res_0x7f0ac681);
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    public int getUserAvatarSize() {
        if (this.f3764J) {
            return 60;
        }
        return 100;
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    public final void LJII() throws Exception {
        RingToneInfoData ringToneInfoData;
        XrRingToneTipView xrRingToneTipView = this.D;
        if (xrRingToneTipView == null) {
            return;
        }
        try {
            XrRoomInfo xrRoomInfo = this.s;
            if (xrRoomInfo != null) {
                C1821510xOM currentModel = getCurrentModel();
                if (currentModel != null) {
                    if (currentModel.LIZ != XrUserManager.LIZJ()) {
                        if (xrRoomInfo.LJJII()) {
                            if (this.f3765t.invoke().booleanValue()) {
                                XrRingToneInfo xrRingToneInfo = xrRoomInfo.LJII;
                                if (xrRingToneInfo != null && (ringToneInfoData = xrRingToneInfo.b) != null) {
                                    xrRingToneTipView.LIZ(ringToneInfoData);
                                    xrRoomInfo.LJII.LJI();
                                    return;
                                }
                                throw new Exception();
                            }
                            throw new Exception();
                        }
                        throw new Exception();
                    }
                    throw new Exception();
                }
                throw new Exception();
            }
            throw new Exception();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.gr.com26.cal5", "updateRingToneTipView", "java/lang/Exception", ProfileManager.VERSION);
            xrRingToneTipView.LIZ(null);
        }
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView
    public final void LJ() {
        try {
            final float scaleY = getScaleY() / getScaleX();
            if (scaleY > 1.0f) {
                C1822230xPW.LIZIZ(1.0f, LJIIIIZZ(R.id.qpa));
                C1822230xPW.LIZ(scaleY, LJIIIIZZ(R.id.qpa));
                TimonTransmit.android_view_View_post((FrameLayout) LJIIIIZZ(R.id.vnm), new Runnable() { // from class: X.0xPG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        float f = 1;
                        C1822230xPW.LIZ(f / this.a.getScaleY(), this.a.LJIIIIZZ(R.id.vnm));
                        C1822230xPW.LIZIZ(f / this.a.getScaleY(), this.a.LJIIIIZZ(R.id.vnm));
                        this.a.LJIIIIZZ(R.id.vnm).setTranslationY(((-(this.a.LJIIIIZZ(R.id.vnm).getScaleY() - 1.0f)) * this.a.LJIIIIZZ(R.id.vnm).getHeight()) / 4.0f);
                    }
                });
            } else {
                C1822230xPW.LIZIZ(1.0f / scaleY, LJIIIIZZ(R.id.qpa));
                C1822230xPW.LIZ(1.0f, LJIIIIZZ(R.id.qpa));
                TimonTransmit.android_view_View_post((FrameLayout) LJIIIIZZ(R.id.vnm), new Runnable() { // from class: X.0xPD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        float f = 1;
                        C1822230xPW.LIZ(f / this.a.getScaleX(), this.a.LJIIIIZZ(R.id.vnm));
                        C1822230xPW.LIZIZ(f / this.a.getScaleX(), this.a.LJIIIIZZ(R.id.vnm));
                        if (this.a.LJIIIIZZ(R.id.qpa) != null) {
                            C1821610xOW c1821610xOW = this.a;
                            c1821610xOW.LJIIIIZZ(R.id.vnm).setTranslationY((((-(f - scaleY)) * r1.getHeight()) / 2.0f) - (((c1821610xOW.LJIIIIZZ(R.id.vnm).getScaleY() - 1.0f) * c1821610xOW.LJIIIIZZ(R.id.vnm).getHeight()) / 4.0f));
                        }
                    }
                });
            }
            if (scaleY > 1.0f) {
                TimonTransmit.android_view_View_post((FrameLayout) LJIIIIZZ(R.id.bcv), new Runnable() { // from class: X.0xOi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.f3765t.invoke().booleanValue() && this.a.u.invoke().booleanValue()) {
                            C1822230xPW.LIZ(1.0f, this.a.LJIIIIZZ(R.id.bcv));
                            C1822230xPW.LIZIZ(1.0f, this.a.LJIIIIZZ(R.id.bcv));
                        } else {
                            float f = 1;
                            C1822230xPW.LIZ(f / this.a.getScaleY(), this.a.LJIIIIZZ(R.id.bcv));
                            C1822230xPW.LIZIZ(f / this.a.getScaleY(), this.a.LJIIIIZZ(R.id.bcv));
                        }
                        if (this.a.LJIIIIZZ(R.id.bcv).getHeight() == 0) {
                            this.a.LJIIIIZZ(R.id.bcv).setTranslationY(((-(this.a.LJIIIIZZ(R.id.bcv).getScaleY() - 1.0f)) * C1814120xCR.LIZ(56).floatValue()) / 2.0f);
                        } else {
                            this.a.LJIIIIZZ(R.id.bcv).setTranslationY(((-(this.a.LJIIIIZZ(R.id.bcv).getScaleY() - 1.0f)) * this.a.LJIIIIZZ(R.id.bcv).getHeight()) / 2.0f);
                        }
                        if (this.a.LJIIIIZZ(R.id.bcv).getWidth() == 0) {
                            if (this.a.LJIIIIZZ(R.id.qpa) != null) {
                                C1821610xOW c1821610xOW = this.a;
                                c1821610xOW.LJIIIIZZ(R.id.bcv).setTranslationX((((-(c1821610xOW.LJIIIIZZ(R.id.bcv).getScaleY() - 1.0f)) * r1.getWidth()) / 2.0f) - ((r1.getWidth() * (scaleY - 1)) / 2.0f));
                                return;
                            }
                            return;
                        }
                        this.a.LJIIIIZZ(R.id.bcv).setTranslationX((((-(this.a.LJIIIIZZ(R.id.bcv).getScaleY() - 1.0f)) * this.a.LJIIIIZZ(R.id.bcv).getWidth()) / 2.0f) - ((this.a.LJIIIIZZ(R.id.bcv).getWidth() * (scaleY - 1)) / 2.0f));
                    }
                });
                float f = 1;
                C1822230xPW.LIZ(f / getScaleY(), LJIIIIZZ(R.id.bcf));
                C1822230xPW.LIZIZ(f / getScaleY(), LJIIIIZZ(R.id.bcf));
                return;
            }
            TimonTransmit.android_view_View_post((FrameLayout) LJIIIIZZ(R.id.bcv), new Runnable() { // from class: X.0xOg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.f3765t.invoke().booleanValue() && this.a.u.invoke().booleanValue()) {
                        C1822230xPW.LIZ(1.0f, this.a.LJIIIIZZ(R.id.bcv));
                        C1822230xPW.LIZIZ(1.0f, this.a.LJIIIIZZ(R.id.bcv));
                    } else {
                        float f2 = 1;
                        C1822230xPW.LIZ(f2 / this.a.getScaleX(), this.a.LJIIIIZZ(R.id.bcv));
                        C1822230xPW.LIZIZ(f2 / this.a.getScaleX(), this.a.LJIIIIZZ(R.id.bcv));
                    }
                    if (this.a.LJIIIIZZ(R.id.qpa) != null) {
                        C1821610xOW c1821610xOW = this.a;
                        float f3 = scaleY;
                        if (c1821610xOW.LJIIIIZZ(R.id.bcv).getHeight() == 0) {
                            c1821610xOW.LJIIIIZZ(R.id.bcv).setTranslationY((((-(1 - f3)) * r9.getHeight()) / 2.0f) - (((c1821610xOW.LJIIIIZZ(R.id.bcv).getScaleY() - 1.0f) * C1814120xCR.LIZ(56).floatValue()) / 2.0f));
                        } else {
                            c1821610xOW.LJIIIIZZ(R.id.bcv).setTranslationY((((-(1 - f3)) * r9.getHeight()) / 2.0f) - (((c1821610xOW.LJIIIIZZ(R.id.bcv).getScaleY() - 1.0f) * c1821610xOW.LJIIIIZZ(R.id.bcv).getHeight()) / 2.0f));
                        }
                        if (c1821610xOW.LJIIIIZZ(R.id.bcv).getWidth() == 0) {
                            c1821610xOW.LJIIIIZZ(R.id.bcv).setTranslationX((r9.getWidth() * (c1821610xOW.LJIIIIZZ(R.id.bcv).getScaleX() - 1)) / 2);
                        } else {
                            c1821610xOW.LJIIIIZZ(R.id.bcv).setTranslationX((c1821610xOW.LJIIIIZZ(R.id.bcv).getWidth() * (c1821610xOW.LJIIIIZZ(R.id.bcv).getScaleX() - 1)) / 2);
                        }
                    }
                }
            });
            float f2 = 1;
            C1822230xPW.LIZ(f2 / getScaleX(), LJIIIIZZ(R.id.bcf));
            C1822230xPW.LIZIZ(f2 / getScaleX(), LJIIIIZZ(R.id.bcf));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.gr.com26.cal5", "chchi1sca1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0135, code lost:
    
        r14 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ() {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1821610xOW.LJIIJ():void");
    }

    public final View LJIIIIZZ(int i) {
        if (this.y == null) {
            this.y = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.y.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.y.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LJIIIZ(boolean z) {
        if (this.f3764J == z) {
            return;
        }
        this.f3764J = z;
        getQueryUserInfoCallback().LJFF = z;
        if (z) {
            ((ImageView) LJIIIIZZ(R.id.bcd)).setVisibility(8);
            ((ImageView) LJIIIIZZ(R.id.bct)).setVisibility(0);
        } else {
            ((ImageView) LJIIIIZZ(R.id.bcd)).setVisibility(0);
            ((ImageView) LJIIIIZZ(R.id.bct)).setVisibility(8);
        }
    }

    public final void LJIILIIL(CameraState status) {
        CameraState cameraState;
        Intrinsics.checkNotNullParameter(status, "status");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onParticipantCameraStateChanged, newstatus = ");
        sb.append(status);
        sb.append(", oldStatus = ");
        C1821510xOM currentModel = getCurrentModel();
        if (currentModel != null) {
            cameraState = currentModel.LJFF;
        } else {
            cameraState = null;
        }
        sb.append(cameraState);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] CallingMemberInfoDisplayView", StringBuilderCache.release(sb), 1);
        C1821510xOM currentModel2 = getCurrentModel();
        if (currentModel2 != null && currentModel2.LJFF != status) {
            currentModel2.LJFF = status;
            if (currentModel2.LIZLLL == CallerState.WAIT_ACCEPT) {
                return;
            }
            LJIIJ();
        }
    }

    @Override // com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView, com.bytedance.android.xr.business.floatwindow.MovedFrameLayout, com.bytedance.android.xr.business.floatwindow.RoundKornerFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C1821510xOM currentModel;
        EffectTouchType effectTouchType;
        boolean z;
        XrCallingCoreImpl xrCallingCoreImpl;
        String str;
        XrCallingCoreImpl xrCallingCoreImpl2;
        C1824140xSb c1824140xSb;
        C0P0B c0p0b;
        IVideoEffect iVideoEffectLIZJ;
        if (this.w && (currentModel = getCurrentModel()) != null && currentModel.LIZ == this.x && getWidth() >= this.E) {
            int i = this.H;
            if (i < this.G) {
                this.H = i + 1;
            } else {
                this.H = 0;
                if (motionEvent != null) {
                    int pointerId = motionEvent.getPointerId(0);
                    int pointerCount = motionEvent.getPointerCount();
                    float x = motionEvent.getX() / (getWidth() + 0.5f);
                    float y = motionEvent.getY() / (getHeight() + 0.5f);
                    int action = motionEvent.getAction();
                    if (action != 0) {
                        if (action != 1) {
                            if (action != 2) {
                                if (action != 3) {
                                    effectTouchType = EffectTouchType.TOUCH_STATIONARY;
                                } else {
                                    effectTouchType = EffectTouchType.TOUCH_CANCELED;
                                }
                            } else {
                                effectTouchType = EffectTouchType.TOUCH_MOVED;
                            }
                        } else {
                            effectTouchType = EffectTouchType.TOUCH_ENDED;
                        }
                    } else {
                        effectTouchType = EffectTouchType.TOUCH_BEGAN;
                    }
                    XRLiveCoreController.a.getClass();
                    IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
                    if (iXRLiveCore != null && ((z = iXRLiveCore instanceof XrCallingCoreImpl)) && (xrCallingCoreImpl = (XrCallingCoreImpl) iXRLiveCore) != null && (str = xrCallingCoreImpl.G) != null && str.length() != 0 && z && (xrCallingCoreImpl2 = (XrCallingCoreImpl) iXRLiveCore) != null && (c1824140xSb = xrCallingCoreImpl2.f7374m) != null && (c0p0b = c1824140xSb.LIZ) != null && (iVideoEffectLIZJ = c0p0b.LIZJ()) != null) {
                        iVideoEffectLIZJ.setVideoEffectTouchEvent(pointerId, x, y, 0.0f, 10.0f, effectTouchType, pointerCount);
                    }
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.gr.com26.cal5", "com_bytedance_android_xr_group_commonpreview_CallingMemberInfoDisplayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIJJI(Boolean bool) throws Resources.NotFoundException {
        boolean z;
        float f;
        float f2;
        boolean z2;
        String string;
        String str;
        long jLIZJ;
        ArrayList arrayList;
        List<ServerRoomParticipant> participantList;
        Long fromImUid;
        int i;
        ViewGroup viewGroup;
        ViewGroup.LayoutParams layoutParams;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkUiUpdateNew, currentModel = ");
        sb.append(getCurrentModel());
        sb.append(", isSelf=");
        C1821510xOM currentModel = getCurrentModel();
        int i2 = 0;
        if (currentModel != null && currentModel.LIZ == XrUserManager.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", isCameraOn =");
        sb.append(bool);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] CallingMemberInfoDisplayView", StringBuilderCache.release(sb), 1);
        TextView textView = (TextView) LJIIIIZZ(R.id._1k__res_0x7f0ab384);
        if (this.f3765t.invoke().booleanValue()) {
            f = 24.0f;
        } else {
            f = 17.0f;
        }
        textView.setTextSize(f);
        ViewExKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), LJIIIIZZ(R.id._1k__res_0x7f0ab385));
        TextView textView2 = (TextView) LJIIIIZZ(R.id._1k__res_0x7f0ab385);
        if (this.f3765t.invoke().booleanValue()) {
            f2 = 14.0f;
        } else {
            f2 = 12.0f;
        }
        textView2.setTextSize(f2);
        TextView textView3 = this.z;
        if (textView3 != null) {
            C1822360xPj.LJFF(textView3);
        }
        DuxAvatarQueueViewV2WithClip duxAvatarQueueViewV2WithClip = this.A;
        if (duxAvatarQueueViewV2WithClip != null) {
            C1822360xPj.LJFF(duxAvatarQueueViewV2WithClip);
        }
        C1821510xOM currentModel2 = getCurrentModel();
        if (currentModel2 != null && currentModel2.LIZ == XrUserManager.LIZJ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1821510xOM currentModel3 = getCurrentModel();
        if (currentModel3 != null) {
            if (z2 && Intrinsics.areEqual(bool, Boolean.TRUE)) {
                C1822360xPj.LJFF(LJIIIIZZ(R.id.mii));
                C1822360xPj.LJFF(LJIIIIZZ(R.id._1k__res_0x7f0ab384));
                C1822360xPj.LJFF(LJIIIIZZ(R.id._1k__res_0x7f0ab385));
                C1828450xZY c1828450xZY = currentModel3.LIZJ;
                if (c1828450xZY != null) {
                    try {
                        try {
                            C1822360xPj.LIZ(c1828450xZY);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("checkCameraState, currentModel = ");
                            sb2.append(getCurrentModel());
                            sb2.append(", addView textureView#");
                            sb2.append(c1828450xZY.hashCode());
                            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] CallingMemberInfoDisplayView", StringBuilderCache.release(sb2), 1);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) LJIIIIZZ(R.id._4lq_res_0x7f0ac681));
                            LJIIIIZZ(R.id._4lq_res_0x7f0ac681).setVisibility(0);
                            c1828450xZY.setVisibility(0);
                            c1828450xZY.setAlpha(1.0f);
                            viewGroup = (ViewGroup) LJIIIIZZ(R.id._4lq_res_0x7f0ac681);
                            layoutParams = new ViewGroup.LayoutParams(-1, -1);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.x.gr.com26.cal5", "checkUiUpdate", "java/lang/Exception", ProfileManager.VERSION);
                            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("checkCameraState, currentModel = ");
                            sb3.append(getCurrentModel());
                            sb3.append(", addView textureView#");
                            sb3.append(c1828450xZY.hashCode());
                            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_preview] CallingMemberInfoDisplayView", StringBuilderCache.release(sb3), 1);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) LJIIIIZZ(R.id._4lq_res_0x7f0ac681));
                            LJIIIIZZ(R.id._4lq_res_0x7f0ac681).setVisibility(0);
                            c1828450xZY.setVisibility(0);
                            c1828450xZY.setAlpha(1.0f);
                            viewGroup = (ViewGroup) LJIIIIZZ(R.id._4lq_res_0x7f0ac681);
                            layoutParams = new ViewGroup.LayoutParams(-1, -1);
                        }
                        viewGroup.addView(c1828450xZY, 0, layoutParams);
                    } catch (Throwable th) {
                        XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("checkCameraState, currentModel = ");
                        sb4.append(getCurrentModel());
                        sb4.append(", addView textureView#");
                        sb4.append(c1828450xZY.hashCode());
                        C1822560xQ3.LIZLLL(xrRtcLogger3, null, "[xr_preview] CallingMemberInfoDisplayView", StringBuilderCache.release(sb4), 1);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) LJIIIIZZ(R.id._4lq_res_0x7f0ac681));
                        LJIIIIZZ(R.id._4lq_res_0x7f0ac681).setVisibility(0);
                        c1828450xZY.setVisibility(0);
                        c1828450xZY.setAlpha(1.0f);
                        ((ViewGroup) LJIIIIZZ(R.id._4lq_res_0x7f0ac681)).addView(c1828450xZY, 0, new ViewGroup.LayoutParams(-1, -1));
                        throw th;
                    }
                }
                LJIIIIZZ(R.id.bcv).setVisibility(8);
            } else {
                CallerState callerState = currentModel3.LIZLLL;
                CallerState callerState2 = CallerState.WAIT_ACCEPT;
                if (callerState != callerState2 && callerState != CallerState.CONNECTING && callerState != CallerState.LEAVE && callerState != CallerState.REJECTED) {
                    XrRoomInfo xrRoomInfo = this.s;
                    if (xrRoomInfo != null && xrRoomInfo.LJJII()) {
                        C1822360xPj.LJI(LJIIIIZZ(R.id.mii));
                        C1822360xPj.LJI(LJIIIIZZ(R.id._1k__res_0x7f0ab384));
                        if (this.f3765t.invoke().booleanValue()) {
                            C1822360xPj.LJI(LJIIIIZZ(R.id._1k__res_0x7f0ab385));
                        } else {
                            C1822360xPj.LJFF(LJIIIIZZ(R.id._1k__res_0x7f0ab385));
                        }
                        C1822360xPj.LJFF(LJIIIIZZ(R.id._4lq_res_0x7f0ac681));
                        ((TextView) LJIIIIZZ(R.id._1k__res_0x7f0ab385)).setText(getContext().getResources().getString(R.string.__res_0x7f11bb67));
                    } else {
                        XrRoomInfo xrRoomInfo2 = this.s;
                        if (xrRoomInfo2 != null && xrRoomInfo2.LJJIJIIJI()) {
                            C1822360xPj.LJI(LJIIIIZZ(R.id.mii));
                            C1822360xPj.LJI(LJIIIIZZ(R.id._1k__res_0x7f0ab384));
                            ((TextView) LJIIIIZZ(R.id._1k__res_0x7f0ab384)).setTextSize(24.0f);
                            C1822360xPj.LJI(LJIIIIZZ(R.id._1k__res_0x7f0ab385));
                            C1822360xPj.LJFF(LJIIIIZZ(R.id._4lq_res_0x7f0ac681));
                            TextView textView4 = (TextView) LJIIIIZZ(R.id._1k__res_0x7f0ab385);
                            if (this.f3765t.invoke().booleanValue()) {
                                String string2 = getContext().getResources().getString(R.string.__res_0x7f11bb64);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                Object[] objArr = new Object[1];
                                Resources resources = getContext().getResources();
                                if (this.s.LJJIJL()) {
                                    i = R.string.__res_0x7f11bbb5;
                                } else {
                                    i = R.string.__res_0x7f11b9ed;
                                }
                                objArr[0] = resources.getString(i);
                                str = String.format(string2, Arrays.copyOf(objArr, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            } else {
                                String string3 = getContext().getResources().getString(R.string.__res_0x7f11bafd);
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                str = String.format(string3, Arrays.copyOf(new Object[0], 0));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            }
                            textView4.setText(str);
                            if (!this.f3765t.invoke().booleanValue()) {
                                ServerRoom serverRoom = this.s.LIZJ;
                                if (serverRoom != null && (fromImUid = serverRoom.getFromImUid()) != null) {
                                    jLIZJ = fromImUid.longValue();
                                } else {
                                    jLIZJ = XrUserManager.LIZJ();
                                }
                                List<C1816190xFm> list = this.F;
                                if (list == null || list.isEmpty()) {
                                    ServerRoom serverRoom2 = this.s.LIZJ;
                                    if (serverRoom2 != null && (participantList = serverRoom2.getParticipantList()) != null) {
                                        ArrayList arrayList2 = new ArrayList();
                                        for (Object obj : participantList) {
                                            ServerRoomParticipant serverRoomParticipant = (ServerRoomParticipant) obj;
                                            Long userId = serverRoomParticipant.getUserId();
                                            long jLIZJ2 = XrUserManager.LIZJ();
                                            if (userId == null || userId.longValue() != jLIZJ2) {
                                                Long userId2 = serverRoomParticipant.getUserId();
                                                if (userId2 == null || userId2.longValue() != jLIZJ) {
                                                    arrayList2.add(obj);
                                                }
                                            }
                                        }
                                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                                        Iterator it = arrayList2.iterator();
                                        while (it.hasNext()) {
                                            ServerRoomParticipant serverRoomParticipant2 = (ServerRoomParticipant) it.next();
                                            arrayList.add(new C1816190xFm(Long.valueOf(serverRoomParticipant2.getUserImUid()), serverRoomParticipant2.getUserSecUid(), serverRoomParticipant2.getExternalUserDisPlayInfo()));
                                        }
                                    } else {
                                        arrayList = new ArrayList();
                                    }
                                    this.F = arrayList;
                                }
                                List<C1816190xFm> list2 = this.F;
                                if (list2 != null && (!list2.isEmpty())) {
                                    TextView textView5 = this.z;
                                    if (textView5 != null) {
                                        C1822360xPj.LJI(textView5);
                                    }
                                    TextView textView6 = this.z;
                                    if (textView6 != null) {
                                        String string4 = getContext().getResources().getString(R.string.__res_0x7f11bb69);
                                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                        String str2 = String.format(string4, Arrays.copyOf(new Object[]{Integer.valueOf(list2.size())}, 1));
                                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                                        textView6.setText(str2);
                                    }
                                    DuxAvatarQueueViewV2WithClip duxAvatarQueueViewV2WithClip2 = this.A;
                                    if (duxAvatarQueueViewV2WithClip2 != null) {
                                        XrViewUtils.LIZLLL(duxAvatarQueueViewV2WithClip2, list2);
                                    }
                                }
                            }
                        } else {
                            XrRoomInfo xrRoomInfo3 = this.s;
                            if (xrRoomInfo3 != null && xrRoomInfo3.LJJIIZI()) {
                                LJIIJ();
                            }
                        }
                    }
                } else {
                    C1822360xPj.LJI(LJIIIIZZ(R.id.mii));
                    C1822360xPj.LJI(LJIIIIZZ(R.id._1k__res_0x7f0ab384));
                    C1822360xPj.LJI(LJIIIIZZ(R.id._1k__res_0x7f0ab385));
                    C1822360xPj.LJFF(LJIIIIZZ(R.id._4lq_res_0x7f0ac681));
                    CallerState callerState3 = currentModel3.LIZLLL;
                    if (callerState3 == callerState2) {
                        TextView textView7 = (TextView) LJIIIIZZ(R.id._1k__res_0x7f0ab385);
                        if (this.f3765t.invoke().booleanValue()) {
                            string = getContext().getResources().getString(R.string.__res_0x7f11bb67);
                        } else {
                            string = getContext().getResources().getString(R.string.__res_0x7f11bb66);
                        }
                        textView7.setText(string);
                    } else if (callerState3 == CallerState.CONNECTING) {
                        ((TextView) LJIIIIZZ(R.id._1k__res_0x7f0ab385)).setText(getContext().getResources().getString(R.string.__res_0x7f11bb68));
                    } else if (callerState3 == CallerState.LEAVE) {
                        ((TextView) LJIIIIZZ(R.id._1k__res_0x7f0ab385)).setText(getContext().getResources().getString(R.string.__res_0x7f11bb6f));
                    } else if (callerState3 == CallerState.REJECTED) {
                        ((TextView) LJIIIIZZ(R.id._1k__res_0x7f0ab385)).setText(getContext().getResources().getString(R.string.__res_0x7f11bb72));
                    }
                }
            }
        }
        LJII();
        C1821510xOM currentModel4 = getCurrentModel();
        if (currentModel4 != null) {
            View viewLJIIIIZZ = LJIIIIZZ(R.id.vnm);
            if (currentModel4.LJ != RecordState.IS_RECORDING || !this.I) {
                i2 = 4;
            }
            viewLJIIIIZZ.setVisibility(i2);
            C1821510xOM currentModel5 = getCurrentModel();
            if (currentModel5 != null) {
                XrExternalUserInfo xrExternalUserInfo = currentModel5.LJI;
                if (xrExternalUserInfo != null) {
                    Intrinsics.checkNotNull(xrExternalUserInfo);
                    String avatar = xrExternalUserInfo.getAvatar();
                    XrExternalUserInfo xrExternalUserInfo2 = currentModel5.LJI;
                    Intrinsics.checkNotNull(xrExternalUserInfo2);
                    LJIIL(avatar, xrExternalUserInfo2.getNickName());
                    return;
                }
                XrUserManager.LJI(currentModel5.LIZ, currentModel5.LIZIZ, new InterfaceC1818620xJh() { // from class: X.0xPI
                    @Override // X.InterfaceC1818620xJh
                    public final void onFail(String str3) {
                    }

                    @Override // X.InterfaceC1818620xJh
                    public final void LIZ(C1824700xTV user) {
                        String strLIZ;
                        Intrinsics.checkNotNullParameter(user, "user");
                        C1821610xOW c1821610xOW = this.LIZ;
                        C20956082t c20956082tLIZ = user.LIZ();
                        if (c20956082tLIZ != null) {
                            strLIZ = c20956082tLIZ.LIZ();
                        } else {
                            strLIZ = null;
                        }
                        c1821610xOW.LJIIL(strLIZ, user.LIZJ());
                    }
                });
            }
        }
    }

    public final void LJIILL(CallerState status, C1828450xZY c1828450xZY) throws Resources.NotFoundException {
        boolean z;
        Intrinsics.checkNotNullParameter(status, "status");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCallerStatue, status = ");
        sb.append(status);
        sb.append(", textureView = ");
        sb.append(c1828450xZY);
        CameraState cameraState = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] CallingMemberInfoDisplayView", StringBuilderCache.release(sb), 1);
        C1821510xOM currentModel = getCurrentModel();
        if (currentModel != null) {
            if (status != currentModel.LIZLLL || !Intrinsics.areEqual(c1828450xZY, currentModel.LIZJ)) {
                if (status.compareTo(currentModel.LIZLLL) > 0) {
                    currentModel.LIZLLL = status;
                }
                if (c1828450xZY != null) {
                    currentModel.LIZJ = c1828450xZY;
                }
            }
            C1821510xOM currentModel2 = getCurrentModel();
            if (currentModel2 != null) {
                cameraState = currentModel2.LJFF;
            }
            if (cameraState == CameraState.CLOSE) {
                z = true;
            } else {
                z = false;
            }
            LJIIJJI(Boolean.valueOf(!z));
        }
    }

    public final void LJIIL(String str, String str2) {
        setAvatarUrl(str);
        ((MayaAsyncImageView) LJIIIIZZ(R.id.bct)).LJI(Integer.valueOf(C1814110xCQ.LIZJ(Integer.valueOf(getUserAvatarSize()))), Integer.valueOf(C1814110xCQ.LIZJ(Integer.valueOf(getUserAvatarSize()))), str);
        ((MayaAsyncImageView) LJIIIIZZ(R.id.bcd)).LJI(Integer.valueOf(C1814110xCQ.LIZJ(Integer.valueOf(getUserAvatarSize()))), Integer.valueOf(C1814110xCQ.LIZJ(Integer.valueOf(getUserAvatarSize()))), str);
        ((MayaAsyncImageView) LJIIIIZZ(R.id.bcu)).LJI(Integer.valueOf(C1814110xCQ.LIZJ(32)), Integer.valueOf(C1814110xCQ.LIZJ(32)), str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIIIIZZ(R.id.bcu), this.L);
        ((TextView) LJIIIIZZ(R.id._1k__res_0x7f0ab384)).setText(str2);
        MayaAsyncImageView mayaAsyncImageView = this.B;
        if (mayaAsyncImageView != null) {
            try {
                ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                imageRequestBuilderNewBuilderWithSource.setPostprocessor(new IterativeBoxBlurPostProcessor(3, 2));
                ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(mayaAsyncImageView.getController());
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                pipelineDraweeControllerBuilder.setImageRequest(imageRequestBuild);
                mayaAsyncImageView.setController(pipelineDraweeControllerBuilder.build());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.w.may1", "biimblu", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        MayaAsyncImageView mayaAsyncImageView2 = this.B;
        if (mayaAsyncImageView2 != null) {
            C1822360xPj.LJI(mayaAsyncImageView2);
        }
        FrameLayout frameLayout = this.C;
        if (frameLayout != null) {
            C1822360xPj.LJI(frameLayout);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(X.C1821510xOM r11, boolean r12, boolean r13, boolean r14) throws android.content.res.Resources.NotFoundException {
        /*
            r10 = this;
            java.lang.String r0 = "multiCallerModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.bytedance.android.xr.log.XrRtcLogger r6 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            java.lang.StringBuilder r9 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setModel, multiCallerModel = "
            r9.append(r0)
            r9.append(r11)
            java.lang.String r0 = ", return = "
            r9.append(r0)
            X.0xOM r0 = r10.getCurrentModel()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r11)
            r5 = 0
            r4 = 1
            r2 = 0
            if (r0 == 0) goto L45
            X.0xOM r0 = r10.getCurrentModel()
            if (r0 == 0) goto L8d
            X.0xZY r1 = r0.LIZJ
        L2d:
            X.0xZY r0 = r11.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L45
            X.0xOM r0 = r10.getCurrentModel()
            if (r0 == 0) goto L8b
            long r0 = r0.LIZ
            long r7 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 != 0) goto L8b
        L45:
            r0 = 0
        L46:
            r9.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r9)
            java.lang.String r0 = "[xr_preview] CallingMemberInfoDisplayView"
            X.C1822560xQ3.LIZLLL(r6, r5, r0, r1, r4)
            r10.LJIIIZ(r12)
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r10.f3765t
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            if (r14 == 0) goto L71
            r0 = 2131407748(0x7f0ab384, float:1.8436556E38)
            if (r1 == 0) goto L83
            android.view.View r1 = r10.LJIIIIZZ(r0)
            r0 = 8
            r1.setVisibility(r0)
        L71:
            boolean r0 = r10.LJI(r11)
            if (r0 == 0) goto L82
            r10.I = r13
            r0 = r14 ^ 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r10.LJIIJJI(r0)
        L82:
            return
        L83:
            android.view.View r0 = r10.LJIIIIZZ(r0)
            r0.setVisibility(r2)
            goto L71
        L8b:
            r0 = 1
            goto L46
        L8d:
            r1 = r5
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1821610xOW.LJIILJJIL(X.0xOM, boolean, boolean, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1821610xOW(Context context, XrRoomInfo xrRoomInfo, Function0 getIsSingleView, Function0 getIsTraditionalStyle) throws Resources.NotFoundException {
        float f;
        DisplayMetrics displayMetrics;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(getIsSingleView, "getIsSingleView");
        Intrinsics.checkNotNullParameter(getIsTraditionalStyle, "getIsTraditionalStyle");
        this.s = xrRoomInfo;
        this.f3765t = getIsSingleView;
        this.u = getIsTraditionalStyle;
        this.v = null;
        this.w = true;
        this.x = XrUserManager.LIZJ();
        this.y = new LinkedHashMap();
        try {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            C1828640xZr c1828640xZr = XrPageZoomLargeExp.LIZ;
            Intrinsics.checkNotNull(validTopActivity);
            addView(C1822580xQ5.LIZ(XrPageZoomLargeExp.LIZIZ(validTopActivity), R.layout.__res_0x7f0d454d, XrtcViewScene.CALL_MEMBER_VIEW));
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.gr.com26.cal5", "infroov", "java/lang/NullPointerException", ProfileManager.VERSION);
            C1828640xZr c1828640xZr2 = XrPageZoomLargeExp.LIZ;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Intrinsics.checkNotNull(LayoutInflater.from(XrPageZoomLargeExp.LIZIZ(context2)).inflate(R.layout.__res_0x7f0d454d, this));
        }
        this.E = UIUtils.getScreenWidth(context) / 2;
        XrRingToneTipView xrRingToneTipView = (XrRingToneTipView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v_f_res_0x7f0a9209);
        this.D = xrRingToneTipView;
        this.z = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1k__res_0x7f0ab383);
        this.A = (DuxAvatarQueueViewV2WithClip) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mij);
        this.B = (MayaAsyncImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4lm_res_0x7f0ac67d);
        this.C = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4ln_res_0x7f0ac67e);
        if (xrRingToneTipView != null) {
            if (((Boolean) XrDeviceUtils.LIZ.getValue()).booleanValue()) {
                f = 12;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = 40;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            ViewExtensionFunctionsKt.setMargin(xrRingToneTipView, -1, -1, -1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(xrRingToneTipView, new ACListenerS73S0100000_36(this, 8));
            View diggView = xrRingToneTipView.getDiggView();
            if (diggView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(diggView, new ACListenerS73S0100000_36(this, 9));
            }
        }
        OvalClipImageView ovalClipImageView = (OvalClipImageView) LJIIIIZZ(R.id.bcd);
        if (ovalClipImageView != null) {
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06064d);
            ovalClipImageView.g = 5;
            ovalClipImageView.h = iRoundToInt;
            ovalClipImageView.k = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
            ovalClipImageView.LJIIL();
        }
        OvalClipImageView ovalClipImageView2 = (OvalClipImageView) LJIIIIZZ(R.id.bct);
        if (ovalClipImageView2 != null) {
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06064d);
            ovalClipImageView2.g = 5;
            ovalClipImageView2.h = iRoundToInt2;
            ovalClipImageView2.k = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            ovalClipImageView2.LJIIL();
        }
        this.G = ((Number) XrFixTouchEffectCntExp.LIZ.getValue()).intValue();
        this.I = true;
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 180));
        this.L = C1812040x95.LIZ(new Function1<View, Unit>() { // from class: com.bytedance.android.xr.group.commonpreview.CallingMemberInfoDisplayView$onUserAvatarClick$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                View it = view;
                Intrinsics.checkNotNullParameter(it, "it");
                if (!NetworkUtils.isNetworkAvailable(XQContext.INSTANCE.getContextSecurity())) {
                    XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11ba39, ToastType.TYPE_NORMAL, null, 9);
                } else {
                    C1821510xOM currentModel = this.this$0.getCurrentModel();
                    if (currentModel != null) {
                        C1821610xOW c1821610xOW = this.this$0;
                        String str = currentModel.LIZIZ;
                        if (str != null && str.length() != 0) {
                            XrUserManager.LJFF(currentModel.LIZ, String.valueOf(currentModel.LIZIZ), new ALambdaS920S0100000_36(c1821610xOW, 39));
                        }
                    }
                    Activity activityLJ = XQContextImpl.LJIIIIZZ().LJ();
                    if (activityLJ != null) {
                        C1822620xQ9.LIZLLL(new ALambdaS561S0200000_36(this.this$0, activityLJ, 64));
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }
}
