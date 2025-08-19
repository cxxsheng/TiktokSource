package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.playfailed.SeriesRefreshVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uGN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1701240uGN implements InterfaceC2371409Av<Aweme> {
    public SeriesRefreshVM a;
    public InterfaceC1701470uGk b;

    public C1701240uGN(SeriesRefreshVM seriesRefreshVM) {
        this.a = seriesRefreshVM;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Aweme value = (Aweme) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC1701470uGk interfaceC1701470uGk = this.b;
        if (interfaceC1701470uGk != null) {
            interfaceC1701470uGk.LJ(value);
        }
    }
}
