package X;

import com.bytedance.ies.abmock.ABManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.mate.apply.MateApplyStatusEnum;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Emi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378970Emi implements InterfaceC391130FFc {

    @SerializedName("mate_apply_id")
    public String LIZ;

    @SerializedName("user")
    public User LIZIZ;

    @SerializedName("create_time")
    public long LIZJ;

    @SerializedName("messages")
    public List<C376280EiN> LIZLLL;

    @SerializedName("default_message")
    public String LJFF;

    @SerializedName("hey_status")
    public int LJI;
    public transient boolean LJII;

    @SerializedName("status")
    public int LJ = MateApplyStatusEnum.MATE_APPLY_DEFAULT.getValue();
    public final boolean LJIIIIZZ = true;

    public final void LJIIJ() {
        this.LJI = 1;
    }

    @Override // X.InterfaceC391130FFc
    public final boolean LIZJ() {
        return this.LJIIIIZZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final List<C376280EiN> LJI() {
        return this.LIZLLL;
    }

    public final int LJII() {
        return this.LJ;
    }

    public final User LJIIIIZZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC391130FFc
    public final String getId() {
        return this.LIZ;
    }

    public final boolean LJIIIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "enable_mate_apply_say_hello", 31744, false) && this.LJI == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i;
        String str = this.LIZ;
        int iHashCode4 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = iHashCode * 31;
        User user = this.LIZIZ;
        if (user != null) {
            iHashCode2 = user.hashCode();
        } else {
            iHashCode2 = 0;
        }
        long j = this.LIZJ;
        int i3 = (((i2 + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        List<C376280EiN> list = this.LIZLLL;
        if (list != null) {
            iHashCode3 = list.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i4 = (((i3 + iHashCode3) * 31) + this.LJ) * 31;
        String str2 = this.LJFF;
        if (str2 != null) {
            iHashCode4 = str2.hashCode();
        }
        int i5 = (((i4 + iHashCode4) * 31) + this.LJI) * 31;
        if (this.LJII) {
            i = 1231;
        } else {
            i = 1237;
        }
        return i5 + i;
    }

    public final void LJIIJJI(List<C376280EiN> list) {
        this.LIZLLL = list;
    }

    public final void LJIIL(int i) {
        this.LJ = i;
    }

    @Override // X.InterfaceC391130FFc
    public final boolean LIZIZ(InterfaceC391130FFc other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof C378970Emi;
    }

    @Override // X.InterfaceC391130FFc
    public final boolean LIZ(InterfaceC391130FFc other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof C378970Emi) && Intrinsics.areEqual(other, this)) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C378970Emi.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.mate.apply.MateApplyInfo");
        C378970Emi c378970Emi = (C378970Emi) obj;
        if (Intrinsics.areEqual(this.LIZ, c378970Emi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c378970Emi.LIZIZ) && this.LIZJ == c378970Emi.LIZJ && Intrinsics.areEqual(this.LIZLLL, c378970Emi.LIZLLL) && this.LJ == c378970Emi.LJ && Intrinsics.areEqual(this.LJFF, c378970Emi.LJFF) && this.LJI == c378970Emi.LJI && this.LJII == c378970Emi.LJII) {
            return true;
        }
        return false;
    }
}
