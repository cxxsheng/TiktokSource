package X;

import com.bytedance.android.live.revenue.platform.schema.api.UIHandleStatus;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21125017ev {
    public final Observable<UIHandleStatus> LIZ;
    public final InterfaceC1641960sil LIZIZ;

    public C21125017ev(BehaviorSubject lifeCycleObservable, C17MJ c17mj) {
        Intrinsics.checkNotNullParameter(lifeCycleObservable, "lifeCycleObservable");
        this.LIZ = lifeCycleObservable;
        this.LIZIZ = c17mj;
    }
}
