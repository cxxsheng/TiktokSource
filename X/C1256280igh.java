package X;

import Y.ARunnableS155S0000000_27;
import com.bytedance.applog.util.BlockHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("enable_feed_log_opt")
/* renamed from: X.0igh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256280igh {
    public static volatile int LIZIZ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.016u
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_feed_log_opt", 31744, 0));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.FeedLogOptAB", "value_delegate$lambda$1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 0;
            }
            return Integer.valueOf(((Number) objCreateFailure).intValue());
        }
    });
    public static final ARunnableS155S0000000_27 LIZJ = new ARunnableS155S0000000_27(17);
    public static final ARunnableS155S0000000_27 LIZLLL = new ARunnableS155S0000000_27(19);

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (LIZ() != 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZJ() {
        LegoExecutor legoExecutor = LegoExecutor.INSTANCE;
        QmiHandler.removeCallbacks2(legoExecutor.getLegoHandler(), LIZJ);
        QmiHandler.removeCallbacks2(legoExecutor.getLegoHandler(), LIZLLL);
        BlockHelper.endBlock();
        LIZIZ = 0;
    }
}
