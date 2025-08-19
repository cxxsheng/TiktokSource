package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cSS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016810cSS {

    @SerializedName("tab_id")
    public final String LIZ;

    @SerializedName("type")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1016810cSS)) {
            return false;
        }
        C1016810cSS c1016810cSS = (C1016810cSS) obj;
        return Intrinsics.areEqual(this.LIZ, c1016810cSS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1016810cSS.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplaceInfo(tabId=");
        sb.append(this.LIZ);
        sb.append(", replaceType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1016810cSS() {
        this(null, null);
    }

    public C1016810cSS(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
