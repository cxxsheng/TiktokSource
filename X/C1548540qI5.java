package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.data.base.model.extra.CommonExtraParamsBundle;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qI5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1548540qI5 extends C1548550qI6 {
    public final Lazy LJII;

    @Override // X.InterfaceC1543880qAZ
    public final void LIZJ(View containerView) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        InterfaceC1548580qI9 interfaceC1548580qI9 = (InterfaceC1548580qI9) this.LJII.getValue();
        if (interfaceC1548580qI9 != null) {
            interfaceC1548580qI9.unBind();
        }
    }

    @Override // X.InterfaceC1543880qAZ
    public final void LIZIZ(final SSWebView sSWebView) {
        boolean z;
        InterfaceC1548580qI9 interfaceC1548580qI9 = (InterfaceC1548580qI9) this.LJII.getValue();
        if (interfaceC1548580qI9 != null) {
            if (this.LIZLLL != null && sSWebView == null) {
                z = true;
            } else {
                z = false;
            }
            interfaceC1548580qI9.LIZIZ(z);
        }
        if (sSWebView != null) {
            sSWebView.setDownloadListener(new DownloadListener() { // from class: X.0qI7
                @Override // android.webkit.DownloadListener
                public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    InterfaceC1548580qI9 interfaceC1548580qI92 = (InterfaceC1548580qI9) this.a.LJII.getValue();
                    if (interfaceC1548580qI92 != null && interfaceC1548580qI92.LIZJ(str, str2, str4, sSWebView.getUrl())) {
                        return;
                    }
                    SifLogger.d("SifDownloadPresenter", "adDownloadHandler handleWebDownload return false");
                }
            });
        }
    }

    @Override // X.InterfaceC1543880qAZ
    public final void LIZ(View containerView, SSWebView sSWebView) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C1548490qI0 c1548490qI0;
        C1545420qD3 c1545420qD3;
        Bundle params;
        long jLongValue;
        String strLJIIIIZZ;
        String strLJIIIZ;
        String strLJI;
        ViewGroup viewGroup;
        C1512440pLr c1512440pLrLIZLLL;
        Long value;
        C1512440pLr c1512440pLrLIZIZ;
        Long value2;
        boolean zBooleanValue;
        InterfaceC1544320qBH interfaceC1544320qBH;
        boolean z;
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        InterfaceC1548580qI9 interfaceC1548580qI9 = (InterfaceC1548580qI9) this.LJII.getValue();
        boolean z2 = true;
        if (interfaceC1548580qI9 != null) {
            if (this.LIZLLL != null && sSWebView == null) {
                z = true;
            } else {
                z = false;
            }
            interfaceC1548580qI9.LIZIZ(z);
        }
        InterfaceC1548580qI9 interfaceC1548580qI92 = (InterfaceC1548580qI9) this.LJII.getValue();
        if (interfaceC1548580qI92 != null) {
            Context context = this.LIZ;
            if (context == null) {
                context = containerView.getContext();
            }
            Intrinsics.checkNotNull(context);
            CommonExtraParamsBundle commonExtraParamsBundle = this.LIZIZ;
            if (commonExtraParamsBundle instanceof C1548490qI0) {
                c1548490qI0 = (C1548490qI0) commonExtraParamsBundle;
            } else {
                c1548490qI0 = null;
            }
            BDXWebKitModel bDXWebKitModel = this.LIZJ;
            if (bDXWebKitModel instanceof C1545420qD3) {
                c1545420qD3 = (C1545420qD3) bDXWebKitModel;
            } else {
                c1545420qD3 = null;
            }
            ContextProviderFactory contextProviderFactory = this.LJI;
            if (contextProviderFactory != null && (interfaceC1544320qBH = (InterfaceC1544320qBH) contextProviderFactory.provideInstance(InterfaceC1544320qBH.class)) != null) {
                params = interfaceC1544320qBH.getParams();
            } else {
                params = null;
            }
            Bundle bundle = new Bundle();
            if (params != null) {
                bundle.putAll(params);
            }
            if (c1545420qD3 != null) {
                BooleanParam booleanParam = c1545420qD3.LJJIZ;
                if (booleanParam == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hideWebButton");
                    booleanParam = null;
                }
                Boolean value3 = booleanParam.getValue();
                if (value3 != null) {
                    zBooleanValue = value3.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                bundle.putBoolean("hide_web_button", zBooleanValue);
            }
            long jLongValue2 = 0;
            if (c1548490qI0 != null && (c1512440pLrLIZIZ = c1548490qI0.LIZIZ()) != null && (value2 = c1512440pLrLIZIZ.getValue()) != null) {
                jLongValue = value2.longValue();
            } else {
                jLongValue = 0;
            }
            bundle.putLong("ad_id", jLongValue);
            if (c1548490qI0 != null && (c1512440pLrLIZLLL = c1548490qI0.LIZLLL()) != null && (value = c1512440pLrLIZLLL.getValue()) != null) {
                jLongValue2 = value.longValue();
            }
            bundle.putString("aweme_creative_id", String.valueOf(jLongValue2));
            if (c1548490qI0 != null) {
                strLJIIIIZZ = c1548490qI0.LJIIIIZZ();
            } else {
                strLJIIIIZZ = null;
            }
            bundle.putString("aweme_group_id", strLJIIIIZZ);
            if (c1548490qI0 != null) {
                strLJIIIZ = c1548490qI0.LJIIIZ();
            } else {
                strLJIIIZ = null;
            }
            bundle.putString("bundle_download_app_log_extra", strLJIIIZ);
            bundle.putInt("bundle_link_mode", 0);
            if (c1548490qI0 != null) {
                strLJI = c1548490qI0.LJI();
            } else {
                strLJI = null;
            }
            bundle.putString("aweme_package_name", strLJI);
            if (this.LJ == null) {
                this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.ybb);
            }
            View view = this.LJ;
            if (view instanceof ViewGroup) {
                viewGroup = (ViewGroup) view;
            } else {
                viewGroup = null;
            }
            if (this.LJFF == null) {
                this.LJFF = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.ybc);
            }
            TextView textView = this.LJFF;
            if (!(textView instanceof TextView)) {
                textView = null;
            }
            interfaceC1548580qI92.LIZ(context, bundle, viewGroup, textView);
        }
        IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZ(IAppContextDepend.class);
        if (iAppContextDepend == null || !iAppContextDepend.isDebug()) {
            z2 = false;
        }
        if (z2) {
            View view2 = this.LJ;
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ya__res_0x7f0a9efa)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                return;
            }
            return;
        }
        View view3 = this.LJ;
        if (view3 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ya__res_0x7f0a9efa)) == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
    }

    public C1548540qI5(Context context, C1548490qI0 c1548490qI0, C1545420qD3 c1545420qD3, C1548510qI2 c1548510qI2) {
        super(context, c1548490qI0, c1545420qD3, c1548510qI2);
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(ReportExperiment.MASK_REPORT));
    }
}
