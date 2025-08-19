package X;

import android.widget.TextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0lQt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1361800lQt {
    public final int LIZ;
    public final boolean LIZIZ;
    public final Function1<? super C1827270xXe, Unit> LIZJ;
    public final Function1<? super TextView, Unit> LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final Function0<AbstractC1390720mBX> LJI;
    public final boolean LJII;

    public C1361800lQt(int i, Function1 function1, Function0 function0, boolean z, int i2) {
        boolean z2;
        i = (i2 & 1) != 0 ? 16 : i;
        if ((i2 & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        function1 = (i2 & 4) != 0 ? null : function1;
        function0 = (i2 & 64) != 0 ? null : function0;
        z = (i2 & 128) != 0 ? true : z;
        this.LIZ = i;
        this.LIZIZ = z2;
        this.LIZJ = function1;
        this.LIZLLL = null;
        this.LJ = 0;
        this.LJFF = 0;
        this.LJI = function0;
        this.LJII = z;
    }
}
