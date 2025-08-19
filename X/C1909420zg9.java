package X;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0zg9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1909420zg9 {
    public static final /* synthetic */ int LIZJ = 0;
    public final int[] LIZ = new int[4];
    public final int[] LIZIZ = new int[4];

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int[] iArr = this.LIZ;
        jSONObject.put("margin", new JSONArray(new int[]{iArr[1], iArr[2], iArr[3], iArr[0]}));
        int[] iArr2 = this.LIZIZ;
        jSONObject.put("padding", new JSONArray(new int[]{iArr2[1], iArr2[2], iArr2[3], iArr2[0]}));
        jSONObject.put("border-radius", 0);
        return jSONObject;
    }
}
