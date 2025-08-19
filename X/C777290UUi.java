package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777290UUi {

    @SerializedName("show")
    public final List<String> LIZ;

    @SerializedName("unshow")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777290UUi)) {
            return false;
        }
        C777290UUi c777290UUi = (C777290UUi) obj;
        return Intrinsics.areEqual(this.LIZ, c777290UUi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c777290UUi.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportTopTabsBody(show=");
        sb.append(this.LIZ);
        sb.append(", unshow=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C777290UUi() {
        this(null, null);
    }

    public C777290UUi(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
