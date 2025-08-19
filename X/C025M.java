package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.025M, reason: invalid class name */
/* loaded from: classes.dex */
public final class C025M {

    @SerializedName("gd_label_list")
    public final List<String> LIZ;

    @SerializedName("max_request_number")
    public final int LIZIZ;

    public C025M() {
        this(null, 0, 3, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C025M)) {
            return false;
        }
        C025M c025m = (C025M) obj;
        return Intrinsics.areEqual(this.LIZ, c025m.LIZ) && this.LIZIZ == c025m.LIZIZ;
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeeplinkRequestGdLabelConfig(gdLabelList=");
        sb.append(this.LIZ);
        sb.append(", maxRequestNum=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C025M(List<String> list, int i) {
        this.LIZ = list;
        this.LIZIZ = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C025M(List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            C025L.LIZ.getClass();
            list = C025L.LIZIZ;
        }
        this(list, (i2 & 2) != 0 ? 8 : i);
    }
}
