package Y;

import Y.ARunnableS364S0100000_28;
import android.content.Context;
import android.content.Intent;
import com.ss.android.ugc.aweme.common.net.NetworkReceiver;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVInfoService;
import com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class ACallableS60S0300000_28 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final Object call$0(ACallableS60S0300000_28 aCallableS60S0300000_28) {
        NetworkReceiver networkReceiver = (NetworkReceiver) aCallableS60S0300000_28.l0;
        Context context = (Context) aCallableS60S0300000_28.l1;
        Intent intent = (Intent) aCallableS60S0300000_28.l2;
        networkReceiver.getClass();
        NetworkReceiver.LIZIZ(context, intent);
        return null;
    }

    public static final Object call$1(ACallableS60S0300000_28 aCallableS60S0300000_28) {
        final PublishVideoJumpActivity publishVideoJumpActivity = (PublishVideoJumpActivity) aCallableS60S0300000_28.l0;
        IAVInfoService iAVInfoService = (IAVInfoService) aCallableS60S0300000_28.l1;
        final IExternalService iExternalService = (IExternalService) aCallableS60S0300000_28.l2;
        if (publishVideoJumpActivity.k4()) {
            if (!iAVInfoService.isImgType(publishVideoJumpActivity.a)) {
                TimonTransmit.android_app_Activity_runOnUiThread(publishVideoJumpActivity, new ARunnableS364S0100000_28(publishVideoJumpActivity, 28));
                CrashlyticsWrapper.log("PublishVideoJumpActivity", "activity img check failed");
                return Boolean.FALSE;
            }
        } else {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
            iAVInfoService.importLegal(publishVideoJumpActivity, publishVideoJumpActivity.a, false, OpenPlatformServiceImpl.LJJIII().LJIJ(), OpenPlatformServiceImpl.LJJIII().LJIIL(), new Function3() { // from class: X.0l63
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    CrashlyticsWrapper.log("PublishVideoJumpActivity", "check video success");
                    atomicBoolean2.set(true);
                    return null;
                }
            }, new Function4() { // from class: X.0l26
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    PublishVideoJumpActivity publishVideoJumpActivity2 = publishVideoJumpActivity;
                    IExternalService iExternalService2 = iExternalService;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    publishVideoJumpActivity2.getClass();
                    iExternalService2.legacyService().legacyRouterService().provideRouterIntentParser().liveCallBack(-1, "highlight", "illegal video");
                    TimonTransmit.android_app_Activity_runOnUiThread(publishVideoJumpActivity2, new ARunnableS364S0100000_28(publishVideoJumpActivity2, 30));
                    atomicBoolean2.set(false);
                    CrashlyticsWrapper.log("PublishVideoJumpActivity", "check video failed");
                    return null;
                }
            });
            if (!atomicBoolean.get()) {
                CrashlyticsWrapper.log("PublishVideoJumpActivity", "video not valid return");
                return Boolean.FALSE;
            }
        }
        return Boolean.TRUE;
    }

    public ACallableS60S0300000_28(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
