package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cSR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016800cSR {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("color")
    public final String LIZIZ;

    @SerializedName("replace")
    public final C1016810cSS LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1016800cSR)) {
            return false;
        }
        C1016800cSR c1016800cSR = (C1016800cSR) obj;
        return Intrinsics.areEqual(this.LIZ, c1016800cSR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1016800cSR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1016800cSR.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1016810cSS c1016810cSS = this.LIZJ;
        return iHashCode2 + (c1016810cSS != null ? c1016810cSS.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RichTextItem(text=");
        sb.append(this.LIZ);
        sb.append(", color=");
        sb.append(this.LIZIZ);
        sb.append(", replaceInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final C1016810cSS LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1016800cSR() {
        this(null, null, null);
    }

    public C1016800cSR(String str, String str2, C1016810cSS c1016810cSS) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c1016810cSS;
    }
}
