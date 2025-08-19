package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12nN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19903412nN {

    @SerializedName(LiveAudienceAvatarConfig.DEFAULT)
    public final int LIZ;

    @SerializedName("story")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19903412nN) {
            return CheckNpe.checkEqual(((C19903412nN) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PermissionTypeDowngradeData:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C19903412nN() {
        this(1, 1);
    }

    public C19903412nN(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
