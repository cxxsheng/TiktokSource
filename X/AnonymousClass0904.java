package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.util.MobDSLKt$mobAsync$1;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* renamed from: X.0904, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0904 {
    public static void LIZIZ(String event, Function1 function1) {
        CoroutineDispatcher dispatcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        C23615097a.LIZ(C090E.b, dispatcher, new MobDSLKt$mobAsync$1(event, function1, null), 2);
    }

    public static final void LIZ(String event, Function1<? super AnonymousClass0905, Unit> function1) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            AnonymousClass0905 anonymousClass0905 = new AnonymousClass0905();
            if (function1 != null) {
                function1.invoke(anonymousClass0905);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3(event, anonymousClass0905.LIZ, "com.ss.android.ugc.aweme.util.MobDSLKt", "com.ss.android.ugc.aweme.util.MobDSLKt", "mob", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", ProfileManager.VERSION);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.uti.mob31", "m", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }
}
