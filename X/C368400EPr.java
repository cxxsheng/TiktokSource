package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0EPr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C368400EPr {

    @SerializedName("reply_id")
    public int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C368400EPr) {
            return CheckNpe.checkEqual(((C368400EPr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KeyWordReplyDeleteRequestBody:%s", LIZ());
    }

    public C368400EPr() {
        this(0);
    }

    public C368400EPr(int i) {
        this.LIZ = i;
    }
}
