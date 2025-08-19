package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.config.QrCodeDynamicModel;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eTm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1094510eTm implements InterfaceC1094520eTn {
    public static final C1094510eTm LIZ = new C1094510eTm();

    @Override // X.InterfaceC1094520eTn
    public final int LIZIZ() {
        return 40;
    }

    @Override // X.InterfaceC1094520eTn
    public final ViewGroup LIZ(ShareQrcodeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Activity context = config.getContext();
        QrCodeDynamicModel dymModel = config.getDymModel();
        QrShowInfo qrShowInfo = config.getQrShowInfo();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d33b5, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ll8);
        if (imageView != null) {
            imageView.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.ll8)));
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.k92);
        if (imageView2 != null) {
            imageView2.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(-1));
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._1qa_res_0x7f0ab453);
        if (textView != null) {
            textView.setText(qrShowInfo.f);
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_i_res_0x7f0abdf6)).setText(qrShowInfo.g);
        viewGroup.measure(View.MeasureSpec.makeMeasureSpec((int) UIUtils.dip2Px(context, 375.0f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) UIUtils.dip2Px(context, 666.0f), 1073741824));
        viewGroup.layout(0, 0, viewGroup.getMeasuredWidth(), viewGroup.getMeasuredHeight());
        return viewGroup;
    }

    @Override // X.InterfaceC1094520eTn
    public final ViewGroup LIZLLL(ShareQrcodeConfig config) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(config, "config");
        Activity context = config.getContext();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d33b4, new FrameLayout(context));
        if (!(viewInflate instanceof ViewGroup) || (viewGroup = (ViewGroup) viewInflate) == null) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
        config.getQrShowInfo();
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.uje);
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
            dmtStatusView.setVisibility(0);
            dmtStatusView.showLoading();
        }
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.p1p);
        if (remoteImageView != null) {
            if (TiktokSkinHelper.isNightMode()) {
                C1122900fDZ.LJFF.getClass();
                C1122900fDZ.LJFF(remoteImageView, "dou_icon_dark.png", "https://p26-douyinug.byteimg.com/tos-cn-i-z7tjxiuuom/dou_icon_dark.png~tplv-z7tjxiuuom-image.image");
            } else {
                C1122900fDZ.LJFF.getClass();
                C1122900fDZ.LJFF(remoteImageView, "dou_icon_light.png", "https://p26-douyinug.byteimg.com/tos-cn-i-z7tjxiuuom/dou_icon_light.png~tplv-z7tjxiuuom-image.image");
            }
        }
        int iPx2dip = UIUtils.px2dip(context, ScreenUtils.getScreenHeight(config.getContext()));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.r_q);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && iPx2dip < 812) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            layoutParams.height = (layoutParams.height * iPx2dip) / 812;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setPadding(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getPaddingLeft(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getPaddingTop(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getPaddingRight(), (int) UIUtils.dip2Px(config.getContext(), 20.0f));
        }
        return viewGroup;
    }

    @Override // X.InterfaceC1094520eTn
    public final void LJ(int i, ShareQrcodeConfig config) {
        ViewGroup viewGroupLIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(config, "config");
        if (i == R.id.k92 && (viewGroupLIZ = config.getDymModel().LIZ()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.d3x)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1094520eTn
    public final void LIZJ(boolean z, ShareQrcodeConfig config) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(config, "config");
        config.getQrShowInfo().setQrDataLoadFinish(z);
        ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
        if (viewGroupLIZ != null && (dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.uje)) != null) {
            dmtStatusView.reset();
            dmtStatusView.setVisibility(8);
        }
        if (z) {
            ViewGroup viewGroupLIZ2 = config.getDymModel().LIZ();
            if (viewGroupLIZ2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ2, R.id.u_n)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
        } else {
            ViewGroup viewGroupLIZ3 = config.getDymModel().LIZ();
            if (viewGroupLIZ3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ3, R.id.u_4)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
        }
        config.getQrShowInfo().setQrDataLoadFinish(z);
    }
}
