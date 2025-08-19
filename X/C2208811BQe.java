package X;

import android.content.Context;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;

/* renamed from: X.1BQe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208811BQe {
    public CharSequence LIZ;
    public CharSequence LIZLLL;
    public boolean LJFF;
    public int LJI;
    public final Context LJIIJ;
    public final int LJIIJJI = R.style.__res_0x7f120cca;
    public boolean LIZIZ = true;
    public int LIZJ = 17;
    public int LJ = 17;
    public final ArrayList<C2208821BQf> LJII = new ArrayList<>(4);
    public final boolean LJIIIIZZ = true;
    public final float LJIIIZ = 0.54f;

    public final void LIZJ(int i) {
        if (i != 0) {
            this.LIZ = this.LJIIJ.getString(i);
            this.LIZIZ = true;
            this.LIZJ = 17;
        }
    }

    public C2208811BQe(Context context, int i) {
        this.LJIIJ = context;
    }

    public final void LIZ(int i, int i2, DialogInterface.OnClickListener onClickListener) {
        String string = this.LJIIJ.getString(i2);
        if (-1 <= this.LJII.size() - 1) {
            C2208821BQf c2208821BQf = new C2208821BQf();
            c2208821BQf.LIZ = i;
            c2208821BQf.LIZIZ = string;
            c2208821BQf.LIZJ = onClickListener;
            this.LJII.add(c2208821BQf);
            return;
        }
        throw new IndexOutOfBoundsException(String.valueOf(-1));
    }

    public static void LIZIZ(int i, int i2, int i3, C2208811BQe c2208811BQe) {
        if ((i3 & 2) != 0) {
            i2 = 17;
        }
        if (i != 0) {
            c2208811BQe.LIZLLL = c2208811BQe.LJIIJ.getString(i);
            c2208811BQe.LJ = i2;
            c2208811BQe.LJFF = false;
            return;
        }
        c2208811BQe.getClass();
    }
}
