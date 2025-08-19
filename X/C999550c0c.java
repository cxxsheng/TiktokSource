package X;

import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c0c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999550c0c implements InterfaceC988050bi4 {
    public final NearbyPageType LIZ;
    public final NearByFullScreenFragment LIZIZ;
    public final C990460blx LIZJ;
    public final InterfaceC1002600c5X LIZLLL;

    @Override // X.InterfaceC983800bbD
    public final C1B2O getFragment() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC983800bbD
    public final C990460blx getLifecycleOwner() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC983800bbD
    public final NearbyPageType getPageType() {
        return this.LIZ;
    }

    public C999550c0c(NearbyPageType pageType, NearByFullScreenFragment fragment, C990460blx lifecycleOwner, InterfaceC1002600c5X containerAbility, NearbyContainerViewModel containerVM) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(containerAbility, "containerAbility");
        Intrinsics.checkNotNullParameter(containerVM, "containerVM");
        this.LIZ = pageType;
        this.LIZIZ = fragment;
        this.LIZJ = lifecycleOwner;
        this.LIZLLL = containerAbility;
    }
}
