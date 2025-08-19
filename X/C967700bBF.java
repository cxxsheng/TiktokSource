package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967700bBF {

    @SerializedName("bundle")
    public final String LIZ;

    @SerializedName("channel")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967700bBF)) {
            return false;
        }
        C967700bBF c967700bBF = (C967700bBF) obj;
        return Intrinsics.areEqual(this.LIZ, c967700bBF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c967700bBF.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BulletCache(bundle=");
        sb.append(this.LIZ);
        sb.append(", channel=");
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

    public C967700bBF() {
        this(null, null);
    }

    public C967700bBF(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
