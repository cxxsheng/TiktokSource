package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VNE, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VNE {

    @SerializedName("message")
    public final String LIZ;

    @SerializedName("data")
    public final C0VND LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VNE)) {
            return false;
        }
        C0VNE c0vne = (C0VNE) obj;
        return Intrinsics.areEqual(this.LIZ, c0vne.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vne.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C0VND c0vnd = this.LIZIZ;
        return iHashCode + (c0vnd != null ? c0vnd.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TwoStepApiResponse(message=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0VND LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C0VNE() {
        this(null, null);
    }

    public C0VNE(String str, C0VND c0vnd) {
        this.LIZ = str;
        this.LIZIZ = c0vnd;
    }
}
