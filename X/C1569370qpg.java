package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qpg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569370qpg {
    public static final /* synthetic */ int LJI = 0;

    @SerializedName("render_type")
    public final String LIZ;

    @SerializedName("is_support_native_animation")
    public final boolean LIZIZ;

    @SerializedName("animation_type")
    public final String LIZJ;

    @SerializedName("gecko_channel")
    public final List<String> LIZLLL;

    @SerializedName("siteType")
    public final String LJ;

    @SerializedName("lynx_scheme")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1569370qpg)) {
            return false;
        }
        C1569370qpg c1569370qpg = (C1569370qpg) obj;
        return Intrinsics.areEqual(this.LIZ, c1569370qpg.LIZ) && this.LIZIZ == c1569370qpg.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1569370qpg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1569370qpg.LIZLLL) && Intrinsics.areEqual(this.LJ, c1569370qpg.LJ) && Intrinsics.areEqual(this.LJFF, c1569370qpg.LJFF);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z = this.LIZIZ;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NativeSiteConfig(renderType=");
        sb.append((Object) this.LIZ);
        sb.append(", isSupportNativeAnimation=");
        sb.append(this.LIZIZ);
        sb.append(", animationType=");
        sb.append((Object) this.LIZJ);
        sb.append(", geckoChannel=");
        sb.append(this.LIZLLL);
        sb.append(", siteType=");
        sb.append((Object) this.LJ);
        sb.append(", lynxScheme=");
        sb.append((Object) this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public C1569370qpg() {
        this(null, false, null, null, null, null);
    }

    public C1569370qpg(String str, boolean z, String str2, List<String> list, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = str2;
        this.LIZLLL = list;
        this.LJ = str3;
        this.LJFF = str4;
    }
}
