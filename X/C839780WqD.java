package X;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0WqD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C839780WqD {
    public final boolean LIZ;
    public final ArrayList<String> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final float LJ;
    public final JSONObject LJFF;

    public C839780WqD(JSONObject jSONObject) {
        boolean z;
        this.LJFF = jSONObject;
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
        this.LIZJ = this.LJFF.optString("business_id");
        this.LIZLLL = this.LJFF.optString("base64_script");
        this.LJ = (float) this.LJFF.optDouble("threshold", 1.1d);
    }
}
