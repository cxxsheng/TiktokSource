package X;

import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YIz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C876260YIz {
    public final InterfaceC872300Y3t LIZ;
    public final C0Y11 LIZIZ;
    public final a0 LIZJ;
    public final SearchIntermediateViewModel LIZLLL;

    public C876260YIz(InterfaceC872300Y3t provider, C0Y11 playVideoObserver, a0 scrollStateManager, SearchIntermediateViewModel searchIntermediateViewModel) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
        Intrinsics.checkNotNullParameter(scrollStateManager, "scrollStateManager");
        this.LIZ = provider;
        this.LIZIZ = playVideoObserver;
        this.LIZJ = scrollStateManager;
        this.LIZLLL = searchIntermediateViewModel;
    }
}
