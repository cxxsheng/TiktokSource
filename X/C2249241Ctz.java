package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ctz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249241Ctz {

    @SerializedName("task_id")
    public final String LIZ;

    @SerializedName("task_token")
    public final String LIZIZ;

    @SerializedName("task_group")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2249241Ctz)) {
            return false;
        }
        C2249241Ctz c2249241Ctz = (C2249241Ctz) obj;
        return Intrinsics.areEqual(this.LIZ, c2249241Ctz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2249241Ctz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2249241Ctz.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C2249241Ctz() {
        this(null, null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("taskId=");
        sb.append(this.LIZ);
        sb.append(", taskToken=");
        sb.append(this.LIZIZ);
        sb.append(", taskGroup=");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C2249241Ctz(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
