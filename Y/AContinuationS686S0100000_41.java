package Y;

import X.C20456114uK;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.message.redPoint.RedPointManager;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;

/* loaded from: classes37.dex */
public class AContinuationS686S0100000_41 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public AContinuationS686S0100000_41(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$0(AContinuationS686S0100000_41 aContinuationS686S0100000_41, Task task) {
        ((RedPointManager) aContinuationS686S0100000_41.l0).LIZIZ("loadCountArrayFromSP");
        EventBusWrapper.post(new NotificationIndicator("loadCountArrayFromSP", -999, 0));
        return null;
    }

    public static final Object then$1(AContinuationS686S0100000_41 aContinuationS686S0100000_41, Task task) {
        if (task.isCompleted() && task.getResult() != null) {
            ((C20456114uK) aContinuationS686S0100000_41.l0).dl1().postValue(((C20456114uK) aContinuationS686S0100000_41.l0).f);
        } else if (task.getError() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the error is ");
            sb.append(task.getError());
            IMLog.LIZJ(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }
}
