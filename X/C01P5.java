package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01P5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01P5 {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("status")
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01P5)) {
            return false;
        }
        C01P5 c01p5 = (C01P5) obj;
        return Intrinsics.areEqual(this.LIZ, c01p5.LIZ) && this.LIZIZ == c01p5.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SortSelectStatus(id=");
        sb.append(this.LIZ);
        sb.append(", status=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01P5() {
        this("", 0);
    }

    public C01P5(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
