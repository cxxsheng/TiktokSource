package Y;

import X.C1696920u9P;
import com.ss.android.ugc.aweme.aggregation.repository.StoryFeedProfileRepo;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager;
import io.reactivex.functions.Action;

/* loaded from: classes28.dex */
public class AActionS593S0100000_33 implements Action {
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
        }
    }

    public static final void run$0(AActionS593S0100000_33 aActionS593S0100000_33) {
        ((StoryFeedProfileRepo) aActionS593S0100000_33.l0).LJIIJJI = false;
    }

    public static final void run$2(AActionS593S0100000_33 aActionS593S0100000_33) {
        ((CompilationFlow) aActionS593S0100000_33.l0).B = false;
    }

    public static final void run$1(AActionS593S0100000_33 aActionS593S0100000_33) {
        CompilationFlow compilationFlow = (CompilationFlow) aActionS593S0100000_33.l0;
        compilationFlow.A = false;
        compilationFlow.C = null;
    }

    public static final void run$3(AActionS593S0100000_33 aActionS593S0100000_33) {
        ((C1696920u9P) aActionS593S0100000_33.l0).LJI.getAndSet(true);
        ((C1696920u9P) aActionS593S0100000_33.l0).LJII.getAndSet(true);
        ColdStartManager.LJ();
    }

    public AActionS593S0100000_33(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
