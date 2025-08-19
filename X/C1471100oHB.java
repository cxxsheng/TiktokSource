package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oHB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471100oHB {

    @SerializedName("appId")
    public final String LIZ;

    @SerializedName("appName")
    public final String LIZIZ;

    @SerializedName("iconURI")
    public final String LIZJ;

    @SerializedName("entryPagePath")
    public final String LIZLLL;

    @SerializedName("cardInfo")
    public final List<C1471040oH5> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1471100oHB)) {
            return false;
        }
        C1471100oHB c1471100oHB = (C1471100oHB) obj;
        return Intrinsics.areEqual(this.LIZ, c1471100oHB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1471100oHB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1471100oHB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1471100oHB.LIZLLL) && Intrinsics.areEqual(this.LJ, c1471100oHB.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<C1471040oH5> list = this.LJ;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoryShelfInfo(appId=");
        sb.append(this.LIZ);
        sb.append(", appName=");
        sb.append(this.LIZIZ);
        sb.append(", iconURI=");
        sb.append(this.LIZJ);
        sb.append(", entryPagePath=");
        sb.append(this.LIZLLL);
        sb.append(", cardInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C1471040oH5> LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public C1471100oHB() {
        this(null, null, null, null, null);
    }

    public C1471100oHB(String str, String str2, String str3, String str4, List<C1471040oH5> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = list;
    }
}
