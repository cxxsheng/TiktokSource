package X;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.transition.TransitionSet;
import com.ss.android.ugc.aweme.closefriends.model.CloseFriendsMobParams;
import com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorFloorType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mVD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1402920mVD implements InterfaceC1403590mWI {
    public final InterfaceC1403230mVi LIZ;

    @Override // X.InterfaceC1403240mVj
    public final boolean handleBackPress() {
        return false;
    }

    @Override // X.InterfaceC1403240mVj
    public final void scrollToTop() {
    }

    @Override // X.InterfaceC1403590mWI
    public final String tag() {
        return "moment_floor_aggregation_tag";
    }

    @Override // X.InterfaceC1403590mWI
    public final MomentPageFloorFloorType LIZIZ() {
        return MomentPageFloorFloorType.AGGREGATION;
    }

    @Override // X.InterfaceC1403590mWI
    public final View getContentView() {
        Fragment fragment = getFragment();
        if (fragment != null) {
            return fragment.getView();
        }
        return null;
    }

    @Override // X.InterfaceC1403590mWI
    public final Fragment getFragment() {
        FragmentManager fragmentManager = this.LIZ.LIZLLL().fragmentManager();
        if (fragmentManager != null) {
            return fragmentManager.findFragmentByTag("moment_floor_aggregation_tag");
        }
        return null;
    }

    public C1402920mVD(InterfaceC1403230mVi unionContext) {
        Intrinsics.checkNotNullParameter(unionContext, "unionContext");
        this.LIZ = unionContext;
    }

    @Override // X.InterfaceC1403240mVj
    public final boolean r7(C409920FvX c409920FvX) {
        InterfaceC1402950mVG interfaceC1402950mVGLIZ = this.LIZ.LJIILJJIL().LIZIZ().LIZ(this.LIZ);
        if (interfaceC1402950mVGLIZ != null) {
            return interfaceC1402950mVGLIZ.F4();
        }
        return false;
    }

    @Override // X.InterfaceC1403590mWI
    public final Fragment LIZ(ViewGroup fragmentContainer) {
        int iLIZ;
        boolean zBooleanValue;
        String storyWrappedAwemeId;
        String storyWrappedAwemeId2;
        Intrinsics.checkNotNullParameter(fragmentContainer, "fragmentContainer");
        C1402980mVJ value = this.LIZ.LJJLI().ki1().getValue();
        boolean z = false;
        if (value != null) {
            iLIZ = value.LIZ();
        } else {
            iLIZ = 0;
        }
        CloseFriendsMobParams closeFriendsMobParams = new CloseFriendsMobParams();
        closeFriendsMobParams.setEnterFrom(this.LIZ.LJIIJ().getEnterFrom());
        closeFriendsMobParams.setEnterMethod(this.LIZ.LJIIJ().getEnterFrom());
        closeFriendsMobParams.setHomepageOwnerId(this.LIZ.LJIIJ().getUserId());
        Boolean boolIsFromMomentTab = this.LIZ.LJIIJ().isFromMomentTab();
        if (boolIsFromMomentTab != null) {
            zBooleanValue = boolIsFromMomentTab.booleanValue();
        } else {
            zBooleanValue = false;
        }
        closeFriendsMobParams.setFromMomentTab(zBooleanValue);
        closeFriendsMobParams.setPreviousPage(this.LIZ.LJIIJ().getPreviousPage());
        closeFriendsMobParams.setUpdateNotice(this.LIZ.LJIIJ().isFromUpdateNoticeBobble());
        InterfaceC1402650mUm interfaceC1402650mUm = new InterfaceC1402650mUm() { // from class: X.0mVE
            /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
            @Override // X.InterfaceC1402650mUm
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C1402430mUQ r4) {
                /*
                    r3 = this;
                    X.0mVD r0 = r3.LIZ
                    X.0mVi r0 = r0.LIZ
                    X.0mVH r0 = r0.LJJLI()
                    X.0mVI r2 = r0.Sh1()
                    if (r4 == 0) goto L18
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.LIZ
                    if (r0 == 0) goto L18
                    java.lang.String r1 = r0.getAid()
                    if (r1 != 0) goto L2d
                L18:
                    r1 = 0
                    if (r4 == 0) goto L2d
                    X.0mRc r0 = X.C1403050mVQ.LIZ(r4)
                    if (r0 == 0) goto L29
                    java.lang.String r0 = r0.LJIIJJI()
                    if (r0 != 0) goto L45
                    if (r4 == 0) goto L2d
                L29:
                    java.lang.String r1 = r4.LJIILL()
                L2d:
                    r2.LIZJ(r1)
                    X.0mVD r0 = r3.LIZ
                    X.0mVi r0 = r0.LIZ
                    X.0mUX r0 = r0.LJIILJJIL()
                    X.0mVk r2 = r0.LIZIZ()
                    X.0mVD r0 = r3.LIZ
                    X.0mVi r1 = r0.LIZ
                    r0 = 1
                    r2.LJIIIIZZ(r1, r0)
                    return
                L45:
                    r1 = r0
                    goto L2d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1402930mVE.LIZ(X.0mUQ):void");
            }
        };
        InterfaceC1400690mRc value2 = this.LIZ.LJJLI().Ek0().getValue();
        Aweme awemeLJII = null;
        if (value2 == null || (awemeLJII = value2.LJII()) == null || (storyWrappedAwemeId2 = awemeLJII.getStoryWrappedAwemeId()) == null || storyWrappedAwemeId2.length() == 0) {
            z = true;
        }
        if (!z ? awemeLJII == null || (storyWrappedAwemeId = awemeLJII.getStoryWrappedAwemeId()) == null : awemeLJII == null || (storyWrappedAwemeId = awemeLJII.getAid()) == null) {
            storyWrappedAwemeId = "";
        }
        MomentListFragment momentListFragment = new MomentListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("selected_pos", iLIZ);
        bundle.putString("selected_aweme_id", storyWrappedAwemeId);
        bundle.putSerializable("mob_params", closeFriendsMobParams);
        momentListFragment.setArguments(bundle);
        momentListFragment.w = interfaceC1402650mUm;
        return momentListFragment;
    }

    @Override // X.InterfaceC1403590mWI
    public final void LIZJ(FragmentTransaction transaction, boolean z, InterfaceC1403590mWI target) {
        InterfaceC1402950mVG interfaceC1402950mVG;
        View viewSo;
        C1402430mUQ c1402430mUQT5;
        String strLIZLLL;
        TransitionSet transitionSet;
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(target, "target");
        if (z && target.LIZIZ() == MomentPageFloorFloorType.FEED) {
            ActivityResultCaller fragment = getFragment();
            Object sharedElementReturnTransition = null;
            if ((fragment instanceof InterfaceC1402950mVG) && (interfaceC1402950mVG = (InterfaceC1402950mVG) fragment) != null && (viewSo = interfaceC1402950mVG.so()) != null && (c1402430mUQT5 = interfaceC1402950mVG.T5()) != null && (strLIZLLL = c1402430mUQT5.LIZLLL()) != null) {
                Fragment fragment2 = getFragment();
                if (fragment2 != null) {
                    sharedElementReturnTransition = fragment2.getSharedElementReturnTransition();
                }
                if ((sharedElementReturnTransition instanceof TransitionSet) && (transitionSet = (TransitionSet) sharedElementReturnTransition) != null) {
                    transitionSet.LIZ(strLIZLLL);
                }
                viewSo.setTransitionName(strLIZLLL);
                transaction.addSharedElement(viewSo, strLIZLLL);
                transaction.setReorderingAllowed(true);
            }
        }
    }
}
