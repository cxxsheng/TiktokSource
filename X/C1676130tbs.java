package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tbs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1676130tbs implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ C1676140tbt a;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    public C1676130tbs(C1676140tbt c1676140tbt) {
        this.a = c1676140tbt;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        FlippableViewPager viewPager;
        QUIManager qUIManager;
        View viewRootView;
        Intrinsics.checkNotNullParameter(animation, "animation");
        C1675280taV c1675280taV = this.a.a;
        if (c1675280taV != null) {
            c1675280taV.LIZLLL(4);
        }
        C1676140tbt c1676140tbt = this.a;
        C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
        ViewGroup viewGroupLIZ = null;
        if (iMFViewPagerAbility != null) {
            viewPager = iMFViewPagerAbility.getViewPager();
        } else {
            viewPager = null;
        }
        c1676140tbt.i = viewPager;
        C1676140tbt c1676140tbt2 = this.a;
        c1676140tbt2.a0(c1676140tbt2.b, false);
        C1676090tbo c1676090tbo = this.a.b;
        if (c1676090tbo != null) {
            IMExtKt.setHeight(c1676090tbo, DevicesUtil.getScreenHeight(UGFileUtilsKt.getContext()) - C14HE.LJIIJJI());
        }
        C1675280taV c1675280taV2 = this.a.a;
        if (c1675280taV2 != null && (qUIManager = c1675280taV2.LIZ) != null && (viewRootView = qUIManager.rootView()) != null) {
            viewGroupLIZ = C2146908Mm.LIZ(viewRootView);
        }
        FeedDirectPlayCardInfo feedDirectPlayCardInfo = this.a.d;
        if (feedDirectPlayCardInfo != null && Intrinsics.areEqual(feedDirectPlayCardInfo.isFeedInner(), Boolean.TRUE)) {
            if (viewGroupLIZ != null) {
                viewGroupLIZ = C2146908Mm.LIZ(viewGroupLIZ);
            } else {
                return;
            }
        }
        if (viewGroupLIZ != null) {
            C1676140tbt c1676140tbt3 = this.a;
            float translationZ = viewGroupLIZ.getTranslationZ();
            c1676140tbt3.j = translationZ;
            viewGroupLIZ.setTranslationZ(translationZ + 1);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(animation, "animation");
        C1676090tbo c1676090tbo = this.a.b;
        if (c1676090tbo != null) {
            float width = (c1676090tbo.getWidth() * 1.0f) / c1676090tbo.g;
            C0ZRB c0zrb = c1676090tbo.c;
            C0ZRB c0zrb2 = null;
            if (c0zrb == null) {
                Intrinsics.throwUninitializedPropertyAccessException("renderView");
                c0zrb = null;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c0zrb, "rotation", 0.0f, 90.0f);
            C0ZRB c0zrb3 = c1676090tbo.c;
            if (c0zrb3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("renderView");
                c0zrb3 = null;
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c0zrb3, "scaleX", 1.0f, width);
            C0ZRB c0zrb4 = c1676090tbo.c;
            if (c0zrb4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("renderView");
                c0zrb4 = null;
            }
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(c0zrb4, "scaleY", 1.0f, width);
            float screenHeight = ((DevicesUtil.getScreenHeight(c1676090tbo.getContext()) - c1676090tbo.g) / 2.0f) - C14HE.LJIIJJI();
            C0ZRB c0zrb5 = c1676090tbo.c;
            if (c0zrb5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("renderView");
                c0zrb5 = null;
            }
            Intrinsics.checkNotNullParameter(c0zrb5, "<this>");
            ViewGroup.LayoutParams layoutParams = c0zrb5.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                i = marginLayoutParams.topMargin;
            } else {
                i = 0;
            }
            float f = screenHeight - i;
            C0ZRB c0zrb6 = c1676090tbo.c;
            if (c0zrb6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("renderView");
            } else {
                c0zrb2 = c0zrb6;
            }
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(c0zrb2, "translationY", f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            animatorSet.setDuration(300L);
            animatorSet.start();
        }
    }
}
