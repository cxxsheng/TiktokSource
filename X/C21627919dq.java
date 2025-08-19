package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.main.MainPageServiceImpl;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19dq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21627919dq {
    public static boolean LIZ(FragmentActivity activity, TabRouteConfig routeConfig) {
        ScrollableViewPager viewPager;
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        AbstractC21647719h2.w.getClass();
        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
        C788130Up6.LIZ.getClass();
        IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, activity);
        if (iScrollSwitchAbility != null) {
            viewPager = iScrollSwitchAbility.getViewPager();
        } else {
            viewPager = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toFeedPage() called with: mViewPager = [");
        sb.append(viewPager);
        sb.append(']');
        ALog.i("MAStateManagerComponent", StringBuilderCache.release(sb));
        if (viewPager != null) {
            if (abstractC21647719h2LIZ.isCurrentPager("page_feed")) {
                AbstractC21647719h2 abstractC21647719h2LIZ2 = C565630M0g.LIZ(activity);
                C858760Xfj c858760XfjLIZIZ = MainPageServiceImpl.LIZJ().LIZIZ(activity);
                boolean zIsCurrentPager = abstractC21647719h2LIZ2.isCurrentPager("page_feed");
                boolean z2 = abstractC21647719h2LIZ2.dl1("page_feed") instanceof InterfaceC1339640kr9;
                if (c858760XfjLIZIZ != null && z2) {
                    z = true;
                } else {
                    z = false;
                }
                if (!zIsCurrentPager || !z) {
                    return abstractC21647719h2LIZ.dl1("page_feed") instanceof InterfaceC1339640kr9;
                }
            } else {
                EventBusWrapper.postSticky(new C0XZB(true));
                abstractC21647719h2LIZ.Il1("page_feed", routeConfig);
                return true;
            }
        }
        return false;
    }
}
