package Y;

import X.AbstractC19911312oe;
import X.C0HSV;
import X.C1289540jYL;
import X.C2178201A6l;
import X.C440570H9g;
import X.InterfaceC19929512ra;
import android.content.Context;
import android.os.Process;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.portrait.api.config.PortraitCenterConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.lancet.PlayFlowLancet;
import com.ss.android.ugc.aweme.praise.dialogimpl.PraiseDialogControllerDefaultImpl;
import com.ss.android.ugc.aweme.requesttask.idle.GeckoCustomizeRequest;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class AContinuationS319S0200000_40 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // bolts.Continuation
    public final Object then(Task<Void> task) {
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
            default:
                return null;
        }
    }

    public static final Object then$1(AContinuationS319S0200000_40 aContinuationS319S0200000_40, Task task) {
        ((PortraitCenterService) aContinuationS319S0200000_40.l0).LJIILJJIL((PortraitCenterConfig) aContinuationS319S0200000_40.l1);
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS319S0200000_40 aContinuationS319S0200000_40, Task task) {
        return Boolean.valueOf(((PraiseDialogControllerDefaultImpl) aContinuationS319S0200000_40.l0).LJIIIZ((Context) aContinuationS319S0200000_40.l1));
    }

    public static final Object then$3(AContinuationS319S0200000_40 aContinuationS319S0200000_40, Task task) {
        Boolean bool = (Boolean) task.getResult();
        if (bool.booleanValue()) {
            PraiseDialogControllerDefaultImpl praiseDialogControllerDefaultImpl = (PraiseDialogControllerDefaultImpl) aContinuationS319S0200000_40.l0;
            Intrinsics.checkNotNull(bool);
            praiseDialogControllerDefaultImpl.LJIILL((Context) aContinuationS319S0200000_40.l1, bool.booleanValue());
            return null;
        }
        return null;
    }

    public static final Object then$4(AContinuationS319S0200000_40 aContinuationS319S0200000_40, Task task) {
        return Boolean.valueOf(((PraiseDialogControllerDefaultImpl) aContinuationS319S0200000_40.l0).LJIIJ((Context) aContinuationS319S0200000_40.l1));
    }

    public static final Object then$5(AContinuationS319S0200000_40 aContinuationS319S0200000_40, Task task) {
        Boolean bool = (Boolean) task.getResult();
        if (bool.booleanValue()) {
            PraiseDialogControllerDefaultImpl praiseDialogControllerDefaultImpl = (PraiseDialogControllerDefaultImpl) aContinuationS319S0200000_40.l0;
            Intrinsics.checkNotNull(bool);
            praiseDialogControllerDefaultImpl.LJIILL((Context) aContinuationS319S0200000_40.l1, bool.booleanValue());
            return null;
        }
        return null;
    }

    public static final Object then$7(AContinuationS319S0200000_40 aContinuationS319S0200000_40, Task task) {
        Boolean bool = (Boolean) task.getResult();
        AbstractC19911312oe abstractC19911312oe = (AbstractC19911312oe) aContinuationS319S0200000_40.l0;
        Intrinsics.checkNotNull(bool);
        abstractC19911312oe.LJIIL((Context) aContinuationS319S0200000_40.l1, bool.booleanValue());
        return null;
    }

    public static final Object then$0(AContinuationS319S0200000_40 aContinuationS319S0200000_40, Task task) {
        try {
            ((InterfaceC19929512ra) aContinuationS319S0200000_40.l1).LIZJ(((PortraitCenterService) aContinuationS319S0200000_40.l0).LJII);
            return Unit.INSTANCE;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.por.api.PortraitCenterService$runInitInner$1", "the2", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public static final Object then$6(AContinuationS319S0200000_40 aContinuationS319S0200000_40, Task task) {
        ((GeckoCustomizeRequest) aContinuationS319S0200000_40.l0).a = C0HSV.LIZIZ(Process.myUid()) + C0HSV.LIZ(Process.myUid());
        C1289540jYL c1289540jYL = new C1289540jYL();
        c1289540jYL.LIZ(Integer.valueOf(C440570H9g.LIZIZ(7L) ? 1 : 0), ((GeckoCustomizeRequest) aContinuationS319S0200000_40.l0).g);
        c1289540jYL.LIZ(Long.valueOf(PlayFlowLancet.PlayFlowTask.totalBytesStart), ((GeckoCustomizeRequest) aContinuationS319S0200000_40.l0).l);
        c1289540jYL.LIZ(Integer.valueOf(C2178201A6l.LIZLLL((Context) aContinuationS319S0200000_40.l1) ? 1 : 0), ((GeckoCustomizeRequest) aContinuationS319S0200000_40.l0).k);
        GeckoCustomizeRequest geckoCustomizeRequest = (GeckoCustomizeRequest) aContinuationS319S0200000_40.l0;
        c1289540jYL.LIZ(Long.valueOf(geckoCustomizeRequest.a - PlayFlowLancet.PlayFlowTask.totalBytesStart), geckoCustomizeRequest.f);
        GeckoCustomizeRequest geckoCustomizeRequest2 = (GeckoCustomizeRequest) aContinuationS319S0200000_40.l0;
        c1289540jYL.LIZ(Long.valueOf(geckoCustomizeRequest2.d / 1000), geckoCustomizeRequest2.i);
        c1289540jYL.LIZ(0, ((GeckoCustomizeRequest) aContinuationS319S0200000_40.l0).j);
        c1289540jYL.LIZ(Integer.valueOf(Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue() ? 1 : 0), ((GeckoCustomizeRequest) aContinuationS319S0200000_40.l0).h);
        GeckoCustomizeRequest geckoCustomizeRequest3 = (GeckoCustomizeRequest) aContinuationS319S0200000_40.l0;
        String str = geckoCustomizeRequest3.f11965m;
        geckoCustomizeRequest3.getClass();
        c1289540jYL.LIZ(0, str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(((GeckoCustomizeRequest) aContinuationS319S0200000_40.l0).e, c1289540jYL.LIZJ(), "com.ss.android.ugc.aweme.requesttask.idle.GeckoCustomizeRequest", "com.ss.android.ugc.aweme.requesttask.idle.GeckoCustomizeRequest$runWithoutHuoshan$1", "then", "(Lbolts/Task;)Ljava/lang/Object;", "0");
        return null;
    }

    public AContinuationS319S0200000_40(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
