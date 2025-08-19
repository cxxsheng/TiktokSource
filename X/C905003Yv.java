package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.experiment.FeedRequestExceptionOpt;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS149S0101000_1;

/* renamed from: X.03Yv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C905003Yv {
    public static final C905003Yv LIZ = new C905003Yv();
    public static boolean LIZIZ;
    public static int LIZJ;

    static {
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.03Yw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Lazy lazy = TabLandGuideStrategy.LIZ;
                    TabLandGuideStrategy.LIZIZ();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.FeedApiParamsExtendHelper$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log(O.C("Try exception occur ", e.getMessage()));
                }
            }
        });
        LIZJ = -1;
    }

    @JvmStatic
    public static final String LIZ(int i, String str, boolean z) {
        try {
            LIZ.getClass();
            return LIZIZ(i, str, z);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ut.fee64", "ext3cliex", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                FeedRequestExceptionOpt.LIZIZ(new ALambdaS149S0101000_1(th, i, 2));
                Result.m1866constructorimpl(Unit.INSTANCE);
                return "";
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.ut.fee64", "ext3cliex", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
                return "";
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d9  */
    /* JADX WARN: Type inference failed for: r0v137, types: [T, java.lang.Boolean] */
    @kotlin.Deprecated(message = "use fanta")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(final int r13, java.lang.String r14, final boolean r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C905003Yv.LIZIZ(int, java.lang.String, boolean):java.lang.String");
    }
}
