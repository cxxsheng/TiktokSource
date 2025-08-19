package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414040G5f {

    @SerializedName("index")
    public final int LIZ;

    @SerializedName("icon_type")
    public final String LIZIZ;

    @SerializedName("icon_key")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C414040G5f)) {
            return false;
        }
        C414040G5f c414040G5f = (C414040G5f) obj;
        return this.LIZ == c414040G5f.LIZ && Intrinsics.areEqual(this.LIZIZ, c414040G5f.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c414040G5f.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiScoreIconStruct(index=");
        sb.append(this.LIZ);
        sb.append(", iconType=");
        sb.append(this.LIZIZ);
        sb.append(", iconKey=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C414040G5f() {
        this(0, null, null);
    }

    public C414040G5f(int i, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
