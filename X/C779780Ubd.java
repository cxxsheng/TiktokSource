package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ubd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779780Ubd {

    @SerializedName("enable")
    public final boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C779780Ubd) {
            return CheckNpe.checkEqual(((C779780Ubd) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImChatRoomMultiInstanceSetting$Config:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C779780Ubd() {
        this(false);
    }

    public C779780Ubd(boolean z) {
        this.LIZ = z;
    }
}
