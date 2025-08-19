package X;

import Y.AFunctionS462S0100000_29;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.filter.repository.internal.FilterDownloadState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.functions.Function;
import io.reactivex.subjects.BehaviorSubject;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class RunnableC1368430lba implements Runnable, Comparable<Object> {
    public CallbackRunnable _d_p;
    public final C1368780lc9 a;
    public final int b;
    public final Function<C1368780lc9, C1368280lbL> c;
    public final BehaviorSubject<C1368410lbY> d;
    public volatile boolean e;
    public volatile Future<?> f;

    public RunnableC1368430lba() {
        throw null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.onNext(new C1368410lbY(FilterDownloadState.START, this.a, null, null));
        try {
            try {
                this.d.onNext(new C1368410lbY(FilterDownloadState.SUCCESS, this.a, this.c.apply(this.a), null));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fi.rep.in.dow.fil53", "ru", "java/lang/Exception", ProfileManager.VERSION);
                this.d.onNext(new C1368410lbY(FilterDownloadState.FAILED, this.a, null, e));
            }
        } finally {
            this.d.onComplete();
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof RunnableC1368430lba) {
            boolean z = this.e;
            RunnableC1368430lba runnableC1368430lba = (RunnableC1368430lba) other;
            boolean z2 = runnableC1368430lba.e;
            int i = this.b;
            int i2 = runnableC1368430lba.b;
            if (z == z2) {
                return Intrinsics.compare(i, i2);
            }
            if (z) {
                return -1;
            }
            return 1;
        }
        return 0;
    }

    public RunnableC1368430lba(C1368780lc9 request, int i, AFunctionS462S0100000_29 delegate, BehaviorSubject subject, boolean z) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(subject, "subject");
        this.a = request;
        this.b = i;
        this.c = delegate;
        this.d = subject;
        this.e = z;
        this.f = null;
    }
}
