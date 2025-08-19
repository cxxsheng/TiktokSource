package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.shopping.inflow.common.utils.Contants$InflowType;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DNq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342390DNq extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int b = 0;
    public final TextView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C342390DNq(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.x__);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void h2(Contants$InflowType inflowType) {
        Intrinsics.checkNotNullParameter(inflowType, "inflowType");
        if (inflowType == Contants$InflowType.INFEED_PRODUCT) {
            TextView textView = this.a;
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(companion.getColor(context, R.color.__res_0x7f061977));
        }
    }
}
