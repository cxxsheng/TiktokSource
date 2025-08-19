package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.business.popview.forcelogin.LoginGuidingStrategyData;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0VVr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C803120VVr {
    public final CountDownLatch LIZ = new CountDownLatch(1);

    @Subscribe
    public final void onEventReceive(C0VW0 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AccountLog.LIZJ("FLogin", "force login request return");
        this.LIZ.countDown();
        EventBusWrapper.unregister(this);
    }

    public final void LIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (LoginGuidingStrategyData.LIZJ) {
            AccountLog.LIZJ("FLogin", "has init data, not wait");
            block.invoke();
            return;
        }
        EventBusWrapper.register(this);
        try {
            AccountLog.LIZJ("FLogin", "wait force login request finish");
            this.LIZ.await(10L, TimeUnit.SECONDS);
            AccountLog.LIZJ("FLogin", "force login request finish or timeout");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pop1.for7.for60", "wareret1", "java/lang/Exception", ProfileManager.VERSION);
            AccountLog.LIZLLL("FLogin", e);
        }
        block.invoke();
    }
}
