package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bUj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979780bUj {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("affect_time")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C979780bUj) {
            return CheckNpe.checkEqual(((C979780bUj) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyC2RefreshPlayController$RefreshPlayConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C979780bUj() {
        this(true, UserPublishActiveness.INVALID_VALUE);
    }

    public C979780bUj(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
