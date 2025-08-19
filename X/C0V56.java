package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V56, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V56 {

    @SerializedName("dialog_primary_button_text")
    public final String LIZ;

    @SerializedName("dialog_title")
    public final String LIZIZ;

    @SerializedName("page_prefix_text")
    public final String LIZJ;

    @SerializedName("dialog_prefix_text")
    public final String LIZLLL;

    @SerializedName("page_suffix_text")
    public final String LJ;

    @SerializedName("dialog_suffix_text")
    public final String LJFF;

    @SerializedName("configs")
    public final List<C320110CZy> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0V56)) {
            return false;
        }
        C0V56 c0v56 = (C0V56) obj;
        return Intrinsics.areEqual(this.LIZ, c0v56.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0v56.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0v56.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0v56.LIZLLL) && Intrinsics.areEqual(this.LJ, c0v56.LJ) && Intrinsics.areEqual(this.LJFF, c0v56.LJFF) && Intrinsics.areEqual(this.LJI, c0v56.LJI);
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
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<C320110CZy> list = this.LJI;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccountPrivacyPolicyConfig(dialogPrimaryButtonText=");
        sb.append(this.LIZ);
        sb.append(", dialogTitle=");
        sb.append(this.LIZIZ);
        sb.append(", pagePrefixText=");
        sb.append(this.LIZJ);
        sb.append(", dialogPrefixText=");
        sb.append(this.LIZLLL);
        sb.append(", pageSuffixText=");
        sb.append(this.LJ);
        sb.append(", dialogSuffixText=");
        sb.append(this.LJFF);
        sb.append(", configs=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C320110CZy> LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LJ;
    }

    public C0V56() {
        this("同意并绑定", "", "", "", "", "", CollectionsKt__CollectionsKt.emptyList());
    }

    public C0V56(String str, String str2, String str3, String str4, String str5, String str6, List<C320110CZy> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = list;
    }
}
