package X;

import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowDataSet;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uGC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1701130uGC implements InterfaceC2371409Av<SeriesFlowDataSet> {
    public C1695010u6K a;
    public boolean b;
    public InterfaceC1701560uGt c;
    public InterfaceC1659530tB6 d;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object value) {
        InterfaceC1701560uGt interfaceC1701560uGt;
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.b && (interfaceC1701560uGt = this.c) != null) {
            interfaceC1701560uGt.LIZIZ();
        }
    }

    public final void LIZ(InterfaceC1701560uGt observer) {
        SeriesFlowVM seriesFlowVM;
        LiveData liveDataOl1;
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.b = false;
        if (this.c != null) {
            this.c = null;
            C1695010u6K c1695010u6K = this.a;
            if (c1695010u6K != null && (seriesFlowVM = c1695010u6K.a) != null && (liveDataOl1 = seriesFlowVM.ol1()) != null) {
                liveDataOl1.removeObserver(this);
            }
        }
    }

    public C1701130uGC(InterfaceC1659530tB6 feedContext, C1695010u6K c1695010u6K) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.b = true;
        this.d = feedContext;
        this.a = c1695010u6K;
    }
}
