package X;

import android.R;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.18rC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21455918rC {
    public static final C21455918rC LJ;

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

    public C21455918rC() {
        this(0, 0, 0, 0);
    }

    static {
        new C21455918rC(0, 0, 0, 0);
        LJ = new C21455918rC(R.anim.fade_in, R.anim.fade_out, R.anim.fade_in, R.anim.fade_out);
        new C21455918rC(0, 0, 0, 0);
    }

    public final boolean LJ() {
        if (this.LIZ != 0 && this.LIZIZ != 0 && this.LIZJ != 0 && this.LIZLLL != 0) {
            return true;
        }
        return false;
    }

    public C21455918rC(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
