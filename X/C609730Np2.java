package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Np2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609730Np2 {

    @SerializedName("impression_words")
    public final List<C609830NpC> LIZ;

    @SerializedName("detail_url")
    public final String LIZIZ;

    @SerializedName("fans_info")
    public final C609860NpF LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C609730Np2)) {
            return false;
        }
        C609730Np2 c609730Np2 = (C609730Np2) obj;
        return Intrinsics.areEqual(this.LIZ, c609730Np2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c609730Np2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c609730Np2.LIZJ);
    }

    public final int hashCode() {
        List<C609830NpC> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C609860NpF c609860NpF = this.LIZJ;
        return iHashCode2 + (c609860NpF != null ? c609860NpF.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowHeaderEveryoneTalkDTO(impressionWords=");
        sb.append(this.LIZ);
        sb.append(", windowDetailUrl=");
        sb.append(this.LIZIZ);
        sb.append(", fansInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C609860NpF LIZ() {
        return this.LIZJ;
    }

    public final List<C609830NpC> LIZIZ() {
        return this.LIZ;
    }

    public C609730Np2() {
        this(null, null, null);
    }

    public C609730Np2(List<C609830NpC> list, String str, C609860NpF c609860NpF) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = c609860NpF;
    }
}
