package X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03oU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C997903oU {
    public static final String LIZ(Activity activity) {
        FragmentActivity fragmentActivity;
        IMFPageAbility iMFPageAbility;
        ITopTabAbility topTabAbility;
        FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
        if (familiarTabService.baseService().LLIIL(activity)) {
            return "homepage_familiar";
        }
        if ((activity instanceof IMainActivity) && MainActivityTabServiceImpl.LJI().isUnderMainTab(activity) && (activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            Fragment curFragment = C0M1D.LIZ(fragmentActivity).getCurFragment();
            if ((curFragment instanceof InterfaceC2209291BSa) && curFragment != null && (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) != null && (topTabAbility = EzHomePage.getTopTabAbility()) != null) {
                if (iMFPageAbility.onFeedPage()) {
                    return "homepage_hot";
                }
                if (iMFPageAbility.mM()) {
                    return "homepage_follow";
                }
                if (Intrinsics.areEqual(topTabAbility.currentShowTab(true), "homepage_hangout")) {
                    return "homepage_hangout";
                }
                if (iMFPageAbility.z70()) {
                    return "homepage_fresh";
                }
                if (iMFPageAbility.Nx0()) {
                    return "homepage_ecom";
                }
                if (familiarTabService.baseService().LLILL()) {
                    return "homepage_familiar";
                }
                return "others";
            }
            return "others";
        }
        return "others";
    }
}
