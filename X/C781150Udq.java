package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Udq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781150Udq {

    @SerializedName("enable_timer")
    public final boolean LIZ;

    @SerializedName("first_frame_counter")
    public final int LIZIZ;

    @SerializedName("game_scene_counter")
    public final int LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C781150Udq) {
            return CheckNpe.checkEqual(((C781150Udq) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedDirectPlayCardABConfig:%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C781150Udq() {
        this(false, 40, 40);
    }

    public C781150Udq(boolean z, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
