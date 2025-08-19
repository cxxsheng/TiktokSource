package X;

import android.R;
import com.google.gson.annotations.SerializedName;
import com.ss.android.excitingvideo.utils.GsonUtilKt;

/* renamed from: X.18rD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21456018rD {
    public static final C21456018rD LJ = new C21456018rD(0, 0, 0, 0);

    @SerializedName("start_enter_anim")
    public final int LIZ;

    @SerializedName("start_exit_anim")
    public final int LIZIZ;

    @SerializedName("finish_enter_anim")
    public final int LIZJ;

    @SerializedName("finish_exit_anim")
    public final int LIZLLL;

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C21456018rD() {
        this(0, 0, 0, 0);
    }

    public final String toString() {
        String jsonString = GsonUtilKt.toJsonString(this);
        if (jsonString == null) {
            return "{}";
        }
        return jsonString;
    }

    static {
        new C21456018rD(R.anim.fade_in, R.anim.fade_out, R.anim.fade_in, R.anim.fade_out);
        new C21456018rD(0, 0, 0, 0);
    }

    public final boolean LJ() {
        if (this.LIZ != 0 && this.LIZIZ != 0 && this.LIZJ != 0 && this.LIZLLL != 0) {
            return true;
        }
        return false;
    }

    public C21456018rD(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
