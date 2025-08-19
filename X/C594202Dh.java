package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.02Dh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C594202Dh extends AbstractC594302Di {
    public final List<Long> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExtractionStrategy$TimestampBasedStrategy:%s", this.LIZ);
    }

    public C594202Dh(List<Long> timestampList) {
        Intrinsics.checkNotNullParameter(timestampList, "timestampList");
        this.LIZ = timestampList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C594202Dh)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C594202Dh) obj).LIZ}, new Object[]{this.LIZ});
    }

    public static List LIZ(C594202Dh c594202Dh) {
        int intValue = ABManager.getInstance().getIntValue(true, "force_face_info_frame_count", 31744, 30);
        if (!c594202Dh.LIZ.isEmpty() && intValue > 0) {
            if (intValue >= c594202Dh.LIZ.size()) {
                return c594202Dh.LIZ;
            }
            double size = (c594202Dh.LIZ.size() - 1) / (intValue - 1);
            ArrayList arrayList = new ArrayList(intValue);
            int i = 0;
            do {
                arrayList.add(Long.valueOf(c594202Dh.LIZ.get(MathKt__MathJVMKt.roundToInt(i * size)).longValue()));
                i++;
            } while (i < intValue);
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
