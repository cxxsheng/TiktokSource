package X;

import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TCq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public class C747210TCq extends RecyclerView.ViewHolder {
    public final C747180TCn a;
    public final float b;

    public final void i2(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        RadiusLayout radiusLayout = (RadiusLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vcg);
        if (radiusLayout != null) {
            float f = this.b;
            radiusLayout.LJIIIIZZ(0.0f, 0.0f, f, f);
        }
        if (z && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.f_b_res_0x7f0a2c68)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C747210TCq(View view, C747180TCn settingPanelModel) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(settingPanelModel, "settingPanelModel");
        this.a = settingPanelModel;
        this.b = C427150GiE.LIZ(10.0d);
    }

    public final void h2(int i, List<C746740TAv> data) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Intrinsics.checkNotNullParameter(data, "data");
        int i2 = this.a.LIZ;
        if (i == 0 && i == i2 - 1) {
            RadiusLayout radiusLayout = (RadiusLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vcg);
            if (radiusLayout != null) {
                float f = this.b;
                radiusLayout.LJIIIIZZ(f, f, f, f);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.f_b_res_0x7f0a2c68);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        } else if (i == 0) {
            RadiusLayout radiusLayout2 = (RadiusLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vcg);
            if (radiusLayout2 != null) {
                float f2 = this.b;
                radiusLayout2.LJIIIIZZ(f2, f2, 0.0f, 0.0f);
            }
        } else if (i == data.size() - 1 && i == i2) {
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.topMargin = C427150GiE.LIZ(15.5d);
            }
            RadiusLayout radiusLayout3 = (RadiusLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vcg);
            if (radiusLayout3 != null) {
                float f3 = this.b;
                radiusLayout3.LJIIIIZZ(f3, f3, f3, f3);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.f_b_res_0x7f0a2c68);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
        } else if (i == data.size() - 1) {
            i2(false);
        } else if (i == i2 - 1) {
            i2(true);
        } else if (i == i2) {
            ViewGroup.LayoutParams layoutParams2 = this.itemView.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.topMargin = C427150GiE.LIZ(15.5d);
            }
            RadiusLayout radiusLayout4 = (RadiusLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vcg);
            if (radiusLayout4 != null) {
                float f4 = this.b;
                radiusLayout4.LJIIIIZZ(f4, f4, 0.0f, 0.0f);
            }
        }
        CommonItemView commonItemView = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.eco);
        if (commonItemView != null) {
            PrivacyPermissionService.LIZIZ.LJJLI(commonItemView);
            TextView tvwLeft = commonItemView.getTvwLeft();
            if (tvwLeft != null) {
                tvwLeft.setTypeface(Typeface.DEFAULT);
            }
        }
    }
}
