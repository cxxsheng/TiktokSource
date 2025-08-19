package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vXO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750230vXO {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("link")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1750230vXO)) {
            return false;
        }
        C1750230vXO c1750230vXO = (C1750230vXO) obj;
        return Intrinsics.areEqual(this.LIZ, c1750230vXO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1750230vXO.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BarButton(text=");
        sb.append(this.LIZ);
        sb.append(", link=");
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

    public C1750230vXO() {
        this(null, null);
    }

    public C1750230vXO(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
