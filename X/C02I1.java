package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02I1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02I1 {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("label")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02I1)) {
            return false;
        }
        C02I1 c02i1 = (C02I1) obj;
        return Intrinsics.areEqual(this.LIZ, c02i1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c02i1.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoginButton(text=");
        sb.append(this.LIZ);
        sb.append(", label=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C02I1() {
        this("", "");
    }

    public C02I1(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
