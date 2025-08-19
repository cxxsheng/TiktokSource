package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bET, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969700bET {

    @SerializedName("code")
    public final Long LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("need_forget_install_channel")
    public final Boolean LIZJ;

    @SerializedName("session")
    public final String LIZLLL;

    @SerializedName("slot_list")
    public final List<C1113050exg> LJ;

    @SerializedName("unique_id")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969700bET)) {
            return false;
        }
        C969700bET c969700bET = (C969700bET) obj;
        return Intrinsics.areEqual(this.LIZ, c969700bET.LIZ) && Intrinsics.areEqual(this.LIZIZ, c969700bET.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c969700bET.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c969700bET.LIZLLL) && Intrinsics.areEqual(this.LJ, c969700bET.LJ) && Intrinsics.areEqual(this.LJFF, c969700bET.LJFF);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C1113050exg> list = this.LJ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcomMobileWidgetResponseV2(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", needForgetInstallChannel=");
        sb.append(this.LIZJ);
        sb.append(", session=");
        sb.append(this.LIZLLL);
        sb.append(", slotList=");
        sb.append(this.LJ);
        sb.append(", uniqueId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final List<C1113050exg> LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public C969700bET() {
        this(-1L, null, null, null, null, null);
    }

    public C969700bET(Long l, String str, Boolean bool, String str2, List<C1113050exg> list, String str3) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = bool;
        this.LIZLLL = str2;
        this.LJ = list;
        this.LJFF = str3;
    }
}
