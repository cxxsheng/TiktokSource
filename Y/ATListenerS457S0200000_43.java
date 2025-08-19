package Y;

import X.AnonymousClass1768;
import X.AnonymousClass1774;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C176P;
import X.C17AO;
import X.C20901916k2;
import X.C20924616nh;
import X.C20926216nx;
import X.C20936016pX;
import X.C21198317qk;
import X.C624702Pa;
import X.InterfaceC20867216eR;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInteractContainerFragment;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public class ATListenerS457S0200000_43 implements View.OnTouchListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS457S0200000_43(View view, AnchorInteractContainerFragment anchorInteractContainerFragment, int i) {
        this.$t = i;
        this.l0 = anchorInteractContainerFragment;
        this.l1 = view;
    }

    public static final boolean onTouch$0(ATListenerS457S0200000_43 aTListenerS457S0200000_43, View v, MotionEvent event) {
        C176P c176p;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() != 1 || ((c176p = ((AnchorInteractContainerFragment) aTListenerS457S0200000_43.l0).p) != null && !c176p.xV(true))) {
            return true;
        }
        ((AnchorInteractContainerFragment) aTListenerS457S0200000_43.l0).getClass();
        if (AnchorInteractContainerFragment.GV()) {
            C21198317qk.LIZ(R.string.__res_0x7f119cb0, 0);
            TabLayout tabLayout = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aTListenerS457S0200000_43.l1, R.id._0tf_res_0x7f0aae86);
            if (tabLayout != null) {
                KProperty<Object>[] kPropertyArr = C17AO.LIZ;
                TabLayout.Tab tabAt = tabLayout.getTabAt(0);
                if (tabAt != null) {
                    tabAt.select();
                }
            }
            AnchorInteractContainerFragment anchorInteractContainerFragment = (AnchorInteractContainerFragment) aTListenerS457S0200000_43.l0;
            KProperty<Object>[] kPropertyArr2 = C17AO.LIZ;
            anchorInteractContainerFragment.EV(0);
            return true;
        }
        TabLayout tabLayout2 = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aTListenerS457S0200000_43.l1, R.id._0tf_res_0x7f0aae86);
        if (tabLayout2 != null) {
            KProperty<Object>[] kPropertyArr3 = C17AO.LIZ;
            TabLayout.Tab tabAt2 = tabLayout2.getTabAt(1);
            if (tabAt2 != null) {
                tabAt2.select();
            }
        }
        AnchorInteractContainerFragment anchorInteractContainerFragment2 = (AnchorInteractContainerFragment) aTListenerS457S0200000_43.l0;
        KProperty<Object>[] kPropertyArr4 = C17AO.LIZ;
        anchorInteractContainerFragment2.EV(1);
        return false;
    }

    public static final boolean onTouch$1(ATListenerS457S0200000_43 aTListenerS457S0200000_43, View v, MotionEvent event) {
        boolean z;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 1) {
            C176P c176p = ((AnchorInteractContainerFragment) aTListenerS457S0200000_43.l0).p;
            if (c176p != null && c176p.vV().rl1()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C176P c176p2 = ((AnchorInteractContainerFragment) aTListenerS457S0200000_43.l0).p;
                if (c176p2 == null || c176p2.xV(true)) {
                    C21198317qk.LIZ(R.string.__res_0x7f11aa9d, 0);
                    TabLayout tabLayout = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aTListenerS457S0200000_43.l1, R.id._0tf_res_0x7f0aae86);
                    if (tabLayout != null) {
                        KProperty<Object>[] kPropertyArr = C17AO.LIZ;
                        TabLayout.Tab tabAt = tabLayout.getTabAt(1);
                        if (tabAt != null) {
                            tabAt.select();
                        }
                    }
                    AnchorInteractContainerFragment anchorInteractContainerFragment = (AnchorInteractContainerFragment) aTListenerS457S0200000_43.l0;
                    KProperty<Object>[] kPropertyArr2 = C17AO.LIZ;
                    anchorInteractContainerFragment.EV(1);
                    C20924616nh c20924616nhLJIILLIIL = C20901916k2.LJIILLIIL();
                    if (c20924616nhLJIILLIIL != null) {
                        c20924616nhLJIILLIIL.LJIIIZ("anchor_tab");
                        return true;
                    }
                }
            } else {
                TabLayout tabLayout2 = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aTListenerS457S0200000_43.l1, R.id._0tf_res_0x7f0aae86);
                if (tabLayout2 != null) {
                    KProperty<Object>[] kPropertyArr3 = C17AO.LIZ;
                    TabLayout.Tab tabAt2 = tabLayout2.getTabAt(0);
                    if (tabAt2 != null) {
                        tabAt2.select();
                    }
                }
                AnchorInteractContainerFragment anchorInteractContainerFragment2 = (AnchorInteractContainerFragment) aTListenerS457S0200000_43.l0;
                KProperty<Object>[] kPropertyArr4 = C17AO.LIZ;
                anchorInteractContainerFragment2.EV(0);
                return false;
            }
        }
        return true;
    }

    public static final boolean onTouch$2(ATListenerS457S0200000_43 aTListenerS457S0200000_43, View v, MotionEvent event) {
        String str;
        TabLayout.Tab tabAt;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        AnonymousClass1774 anonymousClass1774 = ((AnchorInteractContainerFragment) aTListenerS457S0200000_43.l0).G;
        if (anonymousClass1774 == null || !anonymousClass1774.LIZJ || event.getAction() != 1) {
            return true;
        }
        AnonymousClass1774 anonymousClass17742 = ((AnchorInteractContainerFragment) aTListenerS457S0200000_43.l0).G;
        if (anonymousClass17742 != null) {
            View view = anonymousClass17742.LIZ;
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0tf_res_0x7f0aae86)) != null) {
                KProperty<Object>[] kPropertyArr = C17AO.LIZ;
                tabAt = ((TabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).getTabAt(2);
            } else {
                tabAt = null;
            }
            Object objLJ = C624702Pa.LJ(tabAt);
            if (objLJ instanceof LinearLayout) {
                ViewGroup viewGroup = (ViewGroup) objLJ;
                if (viewGroup.getChildCount() > 0 && (viewGroup.getChildAt(viewGroup.getChildCount() - 1) instanceof ImageView)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup, viewGroup.getChildCount() - 1);
                }
            }
        }
        AnonymousClass1768.LIZJ.setValue(null, AnonymousClass1768.LIZ[1], Boolean.TRUE);
        C176P c176p = ((AnchorInteractContainerFragment) aTListenerS457S0200000_43.l0).q;
        if (c176p != null && !c176p.xV(true)) {
            return true;
        }
        HashMap map = new HashMap();
        map.put("source", "live_pk_icon");
        map.put("room_status", "live");
        map.put("anchor_connect_status", "0");
        C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
        if (c20926216nxLJIIJJI == null || (str = c20926216nxLJIIJJI.LIZJ) == null) {
            str = "";
        }
        map.put("from_page", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_season_rank_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            ((AnchorInteractContainerFragment) aTListenerS457S0200000_43.l0).getClass();
            if (AnchorInteractContainerFragment.GV()) {
                C21198317qk.LIZ(R.string.__res_0x7f119cb0, 0);
                TabLayout tabLayout = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aTListenerS457S0200000_43.l1, R.id._0tf_res_0x7f0aae86);
                if (tabLayout != null) {
                    KProperty<Object>[] kPropertyArr2 = C17AO.LIZ;
                    TabLayout.Tab tabAt2 = tabLayout.getTabAt(0);
                    if (tabAt2 != null) {
                        tabAt2.select();
                    }
                }
                AnchorInteractContainerFragment anchorInteractContainerFragment = (AnchorInteractContainerFragment) aTListenerS457S0200000_43.l0;
                KProperty<Object>[] kPropertyArr3 = C17AO.LIZ;
                anchorInteractContainerFragment.EV(0);
                return true;
            }
            TabLayout tabLayout2 = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aTListenerS457S0200000_43.l1, R.id._0tf_res_0x7f0aae86);
            if (tabLayout2 != null) {
                KProperty<Object>[] kPropertyArr4 = C17AO.LIZ;
                TabLayout.Tab tabAt3 = tabLayout2.getTabAt(2);
                if (tabAt3 != null) {
                    tabAt3.select();
                }
            }
            AnchorInteractContainerFragment anchorInteractContainerFragment2 = (AnchorInteractContainerFragment) aTListenerS457S0200000_43.l0;
            KProperty<Object>[] kPropertyArr5 = C17AO.LIZ;
            anchorInteractContainerFragment2.EV(2);
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
