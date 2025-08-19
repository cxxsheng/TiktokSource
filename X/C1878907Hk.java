package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Hk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1878907Hk extends C0XF0<C1878807Hj, RecyclerView.ViewHolder> {
    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C952940anR(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cb1, parent, false));
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder holder, C1878807Hj c1878807Hj) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C1878807Hj item = c1878807Hj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        itemView.setBackgroundColor(C1621630sBy.LJ(item.LIZ));
        ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = C1621630sBy.LIZJ(item.LIZIZ);
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                int iLIZJ = C1621630sBy.LIZJ(item.LIZJ);
                marginLayoutParams.leftMargin = iLIZJ;
                marginLayoutParams.rightMargin = iLIZJ;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, layoutParams);
        }
    }
}
