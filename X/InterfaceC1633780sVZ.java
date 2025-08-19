package X;

import io.reactivex.internal.operators.observable.ObservableGroupJoin;

/* renamed from: X.0sVZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1633780sVZ {
    void innerClose(boolean z, ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver);

    void innerCloseError(Throwable th);

    void innerComplete(ObservableGroupJoin.LeftRightObserver leftRightObserver);

    void innerError(Throwable th);

    void innerValue(boolean z, Object obj);
}
