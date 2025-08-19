package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS168S0100000_31;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadServiceImpl;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qwI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1573470qwI {
    public final C1569520qpv LIZ;
    public final Activity LIZIZ;
    public boolean LIZJ;
    public final AObjectS168S0100000_31 LIZLLL;
    public InterfaceC1553110qPS LJ;

    public final void LIZLLL() {
        C1569520qpv c1569520qpv;
        if (!this.LIZJ && (c1569520qpv = this.LIZ) != null && c1569520qpv.LIZLLL > 0 && !TiktokSkinHelper.isNightMode()) {
            StatusBarUtil.LJ(this.LIZIZ, true);
        }
    }

    public final void LIZJ(View view) {
        User user;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m26);
        C1569520qpv c1569520qpv = this.LIZ;
        if (c1569520qpv != null && (user = c1569520qpv.LJI) != null && user.getFollowStatus() == 1) {
            imageView.setImageResource(R.drawable.__res_0x7f083344);
            imageView.getLayoutParams().width = (int) UIUtils.dip2Px(imageView.getContext(), 71.0f);
        } else {
            imageView.setImageResource(R.drawable.__res_0x7f083343);
            imageView.getLayoutParams().width = (int) UIUtils.dip2Px(imageView.getContext(), 56.0f);
        }
    }

    public C1573470qwI(C1569520qpv c1569520qpv, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZJ = true;
        this.LIZ = c1569520qpv;
        this.LIZIZ = activity;
        this.LIZLLL = new AObjectS168S0100000_31(this, 10);
    }

    public final void LIZ(View view, Runnable backDelegate) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroupLIZJ;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        ViewGroup viewGroupJh;
        View viewLIZIZ;
        InterfaceC879330YUu interfaceC879330YUu;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(backDelegate, "backDelegate");
        C1569520qpv c1569520qpv = this.LIZ;
        if (c1569520qpv == null || c1569520qpv.LIZLLL <= 0) {
            return;
        }
        InterfaceC1553110qPS interfaceC1553110qPS = this.LJ;
        if (interfaceC1553110qPS == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = interfaceC1553110qPS.LIZ()) == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v90);
        }
        InterfaceC1553110qPS interfaceC1553110qPS2 = this.LJ;
        if ((interfaceC1553110qPS2 == null || (viewGroupLIZJ = interfaceC1553110qPS2.LIZJ()) == null) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null || (viewGroupLIZJ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.v9u)) == null)) {
            return;
        }
        Context context = view.getContext();
        if (context == null || !(context instanceof Activity) || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = AdViewPreloadServiceImpl.LJ().LIZLLL((Activity) context, R.layout.__res_0x7f0d2c3a, "FeedAd_RealUserTitleBar", viewGroupLIZJ, false, 0)) == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), R.layout.__res_0x7f0d2c3a, viewGroupLIZJ, false);
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundResource(R.color.BGPrimary);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C1569520qpv c1569520qpv2 = this.LIZ;
        if (c1569520qpv2 != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_back);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(backDelegate, 1367));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nf0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(c1569520qpv2, 1368));
            }
            SmartAvatarBorderView smartAvatarBorderView = (SmartAvatarBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.user_avatar);
            smartAvatarBorderView.setBorderWidthPx(1);
            smartAvatarBorderView.setBorderColor(R.color.BGInput);
            smartAvatarBorderView.LJI(c1569520qpv2.LIZIZ, smartAvatarBorderView.getLayoutParams().width, smartAvatarBorderView.getLayoutParams().height, "", true);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m26);
            LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS42S0100000_4(c1569520qpv2, 140));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_name)).setText(c1569520qpv2.LIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartAvatarBorderView, new ACListenerS40S0100000_2(c1569520qpv2, 1369));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_name), new ACListenerS40S0100000_2(c1569520qpv2, 1370));
        }
        C1569520qpv c1569520qpv3 = this.LIZ;
        if (c1569520qpv3 != null && (interfaceC879330YUu = c1569520qpv3.LJFF) != null) {
            interfaceC879330YUu.LIZ(new InterfaceC2072407xP() { // from class: X.0qwK
                @Override // X.InterfaceC2072407xP
                public final void onFollowFail(Exception exc) {
                }

                @Override // X.InterfaceC2072407xP
                public final void onFollowSuccess(FollowStatus followStatus) {
                    User user;
                    C1569520qpv c1569520qpv4 = this.a.LIZ;
                    if (c1569520qpv4 != null && (user = c1569520qpv4.LJI) != null) {
                        user.setFollowStatus(followStatus.getFollowStatus());
                    }
                    C1573470qwI c1573470qwI = this.a;
                    View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    Intrinsics.checkNotNull(view2);
                    c1573470qwI.LIZJ(view2);
                }
            });
        }
        c1569520qpv.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        InterfaceC1553110qPS interfaceC1553110qPS3 = this.LJ;
        if (interfaceC1553110qPS3 != null && (viewLIZIZ = interfaceC1553110qPS3.LIZIZ()) != null) {
            viewLIZIZ.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9v);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
        }
        viewGroupLIZJ.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 0);
        InterfaceC1553110qPS interfaceC1553110qPS4 = this.LJ;
        if (interfaceC1553110qPS4 != null && (viewGroupJh = interfaceC1553110qPS4.jh()) != null) {
            viewGroupJh.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v91);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(8);
        }
    }

    public static void LIZIZ(User user, View view, C1569520qpv realUserModel) {
        Intrinsics.checkNotNullParameter(realUserModel, "realUserModel");
        if (realUserModel.LIZLLL > 0 && user != null && view != null) {
            String enterpriseVerifyReason = user.getEnterpriseVerifyReason();
            int i = realUserModel.LIZJ;
            float f = i / 10000.0f;
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1_5_res_0x7f0ab80e);
            if (i >= 10000) {
                textView.setText(view.getContext().getResources().getString(R.string.__res_0x7f113164, Float.valueOf(f)));
            } else {
                textView.setText(view.getContext().getResources().getString(R.string.__res_0x7f1125e7, C10W6.LIZLLL(user)));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(realUserModel, 1366));
            if (StringUtilsKt.isNonNullOrEmpty(enterpriseVerifyReason)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m24).setVisibility(0);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m24).setVisibility(8);
            }
        }
    }
}
