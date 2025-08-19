package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.transition.TransitionSet;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorFloorType;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.imp.MomentPageFloorContentCamera;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.view.MomentFeedListFragment;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mVo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403290mVo {
    public final InterfaceC1403230mVi LIZ;

    public C1403290mVo(InterfaceC1403230mVi momentPageContext) {
        Intrinsics.checkNotNullParameter(momentPageContext, "momentPageContext");
        this.LIZ = momentPageContext;
    }

    public final InterfaceC1403590mWI LIZ(IMomentPageFloorViewModel.FLOOR floor) {
        Intrinsics.checkNotNullParameter(floor, "floor");
        int i = C1403300mVp.LIZ[floor.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return LIZIZ(MomentPageFloorFloorType.FEED);
            }
            throw new NoWhenBranchMatchedException();
        }
        return LIZIZ(MomentPageFloorFloorType.CAMERA);
    }

    public final InterfaceC1403590mWI LIZIZ(MomentPageFloorFloorType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C1403300mVp.LIZIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return new C1402920mVD(this.LIZ);
                }
                throw new NoWhenBranchMatchedException();
            }
            final InterfaceC1403230mVi interfaceC1403230mVi = this.LIZ;
            return new InterfaceC1403590mWI(interfaceC1403230mVi) { // from class: X.0mVn
                public final InterfaceC1403230mVi LIZ;

                @Override // X.InterfaceC1403240mVj
                public final boolean handleBackPress() {
                    return false;
                }

                @Override // X.InterfaceC1403590mWI
                public final String tag() {
                    return "moment_floor_feed_tag";
                }

                @Override // X.InterfaceC1403590mWI
                public final MomentPageFloorFloorType LIZIZ() {
                    return MomentPageFloorFloorType.FEED;
                }

                @Override // X.InterfaceC1403590mWI
                public final View getContentView() {
                    Fragment fragment = getFragment();
                    if (fragment != null) {
                        return fragment.getView();
                    }
                    return null;
                }

                @Override // X.InterfaceC1403240mVj
                public final void scrollToTop() {
                    this.LIZ.LJJLI().Sh1().scrollToPosition(0);
                }

                @Override // X.InterfaceC1403590mWI
                public final Fragment getFragment() {
                    FragmentManager fragmentManager = this.LIZ.LIZLLL().fragmentManager();
                    if (fragmentManager != null) {
                        return fragmentManager.findFragmentByTag("moment_floor_feed_tag");
                    }
                    return null;
                }

                {
                    Intrinsics.checkNotNullParameter(interfaceC1403230mVi, "unionContext");
                    this.LIZ = interfaceC1403230mVi;
                }

                @Override // X.InterfaceC1403590mWI
                public final Fragment LIZ(ViewGroup fragmentContainer) {
                    Intrinsics.checkNotNullParameter(fragmentContainer, "fragmentContainer");
                    return new MomentFeedListFragment();
                }

                @Override // X.InterfaceC1403240mVj
                public final boolean r7(C409920FvX c409920FvX) {
                    return this.LIZ.LJJLI().r7(c409920FvX);
                }

                @Override // X.InterfaceC1403590mWI
                public final void LIZJ(FragmentTransaction transaction, boolean z, InterfaceC1403590mWI target) {
                    InterfaceC1403320mVr interfaceC1403320mVr;
                    InterfaceC1403940mWr interfaceC1403940mWrAH;
                    InterfaceC1403310mVq interfaceC1403310mVq;
                    Pair<View, View> pairLJJZZIII;
                    View first;
                    InterfaceC1400690mRc value;
                    String strLJIIZILJ;
                    TransitionSet transitionSet;
                    Intrinsics.checkNotNullParameter(transaction, "transaction");
                    Intrinsics.checkNotNullParameter(target, "target");
                    if (z && target.LIZIZ() == MomentPageFloorFloorType.AGGREGATION) {
                        ActivityResultCaller fragment = getFragment();
                        Object exitTransition = null;
                        if ((fragment instanceof InterfaceC1403340mVt) && (interfaceC1403320mVr = (InterfaceC1403320mVr) fragment) != null && (interfaceC1403940mWrAH = interfaceC1403320mVr.AH()) != null && (interfaceC1403310mVq = (InterfaceC1403310mVq) interfaceC1403940mWrAH.LJLLLL(InterfaceC1403310mVq.class)) != null && (pairLJJZZIII = interfaceC1403310mVq.LJJZZIII()) != null && (first = pairLJJZZIII.getFirst()) != null && (value = this.LIZ.LJJLI().Ek0().getValue()) != null) {
                            if (!(value instanceof InterfaceC1402750mUw)) {
                                value = null;
                            }
                            InterfaceC1402750mUw interfaceC1402750mUw = (InterfaceC1402750mUw) value;
                            if (interfaceC1402750mUw != null && (strLJIIZILJ = interfaceC1402750mUw.LJIIZILJ()) != null) {
                                Fragment fragment2 = getFragment();
                                if (fragment2 != null) {
                                    exitTransition = fragment2.getExitTransition();
                                }
                                if ((exitTransition instanceof TransitionSet) && (transitionSet = (TransitionSet) exitTransition) != null) {
                                    transitionSet.LIZ(strLJIIZILJ);
                                }
                                first.setTransitionName(strLJIIZILJ);
                                transaction.addSharedElement(first, strLJIIZILJ);
                                transaction.setReorderingAllowed(true);
                            }
                        }
                    }
                }
            };
        }
        return new MomentPageFloorContentCamera(this.LIZ);
    }
}
