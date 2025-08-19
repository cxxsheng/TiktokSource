package X;

import com.bytedance.android.ec.window.base.dynamicview.virtualview.ConstraintOp;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0O1S, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O1S {
    public static final Map<String, ConstraintOp> LIZJ;

    @SerializedName("target_id")
    public final String LIZ;

    @SerializedName("constraint_option")
    public final String LIZIZ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    static {
        ConstraintOp[] constraintOpArrValues = ConstraintOp.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(constraintOpArrValues.length), 16));
        for (ConstraintOp constraintOp : constraintOpArrValues) {
            linkedHashMap.put(constraintOp.getId(), constraintOp);
        }
        LIZJ = linkedHashMap;
    }

    public C0O1S(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
