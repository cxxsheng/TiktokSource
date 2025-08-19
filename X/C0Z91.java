package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.SearchRefreshMobEvent;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z91, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z91 extends DoubleBallSwipeRefreshLayout {
    public C0Z92 H0;
    public boolean L0;
    public LinearLayout W;

    public final C0Z92 getEnableSetInterceptor() {
        return this.H0;
    }

    public final LinearLayout getLinearLayout() {
        return this.W;
    }

    @Override // com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout
    public final boolean LIZIZ() {
        if (this.L0) {
            return true;
        }
        return super.LIZIZ();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        super.addView(view);
    }

    public final void setEnableSetInterceptor(C0Z92 c0z92) {
        this.H0 = c0z92;
    }

    public final void setLinearLayout(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.W = linearLayout;
    }

    public C0Z91(Context context) {
        super(context, null);
        setDoNotCatchException(true);
        LinearLayout linearLayout = new LinearLayout(context);
        this.W = linearLayout;
        super.addView(linearLayout);
        this.W.getLayoutParams().width = -1;
        this.W.getLayoutParams().height = -1;
        this.W.setOrientation(1);
    }

    @Override // com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.VerticalRefreshLayout", "com_ss_android_ugc_aweme_discover_ui_feedcontainer_modules_page_module_VerticalRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout, android.view.View
    public void setEnabled(boolean z) {
        String str;
        C0Z92 c0z92 = this.H0;
        if (c0z92 != null) {
            z = c0z92.LIZ();
        }
        super.setEnabled(z);
        SearchRefreshMobEvent searchRefreshMobEvent = new SearchRefreshMobEvent();
        searchRefreshMobEvent.LJJI("method", "setEnableDropDownRefresh");
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        searchRefreshMobEvent.LJJI("is_enable", str);
        searchRefreshMobEvent.post();
    }
}
