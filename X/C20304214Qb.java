package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14Qb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20304214Qb {

    @SerializedName("click_req_auth_interval")
    public final long LIZ;

    @SerializedName("is_new_mob")
    public final boolean LIZIZ;

    @SerializedName("auto_scroll_to_btm")
    public final boolean LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20304214Qb) {
            return CheckNpe.checkEqual(((C20304214Qb) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImUrlParseToVideoSetting$ImUrlParseToVideoSettingConfig:%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public C20304214Qb() {
        this(360L, true, true);
    }

    public C20304214Qb(long j, boolean z, boolean z2) {
        this.LIZ = j;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
