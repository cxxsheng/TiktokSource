package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wgf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C833860Wgf {

    @SerializedName("app_list_system")
    public final int LIZ;

    @SerializedName("package_info_system")
    public final int LIZIZ;

    @SerializedName("filter_packages")
    public final List<String> LIZJ;

    @SerializedName("ug_collect")
    public final int LIZLLL;

    @SerializedName("sec_collect")
    public final int LJ;

    @SerializedName("white_tokens")
    public final List<String> LJFF;

    @SerializedName("black_tokens")
    public final List<String> LJI;

    @SerializedName("mark")
    public final String LJII;

    @SerializedName("ad_index")
    public final int LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C833860Wgf)) {
            return false;
        }
        C833860Wgf c833860Wgf = (C833860Wgf) obj;
        return this.LIZ == c833860Wgf.LIZ && this.LIZIZ == c833860Wgf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c833860Wgf.LIZJ) && this.LIZLLL == c833860Wgf.LIZLLL && this.LJ == c833860Wgf.LJ && Intrinsics.areEqual(this.LJFF, c833860Wgf.LJFF) && Intrinsics.areEqual(this.LJI, c833860Wgf.LJI) && Intrinsics.areEqual(this.LJII, c833860Wgf.LJII) && this.LJIIIIZZ == c833860Wgf.LJIIIIZZ;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        List<String> list = this.LIZJ;
        int iHashCode = (((((i + (list == null ? 0 : list.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        List<String> list2 = this.LJFF;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LJI;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str = this.LJII;
        return ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppListSetting(appListSystem=");
        sb.append(this.LIZ);
        sb.append(", packageInfoSystem=");
        sb.append(this.LIZIZ);
        sb.append(", filterPackages=");
        sb.append(this.LIZJ);
        sb.append(", ugCollect=");
        sb.append(this.LIZLLL);
        sb.append(", secCollect=");
        sb.append(this.LJ);
        sb.append(", whiteTokens=");
        sb.append(this.LJFF);
        sb.append(", blackTokens=");
        sb.append(this.LJI);
        sb.append(", mark=");
        sb.append(this.LJII);
        sb.append(", adIndex=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJIIIIZZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LJI;
    }

    public final List<String> LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LJII;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public final int LJI() {
        return this.LJ;
    }

    public final int LJII() {
        return this.LIZLLL;
    }

    public final List<String> LJIIIIZZ() {
        return this.LJFF;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C833860Wgf() {
        this(2, 1, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.tencent.mobileqq", "com.tencent.mm"}), 4, 3, CollectionsKt__CollectionsJVMKt.listOf("X"), CollectionsKt__CollectionsKt.emptyList(), "", -1);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
    }

    public C833860Wgf(int i, int i2, List<String> list, int i3, int i4, List<String> list2, List<String> list3, String str, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = list;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = list2;
        this.LJI = list3;
        this.LJII = str;
        this.LJIIIIZZ = i5;
    }
}
