package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104970eke {

    @SerializedName("task_id")
    public final String LIZ;

    @SerializedName("token")
    public final String LIZIZ;

    @SerializedName("extra_param")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104970eke)) {
            return false;
        }
        C1104970eke c1104970eke = (C1104970eke) obj;
        return Intrinsics.areEqual(this.LIZ, c1104970eke.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1104970eke.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1104970eke.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageView(taskId=");
        sb.append(this.LIZ);
        sb.append(", token=");
        sb.append(this.LIZIZ);
        sb.append(", extraParam=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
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

    public C1104970eke() {
        this(null, null, null);
    }

    public C1104970eke(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
