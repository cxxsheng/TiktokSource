package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Vo9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813020Vo9 implements InterfaceC404840FnL {

    @SerializedName("ticket")
    public final String LIZ;

    @SerializedName("ts_sign")
    public final String LIZIZ;

    @SerializedName("client_cert")
    public final String LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C813020Vo9) {
            return CheckNpe.checkEqual(((C813020Vo9) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ServerDataV1:%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C813020Vo9(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
