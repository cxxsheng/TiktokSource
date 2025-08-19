package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.strategy.NearbyPinComponentStrategyViewModel;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bY3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981840bY3 {
    public final NearbyPageType LIZ;
    public final LifecycleOwner LIZIZ;
    public final C981880bY7 LIZJ;
    public final NearbyContainerViewModel LIZLLL;
    public final InterfaceC981800bXz LJ;
    public final NearbyPinComponentStrategyViewModel LJFF;
    public final Fragment LJI;
    public final HashMap<String, InterfaceC981920bYB> LJII;

    public C981840bY3(NearbyPageType pageType, C1000050c1Q lifecycleOwner, C981880bY7 delegateLifeCycleVM, NearbyContainerViewModel containerVM, C982930bZo trigger, NearbyPinComponentStrategyViewModel strategyVm, Fragment fragment) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(delegateLifeCycleVM, "delegateLifeCycleVM");
        Intrinsics.checkNotNullParameter(containerVM, "containerVM");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(strategyVm, "strategyVm");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = pageType;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = delegateLifeCycleVM;
        this.LIZLLL = containerVM;
        this.LJ = trigger;
        this.LJFF = strategyVm;
        this.LJI = fragment;
        this.LJII = new HashMap<>();
    }
}
