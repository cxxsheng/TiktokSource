package X;

import Y.AConsumerS126S0100000_39;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS6S3200000_39;

/* renamed from: X.12IW, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12IW<V> implements Callable {
    public final /* synthetic */ C12IV a;
    public final /* synthetic */ Aweme b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public C12IW(C12IV c12iv, Aweme aweme, String str, String str2, String str3) {
        this.a = c12iv;
        this.b = aweme;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object objCreateFailure;
        Observable<T> observableSubscribeOn;
        C12IV c12iv = this.a;
        Aweme aweme = this.b;
        String str = this.c;
        String str2 = this.d;
        String str3 = this.e;
        try {
            if (C372501Qa.LIZIZ.LIZIZ() && !LiveOuterService.LLLLLLIL().LIZIZ()) {
                BehaviorSubject behaviorSubjectLLILLIZIL = LiveOuterService.LLLLLLIL().LLILLIZIL(Boolean.TRUE);
                if (behaviorSubjectLLILLIZIL != null && (observableSubscribeOn = behaviorSubjectLLILLIZIL.subscribeOn(Schedulers.io())) != 0) {
                    objCreateFailure = observableSubscribeOn.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS6S3200000_39(c12iv, aweme, str, str2, str3, 2), 90));
                } else {
                    objCreateFailure = null;
                }
            } else {
                c12iv.getClass();
                C12IV.LIZJ(aweme, str, str2, str3);
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.an.mon8.GameAnchorMonitorLinkImpl$showOrClickMonitorLink$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        C12IV c12iv2 = this.a;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            c12iv2.getClass();
            GameCPLogger.LIZIZ("GameAnchorMonitorLinkImpl", "sendClickEventSync Exception=" + thM1869exceptionOrNullimpl);
        }
        return Result.m1865boximpl(objCreateFailure);
    }
}
