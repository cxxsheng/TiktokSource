package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ei9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103420ei9 {

    @SerializedName("pendant_id")
    public final String LIZ;

    @SerializedName("task_id")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1103420ei9)) {
            return false;
        }
        C1103420ei9 c1103420ei9 = (C1103420ei9) obj;
        return Intrinsics.areEqual(this.LIZ, c1103420ei9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1103420ei9.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MobData(pendantId=");
        sb.append(this.LIZ);
        sb.append(", taskId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C1103420ei9() {
        this(null, null);
    }

    public C1103420ei9(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
