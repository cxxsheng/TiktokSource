package X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.service.MainActivityTabService;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;

/* renamed from: X.1Cpv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246721Cpv implements InterfaceC1866230yYU {
    public static boolean LIZIZ() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        MainActivityTabService mainActivityTabServiceLJI = MainActivityTabServiceImpl.LJI();
        if (!mainActivityTabServiceLJI.LIZLLL(currentActivity) && !mainActivityTabServiceLJI.LIZ(currentActivity) && !mainActivityTabServiceLJI.LJFF(currentActivity)) {
            if (currentActivity instanceof DetailActivity) {
                DetailActivity detailActivity = (DetailActivity) currentActivity;
                AbstractC21647719h2 abstractC21647719h2Ql1 = AbstractC21647719h2.Ql1(detailActivity);
                if (detailActivity.getHelper() == null || !abstractC21647719h2Ql1.isCurrentPager("page_profile")) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public final String LIZ() {
        Fragment fragmentPc1;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (NotificationManager.LIZ().LJIIIZ(currentActivity)) {
            return "homepage_fresh";
        }
        ISearchService.Companion companion = ISearchService.LIZ;
        companion.getClass();
        if (ISearchService.Companion.LIZ(companion).LJLLJ(currentActivity)) {
            return "general_search";
        }
        if ((currentActivity instanceof MainActivity) && (((MainActivity) currentActivity).getCurFragment() instanceof InterfaceC2209291BSa)) {
            IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
            if (iMFPageAbility != null) {
                fragmentPc1 = iMFPageAbility.Pc1();
            } else {
                fragmentPc1 = null;
            }
            if (fragmentPc1 instanceof C20234413zf) {
                return "homepage_hot";
            }
            if (C2401111IsM.LIZIZ.LLJJIJIIJIL(fragmentPc1)) {
                return "homepage_fresh";
            }
        }
        if (NotificationManager.LIZ().LJJJJ(currentActivity)) {
            return "live_merge";
        }
        return "";
    }
}
