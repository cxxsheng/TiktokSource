package X;

import Y.AObjectS173S0100000_36;
import Y.AObjectS175S0100000_38;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k7a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311390k7a extends QViewModel implements InterfaceC1863330yTo {
    public static final /* synthetic */ int f = 0;
    public final LifecycleOwner a;
    public final QLiveData<Boolean> b;
    public final QLiveData<Pair<String, String>> c;
    public final QLiveData<Boolean> d;
    public final QLiveData<Boolean> e;

    public final void Yk1() {
        this.b.setValue(Boolean.TRUE);
    }

    @Override // X.InterfaceC1863330yTo
    public final boolean Vy0() {
        return Intrinsics.areEqual(this.e.getValue(), Boolean.TRUE);
    }

    public final void Zk1() {
        this.d.setValue(Boolean.TRUE);
        this.e.setValue(Boolean.FALSE);
    }

    @Override // X.InterfaceC1863330yTo
    public final boolean oL0() {
        return Intrinsics.areEqual(this.d.getValue(), Boolean.TRUE);
    }

    @Override // X.InterfaceC1863330yTo
    public final void KL0(AObjectS175S0100000_38 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.c.observe(this.a, observer, false);
    }

    @Override // X.InterfaceC1863330yTo
    public final void Mk1(AObjectS173S0100000_36 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.e.observe(this.a, observer, false);
    }

    public C1311390k7a(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = lifecycleOwner;
        new QLiveData();
        new QLiveData();
        new QLiveData();
        this.b = new QLiveData<>();
        new QLiveData();
        this.c = new QLiveData<>();
        this.d = new QLiveData<>();
        this.e = new QLiveData<>();
    }
}
