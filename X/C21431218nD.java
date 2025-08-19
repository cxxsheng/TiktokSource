package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.18nD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21431218nD implements InterfaceC1331650keG {
    public static final C21431218nD LIZ = new C21431218nD();

    @Override // X.InterfaceC1331650keG
    public final void reset() {
        C21431318nE.LIZ = null;
        C21431318nE.LIZIZ = null;
        C21431318nE.LIZJ = null;
        C21431318nE.LIZLLL = null;
    }

    @Override // X.InterfaceC1331650keG
    public final void LIZ(Window window) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            LIZJ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, false);
        }
    }

    public static void LIZLLL(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if ((view instanceof FrameLayout) && view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._8a_res_0x7f0a05b1)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) view, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }

    @Override // X.InterfaceC1331650keG
    public final void LIZIZ(View view, Bundle bundle) {
        if (bundle == null) {
            reset();
            LIZLLL(view);
            return;
        }
        String string = bundle.getString("csj_host_back");
        String string2 = bundle.getString("csj_host_icon");
        String string3 = bundle.getString("csj_host_appname");
        String string4 = bundle.getString("ad_data_params");
        C21431318nE.LIZ = string;
        C21431318nE.LIZIZ = string2;
        C21431318nE.LIZJ = string3;
        C21431318nE.LIZLLL = string4;
        LIZJ(view, true);
    }

    public final void LJFF(Bundle bundle, Bundle bundle2) {
        bundle2.putString("csj_host_back", bundle.getString("csj_host_back"));
        bundle2.putString("csj_host_icon", bundle.getString("csj_host_icon"));
        bundle2.putString("csj_host_appname", bundle.getString("csj_host_appname"));
        bundle2.putString("ad_data_params", bundle.getString("ad_data_params"));
    }

    public final void LIZJ(View view, boolean z) {
        ViewGroup viewGroup;
        String str = C21431318nE.LIZ;
        String str2 = C21431318nE.LIZIZ;
        String str3 = C21431318nE.LIZJ;
        String str4 = C21431318nE.LIZLLL;
        if (str != null && str.length() != 0) {
            if ((view instanceof FrameLayout) && (viewGroup = (ViewGroup) view) != null) {
                C2221408gL c2221408gL = (C2221408gL) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._8a_res_0x7f0a05b1);
                if (c2221408gL != null) {
                    c2221408gL.LIZIZ(str, str2, str3, str4, z);
                    return;
                }
                Context context = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C2221408gL c2221408gL2 = new C2221408gL(context);
                c2221408gL2.setId(R.id._8a_res_0x7f0a05b1);
                SceneContextHookUtil.setViewInvokePoint(c2221408gL2, "com.ss.android.ugc.aweme.commercialize.back.AdBackThirdPartyAppController.addBackBtn()");
                c2221408gL2.LIZIZ(str, str2, str3, str4, z);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BalanceExecutionNormalLow.ID, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.gravity = 80;
                viewGroup.addView(c2221408gL2, layoutParams);
                return;
            }
            return;
        }
        LIZLLL(view);
        reset();
    }

    public final void LJ(Window window, Intent intent) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        String queryParameter;
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            if (intent == null) {
                reset();
                LIZLLL(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                return;
            }
            String stringExtra = intent.getStringExtra("uri_string");
            if (stringExtra != null && stringExtra.length() != 0) {
                Uri uri = Uri.parse(stringExtra);
                String queryParameter2 = uri.getQueryParameter("csj_host_back");
                String queryParameter3 = uri.getQueryParameter("csj_host_icon");
                String queryParameter4 = uri.getQueryParameter("csj_host_appname");
                String queryParameter5 = uri.getQueryParameter("url");
                if (queryParameter5 != null && queryParameter5.length() != 0) {
                    queryParameter = Uri.parse(queryParameter5).getQueryParameter("_toutiao_params");
                } else {
                    queryParameter = null;
                }
                C21431318nE.LIZ = queryParameter2;
                C21431318nE.LIZIZ = queryParameter3;
                C21431318nE.LIZJ = queryParameter4;
                C21431318nE.LIZLLL = queryParameter;
            } else {
                reset();
            }
            LIZJ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, true);
        }
    }
}
