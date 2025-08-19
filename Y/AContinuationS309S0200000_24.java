package Y;

import X.C1045900dDN;
import X.C1046110dDi;
import X.C1083570eC8;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class AContinuationS309S0200000_24 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS309S0200000_24 aContinuationS309S0200000_24, Task task) throws Exception {
        C1046110dDi c1046110dDi = (C1046110dDi) aContinuationS309S0200000_24.l0;
        Intrinsics.checkNotNull(task);
        c1046110dDi.LJJIZ(task, (C1045900dDN) aContinuationS309S0200000_24.l1);
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS309S0200000_24 aContinuationS309S0200000_24, Task task) throws Exception {
        C1046110dDi c1046110dDi = (C1046110dDi) aContinuationS309S0200000_24.l0;
        Intrinsics.checkNotNull(task);
        c1046110dDi.LJJIZ(task, (C1045900dDN) aContinuationS309S0200000_24.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$2(AContinuationS309S0200000_24 aContinuationS309S0200000_24, Task task) {
        LongPressPanelViewModel longPressPanelViewModelLIZLLL;
        MutableLiveData<String> mutableLiveData;
        String aid = ((C1083570eC8) aContinuationS309S0200000_24.l0).LIZ.getAid();
        if (aid != null) {
            C1083570eC8.LJIILIIL.put(aid, task.getResult());
        }
        ((C1083570eC8) aContinuationS309S0200000_24.l0).LIZ((View) aContinuationS309S0200000_24.l1);
        C1083570eC8 c1083570eC8 = (C1083570eC8) aContinuationS309S0200000_24.l0;
        if (c1083570eC8.LJIIJJI && (longPressPanelViewModelLIZLLL = c1083570eC8.LIZJ.LIZLLL()) != null && (mutableLiveData = longPressPanelViewModelLIZLLL.a) != null) {
            mutableLiveData.postValue("button");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$3(AContinuationS309S0200000_24 aContinuationS309S0200000_24, Task task) {
        String aid;
        Aweme aweme = ((IMShareAction) aContinuationS309S0200000_24.l0).b;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            IMShareAction.f10110t.put(aid, task.getResult());
        }
        ((IMShareAction) aContinuationS309S0200000_24.l0).getClass();
        ((IMShareAction) aContinuationS309S0200000_24.l0).LIZ((View) aContinuationS309S0200000_24.l1);
        IMShareAction iMShareAction = (IMShareAction) aContinuationS309S0200000_24.l0;
        if (iMShareAction.o) {
            iMShareAction.h.LJJJJI();
        }
        return Unit.INSTANCE;
    }

    public AContinuationS309S0200000_24(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
