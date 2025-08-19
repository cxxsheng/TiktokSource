package X;

import Y.AContinuationS674S0100000_26;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityCoinTaskBannerResponse;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1178130gee implements C0ZJB {
    public static final C1178130gee LIZ = new C1178130gee();
    public static FragmentActivity LIZIZ;
    public static JSONObject LIZJ;

    public final Map<String, Object> LIZIZ() {
        FragmentActivity fragmentActivity = LIZIZ;
        if (fragmentActivity == null) {
            return null;
        }
        Intrinsics.checkNotNull(fragmentActivity);
        return ((C1178140gef) ViewModelProviders.of(fragmentActivity).get(C1178140gef.class)).g;
    }

    public final String LIZJ() {
        C1185950grG c1185950grGLJJLJLI;
        Integer numLJ;
        FragmentActivity fragmentActivity = LIZIZ;
        if (fragmentActivity == null) {
            return "0";
        }
        Intrinsics.checkNotNull(fragmentActivity);
        C1178140gef c1178140gef = (C1178140gef) ViewModelProviders.of(fragmentActivity).get(C1178140gef.class);
        Integer value = c1178140gef.a.getValue();
        if (value == null) {
            return "0";
        }
        if (value.intValue() == 2) {
            SearchCommodityCoinTaskBannerResponse searchCommodityCoinTaskBannerResponse = c1178140gef.e;
            if (searchCommodityCoinTaskBannerResponse != null && (c1185950grGLJJLJLI = searchCommodityCoinTaskBannerResponse.LJJLJLI()) != null && (numLJ = c1185950grGLJJLJLI.LJ()) != null && numLJ.intValue() > 0) {
                return ProfileManager.VERSION;
            }
            return "2";
        }
        if (value.intValue() != 3 && value.intValue() != 4 && value.intValue() != 5) {
            return "0";
        }
        return "2";
    }

    public final void LIZLLL() {
        String string;
        String string2;
        String string3;
        FragmentActivity fragmentActivity = LIZIZ;
        if (fragmentActivity == null || LIZJ == null) {
            return;
        }
        Intrinsics.checkNotNull(fragmentActivity);
        C1178140gef c1178140gef = (C1178140gef) ViewModelProviders.of(fragmentActivity).get(C1178140gef.class);
        JSONObject jSONObject = LIZJ;
        String string4 = null;
        if (jSONObject != null) {
            string = JSONObjectProtectorUtils.getString(jSONObject, "search_source");
        } else {
            string = null;
        }
        JSONObject jSONObject2 = LIZJ;
        if (jSONObject2 != null) {
            string2 = JSONObjectProtectorUtils.getString(jSONObject2, "enter_from");
        } else {
            string2 = null;
        }
        JSONObject jSONObject3 = LIZJ;
        if (jSONObject3 != null) {
            string3 = JSONObjectProtectorUtils.getString(jSONObject3, "enter_from_second");
        } else {
            string3 = null;
        }
        JSONObject jSONObject4 = LIZJ;
        if (jSONObject4 != null) {
            string4 = JSONObjectProtectorUtils.getString(jSONObject4, "keyword");
        }
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            ecommerceServiceLIZIZ.LJJIIJ();
            Task<SearchCommodityCoinTaskBannerResponse> taskLJII = C1181940gkn.LIZ.LJII(string2, string3, string, string4);
            if (taskLJII != null) {
                taskLJII.continueWith(new AContinuationS674S0100000_26(c1178140gef, 2));
            }
        }
    }

    public final void LJFF(boolean z) {
        FragmentActivity fragmentActivity = LIZIZ;
        if (fragmentActivity == null) {
            return;
        }
        Intrinsics.checkNotNull(fragmentActivity);
        ((C1178140gef) ViewModelProviders.of(fragmentActivity).get(C1178140gef.class)).c.postValue(Boolean.valueOf(z));
    }

    @Override // X.C0ZJB
    public final void LIZ(JSONObject params, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        LIZIZ = fragmentActivity;
        LIZJ = params;
        C1178140gef c1178140gef = (C1178140gef) ViewModelProviders.of(fragmentActivity).get(C1178140gef.class);
        String string = JSONObjectProtectorUtils.getString(params, "search_source");
        String string2 = JSONObjectProtectorUtils.getString(params, "enter_from");
        String string3 = JSONObjectProtectorUtils.getString(params, "enter_from_second");
        String string4 = JSONObjectProtectorUtils.getString(params, "keyword");
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            ecommerceServiceLIZIZ.LJJIIJ();
            Task<SearchCommodityCoinTaskBannerResponse> taskLJI = C1181940gkn.LIZ.LJI(string2, string3, string, string4);
            if (taskLJI != null) {
                taskLJI.continueWith(new AContinuationS674S0100000_26(c1178140gef, 1));
            }
        }
    }

    public final void LJ(FragmentActivity fragmentActivity, int i, Boolean bool) {
        LIZIZ = fragmentActivity;
        Intrinsics.checkNotNull(fragmentActivity);
        C1178140gef c1178140gef = (C1178140gef) ViewModelProviders.of(fragmentActivity).get(C1178140gef.class);
        c1178140gef.getClass();
        if (bool == null) {
            bool = Boolean.TRUE;
        }
        c1178140gef.d = bool;
        c1178140gef.b.postValue(Integer.valueOf(i));
    }
}
