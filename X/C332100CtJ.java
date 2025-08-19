package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CtJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332100CtJ {
    public static final /* synthetic */ int LJI = 0;

    @SerializedName("url")
    public final String LIZ;
    public final String LIZIZ;

    @SerializedName("init_data")
    public final Map<String, Object> LIZJ;

    @SerializedName("log_data")
    public final Map<String, Object> LIZLLL;

    @SerializedName("extra_data")
    public final Map<String, Object> LJ;

    @SerializedName("btm_fields")
    public final C330710Cr4 LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C332100CtJ)) {
            return false;
        }
        C332100CtJ c332100CtJ = (C332100CtJ) obj;
        return Intrinsics.areEqual(this.LIZ, c332100CtJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c332100CtJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c332100CtJ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c332100CtJ.LIZLLL) && Intrinsics.areEqual(this.LJ, c332100CtJ.LJ) && Intrinsics.areEqual(this.LJFF, c332100CtJ.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Object> map = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Object> map3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (map3 == null ? 0 : map3.hashCode())) * 31;
        C330710Cr4 c330710Cr4 = this.LJFF;
        return iHashCode5 + (c330710Cr4 != null ? c330710Cr4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HybridDialogParam(url=");
        sb.append(this.LIZ);
        sb.append(", settingsKey=");
        sb.append(this.LIZIZ);
        sb.append(", initData=");
        sb.append(this.LIZJ);
        sb.append(", logData=");
        sb.append(this.LIZLLL);
        sb.append(", extraData=");
        sb.append(this.LJ);
        sb.append(", btmFields=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C330710Cr4 LIZ() {
        return this.LJFF;
    }

    public final Map<String, Object> LIZIZ() {
        return this.LJ;
    }

    public final Map<String, Object> LIZJ() {
        return this.LIZJ;
    }

    public final Map<String, Object> LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C332100CtJ() {
        this(null, null, null, null, null, null);
    }

    public C332100CtJ(String str, String str2, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3, C330710Cr4 c330710Cr4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = map;
        this.LIZLLL = map2;
        this.LJ = map3;
        this.LJFF = c330710Cr4;
    }
}
