package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zw2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919270zw2 {

    @SerializedName("exit_day")
    public final int LIZ;

    @SerializedName("show_time_interval")
    public final float LIZIZ;

    @SerializedName("max_show_time")
    public final int LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919270zw2) {
            return CheckNpe.checkEqual(((C1919270zw2) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMContinuesChatPushGuideSettingConfig:%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final float LIZLLL() {
        return this.LIZIZ;
    }

    public C1919270zw2() {
        this(30, 24.0f, 3);
    }

    public C1919270zw2(int i, float f, int i2) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = i2;
    }
}
