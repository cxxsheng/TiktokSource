package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A8S, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A8S {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("url")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0A8S)) {
            return false;
        }
        C0A8S c0a8s = (C0A8S) obj;
        return Intrinsics.areEqual(this.LIZ, c0a8s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0a8s.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PurchaseQualificationVO(text=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0A8S() {
        this(null, null);
    }

    public C0A8S(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
