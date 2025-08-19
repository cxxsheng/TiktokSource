package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LppAdaptLargeFontModeExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eAn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082740eAn extends RecyclerView.ViewHolder {
    public final DuxRadiusImageView a;
    public final DuxTextView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1082740eAn(View itemView) {
        Float f;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DuxRadiusImageView duxRadiusImageView = (DuxRadiusImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = duxRadiusImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kmc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = duxTextView;
        LppAdaptLargeFontModeExp.LIZ.getClass();
        if (LppAdaptLargeFontModeExp.LIZ()) {
            if (LppAdaptLargeFontModeExp.LIZLLL()) {
                LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
                longPressPanelUtils.getClass();
                f = null;
                LongPressPanelUtils.LJIJ(longPressPanelUtils, duxRadiusImageView, Integer.valueOf(((Number) LongPressPanelUtils.LJIILL.getValue()).intValue()), null, null, 12);
            } else {
                LongPressPanelUtils longPressPanelUtils2 = LongPressPanelUtils.LIZ;
                longPressPanelUtils2.getClass();
                f = null;
                LongPressPanelUtils.LJIJ(longPressPanelUtils2, duxRadiusImageView, Integer.valueOf(LongPressPanelUtils.LJ()), null, null, 12);
            }
            LongPressPanelUtils.LIZ.getClass();
            LongPressPanelUtils.LJIILLIIL(duxTextView, f);
        }
    }
}
