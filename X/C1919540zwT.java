package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zwT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919540zwT {

    @SerializedName("enable_vibrate_in_chat_room")
    public final int LIZ;

    @SerializedName("vibrate_duration")
    public final int LIZIZ;

    @SerializedName("vibrate_interval")
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919540zwT) {
            return CheckNpe.checkEqual(((C1919540zwT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImVibrateSettingConfig:%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C1919540zwT() {
        this(1, CameraPositionSearchWaitTime.DEFAULT, 1000);
    }

    public C1919540zwT(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
