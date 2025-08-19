package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.CommodityText;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YWp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879800YWp extends C0YJO {
    public static final /* synthetic */ int w = 0;

    @Override // X.C0YJO
    public final void C2(String buttonType, String str) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
    }

    @Override // X.C0YJO, X.InterfaceC877010YLw
    public final void LJJIL() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C879800YWp(View itemView) {
        super(itemView, null, 254);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // X.C0YJO
    public final void s2(SearchAggregateCommodity searchAggregateCommodity, int i) throws Resources.NotFoundException {
        String string;
        Resources resources;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.iqq);
        CommodityText textInfo = searchAggregateCommodity.getTextInfo();
        if (textInfo == null || (string = textInfo.getTitle()) == null) {
            Context context = getContext();
            if (context != null && (resources = context.getResources()) != null) {
                string = resources.getString(R.string.__res_0x7f116716);
            } else {
                string = null;
            }
        }
        textView.setText(string);
    }
}
