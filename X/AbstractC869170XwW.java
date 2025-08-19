package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.discover.absettings.SearchItemParamsWeakMapRemoveOpt;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XwW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC869170XwW extends RecyclerView.ViewHolder implements InterfaceC869950Xxm, C0YVT {
    public final SearchCardParams a;
    public ItemMobParam b;

    @Override // X.InterfaceC869950Xxm
    public final ItemMobParam LJJJIL() {
        ItemMobParam itemMobParam = this.b;
        if (itemMobParam == null) {
            ItemMobParam.LJLIL.getClass();
            return new ItemMobParam();
        }
        return itemMobParam;
    }

    @Override // X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.b = param;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1184410gom.LIZIZ(itemView, LJJJIL());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC869170XwW(View itemView, SearchCardParams params) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0XwX
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (SearchItemParamsWeakMapRemoveOpt.LIZ()) {
                    C1184410gom.LIZIZ(v, this.a.LJJJIL());
                }
                this.a.getClass();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (SearchItemParamsWeakMapRemoveOpt.LIZ()) {
                    C1184410gom.LIZJ(v);
                }
                this.a.getClass();
            }
        });
    }
}
