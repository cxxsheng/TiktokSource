package X;

import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uGF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1701160uGF implements InterfaceC2371409Av<Boolean> {
    public C1695010u6K a;
    public InterfaceC1701590uGw b;
    public boolean c = true;

    public C1701160uGF(C1695010u6K c1695010u6K) {
        this.a = c1695010u6K;
    }

    public final void LIZ(InterfaceC1701590uGw observer) {
        SeriesFlowVM seriesFlowVM;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.b = null;
        this.c = false;
        C1695010u6K c1695010u6K = this.a;
        if (c1695010u6K != null && (seriesFlowVM = c1695010u6K.a) != null && (qLiveData = seriesFlowVM.M) != null) {
            qLiveData.removeObserver(this);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        InterfaceC1701590uGw interfaceC1701590uGw;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (this.c && (interfaceC1701590uGw = this.b) != null) {
            interfaceC1701590uGw.LJFF(zBooleanValue);
        }
    }
}
