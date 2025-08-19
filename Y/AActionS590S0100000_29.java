package Y;

import X.C1376640lop;
import X.C1381420lwX;
import X.C1381440lwZ;
import com.ss.android.ugc.aweme.filter.repository.internal.main.DefaultFilterRepository;
import io.reactivex.functions.Action;
import kotlin.jvm.functions.Function0;

/* loaded from: classes24.dex */
public class AActionS590S0100000_29 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
        }
    }

    public static final void run$4(AActionS590S0100000_29 aActionS590S0100000_29) {
        ((Function0) aActionS590S0100000_29.l0).invoke();
    }

    public static final void run$0(AActionS590S0100000_29 aActionS590S0100000_29) {
        C1381440lwZ c1381440lwZ = (C1381440lwZ) aActionS590S0100000_29.l0;
        c1381440lwZ.c = false;
        c1381440lwZ.d = System.currentTimeMillis();
    }

    public static final void run$1(AActionS590S0100000_29 aActionS590S0100000_29) {
        C1381420lwX c1381420lwX = (C1381420lwX) aActionS590S0100000_29.l0;
        c1381420lwX.d = false;
        c1381420lwX.e = System.currentTimeMillis();
    }

    public static final void run$2(AActionS590S0100000_29 aActionS590S0100000_29) {
        ((DefaultFilterRepository) aActionS590S0100000_29.l0).f10208m.set(null);
    }

    public static final void run$3(AActionS590S0100000_29 aActionS590S0100000_29) {
        C1376640lop c1376640lop = (C1376640lop) aActionS590S0100000_29.l0;
        c1376640lop.k = false;
        c1376640lop.l = System.currentTimeMillis();
    }

    public AActionS590S0100000_29(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
