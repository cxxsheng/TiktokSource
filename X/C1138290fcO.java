package X;

import com.ss.android.ugc.aweme.homepage_lite.HomePageDLiteTabServiceDummy;
import com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fcO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1138290fcO {
    public final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("main_float_pendant", "detail_float_pendant", "pendant_schedule_extend");

    public final JSONObject LIZ(String str) throws JSONException {
        String str2;
        if (Intrinsics.areEqual(str, "entrance")) {
            IHomePageDLiteTabService iHomePageDLiteTabServiceLIZ = HomePageDLiteTabServiceDummy.LIZ();
            if (iHomePageDLiteTabServiceLIZ != null && !iHomePageDLiteTabServiceLIZ.isLuckyBagRightFirstEntrance()) {
                str2 = "bottom";
            } else {
                str2 = "top";
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mobile_entrance", "entrance");
            jSONObject.put("mobile_entrance_position", str2);
            return jSONObject;
        }
        if (str != null && this.LIZ.contains(str)) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("mobile_entrance", "pendant");
            jSONObject2.put("mobile_entrance_position", str);
            return jSONObject2;
        }
        return new JSONObject();
    }
}
