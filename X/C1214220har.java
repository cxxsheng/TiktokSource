package X;

import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.web.IWebKitService;
import com.bytedance.ies.bullet.service.base.web.IWebViewDelegate;
import com.bytedance.ies.bullet.service.base.web.WebViewDelegateConfig;
import com.bytedance.ies.bullet.service.webkit.WebKitService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.webview.NestedScrollWebViewDelegate;
import com.ss.android.ugc.aweme.discover.webview.ability.SearchWebViewAbilityDispatcher;
import defpackage.v2;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0har, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1214220har extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final SearchWebViewAbilityDispatcher a;
    public BulletContainerView b;
    public InterfaceC1214210haq c;
    public final AtomicBoolean d;
    public boolean e;

    public final BulletContainerView getBulletContainerView() {
        return this.b;
    }

    public final boolean getInterceptTouchEvent() {
        return this.e;
    }

    static {
        if (!C385601Vb.LIZ) {
            ServiceCenter.Companion.instance().bind("SearchWebViewContainerWrapper", IWebKitService.class, new WebKitService() { // from class: X.0hqK
                @Override // com.bytedance.ies.bullet.service.webkit.WebKitService, com.bytedance.ies.bullet.service.base.web.IWebKitService
                public final IWebViewDelegate createWebDelegate(WebViewDelegateConfig config) {
                    Intrinsics.checkNotNullParameter(config, "config");
                    return new NestedScrollWebViewDelegate(this, config);
                }
            });
        }
    }

    public final void setInterceptTouchEvent(boolean z) {
        this.e = z;
    }

    public final void setBulletContainerView(BulletContainerView bulletContainerView) {
        Intrinsics.checkNotNullParameter(bulletContainerView, "<set-?>");
        this.b = bulletContainerView;
    }

    public final void setOnRetryClickListener(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC1214210haq interfaceC1214210haq = this.c;
        if (interfaceC1214210haq != null) {
            interfaceC1214210haq.setOnRetryClickListener(action);
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(layoutParams);
            }
        } else {
            super.setLayoutParams(layoutParams);
        }
        this.a.Gr(layoutParams);
    }

    public final void setStatusView(InterfaceC1214210haq view) {
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC1214210haq interfaceC1214210haq = this.c;
        if (interfaceC1214210haq != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, interfaceC1214210haq.getView());
        }
        addView(view.getView());
        this.c = view;
    }

    public final void LIZIZ(boolean z) {
        View view;
        InterfaceC1214210haq interfaceC1214210haq = this.c;
        if (interfaceC1214210haq != null) {
            interfaceC1214210haq.hideError();
        }
        if (z && !this.d.get()) {
            this.d.set(true);
            InterfaceC1214210haq interfaceC1214210haq2 = this.c;
            if (interfaceC1214210haq2 != null && (view = interfaceC1214210haq2.getView()) != null) {
                view.bringToFront();
            }
            InterfaceC1214210haq interfaceC1214210haq3 = this.c;
            if (interfaceC1214210haq3 != null) {
                interfaceC1214210haq3.showLoading();
            }
            this.a.onShowLoading();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (this.e) {
            zOnInterceptTouchEvent = true;
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.we.SearchWebViewContainerWrapper", "com_ss_android_ugc_aweme_discover_webview_SearchWebViewContainerWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.we.SearchWebViewContainerWrapper", "com_ss_android_ugc_aweme_discover_webview_SearchWebViewContainerWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(String str) {
        View view;
        if (this.d.get()) {
            this.d.set(false);
            InterfaceC1214210haq interfaceC1214210haq = this.c;
            if (interfaceC1214210haq != null) {
                interfaceC1214210haq.hideLoading();
            }
            this.a.RK();
        }
        InterfaceC1214210haq interfaceC1214210haq2 = this.c;
        if (interfaceC1214210haq2 != null && (view = interfaceC1214210haq2.getView()) != null) {
            view.bringToFront();
        }
        InterfaceC1214210haq interfaceC1214210haq3 = this.c;
        if (interfaceC1214210haq3 != null) {
            interfaceC1214210haq3.showError();
        }
        setDescendantFocusability(131072);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
            this.b.removeKitView();
            this.a.onLoadFail(str);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1214220har(Context context, SearchWebViewAbilityDispatcher dispatcher) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.a = dispatcher;
        BulletContainerView bulletContainerView = new BulletContainerView(context, null, 0);
        bulletContainerView.setActivityWrapper(C896960Z0p.LIZ(context));
        this.b = bulletContainerView;
        this.d = new AtomicBoolean(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -2));
        addView(this.b);
    }
}
