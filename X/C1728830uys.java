package X;

import android.view.ViewConfiguration;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1728830uys {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("long_press_time")
    public final long LIZIZ;

    @SerializedName("double_tap_time")
    public final long LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1728830uys) {
            return CheckNpe.checkEqual(((C1728830uys) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMChatLongClickOptConfig:%s,%s,%s", LIZLLL());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C1728830uys() {
        this(true, ViewConfiguration.getLongPressTimeout(), ViewConfiguration.getDoubleTapTimeout());
    }

    public C1728830uys(boolean z, long j, long j2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
