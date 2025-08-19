package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.ss.android.ugc.aweme.closefriends.blur.GaussianBlurManager;
import com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mSW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401250mSW {
    public static final void LIZ(final View view, long j) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(j)) != null) {
            duration.setListener(new AnimatorListenerAdapter() { // from class: X.04XD
                public DelegateAnimatorListener _d_p;
                public final /* synthetic */ int b = 8;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    view.setVisibility(this.b);
                }
            });
        }
    }

    public static final int LIZJ(String str, List list) {
        if ((list != null && list.isEmpty()) || (str != null && str.length() == 0)) {
            return 0;
        }
        Intrinsics.checkNotNull(list);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(((C1402430mUQ) list.get(i)).LJIILL(), str)) {
                return i;
            }
        }
        return 0;
    }

    public static final List LIZIZ(MomentListFragment fragment, List list) {
        Aweme awemeSw;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1402430mUQ c1402430mUQ = (C1402430mUQ) it.next();
                if (GaussianBlurManager.LJI(c1402430mUQ)) {
                    Aweme aweme = c1402430mUQ.LIZ;
                    if (C21629519e6.LJJLIIIJLJLI(aweme)) {
                        InterfaceC1657860t8P interfaceC1657860t8PLJIILLIIL = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIILLIIL(fragment, "close_friends_moment");
                        if (interfaceC1657860t8PLJIILLIIL != null && (awemeSw = interfaceC1657860t8PLJIILLIIL.sw(aweme)) != null) {
                            aweme = awemeSw;
                        }
                        if (aweme == null || !C1403060mVR.LIZIZ(aweme)) {
                            new C1402430mUQ().LIZ = aweme;
                            if (!GaussianBlurManager.LJI(r0)) {
                            }
                        }
                    }
                }
                arrayList.add(c1402430mUQ);
            }
        }
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }
}
