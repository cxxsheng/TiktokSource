package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.category.FavoriteCategoryView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xRL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1823360xRL extends FavoriteCategoryView {
    public final LifecycleOwner LJ;
    public final InterfaceC288860BDt LJFF;
    public final InterfaceC700130RRo LJI;
    public final C0G7D LJII;

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.category.FavoriteCategoryView, X.InterfaceC1825340xUX
    public final InterfaceC1826730xWm<Fragment> LIZIZ(int i, C0RSW requiredDependency, C1825260xUP optionalDependency, RecyclerView.RecycledViewPool viewPool) {
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        Intrinsics.checkNotNullParameter(viewPool, "viewPool");
        C0G7D c0g7d = this.LJII;
        C1823370xRM c1823370xRM = new C1823370xRM();
        c1823370xRM.A = c0g7d;
        c1823370xRM.setData(i, requiredDependency, optionalDependency, null);
        return c1823370xRM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1823360xRL(LifecycleOwner lifecycleOwner, InterfaceC288860BDt processor, InterfaceC700130RRo stickerDataManager, C0G7D c0g7d, C0R3E preferences) {
        super(lifecycleOwner, processor, stickerDataManager, preferences);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        this.LJ = lifecycleOwner;
        this.LJFF = processor;
        this.LJI = stickerDataManager;
        this.LJII = c0g7d;
    }
}
