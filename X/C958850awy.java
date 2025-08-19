package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0awy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958850awy {

    @SerializedName("outer_push_report_able")
    public boolean LIZ;

    @SerializedName("outer_push_report_setting_able")
    public boolean LIZIZ;

    @SerializedName("mutual_send_message_count")
    public int LIZJ;

    @SerializedName("outer_push_report_interval")
    public int LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958850awy) {
            return CheckNpe.checkEqual(((C958850awy) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TypingPushConfig:%s,%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public C958850awy() {
        this(false, false, 9, 3);
    }

    public C958850awy(boolean z, boolean z2, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
