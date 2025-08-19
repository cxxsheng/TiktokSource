package X;

import android.util.SparseArray;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tmy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1683010tmy {
    public static int LIZIZ;
    public static final C1683010tmy LIZ = new C1683010tmy();
    public static final SparseArray<C1AVL> LIZJ = new SparseArray<>();

    public final synchronized C1AVL LIZ(int i) {
        return LIZJ.get(i);
    }

    public final synchronized int LIZIZ(C1AVL item) {
        int i;
        Intrinsics.checkNotNullParameter(item, "item");
        i = LIZIZ;
        LIZIZ = i + 1;
        LIZJ.put(i, item);
        HunterDynamicData hunterDynamicData = item.LIZ;
        if (hunterDynamicData != null) {
            hunterDynamicData.LJII = Integer.valueOf(i);
        }
        HunterDynamicData hunterDynamicData2 = item.LIZ;
        if (hunterDynamicData2 != null) {
            JSONObject jSONObject = hunterDynamicData2.LIZIZ;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put("hunter_data_session_id", i);
            hunterDynamicData2.LIZIZ = jSONObject;
        }
        return i;
    }
}
