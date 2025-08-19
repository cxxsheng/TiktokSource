package X;

import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bYJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982000bYJ {
    public final NearbyPageType LIZ;
    public final NearbyContainerViewModel LIZIZ;
    public final Lazy LIZJ;
    public boolean LIZLLL;
    public final Lazy LJ;

    public C982000bYJ(NearbyContainerViewModel containerVM, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(containerVM, "containerVM");
        this.LIZ = pageType;
        this.LIZIZ = containerVM;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 54));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 53));
    }
}
