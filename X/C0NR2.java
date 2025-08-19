package X;

import com.bytedance.android.ec.store.repository.vo.ECTagListDTO;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NR2, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NR2 {

    @SerializedName("select_params")
    public final String LIZ;

    @SerializedName("is_select")
    public Boolean LIZIZ;

    @SerializedName("selected_button")
    public final ECTagListDTO LIZJ;

    @SerializedName("normal_button")
    public final ECTagListDTO LIZLLL;

    @SerializedName("select_type")
    public final Integer LJ;

    @SerializedName("general_data")
    public final Map<String, Object> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NR2)) {
            return false;
        }
        C0NR2 c0nr2 = (C0NR2) obj;
        return Intrinsics.areEqual(this.LIZ, c0nr2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0nr2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0nr2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0nr2.LIZLLL) && Intrinsics.areEqual(this.LJ, c0nr2.LJ) && Intrinsics.areEqual(this.LJFF, c0nr2.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        ECTagListDTO eCTagListDTO = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (eCTagListDTO == null ? 0 : eCTagListDTO.hashCode())) * 31;
        ECTagListDTO eCTagListDTO2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (eCTagListDTO2 == null ? 0 : eCTagListDTO2.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Map<String, Object> map = this.LJFF;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECSelectButton(selectParams=");
        sb.append(this.LIZ);
        sb.append(", isSelect=");
        sb.append(this.LIZIZ);
        sb.append(", selectButton=");
        sb.append(this.LIZJ);
        sb.append(", unSelectButton=");
        sb.append(this.LIZLLL);
        sb.append(", selectType=");
        sb.append(this.LJ);
        sb.append(", generalData=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> LIZ() {
        return this.LJFF;
    }

    public final ECTagListDTO LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final ECTagListDTO LIZLLL() {
        return this.LIZLLL;
    }

    public final Boolean LJ() {
        return this.LIZIZ;
    }

    public C0NR2() {
        this(null, null, null, null, 0, null);
    }

    public final void LJFF(Boolean bool) {
        this.LIZIZ = bool;
    }

    public C0NR2(String str, Boolean bool, ECTagListDTO eCTagListDTO, ECTagListDTO eCTagListDTO2, Integer num, Map<String, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = bool;
        this.LIZJ = eCTagListDTO;
        this.LIZLLL = eCTagListDTO2;
        this.LJ = num;
        this.LJFF = map;
    }
}
