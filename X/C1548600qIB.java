package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel;
import com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qIB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1548600qIB extends C1548610qIC {
    public final Lazy LJIIIIZZ;

    @Override // X.InterfaceC1543920qAd
    public final void LIZIZ(final SSWebView sSWebView) {
        boolean z;
        InterfaceC1548580qI9 interfaceC1548580qI9 = (InterfaceC1548580qI9) this.LJIIIIZZ.getValue();
        if (interfaceC1548580qI9 != null) {
            if (this.LJI != null && sSWebView == null) {
                z = true;
            } else {
                z = false;
            }
            interfaceC1548580qI9.LIZIZ(z);
        }
        if (sSWebView != null) {
            sSWebView.setDownloadListener(new DownloadListener() { // from class: X.0qIA
                @Override // android.webkit.DownloadListener
                public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    InterfaceC1548580qI9 interfaceC1548580qI92 = (InterfaceC1548580qI9) this.a.LJIIIIZZ.getValue();
                    if (interfaceC1548580qI92 != null) {
                        interfaceC1548580qI92.LIZJ(str, str2, str4, sSWebView.getUrl());
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC1543920qAd
    public final void LIZJ(View containerView, SSWebView sSWebView) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        InterfaceC1548580qI9 interfaceC1548580qI9 = (InterfaceC1548580qI9) this.LJIIIIZZ.getValue();
        if (interfaceC1548580qI9 != null) {
            interfaceC1548580qI9.unBind();
        }
    }

    @Override // X.InterfaceC1543920qAd
    public final void LIZ(View containerView, SSWebView sSWebView) {
        C1548480qHz c1548480qHz;
        C1545410qD2 c1545410qD2;
        Bundle params;
        long jLongValue;
        String value;
        String strLJIIJJI;
        String strLJIILIIL;
        ViewGroup viewGroup;
        TextView statusBarTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        StringParam stringParamLJII;
        C1512440pLr c1512440pLrLJ;
        Long value2;
        boolean zBooleanValue;
        InterfaceC1548620qID interfaceC1548620qID;
        boolean z;
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        InterfaceC1548580qI9 interfaceC1548580qI9 = (InterfaceC1548580qI9) this.LJIIIIZZ.getValue();
        if (interfaceC1548580qI9 != null) {
            if (this.LJI != null && sSWebView == null) {
                z = true;
            } else {
                z = false;
            }
            interfaceC1548580qI9.LIZIZ(z);
        }
        InterfaceC1548580qI9 interfaceC1548580qI92 = (InterfaceC1548580qI9) this.LJIIIIZZ.getValue();
        if (interfaceC1548580qI92 != null) {
            Context context = this.LIZLLL;
            if (context == null) {
                context = containerView.getContext();
            }
            Intrinsics.checkNotNull(context);
            C1544560qBf c1544560qBf = this.LJ;
            TextView textView = null;
            if (c1544560qBf instanceof C1548480qHz) {
                c1548480qHz = (C1548480qHz) c1544560qBf;
            } else {
                c1548480qHz = null;
            }
            BDXWebKitModel bDXWebKitModel = this.LJFF;
            if (bDXWebKitModel instanceof C1545410qD2) {
                c1545410qD2 = (C1545410qD2) bDXWebKitModel;
            } else {
                c1545410qD2 = null;
            }
            ContextProviderFactory contextProviderFactory = this.LIZJ;
            if (contextProviderFactory != null && (interfaceC1548620qID = (InterfaceC1548620qID) contextProviderFactory.provideInstance(InterfaceC1548620qID.class)) != null) {
                params = interfaceC1548620qID.getParams();
            } else {
                params = null;
            }
            Bundle bundle = new Bundle();
            if (params != null) {
                bundle.putAll(params);
            }
            if (c1545410qD2 != null) {
                BooleanParam booleanParam = c1545410qD2.LJJJJ;
                if (booleanParam == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hideWebButton");
                }
                Boolean value3 = booleanParam.getValue();
                if (value3 != null) {
                    zBooleanValue = value3.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                bundle.putBoolean("hide_web_button", zBooleanValue);
            }
            if (c1548480qHz != null && (c1512440pLrLJ = c1548480qHz.LJ()) != null && (value2 = c1512440pLrLJ.getValue()) != null) {
                jLongValue = value2.longValue();
            } else {
                jLongValue = 0;
            }
            bundle.putLong("ad_id", jLongValue);
            String strLJIIIZ = "";
            if (c1548480qHz == null || (stringParamLJII = c1548480qHz.LJII()) == null || (value = stringParamLJII.getValue()) == null) {
                value = "";
            }
            bundle.putString("aweme_creative_id", value);
            if (c1548480qHz != null) {
                strLJIIJJI = c1548480qHz.LJIIJJI();
            } else {
                strLJIIJJI = null;
            }
            bundle.putString("aweme_group_id", strLJIIJJI);
            if (c1548480qHz != null) {
                strLJIILIIL = c1548480qHz.LJIILIIL();
            } else {
                strLJIILIIL = null;
            }
            bundle.putString("bundle_download_app_log_extra", strLJIILIIL);
            bundle.putInt("bundle_link_mode", 0);
            if (c1548480qHz != null) {
                strLJIIIZ = c1548480qHz.LJIIIZ();
            }
            bundle.putString("aweme_package_name", strLJIIIZ);
            if (this.LIZ == null) {
                AbsDownloadStatusBarProvider absDownloadStatusBarProvider = this.LJII;
                if (absDownloadStatusBarProvider == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = absDownloadStatusBarProvider.getStatusBarContainer()) == null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.v9q);
                }
                this.LIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }
            View view = this.LIZ;
            if (view instanceof ViewGroup) {
                viewGroup = (ViewGroup) view;
            } else {
                viewGroup = null;
            }
            if (this.LIZIZ == null) {
                AbsDownloadStatusBarProvider absDownloadStatusBarProvider2 = this.LJII;
                if (absDownloadStatusBarProvider2 == null || (statusBarTextView = absDownloadStatusBarProvider2.getStatusBarTextView()) == null) {
                    statusBarTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.v9r);
                }
                this.LIZIZ = statusBarTextView;
            }
            TextView textView2 = this.LIZIZ;
            if (textView2 instanceof TextView) {
                textView = textView2;
            }
            interfaceC1548580qI92.LIZ(context, bundle, viewGroup, textView);
        }
    }

    public C1548600qIB(Context context, C1544560qBf c1544560qBf, C1543400q9n c1543400q9n, BDXLynxKitModel bDXLynxKitModel, AbsDownloadStatusBarProvider absDownloadStatusBarProvider) {
        super(context, c1544560qBf, c1543400q9n, bDXLynxKitModel, absDownloadStatusBarProvider);
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(239));
    }
}
