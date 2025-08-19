package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hWS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211490hWS {

    @SerializedName("biz_key")
    public final String LIZ;

    @SerializedName("page_id")
    public final String LIZIZ;

    @SerializedName("bcm_key")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1211490hWS)) {
            return false;
        }
        C1211490hWS c1211490hWS = (C1211490hWS) obj;
        return Intrinsics.areEqual(this.LIZ, c1211490hWS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1211490hWS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1211490hWS.LIZJ);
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
        sb.append("SearchBcm(bizKey=");
        sb.append(this.LIZ);
        sb.append(", pageId=");
        sb.append(this.LIZIZ);
        sb.append(", bcmKey=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C1211490hWS() {
        this(null, null, null);
    }

    public C1211490hWS(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
