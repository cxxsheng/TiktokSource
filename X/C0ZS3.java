package X;

import com.bytedance.android.livesdk.feedback.condition.trigger.base.TriggerId;
import com.bytedance.android.livesdk.feedback.utils.FeedbackMonitor;
import com.bytedance.android.livesdk.message.model.FeedbackActionMessage;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZS3, reason: invalid class name */
/* loaded from: classes16.dex */
public abstract class C0ZS3<T> implements C0ZS4<T> {
    public final CompositeDisposable a = new CompositeDisposable();
    public Function2<? super TriggerId, ? super T, Unit> b;

    @Override // X.C0ZS4
    public void reset() {
        this.b = null;
        this.a.clear();
    }

    @Override // X.C0ZS4
    public void startObserve() {
        LIZJ("startObserve", new Pair[0]);
        this.a.clear();
    }

    @Override // X.C0ZS4
    public final void LIZ(Function2<? super TriggerId, ? super T, Unit> function2) {
        this.b = function2;
    }

    public static FeedbackActionMessage LJFF(long j) {
        FeedbackActionMessage feedbackActionMessage = new FeedbackActionMessage();
        feedbackActionMessage.a = Long.valueOf(j);
        return feedbackActionMessage;
    }

    public final void LIZIZ(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.a.add(disposable);
    }

    public final void LJ(T t2) {
        Function2<? super TriggerId, ? super T, Unit> function2 = this.b;
        if (function2 != null) {
            function2.invoke(getId(), t2);
        }
    }

    public final void LIZJ(String msg, Pair<String, ? extends Object>... args) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(args, "args");
        FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
        String page = getId().name();
        Intrinsics.checkNotNullParameter(page, "page");
        monitor.LIZ = page;
        monitor.LIZJ(msg);
        for (Pair<String, ? extends Object> pair : args) {
            Object second = pair.getSecond();
            if (second != null) {
                monitor.LIZ(second, pair.getFirst());
            }
        }
        monitor.LIZLLL();
    }

    public final void LIZLLL(String msg, Throwable throwable, Pair<String, ? extends Object>... args) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(args, "args");
        FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
        String page = getId().name();
        Intrinsics.checkNotNullParameter(page, "page");
        monitor.LIZ = page;
        monitor.LIZJ(msg);
        for (Pair<String, ? extends Object> pair : args) {
            Object second = pair.getSecond();
            if (second != null) {
                monitor.LIZ(second, pair.getFirst());
            }
        }
        monitor.LIZLLL();
    }
}
