package X;

import Y.ACListenerS20S0200000_7;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cvj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C333600Cvj extends C0DSC {
    public final InterfaceC333590Cvi d;
    public final LinearLayout e;
    public String f;
    public boolean g;

    public int h2() {
        return 1;
    }

    public final void i2(String str) {
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (this.g) {
            return;
        }
        this.f = str;
        LinearLayout linearLayout = this.e;
        boolean z2 = true;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        C0DU9.LJII(linearLayout, !z);
        if (this.e.getVisibility() == 0) {
            if (BusinessSample.LJIJI() != 2) {
                z2 = false;
            }
            if (z2) {
                LinearLayout linearLayout2 = this.e;
                linearLayout2.setBackgroundResource(R.drawable.__res_0x7f0810db);
                int iLIZ = C357840Dtj.LIZ(Double.valueOf(16.5d));
                linearLayout2.setPadding(iLIZ, 0, iLIZ, 0);
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id.ka__res_0x7f0a4648);
                Intrinsics.checkNotNull(imageView);
                imageView.setVisibility(0);
                imageView.setImageResource(R.drawable.__res_0x7f085b6d);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id._1_d_res_0x7f0ab7f1);
                Context context = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView.setText(PluginResourcesKt.string(context, R.string.__res_0x7f118304));
                Intrinsics.checkNotNull(textView);
                C337470D4s.LJIIIIZZ(15, textView);
                textView.setIncludeFontPadding(false);
                ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id.j4j);
                imageView2.setImageResource(R.drawable.__res_0x7f085b6c);
                Intrinsics.checkNotNull(imageView2);
                ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.width = C357840Dtj.LIZ(16);
                    marginLayoutParams.height = C357840Dtj.LIZ(16);
                    marginLayoutParams.leftMargin = 0;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, marginLayoutParams);
                }
            }
            InterfaceC333590Cvi interfaceC333590Cvi = this.d;
            if (interfaceC333590Cvi != null) {
                interfaceC333590Cvi.LIZ(h2(), null, null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C333600Cvj(View itemView, InterfaceC333590Cvi interfaceC333590Cvi) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.d = interfaceC333590Cvi;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.g03);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = linearLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS20S0200000_7(this, itemView, 28));
    }
}
