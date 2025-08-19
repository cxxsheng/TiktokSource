package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.following.ui.view.category.BaseFollowingCategoryItemView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XOC, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XOC extends BaseFollowingCategoryItemView {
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

    @Override // com.ss.android.ugc.aweme.following.ui.view.category.BaseFollowingCategoryItemView
    public final void LIZIZ() {
        SmartRouter.buildRoute(getContext(), getMParams().LJ()).open();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XOC(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = R.drawable.__res_0x7f08201f;
        this.i = "product_update";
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.v.cat.FollowingNewProductCategoryItemView", "com_ss_android_ugc_aweme_following_ui_view_category_FollowingNewProductCategoryItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
