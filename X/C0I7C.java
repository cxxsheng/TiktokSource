package X;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.MessageQueue;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.fakeicon.ActionType;
import com.ss.android.ugc.aweme.feed.fakeicon.AppIconLocation;
import com.ss.android.ugc.aweme.feed.fakeicon.AppWidgetGuideHelper;
import com.ss.android.ugc.aweme.feed.fakeicon.FakeIconStatusSore;
import com.ss.android.ugc.aweme.feed.fakeicon.LaunchTimeTask;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I7C, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I7C implements C0I7H {
    public static final C0I7C a;
    public static boolean b;
    public static final LaunchTimeTask c;
    public static C0I7E d;

    @Override // X.C0I7I
    public final boolean LIZJ() {
        return c.LIZJ;
    }

    @Override // X.C0I7I
    public final void stopTimer() {
        c.LIZ();
    }

    static {
        C0I7C c0i7c = new C0I7C();
        a = c0i7c;
        b = true;
        c = new LaunchTimeTask();
        d = new C0I7L(c0i7c);
    }

    @Override // X.C0I7I
    public final void startTimer() {
        final LaunchTimeTask launchTimeTask = c;
        synchronized (launchTimeTask) {
            if (launchTimeTask.LIZLLL) {
                return;
            }
            launchTimeTask.LIZLLL = true;
            launchTimeTask.LIZ = ThreadPoolHelper.getScheduledExecutor().scheduleAtFixedRate(new Runnable() { // from class: X.0I7B
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0I7A c0i7a = C0I7A.LIZ;
                    if (C0I7A.LIZIZ()) {
                        launchTimeTask.LIZ();
                    }
                    LaunchTimeTask launchTimeTask2 = launchTimeTask;
                    long j = 0;
                    if (launchTimeTask2.LIZIZ == 0) {
                        if (Intrinsics.areEqual(FakeIconStatusSore.LIZ(), FakeIconStatusSore.LIZJ())) {
                            j = FakeIconStatusSore.LIZLLL().getLong("launch_not_from_desk_duration", 0L);
                        }
                        launchTimeTask2.LIZIZ = j;
                    }
                    LaunchTimeTask launchTimeTask3 = launchTimeTask;
                    long j2 = launchTimeTask3.LIZIZ + 60000;
                    launchTimeTask3.LIZIZ = j2;
                    if (j2 >= ((Number) launchTimeTask3.LJFF.getValue()).longValue()) {
                        launchTimeTask.LIZJ = true;
                        launchTimeTask.LIZ();
                        return;
                    }
                    Lazy lazy = FakeIconStatusSore.LIZ;
                    long j3 = launchTimeTask.LIZIZ;
                    if (!Intrinsics.areEqual(FakeIconStatusSore.LIZ(), FakeIconStatusSore.LIZJ())) {
                        FakeIconStatusSore.LIZLLL().storeString("launch_not_from_desk_date", FakeIconStatusSore.LIZ());
                        String strLIZ = FakeIconStatusSore.LIZ();
                        Intrinsics.checkNotNullExpressionValue(strLIZ, "<get-date>(...)");
                        FakeIconStatusSore.LIZIZ = strLIZ;
                    }
                    FakeIconStatusSore.LIZLLL().storeLong("launch_not_from_desk_duration", j3);
                }
            }, 60000L, 60000L, TimeUnit.MILLISECONDS);
        }
    }

    @Override // X.C0I7H
    public final void LIZIZ(C0I7G status) {
        Intrinsics.checkNotNullParameter(status, "status");
        d = status;
    }

    @Override // X.C0I7E
    public final void LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        d.LJ(context);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, kotlin.Unit] */
    @Override // X.C0I7E
    public final void LIZLLL(Intent intent) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        AppIconLocation appIconLocation = C0I7J.LIZ;
        if (intent != null && intent.getBooleanExtra("fromFakeIcon", false)) {
            TrackerAttributionWrapper.LIZLLL("fake_icon_launch_log", "com.ss.android.ugc.aweme.feed.fakeicon.FakeIconLoggerHelper", "com.ss.android.ugc.aweme.feed.fakeicon.FakeIconLoggerHelper", "logLaunch", "(Landroid/content/Intent;)V", "0");
        }
        if (Build.VERSION.SDK_INT >= 26) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0Hlj
                @Override // android.os.MessageQueue.IdleHandler
                public final boolean queueIdle() {
                    Task.callInBackground(new Callable() { // from class: X.0Hli
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            AppWidgetGuideHelper.LIZ(false);
                            return Unit.INSTANCE;
                        }
                    });
                    return false;
                }
            });
        }
        if (b) {
            b = false;
            d.LIZLLL(intent);
        }
        ?? r1 = Unit.INSTANCE;
        callResult.value = r1;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = r1;
        }
        callScope.getCallResult();
    }

    @Override // X.C0I7E
    public final void LIZ(Context context, ActionType type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        d.LIZ(context, type);
    }
}
