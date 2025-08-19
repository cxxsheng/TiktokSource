package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeHelper;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.1Cos, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class CallableC2246071Cos<V> implements Callable {
    public static final CallableC2246071Cos<V> a = new CallableC2246071Cos<>();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        try {
            IInnerPushService iInnerPushService = STFinishNoticeHelper.e;
            STFinishNoticeHelper.a.getClass();
            iInnerPushService.removeInnerPushByType("ST_FINISH");
            STFinishNoticeHelper.b.clear();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.sho19.STFinishNoticeHelper$stopTask$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return Unit.INSTANCE;
    }
}
