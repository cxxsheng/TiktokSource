package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0WqC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C839770WqC {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final ArrayList<String> LJI;
    public final JSONObject LJII;

    public C839770WqC(JSONObject jSONObject) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        this.LJII = jSONObject;
        if (jSONObject.optInt("send_response_to_webview") > 0) {
            z = true;
        } else {
            z = false;
        }
        this.LIZ = z;
        jSONObject.optInt("net_kit_type");
        if (jSONObject.optInt("use_inner_thread_pool", 0) > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LIZIZ = z2;
        if (jSONObject.optInt("enable_lazy_request", 0) > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.LIZJ = z3;
        if (jSONObject.optInt("enable_frequency_control", 0) > 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.LIZLLL = z4;
        if (jSONObject.optInt("enable_filter_live", 0) > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.LJ = z5;
        if (jSONObject.optInt("enable_block_list", 0) > 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.LJFF = z6;
        ArrayList<String> arrayList = new ArrayList<>();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("block_list");
        if (jSONArrayOptJSONArray != null) {
            Iterator<Integer> it = RangesKt___RangesKt.until(0, jSONArrayOptJSONArray.length()).iterator();
            while (it.hasNext()) {
                String strOptString = jSONArrayOptJSONArray.optString(((IntIterator) it).nextInt(), null);
                if (strOptString != null && strOptString.length() != 0) {
                    arrayList.add(strOptString);
                }
            }
        }
        this.LJI = arrayList;
    }
}
