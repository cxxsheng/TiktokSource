package X;

import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.uitools.AdVisibleAreaChangeMonitor;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.0qVY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1556890qVY extends FrameLayout implements IBulletLifeCycle {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f3432m = 0;
    public final View a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public InterfaceC1555710qTe f;
    public C1556940qVd g;
    public int h;
    public boolean i;
    public AdVisibleAreaChangeMonitor j;
    public ILynxClientDelegate k;
    public final C1556910qVa l;

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewCreate() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewRelease() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onClose() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onFallback(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onOpen() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public ILynxClientDelegate getLynxClient() {
        return this.k;
    }

    private final FrameLayout getMFeedbackPage() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final BulletContainerView getMBulletContainerView() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BulletContainerView) value;
    }

    public final FrameLayout getMContainerView() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final DmtStatusView getMLoadingView() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtStatusView) value;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this.l);
        InterfaceC1555710qTe interfaceC1555710qTe = this.f;
        if (interfaceC1555710qTe != null) {
            interfaceC1555710qTe.enable(false);
        }
        this.f = null;
        AdVisibleAreaChangeMonitor adVisibleAreaChangeMonitor = this.j;
        if (adVisibleAreaChangeMonitor != null) {
            adVisibleAreaChangeMonitor.LIZ();
        }
        this.j = null;
        getMBulletContainerView().release();
    }

    public final void LIZ() {
        Activity activity;
        Activity activity2;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        C1556890qVY c1556890qVY = null;
        viewFindFocus = null;
        viewFindFocus = null;
        viewFindFocus = null;
        View viewFindFocus = null;
        if (this.i) {
            this.i = false;
            Context context = getContext();
            if ((context instanceof Activity) && (activity2 = (Activity) context) != null && (window = activity2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                viewFindFocus = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.findFocus();
            }
            if (context != null && viewFindFocus != null) {
                try {
                    Object systemService = context.getSystemService("input_method");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                    ((InputMethodManager) systemService).hideSoftInputFromWindow(viewFindFocus.getWindowToken(), 0);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.ut.adk", "hikboa", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                viewFindFocus.clearFocus();
                return;
            }
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.h, 0);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "ofInt(...)");
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 51));
        valueAnimatorOfInt.start();
        InterfaceC1555710qTe interfaceC1555710qTe = this.f;
        if (interfaceC1555710qTe != null) {
            interfaceC1555710qTe.enable(false);
        }
        AdVisibleAreaChangeMonitor adVisibleAreaChangeMonitor = this.j;
        if (adVisibleAreaChangeMonitor != null) {
            adVisibleAreaChangeMonitor.LIZ();
        }
        Context context2 = getContext();
        if ((context2 instanceof Activity) && (activity = (Activity) context2) != null) {
            FrameLayout frameLayoutLIZ = C1556930qVc.LIZ(activity);
            if (frameLayoutLIZ != null) {
                c1556890qVY = (C1556890qVY) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayoutLIZ, R.id.zh);
            }
            if ((c1556890qVY instanceof C1556890qVY) && c1556890qVY != null) {
                c1556890qVY.getMBulletContainerView().release();
                FrameLayout frameLayoutLIZ2 = C1556930qVc.LIZ(activity);
                if (frameLayoutLIZ2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayoutLIZ2, c1556890qVY);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x010a  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttachedToWindow() {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1556890qVY.onAttachedToWindow():void");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
        this.k = iLynxClientDelegate;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.fee2.AdConvertFeedbackWebPageView", "com_ss_android_ugc_aweme_ad_feed_feedback_AdConvertFeedbackWebPageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0qVa] */
    public C1556890qVY(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d1d95, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.a = viewInflate;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 282));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 281));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 280));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 283));
        this.l = new Object() { // from class: X.0qVa
            @Subscribe
            public final void onEvent(C959630ayE event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.LIZIZ != this.LIZ.getMBulletContainerView().hashCode()) {
                    return;
                }
                EventBusWrapper.post(new Object() { // from class: X.0qVj
                });
            }

            @Subscribe
            public final void onEvent(C2007807mz event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.LIZ != this.LIZ.getMBulletContainerView().hashCode()) {
                    return;
                }
                this.LIZ.LIZ();
            }

            @Subscribe
            public final void onEvent(C1556980qVh c1556980qVh) {
                if (c1556980qVh == null || c1556980qVh.LIZ == null || c1556980qVh.LIZIZ != this.LIZ.getMBulletContainerView().hashCode()) {
                    return;
                }
                C788480Upf c788480Upf = c1556980qVh.LIZ;
                if (c788480Upf.LIZIZ >= 0 && c788480Upf.LIZ > 0.0d) {
                    this.LIZ.LIZIZ(c788480Upf);
                }
            }
        };
        getMLoadingView().setBuilder(DmtStatusView.Builder.createDefaultBuilder(context));
    }

    public final void LIZIZ(C788480Upf animationModel) {
        Intrinsics.checkNotNullParameter(animationModel, "animationModel");
        int iDp2px = UnitUtils.dp2px(animationModel.LIZ);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.h, iDp2px);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "ofInt(...)");
        valueAnimatorOfInt.setDuration(animationModel.LIZIZ);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 52));
        valueAnimatorOfInt.start();
        this.h = iDp2px;
        InterfaceC1555710qTe interfaceC1555710qTe = this.f;
        if (interfaceC1555710qTe != null) {
            interfaceC1555710qTe.enable(true);
        }
        AdVisibleAreaChangeMonitor adVisibleAreaChangeMonitor = this.j;
        if (adVisibleAreaChangeMonitor != null) {
            adVisibleAreaChangeMonitor.LIZIZ();
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        LIZ();
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        getMLoadingView().showLoading();
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        TimonTransmit.android_view_View_postDelayed(getMLoadingView(), new Runnable() { // from class: X.0qVf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getMLoadingView().reset(true);
            }
        }, 100L);
    }
}
