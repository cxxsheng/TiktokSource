package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.12On, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19790612On {

    @SerializedName("show_install_notification_on_download_success")
    public boolean LIZ;

    @SerializedName("resume_downloading_task_max_hours")
    public float LIZIZ;

    @SerializedName("resume_downloading_task_auto_install_max_hours")
    public float LIZJ;

    @SerializedName("resume_uninstall_task_max_count")
    public int LIZLLL;

    @SerializedName("resume_uninstall_task_max_hours")
    public float LJ = 24.0f;

    @SerializedName("notification_background_opt")
    public boolean LJFF;

    @SerializedName("notification_icon_opt")
    public boolean LJI;

    public final boolean LIZ() {
        return this.LJFF;
    }

    public final boolean LIZIZ() {
        return this.LJI;
    }

    public final float LIZJ() {
        return this.LIZJ;
    }

    public final float LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final float LJFF() {
        return this.LJ;
    }

    public final boolean LJI() {
        return this.LIZ;
    }
}
