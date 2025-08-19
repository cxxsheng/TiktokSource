package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipLoadNextStatus;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F9i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2306351F9i extends RecyclerView.ViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2306351F9i(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public final void h2(SlipEffect data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!(data instanceof C2301291Evk)) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        if (((C2301291Evk) data).LIZ == SlipLoadNextStatus.NONE) {
            layoutParams.height = 0;
            layoutParams.width = 0;
            return;
        }
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        layoutParams.height = (int) UIUtils.dip2Px(context, 50.0f);
        Context context2 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        layoutParams.width = (int) UIUtils.dip2Px(context2, 50.0f);
    }
}
