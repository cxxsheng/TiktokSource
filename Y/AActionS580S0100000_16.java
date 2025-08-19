package Y;

import com.ss.android.ugc.aweme.tools.mvtemplate.net.MvNetModule;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.subjects.ReplaySubject;
import kotlin.Triple;

/* loaded from: classes9.dex */
public class AActionS580S0100000_16 implements Action {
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

    public static final void run$3(AActionS580S0100000_16 aActionS580S0100000_16) {
        ((ReplaySubject) aActionS580S0100000_16.l0).onComplete();
    }

    public static final void run$4(AActionS580S0100000_16 aActionS580S0100000_16) {
        ((ReplaySubject) aActionS580S0100000_16.l0).onComplete();
    }

    public static final void run$1(AActionS580S0100000_16 aActionS580S0100000_16) {
        ((Disposable) ((Triple) aActionS580S0100000_16.l0).getThird()).dispose();
    }

    public static final void run$2(AActionS580S0100000_16 aActionS580S0100000_16) {
        ((Disposable) ((Triple) aActionS580S0100000_16.l0).getThird()).dispose();
    }

    public static final void run$0(AActionS580S0100000_16 aActionS580S0100000_16) {
        Disposable disposable;
        Disposable disposable2 = ((MvNetModule) aActionS580S0100000_16.l0).LIZJ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = ((MvNetModule) aActionS580S0100000_16.l0).LIZJ) != null) {
            disposable.dispose();
        }
    }

    public AActionS580S0100000_16(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
