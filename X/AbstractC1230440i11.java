package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.related.adapter.RecycleViewParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i11, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1230440i11 extends RecyclerView.ViewHolder {
    public final Fragment a;
    public final RecycleViewParams b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1230440i11(View v, Fragment fragment, RecycleViewParams recycleViewParams) {
        RecycleViewParams.ColorStyle colorStyle;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        super(v);
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = recycleViewParams;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(itemView);
        RecycleViewParams recycleViewParams2 = this.b;
        if (recycleViewParams2 != null) {
            colorStyle = recycleViewParams2.LIZIZ;
        } else {
            colorStyle = null;
        }
        if (colorStyle == RecycleViewParams.ColorStyle.DARK) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#242630");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
        }
        c1317904z0LIZ.LIZJ.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        c1317904z0LIZ.LIZJ.setCornerRadius(C1230420i0z.u);
        c1317904z0LIZ.LIZJ();
    }
}
