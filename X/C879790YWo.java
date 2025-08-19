package X;

import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.CommodityText;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0YWo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879790YWo extends C0YJO {
    public static final /* synthetic */ int w = 0;

    @Override // X.C0YJO, X.InterfaceC877010YLw
    public final void LJJIL() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C879790YWo(View itemView) {
        super(itemView, null, 254);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // X.C0YJO
    public final void s2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        String textType;
        String title;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._233_res_0x7f0abcc7);
        CommodityText textInfo = searchAggregateCommodity.getTextInfo();
        if (textInfo != null) {
            textType = textInfo.getTextType();
        } else {
            textType = null;
        }
        if (Intrinsics.areEqual(textType, "need_divider")) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.divider).setVisibility(0);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.divider).setVisibility(8);
            C1214150hak.LJFF(textView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        CommodityText textInfo2 = searchAggregateCommodity.getTextInfo();
        if (textInfo2 == null || (title = textInfo2.getTitle()) == null) {
            title = "更多同款";
        }
        textView.setText(title);
    }
}
