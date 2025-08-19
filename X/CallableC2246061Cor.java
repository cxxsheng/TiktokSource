package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.1Cor, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class CallableC2246061Cor<V> implements Callable {
    public static final CallableC2246061Cor<V> a = new CallableC2246061Cor<>();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        try {
            IInnerPushService iInnerPushService = C2246251CpA.f;
            C2246251CpA.a.getClass();
            iInnerPushService.removeInnerPushByType("im_banner_id");
            C2246251CpA.c.LIZIZ.clear();
            ((LinkedHashMap) C2246251CpA.d).clear();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.ImInnerPushManagerNew$stopTask$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return Unit.INSTANCE;
    }
}
