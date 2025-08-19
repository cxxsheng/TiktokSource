package X;

import com.google.gson.annotations.SerializedName;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0w5C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1771190w5C {

    @SerializedName("camera_default_facing_front")
    public boolean LIZLLL;

    @SerializedName("draft_expired_minutes")
    public long LIZ = TimeUnit.DAYS.toMinutes(1);

    @SerializedName("draft_max_count")
    public int LIZIZ = 15;

    @SerializedName("camera_default_back_zoom")
    public float LIZJ = 2.0f;

    @SerializedName("beauty_default_open")
    public boolean LJ = true;

    @SerializedName("remember_camera_beauty")
    public boolean LJFF = true;

    @SerializedName("remember_camera_facing")
    public boolean LJI = true;

    public final boolean LIZ() {
        return this.LJ;
    }

    public final float LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LJFF;
    }

    public final boolean LJI() {
        return this.LJI;
    }
}
