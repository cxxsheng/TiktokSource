package X;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0OCU, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OCU {
    public final boolean LIZ;
    public final ArrayList<String> LIZIZ;
    public final JSONObject LIZJ;

    public C0OCU(JSONObject jSONObject) {
        boolean z;
        this.LIZJ = jSONObject;
        if (jSONObject.optInt("enable", 0) > 0) {
            z = true;
        } else {
            z = false;
        }
        this.LIZ = z;
        ArrayList<String> arrayList = new ArrayList<>();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("content_type");
        if (jSONArrayOptJSONArray != null) {
            Iterator<Integer> it = RangesKt___RangesKt.until(0, jSONArrayOptJSONArray.length()).iterator();
            while (it.hasNext()) {
                String strOptString = jSONArrayOptJSONArray.optString(((IntIterator) it).nextInt(), null);
                if (!TextUtils.isEmpty(strOptString)) {
                    arrayList.add(strOptString);
                }
            }
        }
        this.LIZIZ = arrayList;
    }
}
