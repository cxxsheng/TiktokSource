package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07qM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2028707qM {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("duration")
    public final float LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2028707qM) {
            return CheckNpe.checkEqual(((C2028707qM) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LivePullStreamDelaySceneConfig:%s,%s", LIZJ());
    }

    public final float LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C2028707qM(int i, float f) {
        this.LIZ = i;
        this.LIZIZ = f;
    }
}
