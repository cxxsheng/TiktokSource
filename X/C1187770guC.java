package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0guC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1187770guC {
    public static FilterViewModel LIZIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (FilterViewModel) ViewModelProviders.of(fragment).get(FilterViewModel.class);
    }

    public static JSONObject LIZ(C1187840guJ cityInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(cityInfo, "cityInfo");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("select_name", cityInfo.LIZIZ);
            jSONObject.put("select_code", cityInfo.LIZ);
            jSONObject.put("select_l3_name", cityInfo.LIZJ);
            jSONObject.put("select_l3_code", cityInfo.LIZLLL);
            jSONObject.put("select_l3_type", cityInfo.LJ);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.fi.fil34", "bucisele", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean LIZJ(SearchEnterParam searchEnterParam) {
        String intermediatePageParams;
        String strOptString = null;
        if (searchEnterParam != null && (intermediatePageParams = searchEnterParam.getIntermediatePageParams()) != null && intermediatePageParams.length() > 0) {
            try {
                strOptString = new JSONObject(intermediatePageParams).optString("life_channel", null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.fi.fil34", "shopasl3city", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Intrinsics.areEqual(strOptString, "hotel");
    }
}
