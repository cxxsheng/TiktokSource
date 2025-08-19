package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320070CZu {

    @SerializedName("width")
    public final int LIZ;

    @SerializedName("height")
    public final int LIZIZ;

    @SerializedName("url")
    public final String LIZJ;

    @SerializedName("backupURL")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C320070CZu)) {
            return false;
        }
        C320070CZu c320070CZu = (C320070CZu) obj;
        return this.LIZ == c320070CZu.LIZ && this.LIZIZ == c320070CZu.LIZIZ && Intrinsics.areEqual(this.LIZJ, c320070CZu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c320070CZu.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MermaidImageInfo(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", url=");
        sb.append(this.LIZJ);
        sb.append(", backupURL=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public C320070CZu() {
        this(-1, -1, null, null);
    }

    public C320070CZu(int i, int i2, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
