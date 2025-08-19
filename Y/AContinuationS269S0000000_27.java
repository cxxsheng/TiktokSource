package Y;

import X.C1267510iyo;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.apm6.util.timetask.AsyncTaskManagerType;
import com.bytedance.crash.Npth;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionType;
import com.ss.android.ugc.aweme.lego.condition.AnrDegradeCondition;
import com.ss.android.ugc.aweme.lego.condition.ConditionGroup;
import com.ss.android.ugc.aweme.lego.condition.DynamicConditionHelper;
import com.ss.android.ugc.aweme.setting.AbTestManagerImpl;

/* loaded from: classes21.dex */
public class AContinuationS269S0000000_27 implements Continuation {
    public final int $t;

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

    public AContinuationS269S0000000_27(int i) {
        this.$t = i;
    }

    public static final Object then$2(AContinuationS269S0000000_27 aContinuationS269S0000000_27, Task task) {
        Npth.resume();
        return null;
    }

    public static final Object then$0(AContinuationS269S0000000_27 aContinuationS269S0000000_27, Task task) {
        DynamicConditionHelper.INSTANCE.updateCode(ConditionGroup.ANR_CONDITIONS, 0);
        AnrDegradeCondition.INSTANCE.reschedule();
        Lego lego = Lego.INSTANCE;
        lego.toggleExecutionLevel(PageExecutionType.MAIN_THREAD_SLOW_0, 0);
        lego.toggleExecutionLevel(PageExecutionType.MAIN_THREAD_SLOW_1, 0);
        return null;
    }

    public static final Object then$1(AContinuationS269S0000000_27 aContinuationS269S0000000_27, Task task) {
        C1267510iyo.LIZ(AsyncTaskManagerType.LIGHT_WEIGHT).LIZLLL();
        C1267510iyo.LIZ(AsyncTaskManagerType.IO).LIZLLL();
        C1267510iyo.LIZ(AsyncTaskManagerType.CPU).LIZLLL();
        return null;
    }

    public static final Object then$3(AContinuationS269S0000000_27 aContinuationS269S0000000_27, Task task) {
        AbTestManagerImpl.createIAbTestManagerbyMonsterPlugin(false).onAbTestCompleteEvent(((Boolean) task.getResult()).booleanValue());
        return null;
    }
}
