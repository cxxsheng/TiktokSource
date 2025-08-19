package X;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.minigame.merge.miniapp.permission.PermissionSettingActivity;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.view.AppbrandSwitch;

/* renamed from: X.0JDJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final /* synthetic */ class C0JDJ implements C0JDE {
    public final /* synthetic */ PermissionSettingActivity LIZ;

    public /* synthetic */ C0JDJ(PermissionSettingActivity permissionSettingActivity) {
        this.LIZ = permissionSettingActivity;
    }

    @Override // X.C0JDE
    public final View LIZ(LayoutInflater layoutInflater, LinearLayout linearLayout, PermissionSettingActivity.PermissionData permissionData) throws Throwable {
        TextView textView;
        PermissionSettingActivity permissionSettingActivity = this.LIZ;
        permissionSettingActivity.getClass();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2590, linearLayout, false);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qxa)).setText(permissionData.name);
        if (!TextUtils.isEmpty(permissionData.tip)) {
            if (permissionData.isLongTip) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qw__res_0x7f0a6fff);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qw_);
            } else {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qw__res_0x7f0a6ffd);
            }
            if (textView != null) {
                textView.setVisibility(0);
                textView.setText(permissionData.tip);
            }
        }
        AppbrandSwitch appbrandSwitch = (AppbrandSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qw__res_0x7f0a7000);
        appbrandSwitch.setTag(Integer.valueOf(permissionData.permission));
        appbrandSwitch.setChecked(permissionData.isGranted);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(appbrandSwitch, permissionSettingActivity);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
