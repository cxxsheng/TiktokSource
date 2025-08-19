package X;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.byted.mgl.merge.service.api.platform.IOpenMainService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.abtest.experiment.StartMicroGameNoMainAB;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.BootFlowMonitorLifecycle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0igO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256090igO implements IOpenMainService {
    @Override // com.byted.mgl.merge.service.api.platform.IOpenMainService
    public final boolean bypassMain() {
        return ((Boolean) StartMicroGameNoMainAB.LIZ.getValue()).booleanValue();
    }

    @Override // com.byted.mgl.merge.service.api.platform.IOpenMainService
    public final void tryOpenMainActivity() {
        if (ActivityStack.getMainActivity() == null) {
            Context validTopActivity = ActivityStack.getValidTopActivity();
            if (validTopActivity == null) {
                validTopActivity = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryOpenMainActivity: context:");
            sb.append(validTopActivity);
            sb.append(' ');
            BdpLogger.d("OpenMainServiceImpl", StringBuilderCache.release(sb));
            if (validTopActivity != null) {
                ContextCompat.startActivity(validTopActivity, HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(validTopActivity), null);
                return;
            }
            return;
        }
        BdpLogger.d("OpenMainServiceImpl", "tryOpenMainActivity main exist");
    }

    @Override // com.byted.mgl.merge.service.api.platform.IOpenMainService
    public final void reportColdBootManually(String activitySimpleName) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(activitySimpleName, "activitySimpleName");
        try {
            BootFlowMonitorLifecycle.inst().reportColdBootManually(activitySimpleName);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.dep1.OpenMainServiceImpl", "reportColdBootManually", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportColdBootManually error:");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            BdpLogger.e("OpenMainServiceImpl", StringBuilderCache.release(sb));
        }
    }
}
