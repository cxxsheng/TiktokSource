package Y;

import X.C1915450zps;
import X.C1915460zpt;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.provider.handler.DitoLocateActionHandler;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class ASListenerS3S0300000_37 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public static final void onScrollStateChanged$0(ASListenerS3S0300000_37 aSListenerS3S0300000_37, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            DitoFragment ditoFragment = ((DitoLocateActionHandler) aSListenerS3S0300000_37.l0).a.a;
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(CollectionsKt___CollectionsKt.indexOf((List<? extends BaseDitoModel>) ditoFragment.JV().c, (BaseDitoModel) aSListenerS3S0300000_37.l1));
            if (viewHolderFindViewHolderForAdapterPosition != null) {
                DitoLocateActionHandler ditoLocateActionHandler = (DitoLocateActionHandler) aSListenerS3S0300000_37.l0;
                View itemView = viewHolderFindViewHolderForAdapterPosition.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                BaseDitoView<?> baseDitoViewLIZIZ = ditoLocateActionHandler.LIZIZ(itemView);
                if (baseDitoViewLIZIZ != null) {
                    Drawable drawable = ((C1915450zps) aSListenerS3S0300000_37.l2).LJIIIIZZ;
                    Intrinsics.checkNotNull(drawable);
                    C1915450zps c1915450zps = (C1915450zps) aSListenerS3S0300000_37.l2;
                    baseDitoViewLIZIZ.LJJJIL(drawable, c1915450zps.LJII, c1915450zps.LJI);
                }
                RecyclerView recyclerView2 = ((DitoLocateActionHandler) aSListenerS3S0300000_37.l0).a.a.l;
                if (recyclerView2 != null) {
                    recyclerView2.removeOnScrollListener(aSListenerS3S0300000_37);
                }
            }
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS3S0300000_37 aSListenerS3S0300000_37, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            com.bytedance.locallife.dito.core.DitoFragment ditoFragment = ((com.bytedance.locallife.dito.common.provider.handler.DitoLocateActionHandler) aSListenerS3S0300000_37.l0).a.a;
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(CollectionsKt___CollectionsKt.indexOf((List<? extends com.bytedance.locallife.dito.model.BaseDitoModel>) ditoFragment.KV().c, (com.bytedance.locallife.dito.model.BaseDitoModel) aSListenerS3S0300000_37.l1));
            if (viewHolderFindViewHolderForAdapterPosition != null) {
                com.bytedance.locallife.dito.common.provider.handler.DitoLocateActionHandler ditoLocateActionHandler = (com.bytedance.locallife.dito.common.provider.handler.DitoLocateActionHandler) aSListenerS3S0300000_37.l0;
                View view = viewHolderFindViewHolderForAdapterPosition.itemView;
                Intrinsics.checkNotNullExpressionValue(view, "vh.itemView");
                com.bytedance.locallife.dito.core.BaseDitoView<?> baseDitoViewLIZIZ = ditoLocateActionHandler.LIZIZ(view);
                if (baseDitoViewLIZIZ != null) {
                    Drawable drawable = ((C1915460zpt) aSListenerS3S0300000_37.l2).LJIIIIZZ;
                    Intrinsics.checkNotNull(drawable);
                    C1915460zpt c1915460zpt = (C1915460zpt) aSListenerS3S0300000_37.l2;
                    baseDitoViewLIZIZ.LJJIJL(drawable, c1915460zpt.LJII, c1915460zpt.LJI);
                }
                RecyclerView recyclerView2 = ((com.bytedance.locallife.dito.common.provider.handler.DitoLocateActionHandler) aSListenerS3S0300000_37.l0).a.a.l;
                if (recyclerView2 != null) {
                    recyclerView2.removeOnScrollListener(aSListenerS3S0300000_37);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ASListenerS3S0300000_37(Object obj, DitoLocateActionHandler ditoLocateActionHandler, BaseDitoModel<?> baseDitoModel, C1915450zps c1915450zps) {
        this.$t = c1915450zps;
        this.l0 = obj;
        this.l1 = ditoLocateActionHandler;
        this.l2 = baseDitoModel;
    }

    public static final void onScrolled$0(ASListenerS3S0300000_37 aSListenerS3S0300000_37, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }

    public static final void onScrolled$1(ASListenerS3S0300000_37 aSListenerS3S0300000_37, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }
}
