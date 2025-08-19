package X;

import android.util.SparseArray;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use ILifePageContext instead")
/* renamed from: X.0bWx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981160bWx implements InterfaceC983780bbB {
    public static final SparseArray<InterfaceC983780bbB> LJI = new SparseArray<>();
    public final NearbyPageType LIZ;
    public final C1B2O LIZIZ;
    public final C990460blx LIZJ;
    public final InterfaceC1002600c5X LIZLLL;
    public final InterfaceC973680bKt LJ;
    public final InterfaceC980940bWb LJFF;

    @Override // X.InterfaceC983780bbB
    public final InterfaceC973680bKt LIZIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC983780bbB
    public final InterfaceC980940bWb LIZJ() {
        return this.LJFF;
    }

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

    @Override // X.InterfaceC983780bbB
    public final InterfaceC981650bXk LIZ() {
        return this.LJ.LIZ();
    }

    public C981160bWx(NearbyPageType pageType, C1B2O fragment, C990460blx lifecycleOwner, InterfaceC1002600c5X containerAbility, NearbyContainerViewModel containerVM, C980760bWJ nearbyC2VM, C988310biU pageContext, InterfaceC980940bWb pageAbility) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(containerAbility, "containerAbility");
        Intrinsics.checkNotNullParameter(containerVM, "containerVM");
        Intrinsics.checkNotNullParameter(nearbyC2VM, "nearbyC2VM");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.LIZ = pageType;
        this.LIZIZ = fragment;
        this.LIZJ = lifecycleOwner;
        this.LIZLLL = containerAbility;
        this.LJ = pageContext;
        this.LJFF = pageAbility;
        LJI.put(pageType.getServerCode(), this);
    }
}
