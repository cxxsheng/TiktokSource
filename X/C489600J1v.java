package X;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout;
import com.tt.miniapp.container.ImmersedStatusBarHelper;
import com.tt.miniapp.util.BaseNavBarUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J1v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C489600J1v extends ViewWindowSlideLayout {
    public final C489610J1w a;

    public final C489610J1w getRouter() {
        return this.a;
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Activity currentActivity;
        super.onAttachedToWindow();
        C489610J1w c489610J1w = this.a;
        c489610J1w.getClass();
        if (c489610J1w.LIZJ.size() == 1) {
            if (c489610J1w.LIZLLL == null && (currentActivity = c489610J1w.LIZ.getCurrentActivity()) != null) {
                c489610J1w.LIZLLL = new ImmersedStatusBarHelper(currentActivity, new ImmersedStatusBarHelper.ImmersedStatusBarConfig());
            }
            ImmersedStatusBarHelper immersedStatusBarHelper = c489610J1w.LIZLLL;
            if (immersedStatusBarHelper != null) {
                immersedStatusBarHelper.setup(true);
            }
            ImmersedStatusBarHelper immersedStatusBarHelper2 = c489610J1w.LIZLLL;
            if (immersedStatusBarHelper2 != null) {
                immersedStatusBarHelper2.setUseLightStatusBarInternal(true);
            }
            InterfaceC489640J1z interfaceC489640J1z = c489610J1w.LJ;
            if (interfaceC489640J1z != null) {
                interfaceC489640J1z.LIZIZ();
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMenuPageAttached stack lenght:");
        sb.append(c489610J1w.LIZJ.size());
        BdpLogger.logOrThrow("InteractSimpleMenuView", StringBuilderCache.release(sb));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C489610J1w c489610J1w = this.a;
        c489610J1w.getClass();
        if (c489610J1w.LIZJ.size() == 0) {
            Activity currentActivity = c489610J1w.LIZ.getCurrentActivity();
            if (currentActivity != null) {
                BaseNavBarUtils.setFullscreen(currentActivity);
            }
            InterfaceC489640J1z interfaceC489640J1z = c489610J1w.LJ;
            if (interfaceC489640J1z != null) {
                interfaceC489640J1z.LIZ();
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMenuPageDetached stack length:");
        sb.append(c489610J1w.LIZJ.size());
        BdpLogger.logOrThrow("InteractSimpleMenuView", StringBuilderCache.release(sb));
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.ui.con.men.BaseMenuView", "com_bytedance_bdp_app_interactgame_biz_ui_container_menu_BaseMenuView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C489600J1v(Context context, C489610J1w router) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(router, "router");
        this.a = router;
        final C489340J0v c489340J0v = (C489340J0v) this;
        setDragListener(new ViewWindowSlideLayout.OnDragListener() { // from class: X.0J1u
            @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout.OnDragListener
            public final void onFirstTriggerDrag() {
                ViewWindowSlideLayout.OnDragListener.DefaultImpls.onFirstTriggerDrag(this);
            }

            @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout.OnDragListener
            public final void onScrollStart() {
                c489340J0v.getClass();
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("BaseMenuView", "onSwipeStart");
                }
            }

            @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout.OnDragListener
            public final void onScrollFinish(boolean z) {
                if (z) {
                    C489600J1v c489600J1v = c489340J0v;
                    C489610J1w c489610J1w = c489600J1v.a;
                    c489610J1w.getClass();
                    if (c489610J1w.LIZJ.remove(c489600J1v)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c489610J1w.LIZIZ, c489600J1v);
                        return;
                    }
                    return;
                }
                c489340J0v.getClass();
                if (!DebugUtil.DEBUGLOG) {
                    return;
                }
                BdpLogger.d("BaseMenuView", "onSwipeCancel");
            }
        });
    }
}
