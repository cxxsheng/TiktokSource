package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01i9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C449001i9 {

    @SerializedName("app_exit_prob")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C449001i9) {
            return CheckNpe.checkEqual(((C449001i9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedRewardVideoApi$FeedRewardVideoFetchRequestData:%s", LIZ());
    }

    public C449001i9() {
        this(0);
    }

    public C449001i9(int i) {
        this.LIZ = i;
    }
}
