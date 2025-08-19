package X;

import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Cmz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244901Cmz {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String baseUrl, String uniqueKey) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
        if ((liveLocalLifeViewModelLIZ == null || !liveLocalLifeViewModelLIZ.l) && C2339871Gbm.LIZ(uniqueKey) != null && baseUrl.length() != 0) {
            C2340481Gcl.LIZ.getClass();
            JSONObject jSONObjectLIZIZ = C2340481Gcl.LIZIZ(uniqueKey);
            if (jSONObjectLIZIZ == null) {
                return baseUrl;
            }
            return HostServiceUtilsKt.LJJIJIL().LIZ(baseUrl, MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from_merge", jSONObjectLIZIZ.optString("enter_from_merge")), TuplesKt.to("entrance_form", "life_live")));
        }
        return baseUrl;
    }
}
