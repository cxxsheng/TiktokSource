package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Objects;

/* renamed from: X.1BT1, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BT1 {

    @SerializedName("adjust")
    public final int LIZ;

    @SerializedName("min")
    public final int LIZIZ;

    @SerializedName("max")
    public final int LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1BT1) {
            return CheckNpe.checkEqual(((C1BT1) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExitBackToastTimeAdjustConfigBean:%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C1BT1() {
        this(0, LivePhotoEditExperiments.DEFAULT, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
    }

    public C1BT1(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
