package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07tB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2046207tB {

    @SerializedName(Scene.SCENE_SERVICE)
    public final int LIZ;

    @SerializedName("hide_time_interval")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2046207tB) {
            return CheckNpe.checkEqual(((C2046207tB) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AlertHide$Companion$AlertHideInfoModel:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C2046207tB() {
        this(0, 0);
    }

    public C2046207tB(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
