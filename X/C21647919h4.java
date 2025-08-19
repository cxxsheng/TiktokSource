package X;

import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.experiment.VPPredictTextLogicAB;
import com.ss.android.ugc.aweme.homepage.ui.LazyMainPagerAdapter;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import dmt.viewpager.DmtViewPager;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19h4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21647919h4 {
    public static final void LIZ(AbsFragment mainFragment, FlippableViewPager viewPager, PagerAdapter mPagerAdapter) {
        Intrinsics.checkNotNullParameter(mainFragment, "mainFragment");
        Intrinsics.checkNotNullParameter(mPagerAdapter, "mPagerAdapter");
        boolean z = mPagerAdapter instanceof LazyMainPagerAdapter;
        if (viewPager != null) {
            viewPager.setAdapter(mPagerAdapter);
        }
        if (((Boolean) VPPredictTextLogicAB.LIZ.getValue()).booleanValue() && viewPager != null) {
            InterfaceC21648519hA interfaceC21648519hA = new InterfaceC21648519hA() { // from class: X.19h9
                @Override // X.InterfaceC21648519hA
                public final DmtViewPager.DFrame LIZ(int i) {
                    DmtViewPager.DFrame[] dFrameArr = DmtViewPager.DFrame.sDFrameValues;
                    DmtViewPager.DFrame dFrame = dFrameArr[i % dFrameArr.length];
                    Intrinsics.checkNotNullExpressionValue(dFrame, "get(...)");
                    return dFrame;
                }
            };
            if (viewPager.g2 == null) {
                viewPager.g2 = new ArrayList();
            }
            ((ArrayList) viewPager.g2).add(interfaceC21648519hA);
        }
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        Intrinsics.checkNotNull(viewPager);
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            topTabAbility.setViewPager(viewPager);
        }
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(mainFragment, 199);
        if (ABManager.getInstance().getBooleanValue(true, "mainactivity_swtich_city_delay_to_focus", 31744, false)) {
            TetrisExecutor.LIZ.getClass();
            TetrisExecutor.LIZJ("viewpager_component_switch_city", aLambdaS856S0100000_25, false);
        } else {
            aLambdaS856S0100000_25.invoke();
        }
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = mainFragment.getActivity();
        Intrinsics.checkNotNull(activity);
        c565630M0g.getClass();
        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
        InterfaceC21647819h3 interfaceC21647819h3 = new InterfaceC21647819h3() { // from class: X.19h5
            @Override // X.InterfaceC21647819h3
            public final boolean LIZ() {
                InterfaceC1021830caY interfaceC1021830caY2 = C1021840caZ.LIZ;
                return C1021840caZ.LIZ.ij();
            }
        };
        abstractC21647719h2LIZ.getClass();
        abstractC21647719h2LIZ.q = interfaceC21647819h3;
        abstractC21647719h2LIZ.r = new InterfaceC21647819h3() { // from class: X.19h6
            @Override // X.InterfaceC21647819h3
            public final boolean LIZ() {
                InterfaceC1021830caY interfaceC1021830caY2 = C1021840caZ.LIZ;
                return C1021840caZ.LIZ.C7();
            }
        };
        abstractC21647719h2LIZ.s = new InterfaceC202448143f() { // from class: X.19h7
            @Override // X.InterfaceC202448143f
            public final void LIZ() {
                InterfaceC1021830caY interfaceC1021830caY2 = C1021840caZ.LIZ;
            }

            @Override // X.InterfaceC202448143f
            public final int getShowCount() {
                InterfaceC1021830caY interfaceC1021830caY2 = C1021840caZ.LIZ;
                return C1021840caZ.LIZ.LLIZLLLIL();
            }
        };
        abstractC21647719h2LIZ.p = new InterfaceC1003990c7m() { // from class: X.19h8
            @Override // X.InterfaceC1003990c7m
            public final void LIZ() {
                InterfaceC1021830caY interfaceC1021830caY2 = C1021840caZ.LIZ;
            }
        };
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 != null) {
            topTabAbility2.updateIndicator(null);
        }
    }
}
