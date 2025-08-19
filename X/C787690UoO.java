package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UoO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C787690UoO {

    @SerializedName("Enabled")
    public final boolean LIZ;

    @SerializedName("DetectDelay")
    public final long LIZIZ;

    @SerializedName("DisabledCaseIds")
    public final String[] LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C787690UoO)) {
            return false;
        }
        C787690UoO c787690UoO = (C787690UoO) obj;
        return this.LIZ == c787690UoO.LIZ && this.LIZIZ == c787690UoO.LIZIZ && Intrinsics.areEqual(this.LIZJ, c787690UoO.LIZJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final int hashCode() {
        boolean z = this.LIZ;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        long j = this.LIZIZ;
        int i = ((r0 * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String[] strArr = this.LIZJ;
        return i + (strArr != null ? Arrays.hashCode(strArr) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomAnchorConfig(enabled=");
        sb.append(this.LIZ);
        sb.append(", detectDelay=");
        sb.append(this.LIZIZ);
        sb.append(", disabledCaseId=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final String[] LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C787690UoO() {
        this(true, 2000L, new String[0]);
    }

    public C787690UoO(boolean z, long j, String[] strArr) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = strArr;
    }
}
