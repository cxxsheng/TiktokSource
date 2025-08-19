package X;

import com.bytedance.android.shopping.commentv3.data.SortType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15RN, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15RN {
    public final Map<String, Object> LIZ;

    public final SortType LIZ() {
        C15RO c15ro = SortType.Companion;
        Map<String, Object> map = this.LIZ;
        SortType sortType = SortType.DEFAULT;
        int iLIZIZ = C621002Np.LIZIZ(map, "sort_type", sortType.getType());
        c15ro.getClass();
        SortType sortType2 = SortType.LATEST;
        if (iLIZIZ == sortType2.getType()) {
            return sortType2;
        }
        return sortType;
    }

    public C15RN(Map<String, Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
    }
}
