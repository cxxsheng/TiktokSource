package X;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.xr.business.effect.panel.view.XRFavoriteFragment;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.category.FavoriteCategoryView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xRA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1823250xRA extends FavoriteCategoryView {
    public final LifecycleOwner LJ;
    public final InterfaceC288860BDt LJFF;
    public final InterfaceC700130RRo LJI;
    public C1818740xJt LJII;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1823250xRA(AppCompatActivity lifecycleOwner, InterfaceC700130RRo stickerDataManager, C0R3E preferences) {
        C701030RVa processor = C701030RVa.LIZ;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        super(lifecycleOwner, processor, stickerDataManager, preferences);
        this.LJ = lifecycleOwner;
        this.LJFF = processor;
        this.LJI = stickerDataManager;
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.category.FavoriteCategoryView, X.InterfaceC1825340xUX
    public final InterfaceC1826730xWm<Fragment> LIZIZ(int i, C0RSW requiredDependency, C1825260xUP optionalDependency, RecyclerView.RecycledViewPool viewPool) {
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        Intrinsics.checkNotNullParameter(viewPool, "viewPool");
        XRFavoriteFragment xRFavoriteFragment = new XRFavoriteFragment();
        xRFavoriteFragment.setData(i, requiredDependency, optionalDependency, viewPool);
        C1818740xJt c1818740xJt = this.LJII;
        if (c1818740xJt != null) {
            xRFavoriteFragment.B = c1818740xJt;
            xRFavoriteFragment.A = c1818740xJt.LIZIZ;
        }
        return xRFavoriteFragment;
    }
}
