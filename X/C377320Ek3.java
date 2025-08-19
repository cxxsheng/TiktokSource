package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* renamed from: X.0Ek3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377320Ek3 {

    @SerializedName("is_report_disable")
    public boolean LIZ;

    @SerializedName("get_row_size")
    public int LIZIZ = CameraPositionSearchWaitTime.DEFAULT;

    @SerializedName("report_interval")
    public long LIZJ = 600;

    @SerializedName("need_migrate_data")
    public boolean LIZLLL = true;

    @SerializedName("check_resp_uid")
    public boolean LJ = true;

    public final boolean LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public final void LJFF(boolean z) {
        this.LJ = z;
    }

    public final void LJI(int i) {
        this.LIZIZ = i;
    }

    public final void LJII(boolean z) {
        this.LIZLLL = z;
    }

    public final void LJIIIIZZ(boolean z) {
        this.LIZ = z;
    }

    public final void LJIIIZ(long j) {
        this.LIZJ = j;
    }
}
