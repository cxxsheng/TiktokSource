package X;

import com.bytedance.bdp.live.livecontainer.meta.metainfo.JSONHelperKt;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0oPn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1476440oPn {
    public static C1476430oPm LIZ(JSONObject json) {
        String strOptString;
        long jOptLong;
        Intrinsics.checkNotNullParameter(json, "json");
        C1476430oPm c1476430oPm = new C1476430oPm();
        Intrinsics.checkNotNullExpressionValue(JSONObjectProtectorUtils.getString(json, "version"), "getString(...)");
        Intrinsics.checkNotNullExpressionValue(JSONObjectProtectorUtils.getString(json, "appid"), "getString(...)");
        Intrinsics.checkNotNullExpressionValue(json.optString("cli_version"), "optString(...)");
        JSONObject jSONObjectOptJSONObject = json.optJSONObject("globalConfig");
        if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("panelHeightType")) == null) {
            strOptString = "";
        }
        c1476430oPm.LIZIZ = strOptString;
        if (jSONObjectOptJSONObject != null) {
            jOptLong = jSONObjectOptJSONObject.optLong("networkTimeout");
        } else {
            jOptLong = 60000;
        }
        c1476430oPm.LIZJ = jOptLong;
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(json, "views");
        Intrinsics.checkNotNull(jSONArray);
        List<JSONObject> listAsJSONList = JSONHelperKt.asJSONList(jSONArray);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listAsJSONList, 10));
        for (JSONObject jSONObject : listAsJSONList) {
            C1476470oPq c1476470oPq = new C1476470oPq();
            String strOptString2 = jSONObject.optString("type");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            c1476470oPq.LIZ = strOptString2;
            if (Intrinsics.areEqual(strOptString2, "entrance")) {
                jSONObject.optJSONObject("icon");
            } else if (Intrinsics.areEqual(strOptString2, "panel")) {
                c1476470oPq.LIZJ = jSONObject.optString("entry");
                String strOptString3 = jSONObject.optString(MiPushMessage.KEY_ALIAS);
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                c1476470oPq.LIZIZ = strOptString3;
            }
            arrayList.add(c1476470oPq);
        }
        c1476430oPm.LIZ = arrayList;
        return c1476430oPm;
    }
}
