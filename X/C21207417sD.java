package X;

import com.bytedance.revenue.platform.api.core.rx.BehaviorObservableImpl;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17sD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21207417sD implements InterfaceC21185417of, C07VH {
    public final C21207117sA a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21185417of
    public final Observable observePayGrade() {
        C21207117sA c21207117sA = this.a;
        c21207117sA.getClass();
        return new BehaviorObservableImpl(c21207117sA.e);
    }

    @Override // X.InterfaceC21185417of
    public final Observable observeTouchPositionInfo() {
        C21207117sA c21207117sA = this.a;
        c21207117sA.getClass();
        return new BehaviorObservableImpl(c21207117sA.d);
    }

    public C21207417sD(C21207117sA profitDataStore) {
        Intrinsics.checkNotNullParameter(profitDataStore, "profitDataStore");
        this.a = profitDataStore;
    }
}
