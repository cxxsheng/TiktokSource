package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uoq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C787970Uoq {

    @SerializedName("names")
    public final String[] LIZ;

    @SerializedName("schemas")
    public final String[] LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C787970Uoq)) {
            return false;
        }
        C787970Uoq c787970Uoq = (C787970Uoq) obj;
        return Intrinsics.areEqual(this.LIZ, c787970Uoq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c787970Uoq.LIZIZ);
    }

    public final int hashCode() {
        String[] strArr = this.LIZ;
        int iHashCode = (strArr == null ? 0 : Arrays.hashCode(strArr)) * 31;
        String[] strArr2 = this.LIZIZ;
        return iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OptStrategyEntity(names=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", schemas=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String[] LIZ() {
        return this.LIZ;
    }

    public final String[] LIZIZ() {
        return this.LIZIZ;
    }

    public C787970Uoq() {
        this(null, null);
    }

    public C787970Uoq(String[] strArr, String[] strArr2) {
        this.LIZ = strArr;
        this.LIZIZ = strArr2;
    }
}
