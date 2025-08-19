package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01RF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01RF {

    @SerializedName("max_count")
    public final int LIZ;

    @SerializedName("threshold")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01RF) {
            return CheckNpe.checkEqual(((C01RF) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GcConfigData:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C01RF() {
        this(UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE);
    }

    public C01RF(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
