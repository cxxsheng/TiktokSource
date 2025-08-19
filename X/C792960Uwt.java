package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Uwt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C792960Uwt {

    @SerializedName("fake_enable")
    public final boolean LIZ;

    @SerializedName("fake_days")
    public final int LIZIZ;

    @SerializedName("data_use_enable")
    public final boolean LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C792960Uwt) {
            return CheckNpe.checkEqual(((C792960Uwt) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConsecutiveChatFakeControl$FakeConfig:%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public C792960Uwt() {
        this(false, 2, false);
    }

    public C792960Uwt(boolean z, int i, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
    }
}
