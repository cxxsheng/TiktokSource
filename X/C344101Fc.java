package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Fc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C344101Fc {

    @SerializedName("mutual_friend_notice_enabled")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C344101Fc) {
            return CheckNpe.checkEqual(((C344101Fc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NoticeSettings:%s", LIZ());
    }

    public C344101Fc(int i) {
        this.LIZ = i;
    }
}
