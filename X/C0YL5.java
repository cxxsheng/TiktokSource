package X;

import android.view.View;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YL5, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0YL5 implements InterfaceC869950Xxm {
    public final View a;
    public SearchAggregateCommodity b;
    public int c;
    public ItemMobParam d;

    public void LIZIZ(SearchAggregateCommodity searchAggregateCommodity, int i) {
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
    }

    @Override // X.InterfaceC869950Xxm
    public final ItemMobParam LJJJIL() {
        ItemMobParam itemMobParam = this.d;
        if (itemMobParam == null) {
            ItemMobParam.LJLIL.getClass();
            return new ItemMobParam();
        }
        return itemMobParam;
    }

    @Override // X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.d = param;
    }

    public C0YL5(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
        this.c = -1;
    }

    public final void LIZ(int i, SearchAggregateCommodity searchAggregateCommodity, ItemMobParam itemMobParam) {
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        this.b = searchAggregateCommodity;
        this.c = i;
        this.d = itemMobParam;
        LIZIZ(searchAggregateCommodity, i);
    }
}
