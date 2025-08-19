package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784110Uic {

    @SerializedName("not_use_aweme_field")
    public boolean LIZ;

    @SerializedName("black_list")
    public List<Integer> LIZIZ;

    @SerializedName("template_button_ab_exemp_list")
    public final List<String> LIZJ;

    @SerializedName("template_button_rec_exemp_list")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C784110Uic)) {
            return false;
        }
        C784110Uic c784110Uic = (C784110Uic) obj;
        return this.LIZ == c784110Uic.LIZ && Intrinsics.areEqual(this.LIZIZ, c784110Uic.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c784110Uic.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c784110Uic.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<Integer> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LIZLLL;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(notUseAwemeField=");
        sb.append(this.LIZ);
        sb.append(", blackList=");
        sb.append(this.LIZIZ);
        sb.append(", templateBtnABExempList=");
        sb.append(this.LIZJ);
        sb.append(", templateBtnRecExempList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }

    public C784110Uic() {
        this(false, CollectionsKt__CollectionsJVMKt.listOf(38), null, null);
    }

    public C784110Uic(boolean z, List<Integer> list, List<String> list2, List<String> list3) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = list3;
    }
}
