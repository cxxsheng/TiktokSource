package X;

import android.view.View;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C1L, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0C1L {
    public final InterfaceC310990C0w LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public int LJ;

    public void LIZ(HSImageView icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
    }

    public int LIZIZ() {
        return 0;
    }

    public Object LIZJ() {
        return null;
    }

    public abstract int LIZLLL();

    public String LJ() {
        return "";
    }

    public boolean LJIIIIZZ() {
        return false;
    }

    public abstract String LJIIIZ();

    public abstract void LJIIJ(View view);

    public boolean LJIIJJI() {
        return false;
    }

    public String LJFF() {
        return this.LIZIZ;
    }

    public int LJI() {
        return this.LIZJ;
    }

    public int LJII() {
        return this.LIZLLL;
    }

    public C0C1L(InterfaceC310990C0w action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = action;
        this.LIZIZ = "";
        this.LIZJ = -1;
        this.LIZLLL = R.drawable.__res_0x7f086562;
        this.LJ = C1621630sBy.LJ(R.color.__res_0x7f061d41);
    }
}
