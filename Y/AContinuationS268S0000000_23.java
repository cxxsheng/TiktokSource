package Y;

import X.C1259950imc;
import X.C19R6;
import X.C20222813xn;
import X.C997103oM;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* loaded from: classes17.dex */
public class AContinuationS268S0000000_23 implements Continuation {
    public final int $t;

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

    public AContinuationS268S0000000_23(int i) {
        this.$t = i;
    }

    public static final Object then$1(AContinuationS268S0000000_23 aContinuationS268S0000000_23, Task task) {
        if (MainPageExperimentServiceImpl.LJI().LJFF()) {
            EventBusWrapper.post(new C20222813xn());
            return null;
        }
        EventBusWrapper.post(new C20222813xn("NEARBY"));
        return null;
    }

    public static final Object then$0(AContinuationS268S0000000_23 aContinuationS268S0000000_23, Task task) {
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.req3.api.AbTestApi", "lambda$querySettings$0", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return Boolean.FALSE;
        } catch (IncompatibleClassChangeError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.req3.api.AbTestApi", "lambda$querySettings$0", "java/lang/IncompatibleClassChangeError", ProfileManager.VERSION);
        }
        if (task.isCancelled()) {
            return Boolean.FALSE;
        }
        if (task.isFaulted()) {
            return Boolean.FALSE;
        }
        C19R6.LIZ((JsonObject) task.getResult());
        JsonObject asJsonObject = ((JsonObject) task.getResult()).getAsJsonObject().getAsJsonObject("data");
        if (asJsonObject != null) {
            C1259950imc c1259950imc = C997103oM.LIZ;
            c1259950imc.LIZLLL("method_save_abtest_keva", false);
            ABManager.getInstance().saveABValue(asJsonObject);
            c1259950imc.LJI("method_save_abtest_keva", false);
        }
        return Boolean.TRUE;
    }
}
