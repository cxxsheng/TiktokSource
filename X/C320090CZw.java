package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320090CZw {

    @SerializedName("desc")
    public final String LIZ;

    @SerializedName("url")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C320090CZw)) {
            return false;
        }
        C320090CZw c320090CZw = (C320090CZw) obj;
        return Intrinsics.areEqual(this.LIZ, c320090CZw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c320090CZw.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECShopInnerFlowVideoBuyButton(desc=");
        sb.append(this.LIZ);
        sb.append(", url=");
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

    public C320090CZw() {
        this("", "");
    }

    public C320090CZw(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
