package X;

import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ProfileTabLongPressPanelExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10KR, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10KR extends C1DXP {
    public final String L0;
    public final C10KS P0;
    public ImageView V0;

    @Override // X.C1DXP
    public final boolean t2() {
        return ProfileTabLongPressPanelExp.LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1DXP
    public final void x2(View view) {
        super.x2(view);
        C10KS c10ks = this.P0;
        String str = this.L0;
        Aweme aweme = (Aweme) this.a;
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        c10ks.getClass();
        C10KS.LIZ(aweme, str, "click");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10KR(View view, String str, C10KS itemMobHelper, InterfaceC1477705jg interfaceC1477705jg) {
        super(view, str, interfaceC1477705jg);
        Intrinsics.checkNotNullParameter(itemMobHelper, "itemMobHelper");
        this.L0 = str;
        this.P0 = itemMobHelper;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1DXP
    public final void p2(Aweme aweme, int i, boolean z, String str, boolean z2, int i2) {
        super.p2(aweme, i, z, str, z2, i2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fcj);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3gk_res_0x7f0abf60);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2jn_res_0x7f0ab98f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4oo_res_0x7f0ac6f7);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.phr);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yxv);
        this.V0 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lkw);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.i_m_res_0x7f0a3f43);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4gk_res_0x7f0ac5b3);
        int i3 = 8;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(8);
        }
        ImageView imageView2 = this.V0;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (aweme != null) {
            C10KS c10ks = this.P0;
            String str2 = this.L0;
            c10ks.getClass();
            String strLJFF = C21629519e6.LJFF(aweme);
            if (StringUtilKt.isNotNullOrEmpty(strLJFF)) {
                if (!c10ks.LIZ.contains(strLJFF)) {
                    Set<String> set = c10ks.LIZ;
                    Intrinsics.checkNotNull(strLJFF);
                    set.add(strLJFF);
                    C10KS.LIZ(aweme, str2, "show");
                }
            } else {
                C10KS.LIZ(aweme, str2, "show");
            }
        }
        ImageView imageView3 = this.V0;
        if (imageView3 != null) {
            if (C1073000dv5.LIZJ((Aweme) this.a)) {
                ImageView imageView4 = this.V0;
                if (imageView4 != null) {
                    imageView4.setImageResource(R.drawable.__res_0x7f085140);
                }
            } else {
                if (C21629519e6.LJJIJL((Aweme) this.a)) {
                    ImageView imageView5 = this.V0;
                    if (imageView5 != null) {
                        imageView5.setImageResource(R.drawable.__res_0x7f0850f0);
                    }
                }
                imageView3.setVisibility(i3);
            }
            i3 = 0;
            imageView3.setVisibility(i3);
        }
        F2(aweme);
    }
}
