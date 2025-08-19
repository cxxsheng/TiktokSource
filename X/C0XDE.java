package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XDE, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XDE extends AndroidViewModel {
    public static final /* synthetic */ int b = 0;
    public Pair<? extends InterfaceC1403840mWh, Boolean> a;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Pair<? extends InterfaceC1403840mWh, Boolean> pair;
        InterfaceC1403840mWh first;
        Pair<? extends InterfaceC1403840mWh, Boolean> pair2 = this.a;
        if ((pair2 == null || !pair2.getSecond().booleanValue()) && (pair = this.a) != null && (first = pair.getFirst()) != null) {
            first.destroy();
        }
        super.onCleared();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XDE(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }
}
