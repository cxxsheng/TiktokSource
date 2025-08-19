package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YCI, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0YCI extends RecyclerView.ViewHolder implements InterfaceC869950Xxm {
    public ItemMobParam a;

    @Override // X.InterfaceC869950Xxm
    public final ItemMobParam LJJJIL() {
        ItemMobParam itemMobParam = this.a;
        if (itemMobParam == null) {
            ItemMobParam.LJLIL.getClass();
            return new ItemMobParam();
        }
        return itemMobParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YCI(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = param;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1184410gom.LIZIZ(itemView, LJJJIL());
    }
}
