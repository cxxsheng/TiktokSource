package com.bytedance.android.live.broadcast.dialog;

import X.C189F;
import X.C189R;
import X.C212791189a;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS80S0100000_43;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnnounceRedPackageLinkDialog extends AnnounceBottomDialogFragment {
    public static final C189R Companion = new C189R();
    public static final String tag = "AnnounceRedPackageDialog";
    public TextView announceHint;
    public View cancelLayout;
    public C212791189a config;
    public TextView linkTextview;

    public final TextView getAnnounceHint() {
        return this.announceHint;
    }

    public final View getCancelLayout() {
        return this.cancelLayout;
    }

    public final C212791189a getConfig() {
        return this.config;
    }

    public final TextView getLinkTextview() {
        return this.linkTextview;
    }

    public final void setAnnounceHint(TextView textView) {
        this.announceHint = textView;
    }

    public final void setCancelLayout(View view) {
        this.cancelLayout = view;
    }

    public final void setConfig(C212791189a c212791189a) {
        this.config = c212791189a;
    }

    public final void setLinkTextview(TextView textView) {
        this.linkTextview = textView;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        String str;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d40b2, viewGroup, false);
        this.linkTextview = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2kv_res_0x7f0ab9c1);
        this.cancelLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b5b);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vrv);
        this.announceHint = textView;
        if (textView != null) {
            String value = new SettingKey<String>() { // from class: X.0r2b
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            textView.setText(value);
        }
        View view = this.cancelLayout;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 187));
        }
        C212791189a c212791189a = this.config;
        if (c212791189a != null && c212791189a.LIZJ) {
            TextView textView2 = this.linkTextview;
            if (textView2 != null) {
                textView2.setText("关联红包");
            }
            TextView textView3 = this.linkTextview;
            if (textView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS80S0100000_43(this, 9));
            }
        } else {
            TextView textView4 = this.linkTextview;
            if (textView4 != null) {
                textView4.setText("取消关联");
            }
            TextView textView5 = this.linkTextview;
            if (textView5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS80S0100000_43(this, 10));
            }
        }
        C212791189a c212791189a2 = this.config;
        if (c212791189a2 != null) {
            boolean z = c212791189a2.LIZJ;
            int i = c212791189a2.LIZ;
            Map map = c212791189a2.LJ;
            if (map == null) {
                map = new HashMap();
            }
            map.put("panel_type", "red_envelope_operate");
            if (z) {
                str = "red_envelope";
            } else {
                str = "cancel_red_envelope";
            }
            map.put("show_type", str);
            C189F.LIZJ(i, map);
            C189F.LJIIJ("livesdk_live_announce_setting_panel_show", map);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
