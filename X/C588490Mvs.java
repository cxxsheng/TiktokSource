package X;

import android.view.View;
import android.widget.TextView;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mvs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588490Mvs extends BaseViewHolder {
    public static final /* synthetic */ int p = 0;

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final boolean needScrollEvent() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C588490Mvs(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onBind(Object obj, String itemId, ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig) {
        C01K8 c01k8;
        TextView textView;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        super.onBind(obj, itemId, eCHybridListItemConfig);
        if ((obj instanceof C01K8) && (c01k8 = (C01K8) obj) != null) {
            View view = this.itemView;
            if ((view instanceof TextView) && (textView = (TextView) view) != null) {
                textView.setText(c01k8.LIZ());
            }
        }
    }
}
