package Y;

import X.C0O0S;
import X.C0O0V;
import X.C1785420wS9;
import X.C602410NdE;
import X.C610850Nqq;
import X.C610860Nqr;
import X.C610890Nqu;
import X.C614230NwI;
import X.C614240NwJ;
import X.C615560NyR;
import X.C619770OCm;
import X.C619780OCn;
import com.bytedance.android.ec.store.db.StoreDatabase;
import com.bytedance.android.ec.window.base.db.WindowDatabase;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class AOSubscribeS363S0200000_14 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Long> observableEmitter) throws JSONException {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
            case 5:
                subscribe$5(this, observableEmitter);
                break;
            case 6:
                subscribe$6(this, observableEmitter);
                break;
            case 7:
                subscribe$7(this, observableEmitter);
                break;
            case 8:
                subscribe$8(this, observableEmitter);
                break;
            case 9:
                subscribe$9(this, observableEmitter);
                break;
            case 10:
                subscribe$10(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS363S0200000_14 aOSubscribeS363S0200000_14, ObservableEmitter it) {
        long jLIZIZ;
        Intrinsics.checkNotNullParameter(it, "it");
        C610860Nqr c610860Nqr = C610860Nqr.LIZ;
        WindowDatabase windowDatabase = (WindowDatabase) aOSubscribeS363S0200000_14.l0;
        C619770OCm c619770OCm = (C619770OCm) aOSubscribeS363S0200000_14.l1;
        synchronized (c610860Nqr) {
            jLIZIZ = windowDatabase.LIZJ().LIZIZ(c619770OCm);
        }
        it.onNext(Long.valueOf(jLIZIZ));
    }

    public static final void subscribe$1(AOSubscribeS363S0200000_14 aOSubscribeS363S0200000_14, ObservableEmitter it) {
        int iLIZJ;
        Intrinsics.checkNotNullParameter(it, "it");
        C610860Nqr c610860Nqr = C610860Nqr.LIZ;
        WindowDatabase windowDatabase = (WindowDatabase) aOSubscribeS363S0200000_14.l0;
        C619770OCm c619770OCm = (C619770OCm) aOSubscribeS363S0200000_14.l1;
        synchronized (c610860Nqr) {
            iLIZJ = windowDatabase.LIZJ().LIZJ(c619770OCm);
        }
        it.onNext(Integer.valueOf(iLIZJ));
    }

    public static final void subscribe$10(AOSubscribeS363S0200000_14 aOSubscribeS363S0200000_14, ObservableEmitter it) {
        int iLIZJ;
        Intrinsics.checkNotNullParameter(it, "it");
        C615560NyR c615560NyR = C615560NyR.LIZ;
        StoreDatabase storeDatabase = (StoreDatabase) aOSubscribeS363S0200000_14.l0;
        C619780OCn c619780OCn = (C619780OCn) aOSubscribeS363S0200000_14.l1;
        synchronized (c615560NyR) {
            iLIZJ = storeDatabase.LIZLLL().LIZJ(c619780OCn);
        }
        it.onNext(Integer.valueOf(iLIZJ));
    }

    public static final void subscribe$2(AOSubscribeS363S0200000_14 aOSubscribeS363S0200000_14, ObservableEmitter it) {
        long jLIZIZ;
        Intrinsics.checkNotNullParameter(it, "it");
        C0O0V c0o0v = C0O0V.LIZ;
        WindowDatabase windowDatabase = (WindowDatabase) aOSubscribeS363S0200000_14.l0;
        C0O0S c0o0s = (C0O0S) aOSubscribeS363S0200000_14.l1;
        synchronized (c0o0v) {
            jLIZIZ = windowDatabase.LIZLLL().LIZIZ(c0o0s);
        }
        it.onNext(Long.valueOf(jLIZIZ));
    }

    public static final void subscribe$3(AOSubscribeS363S0200000_14 aOSubscribeS363S0200000_14, ObservableEmitter it) {
        long jLIZJ;
        Intrinsics.checkNotNullParameter(it, "it");
        C614230NwI c614230NwI = C614230NwI.LIZ;
        WindowDatabase windowDatabase = (WindowDatabase) aOSubscribeS363S0200000_14.l0;
        C614240NwJ c614240NwJ = (C614240NwJ) aOSubscribeS363S0200000_14.l1;
        synchronized (c614230NwI) {
            jLIZJ = windowDatabase.LJ().LIZJ(c614240NwJ);
        }
        it.onNext(Long.valueOf(jLIZJ));
    }

    public static final void subscribe$4(AOSubscribeS363S0200000_14 aOSubscribeS363S0200000_14, ObservableEmitter it) {
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(it, "it");
        C614230NwI c614230NwI = C614230NwI.LIZ;
        WindowDatabase windowDatabase = (WindowDatabase) aOSubscribeS363S0200000_14.l0;
        C614240NwJ c614240NwJ = (C614240NwJ) aOSubscribeS363S0200000_14.l1;
        synchronized (c614230NwI) {
            iLIZIZ = windowDatabase.LJ().LIZIZ(c614240NwJ);
        }
        it.onNext(Integer.valueOf(iLIZIZ));
    }

    public static final void subscribe$5(AOSubscribeS363S0200000_14 aOSubscribeS363S0200000_14, ObservableEmitter it) {
        long jLIZIZ;
        Intrinsics.checkNotNullParameter(it, "it");
        C610850Nqq c610850Nqq = C610850Nqq.LIZ;
        WindowDatabase windowDatabase = (WindowDatabase) aOSubscribeS363S0200000_14.l0;
        C610890Nqu c610890Nqu = (C610890Nqu) aOSubscribeS363S0200000_14.l1;
        synchronized (c610850Nqq) {
            jLIZIZ = windowDatabase.LJFF().LIZIZ(c610890Nqu);
        }
        it.onNext(Long.valueOf(jLIZIZ));
    }

    public static final void subscribe$7(AOSubscribeS363S0200000_14 aOSubscribeS363S0200000_14, ObservableEmitter it) {
        long jLIZ;
        Intrinsics.checkNotNullParameter(it, "it");
        C602410NdE c602410NdE = C602410NdE.LIZ;
        StoreDatabase storeDatabase = (StoreDatabase) aOSubscribeS363S0200000_14.l0;
        C1785420wS9 c1785420wS9 = (C1785420wS9) aOSubscribeS363S0200000_14.l1;
        synchronized (c602410NdE) {
            jLIZ = storeDatabase.LIZJ().LIZ(c1785420wS9);
        }
        it.onNext(Long.valueOf(jLIZ));
    }

    public static final void subscribe$8(AOSubscribeS363S0200000_14 aOSubscribeS363S0200000_14, ObservableEmitter it) {
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(it, "it");
        C602410NdE c602410NdE = C602410NdE.LIZ;
        StoreDatabase storeDatabase = (StoreDatabase) aOSubscribeS363S0200000_14.l0;
        C1785420wS9 c1785420wS9 = (C1785420wS9) aOSubscribeS363S0200000_14.l1;
        synchronized (c602410NdE) {
            iLIZIZ = storeDatabase.LIZJ().LIZIZ(c1785420wS9);
        }
        it.onNext(Integer.valueOf(iLIZIZ));
    }

    public static final void subscribe$9(AOSubscribeS363S0200000_14 aOSubscribeS363S0200000_14, ObservableEmitter it) {
        long jLIZIZ;
        Intrinsics.checkNotNullParameter(it, "it");
        C615560NyR c615560NyR = C615560NyR.LIZ;
        StoreDatabase storeDatabase = (StoreDatabase) aOSubscribeS363S0200000_14.l0;
        C619780OCn c619780OCn = (C619780OCn) aOSubscribeS363S0200000_14.l1;
        synchronized (c615560NyR) {
            jLIZIZ = storeDatabase.LIZLLL().LIZIZ(c619780OCn);
        }
        it.onNext(Long.valueOf(jLIZIZ));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$6(Y.AOSubscribeS363S0200000_14 r14, io.reactivex.ObservableEmitter r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS363S0200000_14.subscribe$6(Y.AOSubscribeS363S0200000_14, io.reactivex.ObservableEmitter):void");
    }

    public AOSubscribeS363S0200000_14(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
