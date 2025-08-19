package X;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelOptReverse;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelPrefetchAB;
import com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelLaunchState;
import com.ss.android.ugc.aweme.hotspot.xtab.data.HotSpotChannelDataPreload;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B2J, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B2J extends C1BQV {
    @Override // X.C1BQV
    public final boolean LJJJJLI() {
        return true;
    }

    @Override // X.C1BQV, X.C1BN7
    public final int LJJIJ() {
        IHotSpotFeedService.Companion.getClass();
        return C1331610keC.LIZIZ.isEnableCustomChannelBackground() ? 1 : 0;
    }

    @Override // X.C1BQV, X.C1BN7
    public final Fragment fragment() {
        IHotSpotFeedService.Companion.getClass();
        return C1331610keC.LIZIZ.getHotSpotXTabFragment();
    }

    @Override // X.C1BQV
    public final void LJJJLZIJ() {
        super.LJJJLZIJ();
        Lazy lazy = HotSpotChannelPrefetchAB.LIZ;
        if (!HotSpotChannelOptReverse.LIZ()) {
            if (HotSpotChannelPrefetchAB.LIZ() == 3 || HotSpotChannelPrefetchAB.LIZ() == 2) {
                HotSpotChannelDataPreload.LIZIZ(2);
            }
        }
    }

    @Override // X.C1BQV
    public final void LJJJZ() {
        Lazy lazy = HotSpotChannelPrefetchAB.LIZ;
        if (!HotSpotChannelOptReverse.LIZ() && HotSpotChannelPrefetchAB.LIZ() != 0) {
            HotSpotChannelDataPreload.LIZIZ(1);
        }
        C2202291B1c.LIZJ(HotSpotChannelLaunchState.FRAGMENT_GET);
        if (TextUtils.isEmpty(C2202291B1c.LIZIZ)) {
            C2202291B1c.LIZIZ = "click";
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIJ(Bundle bundle) {
        C2202291B1c.LIZLLL = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1B2J(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
    }

    @Override // X.C1BQV
    public final void LJJJJLL(float f) {
        super.LJJJJLL(f);
        Lazy lazy = HotSpotChannelPrefetchAB.LIZ;
        if (!HotSpotChannelOptReverse.LIZ()) {
            if (HotSpotChannelPrefetchAB.LIZ() == 4 || HotSpotChannelPrefetchAB.LIZ() == 2) {
                HotSpotChannelDataPreload.LIZIZ(3);
            }
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJI(Bundle bundle, String enterType) {
        String string;
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        String string2 = null;
        if (bundle != null) {
            string = bundle.getString("enter_from", "");
            string2 = bundle.getString("enter_method", "");
        } else {
            string = null;
        }
        IHotSpotFeedService.Companion.getClass();
        C1331610keC.LIZIZ.mobEnterHomepageTrending("first_tab", string, string2);
    }

    @Override // X.C1BQV, X.C1BN7
    public final Map<String, String> LJLL(MainPageMobEvent event, C1BKW publicMobParams) {
        Set<String> setKeySet;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TuplesKt.to("tab_name", tabId());
        Bundle routeParams = HomePageRouteServiceImpl.LJIIIIZZ().getRouteParams();
        if (routeParams != null && (setKeySet = routeParams.keySet()) != null) {
            for (String str : setKeySet) {
                String string = routeParams.getString(str);
                if (string == null) {
                    string = "";
                }
                linkedHashMap.put(str, string);
            }
        }
        return linkedHashMap;
    }
}
