package Y;

import X.C0BKJ;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchHistoryManager;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes52.dex */
public class ACallableS1S1000000_6 implements Callable {
    public final int $t;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS1S1000000_6 aCallableS1S1000000_6) {
        CrashlyticsWrapper.log("AntiAddictionExtraViews", aCallableS1S1000000_6.s0);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS1S1000000_6 aCallableS1S1000000_6) {
        TeenSearchHistoryManager teenSearchHistoryManager = TeenSearchHistoryManager.LIZ;
        C0BKJ c0bkj = new C0BKJ(aCallableS1S1000000_6.s0, 0);
        teenSearchHistoryManager.getClass();
        ((ArrayList) TeenSearchHistoryManager.LIZJ).remove(c0bkj);
        ((ArrayList) TeenSearchHistoryManager.LIZJ).add(0, c0bkj);
        if (((ArrayList) TeenSearchHistoryManager.LIZJ).size() > 20) {
            List<C0BKJ> list = TeenSearchHistoryManager.LIZJ;
            ((ArrayList) list).remove(CollectionsKt__CollectionsKt.getLastIndex(list));
        }
        TeenSearchHistoryManager.LIZJ();
        return Unit.INSTANCE;
    }

    public ACallableS1S1000000_6(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }
}
