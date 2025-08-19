package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.DefaultShareMultiAppResServiceImp;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15k3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20647215k3 implements InterfaceC1094520eTn {
    public static final C20647215k3 LIZ = new C20647215k3();

    @Override // X.InterfaceC1094520eTn
    public final int LIZIZ() {
        return 12;
    }

    @Override // X.InterfaceC1094520eTn
    public final void LJ(int i, ShareQrcodeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC1094520eTn
    public final ViewGroup LIZLLL(ShareQrcodeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Activity context = config.getContext();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3354, new FrameLayout(context));
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._1qa_res_0x7f0ab453)).setText(config.getQrShowInfo().f);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_i_res_0x7f0abdf6)).setText(config.getQrShowInfo().g);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_g_res_0x7f0abdf4)).setText(DefaultShareMultiAppResServiceImp.LIZ().getShareScanTipsRes(context));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.x56);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.cjk);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        return viewGroup;
    }

    @Override // X.InterfaceC1094520eTn
    public final ViewGroup LIZ(ShareQrcodeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Activity context = config.getContext();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3355, new FrameLayout(context));
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._1qa_res_0x7f0ab453);
        if (textView != null) {
            textView.setText(config.getQrShowInfo().f);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._16k_res_0x7f0ab6df);
        if (textView2 != null) {
            textView2.setText(config.getQrShowInfo().g);
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ll8);
        if (imageView != null) {
            imageView.setImageBitmap((Bitmap) ((LinkedHashMap) config.getDymModel().LIZ).get(Integer.valueOf(R.id.ll8)));
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.logo);
        if (imageView2 != null) {
            imageView2.setImageResource(DefaultShareMultiAppResServiceImp.LIZ().getQrcodeDrawableRes());
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_7_res_0x7f0abde7)).setText(DefaultShareMultiAppResServiceImp.LIZ().getShareScanTipsRes(context));
        viewGroup.measure(View.MeasureSpec.makeMeasureSpec(750, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        viewGroup.layout(0, 0, viewGroup.getMeasuredWidth(), viewGroup.getMeasuredHeight());
        return viewGroup;
    }

    @Override // X.InterfaceC1094520eTn
    public final void LIZJ(boolean z, ShareQrcodeConfig config) {
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!z && !config.getQrShowInfo().k) {
            if (!NetworkUtils.isNetworkAvailable(config.getContext())) {
                Toast toast = DuxToast.lastShownToast.get();
                if (toast != null) {
                    toast.cancel();
                }
                DuxToast.showToast(UGFileUtilsKt.getContext(), "网络异常，请稍后再试", (Drawable) null);
            } else {
                Toast toast2 = DuxToast.lastShownToast.get();
                if (toast2 != null) {
                    toast2.cancel();
                }
                DuxToast.showToast(UGFileUtilsKt.getContext(), "分享异常，请稍后再试", (Drawable) null);
            }
        }
        config.getQrShowInfo().setQrDataLoadFinish(z);
        ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
        if (viewGroupLIZ != null && (dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.uje)) != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
            dmtStatusView.setVisibility(8);
        }
    }
}
