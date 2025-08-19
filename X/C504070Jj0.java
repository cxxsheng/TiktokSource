package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jj0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504070Jj0 {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("2x")
    public final String LIZIZ;

    @SerializedName("3x")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C504070Jj0)) {
            return false;
        }
        C504070Jj0 c504070Jj0 = (C504070Jj0) obj;
        return Intrinsics.areEqual(this.LIZ, c504070Jj0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c504070Jj0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c504070Jj0.LIZJ);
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
        sb.append("ConfigContent(text=");
        sb.append(this.LIZ);
        sb.append(", x2=");
        sb.append(this.LIZIZ);
        sb.append(", x3=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C504070Jj0(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
