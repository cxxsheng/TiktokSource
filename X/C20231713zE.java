package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13zE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20231713zE {

    @SerializedName("force_insert_tag")
    public final String LIZ;

    @SerializedName("force_insert_reason")
    public final String LIZIZ;

    @SerializedName("module_type")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20231713zE)) {
            return false;
        }
        C20231713zE c20231713zE = (C20231713zE) obj;
        return Intrinsics.areEqual(this.LIZ, c20231713zE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20231713zE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20231713zE.LIZJ);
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
        sb.append("MiniAppOrderInfoLogExtraData(forceInsertTag=");
        sb.append(this.LIZ);
        sb.append(", forceInsertReason=");
        sb.append(this.LIZIZ);
        sb.append(", moduleType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C20231713zE() {
        this(null, null, null);
    }

    public C20231713zE(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
