package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cvY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034850cvY {

    @SerializedName("token_keyword_source")
    public final String LIZ;

    @SerializedName("token_keyword_type")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1034850cvY)) {
            return false;
        }
        C1034850cvY c1034850cvY = (C1034850cvY) obj;
        return Intrinsics.areEqual(this.LIZ, c1034850cvY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1034850cvY.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareRiskKeyword(tokenKeywordSource=");
        sb.append(this.LIZ);
        sb.append(", tokenKeywordType=");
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

    public C1034850cvY() {
        this(null, null);
    }

    public C1034850cvY(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
