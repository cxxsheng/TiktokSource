package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yLu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1858430yLu {

    @SerializedName("ext_key")
    public String LIZ;

    @SerializedName("ext_val")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1858430yLu)) {
            return false;
        }
        C1858430yLu c1858430yLu = (C1858430yLu) obj;
        return Intrinsics.areEqual(this.LIZ, c1858430yLu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1858430yLu.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpsertBizExt(extKey=");
        sb.append(this.LIZ);
        sb.append(", extValue=");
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

    public C1858430yLu() {
        this(null, null);
    }

    public C1858430yLu(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
