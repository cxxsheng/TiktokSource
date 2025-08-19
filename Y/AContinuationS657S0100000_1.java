package Y;

import X.C1036803ul;
import X.C1036903um;
import X.C788130Up6;
import X.InterfaceC996303oE;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.util.ToastUtil;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeShortCutServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.localtest.UgLocalTestComponent;
import com.ss.android.ugc.aweme.goldbooster_api.IShortCutService;
import com.ss.android.ugc.aweme.service.HomepageDetailService;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.tools.external.mr.MRSuperEntranceComponent;
import com.ss.android.ugc.aweme.tools.external.mr.MRSuperEntranceComponentV2;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class AContinuationS657S0100000_1 implements Continuation {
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
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            case 8:
                return then$8(this, task);
            case 9:
                return then$9(this, task);
            case 10:
                return then$10(this, task);
            default:
                return null;
        }
    }

    public static final Object then$10(AContinuationS657S0100000_1 aContinuationS657S0100000_1, Task task) throws Exception {
        ((Callable) aContinuationS657S0100000_1.l0).call();
        return task;
    }

    public static final Object then$9(AContinuationS657S0100000_1 aContinuationS657S0100000_1, Task task) throws Exception {
        ((Callable) aContinuationS657S0100000_1.l0).call();
        return task;
    }

    public AContinuationS657S0100000_1(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$0(AContinuationS657S0100000_1 aContinuationS657S0100000_1, Task task) {
        ((Function1) aContinuationS657S0100000_1.l0).invoke(task.getResult());
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS657S0100000_1 aContinuationS657S0100000_1, Task task) {
        ((Function1) aContinuationS657S0100000_1.l0).invoke(task.getResult());
        return null;
    }

    public static final Object then$3(AContinuationS657S0100000_1 aContinuationS657S0100000_1, Task task) {
        Object result;
        Function1 function1 = (Function1) aContinuationS657S0100000_1.l0;
        if (task != null) {
            result = task.getResult();
        } else {
            result = null;
        }
        function1.invoke(result);
        return Unit.INSTANCE;
    }

    public static final Object then$4(AContinuationS657S0100000_1 aContinuationS657S0100000_1, Task task) {
        Object result;
        Function1 function1 = (Function1) aContinuationS657S0100000_1.l0;
        if (task != null) {
            result = task.getResult();
        } else {
            result = null;
        }
        function1.invoke(result);
        return Unit.INSTANCE;
    }

    public static final Object then$5(AContinuationS657S0100000_1 aContinuationS657S0100000_1, Task task) {
        IShortCutService iShortCutServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IShortCutService.class, false);
        if (serviceFromMap != null) {
            iShortCutServiceLIZIZ = (IShortCutService) serviceFromMap;
        } else {
            iShortCutServiceLIZIZ = DowngradeShortCutServiceImpl.LIZIZ();
        }
        iShortCutServiceLIZIZ.LIZ((Context) aContinuationS657S0100000_1.l0);
        return Unit.INSTANCE;
    }

    public static final Object then$8(AContinuationS657S0100000_1 aContinuationS657S0100000_1, Task task) {
        String strLIZ;
        C1036903um c1036903umLIZIZ = ((C1036803ul) aContinuationS657S0100000_1.l0).LIZIZ();
        if (c1036903umLIZIZ != null && (strLIZ = c1036903umLIZIZ.LIZ()) != null) {
            ToastUtil.showToast(AppContextManager.INSTANCE.getApplicationContext(), strLIZ);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS657S0100000_1 aContinuationS657S0100000_1, Task task) {
        try {
            ((UgLocalTestComponent) aContinuationS657S0100000_1.l0).a.feedDataContext();
            throw null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.localtest.UgLocalTestComponent$onInsertVsBarEvent$1", "the2", "java/lang/Throwable", ProfileManager.VERSION);
            Context contextP = ((UgLocalTestComponent) aContinuationS657S0100000_1.l0).a.getContextP();
            if (contextP != null) {
                ToastUtils.INSTANCE.showToast(contextP, "强插底bar失败", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static final Object then$6(AContinuationS657S0100000_1 aContinuationS657S0100000_1, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        try {
            if (((Boolean) task.getResult()).booleanValue() && MainActivityTabServiceImpl.LJI().LIZLLL(((MRSuperEntranceComponent) aContinuationS657S0100000_1.l0).getActivity())) {
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                FragmentActivity activity = ((MRSuperEntranceComponent) aContinuationS657S0100000_1.l0).getActivity();
                c788130Up6.getClass();
                InterfaceC996303oE interfaceC996303oE = (InterfaceC996303oE) C788130Up6.LJFF(InterfaceC996303oE.class, activity);
                if (interfaceC996303oE != null) {
                    interfaceC996303oE.sH();
                    return null;
                }
                return null;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.mr.MRSuperEntranceComponent$onViewCreated$2", "the2", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object then$7(AContinuationS657S0100000_1 aContinuationS657S0100000_1, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        try {
            if (((Boolean) task.getResult()).booleanValue()) {
                String strLJI = HomepageDetailService.LIZ().LJI(((MRSuperEntranceComponentV2) aContinuationS657S0100000_1.l0).getActivity());
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                FragmentActivity activity = ((MRSuperEntranceComponentV2) aContinuationS657S0100000_1.l0).getActivity();
                c788130Up6.getClass();
                InterfaceC996303oE interfaceC996303oE = (InterfaceC996303oE) C788130Up6.LJFF(InterfaceC996303oE.class, activity);
                if (interfaceC996303oE != null) {
                    interfaceC996303oE.zq(strLJI);
                    return null;
                }
                return null;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.mr.MRSuperEntranceComponentV2$onViewCreated$2", "the2", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
