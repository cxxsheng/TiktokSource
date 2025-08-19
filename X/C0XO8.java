package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.following.ui.view.category.BaseFollowingCategoryItemView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XO8, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XO8 extends BaseFollowingCategoryItemView {
    public final int h;
    public final String i;

    @Override // com.ss.android.ugc.aweme.following.ui.view.category.BaseFollowingCategoryItemView
    public String getCategory() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.category.BaseFollowingCategoryItemView
    public int getIconRes() {
        return this.h;
    }

    public final int getCount() {
        return getNoticeCount();
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.category.BaseFollowingCategoryItemView
    public final void LIZIZ() {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), getMParams().LJ());
        smartRouteBuildRoute.withParam("enter_from", "following");
        smartRouteBuildRoute.withParam("sec_userid", AccountProxyService.userService().getCurSecUserId());
        smartRouteBuildRoute.withParam("first_enter_group_type", "CUSTOM_GROUP_FRAGMENT");
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XO8(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = R.drawable.__res_0x7f08201e;
        this.i = "follow_group";
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.category.BaseFollowingCategoryItemView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.v.cat.FollowingGroupCategoryItemView", "com_ss_android_ugc_aweme_following_ui_view_category_FollowingGroupCategoryItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
