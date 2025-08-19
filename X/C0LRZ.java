package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.LoadStatus;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LRZ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LRZ<DATA> {
    public final LoadStatus LIZ;
    public final List<DATA> LIZIZ;
    public final String LIZJ;
    public final List<DATA> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LRZ)) {
            return false;
        }
        C0LRZ c0lrz = (C0LRZ) obj;
        return this.LIZ == c0lrz.LIZ && Intrinsics.areEqual(this.LIZIZ, c0lrz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0lrz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0lrz.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<DATA> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<DATA> list2 = this.LIZLLL;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(status=");
        sb.append(this.LIZ);
        sb.append(", items=");
        sb.append(this.LIZIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZJ);
        sb.append(", removeItems=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0LRZ(LoadStatus loadStatus, List list, int i) {
        this(loadStatus, (i & 2) != 0 ? null : list, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0LRZ(LoadStatus status, List<? extends DATA> list, String str, List<? extends DATA> list2) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = status;
        this.LIZIZ = list;
        this.LIZJ = str;
        this.LIZLLL = list2;
    }
}
