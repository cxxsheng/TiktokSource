package Y;

import X.C1259520ilv;
import X.C937420aOP;
import X.InterfaceC1295030jhC;
import android.content.Context;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.drill.IPublishDrillService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.legoImp.task.publishtest.PublishTestSupportTask;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.settings.LiveSDKSettingManager;
import com.ss.android.ugc.aweme.live.settings.LiveSDKSettingResponse;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeCancelableProgressDialog;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes21.dex */
public class AContinuationS311S0200000_27 implements Continuation {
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
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$0(AContinuationS311S0200000_27 aContinuationS311S0200000_27, Task task) {
        AwemeCancelableProgressDialog awemeCancelableProgressDialog = (AwemeCancelableProgressDialog) ((Ref.ObjectRef) aContinuationS311S0200000_27.l0).element;
        if (awemeCancelableProgressDialog != null) {
            awemeCancelableProgressDialog.dismiss();
        }
        ((Function0) aContinuationS311S0200000_27.l1).invoke();
        return null;
    }

    public static final Object then$1(AContinuationS311S0200000_27 aContinuationS311S0200000_27, Task task) {
        IPublishDrillService iPublishDrillService;
        PublishTestSupportTask publishTestSupportTask = (PublishTestSupportTask) aContinuationS311S0200000_27.l0;
        Context context = (Context) aContinuationS311S0200000_27.l1;
        publishTestSupportTask.getClass();
        try {
            if (task.getResult() != null && ((C1259520ilv) task.getResult()).LIZ && (iPublishDrillService = publishTestSupportTask.a) != null) {
                iPublishDrillService.LIZIZ(context, ((C1259520ilv) task.getResult()).LIZIZ);
                return null;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.pub1.pub3", "lam138cypubtes3", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object then$2(AContinuationS311S0200000_27 aContinuationS311S0200000_27, Task task) {
        LiveSDKSettingResponse liveSDKSettingResponse;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        LiveSDKSettingManager liveSDKSettingManager = (LiveSDKSettingManager) aContinuationS311S0200000_27.l0;
        Context context = (Context) aContinuationS311S0200000_27.l1;
        liveSDKSettingManager.getClass();
        if (!task.isFaulted() && (liveSDKSettingResponse = (LiveSDKSettingResponse) task.getResult()) != null && liveSDKSettingResponse.status_code == 0 && liveSDKSettingResponse.a != null) {
            BaseResponse.ServerTimeExtra serverTimeExtra2 = liveSDKSettingResponse.extra;
            if (serverTimeExtra2 != null) {
                liveSDKSettingResponse.LJJLIIIJLJLI(serverTimeExtra2.logid);
            }
            boolean zUpdateSettings = ((InterfaceC1295030jhC) C937420aOP.LIZIZ(InterfaceC1295030jhC.class)).updateSettings(context, liveSDKSettingResponse.a);
            if (!liveSDKSettingResponse.LJJLIIIJLLLLLLLZ()) {
                LiveOuterService.LLLLLLIL().LLF().LJFF(context, liveSDKSettingResponse.a);
            }
            if (zUpdateSettings && (serverTimeExtra = liveSDKSettingResponse.extra) != null) {
                liveSDKSettingManager.LIZ(serverTimeExtra.now, context);
                return null;
            }
            return null;
        }
        return null;
    }

    public AContinuationS311S0200000_27(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
