package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Isl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2401361Isl {
    public static void LIZ(JSONObject limitToCondition, JSONObject conditions) throws JSONException {
        Intrinsics.checkNotNullParameter(limitToCondition, "limitToCondition");
        Intrinsics.checkNotNullParameter(conditions, "conditions");
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("contact_contact_entry_verify_get_contact_all");
        limitToCondition.put("54", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put("contact_contact_entry_verify_get_contact_pn_and_name");
        limitToCondition.put("55", jSONArray2);
        JSONArray jSONArray3 = new JSONArray();
        jSONArray3.put("contact_placeholder_placeholder");
        limitToCondition.put("56", jSONArray3);
        conditions.put("contact_contact_entry_verify_get_contact_all", "{\"params\":{\"allowList\":[\"ContactListData\"]},\"type\":\"entryVerify\"}");
        conditions.put("contact_contact_entry_verify_get_contact_pn_and_name", "{\"params\":{\"allowList\":[\"ContactListData\"]},\"type\":\"entryVerify\"}");
        conditions.put("contact_placeholder_placeholder", "{\"params\":{\"placeholder\":\"empty_config\"},\"type\":\"placeholder\"}");
    }
}
