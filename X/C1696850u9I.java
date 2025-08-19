package X;

import Y.AObjectS170S0100000_33;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.detail.pocket.AbsPocketComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowDataSet;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u9I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1696850u9I implements InterfaceC1696860u9J<Aweme, SeriesFlowDataSet, SeriesViewModel> {
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0uBW] */
    @Override // X.InterfaceC1696860u9J
    public final C1698230uBW LIZ(final InterfaceC1696870u9K context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbsPocketComponent<SeriesFlowDataSet, SeriesViewModel, AbstractC1697850uAu>(context) { // from class: X.0uBW
            public final AObjectS170S0100000_33 x;

            @Override // com.ss.android.ugc.aweme.detail.pocket.AbsPocketComponent, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.detail.pocket.AbsPocketComponent
            public final Observer<Boolean> LJ() {
                return this.x;
            }

            @Override // com.ss.android.ugc.aweme.detail.pocket.AbsPocketComponent
            public final C1697820uAr LIZLLL() {
                return new C1697820uAr(this.a, this.f);
            }

            @Override // com.ss.android.ugc.aweme.detail.pocket.AbsPocketComponent, X.InterfaceC1017920cUF
            public final boolean hasMore() {
                return ((SeriesViewModel) ((AbstractC1696680u91) this.i.getValue())).Ml1();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, new C781820Uev(0));
                Intrinsics.checkNotNullParameter(context, "pocketContext");
                this.x = new AObjectS170S0100000_33(this, 380);
            }
        };
    }
}
