package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.17J4, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17J4 {

    @SerializedName("layout_param")
    public List<C17J5> LIZ = new ArrayList();

    public final List<C17J5> LIZ() {
        return this.LIZ;
    }

    public final double LIZJ() {
        List<C17J5> list = this.LIZ;
        double dCoerceAtMost = 1.0d;
        if (list != null) {
            Iterator<C17J5> it = list.iterator();
            while (it.hasNext()) {
                dCoerceAtMost = RangesKt___RangesKt.coerceAtMost(dCoerceAtMost, it.next().LJFF());
            }
        }
        return dCoerceAtMost;
    }

    public final double LIZIZ() {
        List<C17J5> list = this.LIZ;
        double dCoerceAtLeast = 0.0d;
        if (list != null) {
            for (C17J5 c17j5 : list) {
                dCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(dCoerceAtLeast, c17j5.LJFF() + c17j5.LIZ());
            }
        }
        return dCoerceAtLeast - LIZJ();
    }

    public final void LIZLLL(List<C17J5> list) {
        this.LIZ = list;
    }
}
