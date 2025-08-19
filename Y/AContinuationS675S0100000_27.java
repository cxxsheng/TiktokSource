package Y;

import X.C1279080jHT;
import X.C1292860jdh;
import X.C1295840jiV;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.retrofit2.Call;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionType;
import com.ss.android.ugc.aweme.lego.condition.AnrDegradeCondition;
import com.ss.android.ugc.aweme.lego.condition.ConditionGroup;
import com.ss.android.ugc.aweme.lego.condition.DynamicConditionHelper;
import com.ss.android.ugc.aweme.legoImp.task.AnrOptTask;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeCancelableProgressDialog;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Ref;

/* loaded from: classes21.dex */
public class AContinuationS675S0100000_27 implements Continuation {
    public final int $t;
    public Object l0;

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
            case 4:
                return then$4(this, task);
            default:
                return null;
        }
    }

    public AContinuationS675S0100000_27(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$3(AContinuationS675S0100000_27 aContinuationS675S0100000_27, Task task) {
        ((C1295840jiV) aContinuationS675S0100000_27.l0).LIZLLL();
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$1(AContinuationS675S0100000_27 aContinuationS675S0100000_27, Task task) {
        AwemeCancelableProgressDialog awemeCancelableProgressDialog = (AwemeCancelableProgressDialog) ((Ref.ObjectRef) aContinuationS675S0100000_27.l0).element;
        if (awemeCancelableProgressDialog != null) {
            awemeCancelableProgressDialog.setProgress(100);
            return null;
        }
        return null;
    }

    public static final Object then$0(AContinuationS675S0100000_27 aContinuationS675S0100000_27, Task task) throws Exception {
        if (task.isFaulted()) {
            Exception error = task.getError();
            C1292860jdh.LIZ(((Call) aContinuationS675S0100000_27.l0).request().getUrl(), error);
            if (error instanceof ApiServerException) {
                ((Call) aContinuationS675S0100000_27.l0).request().getUrl();
                throw error;
            }
            throw error;
        }
        if (!task.isCancelled()) {
            return task.getResult();
        }
        throw new CancellationException();
    }

    public static final Object then$2(AContinuationS675S0100000_27 aContinuationS675S0100000_27, Task task) {
        AnrOptTask anrOptTask = (AnrOptTask) aContinuationS675S0100000_27.l0;
        anrOptTask.getClass();
        AnrManager.getInstance().unRegisterListener(anrOptTask.h);
        if (AnrOptTask.n && AnrOptTask.o) {
            DynamicConditionHelper.INSTANCE.updateCode(ConditionGroup.ANR_CONDITIONS, 0);
            AnrDegradeCondition.INSTANCE.reschedule();
            Lego lego = Lego.INSTANCE;
            lego.toggleExecutionLevel(PageExecutionType.MAIN_THREAD_SLOW_0, 0);
            lego.toggleExecutionLevel(PageExecutionType.MAIN_THREAD_SLOW_1, 0);
            return null;
        }
        return null;
    }

    public static final Object then$4(AContinuationS675S0100000_27 aContinuationS675S0100000_27, Task task) {
        C1279080jHT c1279080jHT = (C1279080jHT) aContinuationS675S0100000_27.l0;
        if (task == null) {
            return c1279080jHT.LJIIIIZZ("null");
        }
        c1279080jHT.getClass();
        if (task.isCompleted() && !TextUtils.isEmpty((CharSequence) task.getResult())) {
            return c1279080jHT.LJIIIIZZ((String) task.getResult());
        }
        return c1279080jHT.LJIIIIZZ("null");
    }
}
