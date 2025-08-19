package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kYN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328000kYN extends RecyclerView.ViewHolder {
    public final CommonItemView a;
    public final CommonItemView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1328000kYN(C1327990kYM c1327990kYM, View itemView, boolean z) {
        Drawable drawableMutate;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._12x_res_0x7f0ab64c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        CommonItemView commonItemView = (CommonItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = commonItemView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2e9_res_0x7f0ab8da);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        CommonItemView commonItemView2 = (CommonItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = commonItemView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._12y_res_0x7f0ab64d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2uf_res_0x7f0abb44);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (z) {
            commonItemView2.setVisibility(8);
        }
        c1327990kYM.LLLLIL(commonItemView);
        c1327990kYM.LLLLIL(commonItemView2);
        Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f08512e);
        if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            drawableMutate.setBounds(0, 0, ProfileLargeFontModeUtil.LJIIZILJ(15), ProfileLargeFontModeUtil.LJIIZILJ(15));
            textView.setCompoundDrawablesRelative(drawableMutate, null, null, null);
        }
        ProfileLargeFontModeUtil.LIZ.getClass();
        textView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(13));
        textView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(13));
    }
}
