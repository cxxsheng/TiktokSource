package Y;

import X.C1754790vek;
import X.C20456114uK;
import X.C20456214uL;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.message.redPoint.RedPointManager;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import kotlin.Unit;

/* loaded from: classes37.dex */
public class AContinuationS56S0201000_41 implements Continuation {
    public final int $t;
    public int i2;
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
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS56S0201000_41 aContinuationS56S0201000_41, Task task) {
        ((RedPointManager) aContinuationS56S0201000_41.l0).LJJIIJ((IBDNetworkTagContextProvider) aContinuationS56S0201000_41.l1, aContinuationS56S0201000_41.i2);
        return null;
    }

    public static final Object then$2(AContinuationS56S0201000_41 aContinuationS56S0201000_41, Task task) {
        if (task.isCompleted()) {
            int iHl1 = ((C20456114uK) aContinuationS56S0201000_41.l0).hl1((C1754790vek) task.getResult(), (Conversation) aContinuationS56S0201000_41.l1, aContinuationS56S0201000_41.i2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUpdateConversation pos ");
            sb.append(iHl1);
            IMLog.i(StringBuilderCache.release(sb));
            ((C20456114uK) aContinuationS56S0201000_41.l0).dl1().postValue(((C20456114uK) aContinuationS56S0201000_41.l0).f);
        } else if (task.isFaulted()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onUpdateConversationOpt the error is ");
            sb2.append(task.getError());
            sb2.append("  onUpdate");
            IMLog.LIZJ(StringBuilderCache.release(sb2));
        } else if (task.isCancelled()) {
            IMLog.LIZJ("onUpdateConversationOpt it cancel");
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS56S0201000_41 aContinuationS56S0201000_41, Task task) {
        if (task.isCompleted()) {
            int iHl1 = ((C20456214uL) aContinuationS56S0201000_41.l0).hl1((C1754790vek) task.getResult(), (Conversation) aContinuationS56S0201000_41.l1, aContinuationS56S0201000_41.i2);
            String str = ((C20456214uL) aContinuationS56S0201000_41.l0).j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUpdateConversation pos ");
            sb.append(iHl1);
            IMLog.i(str, StringBuilderCache.release(sb));
            ((C20456214uL) aContinuationS56S0201000_41.l0).dl1().postValue(((C20456214uL) aContinuationS56S0201000_41.l0).f);
        } else if (task.isFaulted()) {
            String str2 = ((C20456214uL) aContinuationS56S0201000_41.l0).j;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onUpdateConversationOpt the error is ");
            sb2.append(task.getError());
            sb2.append("  onUpdate");
            IMLog.e(str2, StringBuilderCache.release(sb2));
        } else if (task.isCancelled()) {
            IMLog.e(((C20456214uL) aContinuationS56S0201000_41.l0).j, "onUpdateConversationOpt it cancel");
        }
        return Unit.INSTANCE;
    }

    public AContinuationS56S0201000_41(Object obj, Object obj2, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.i2 = i;
    }
}
