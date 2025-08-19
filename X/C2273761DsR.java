package X;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.scene.Scene;

/* renamed from: X.1DsR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2273761DsR {
    public final Activity LIZ;
    public final Class<? extends Scene> LIZIZ;
    public boolean LJFF;
    public InterfaceC709770Rm0 LJI;
    public boolean LIZJ = true;
    public boolean LIZLLL = true;
    public int LJ = R.id.content;
    public String LJII = "LifeCycleFragment";
    public boolean LJIIIIZZ = true;

    public final InterfaceC703110RbG LIZ() {
        C2274671Dtu c2274671Dtu = new C2274671Dtu(this.LIZIZ, (Bundle) null);
        c2274671Dtu.LIZJ = this.LIZJ;
        c2274671Dtu.LIZLLL = this.LIZLLL;
        c2274671Dtu.LJ = 0;
        c2274671Dtu.LJII = 0.0f;
        c2274671Dtu.LJI = false;
        c2274671Dtu.LJFF = false;
        return C2273651DsG.LIZIZ(this.LIZ, this.LJ, c2274671Dtu, this.LJI, this.LJFF, this.LJII, this.LJIIIIZZ);
    }

    public C2273761DsR(Activity activity, Class cls) {
        C2273811DsW.LJI(activity, "Activity can't be null");
        this.LIZ = activity;
        this.LIZIZ = cls;
    }
}
