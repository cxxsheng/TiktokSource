package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchOption;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.ugc.PoiUgcRateListFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zoK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1914490zoK {
    public static PoiUgcRateListFragment LIZ(long j, PoiBundle poiBundle, String str, String str2, String str3, String str4, PoiUgcSearchOption option, Bundle bundle, int i) {
        if ((i & 4) != 0) {
            str = "";
        }
        if ((i & 8) != 0) {
            str2 = "";
        }
        if ((i & 16) != 0) {
            str3 = "";
        }
        if ((i & 32) != 0) {
            str4 = "";
        }
        String str5 = null;
        if ((i & 128) != 0) {
            bundle = null;
        }
        Intrinsics.checkNotNullParameter(option, "option");
        PoiUgcRateListFragment poiUgcRateListFragment = new PoiUgcRateListFragment();
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (poiBundle != null) {
            str5 = poiBundle.sessionId;
        }
        bundle.putString("dito_trace_session_id", str5);
        bundle.putLong("activity_create_timestamp", j);
        bundle.putSerializable("poi_bundle", poiBundle);
        bundle.putString("poi_id", str);
        bundle.putString("brand_id", str2);
        bundle.putString("module_type", str3);
        bundle.putString("rate_tab_type", str4);
        bundle.putSerializable("key_search_option", option);
        poiUgcRateListFragment.setArguments(bundle);
        return poiUgcRateListFragment;
    }
}
