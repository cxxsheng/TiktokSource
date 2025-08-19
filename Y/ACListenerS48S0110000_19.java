package Y;

import X.C0VMG;
import X.C796520V6h;
import android.content.DialogInterface;
import android.os.Bundle;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity;

/* loaded from: classes13.dex */
public class ACListenerS48S0110000_19 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS48S0110000_19(SettingAccountAndSafetyActivity settingAccountAndSafetyActivity, boolean z, int i) {
        this.$t = i;
        this.l0 = settingAccountAndSafetyActivity;
        this.z1 = z;
    }

    public static final void onClick$0(ACListenerS48S0110000_19 aCListenerS48S0110000_19, DialogInterface dialogInterface, int i) {
        String str;
        SettingAccountAndSafetyActivity settingAccountAndSafetyActivity = (SettingAccountAndSafetyActivity) aCListenerS48S0110000_19.l0;
        boolean z = aCListenerS48S0110000_19.z1;
        settingAccountAndSafetyActivity.getClass();
        dialogInterface.dismiss();
        if (z) {
            str = "second";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        SettingAccountAndSafetyActivity.k4(0, str, "cancel");
    }

    public static final void onClick$1(ACListenerS48S0110000_19 aCListenerS48S0110000_19, DialogInterface dialogInterface, int i) {
        String str;
        Bundle bundle;
        SettingAccountAndSafetyActivity settingAccountAndSafetyActivity = (SettingAccountAndSafetyActivity) aCListenerS48S0110000_19.l0;
        boolean z = aCListenerS48S0110000_19.z1;
        settingAccountAndSafetyActivity.getClass();
        if (z) {
            if (AccountProxyService.userService().isBusinessAccount()) {
                bundle = new Bundle();
                bundle.putBoolean("is_business_account", true);
            } else {
                bundle = null;
            }
            ((C0VMG) settingAccountAndSafetyActivity.L.bindService()).LJ(settingAccountAndSafetyActivity, "setting_page", bundle, new C796520V6h(), true);
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("ignore_schema_fetch", true);
            ((C0VMG) settingAccountAndSafetyActivity.L.bindService()).LJIIIZ(settingAccountAndSafetyActivity, "setting_page", bundle2, new C796520V6h());
        }
        dialogInterface.dismiss();
        if (z) {
            str = "second";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        SettingAccountAndSafetyActivity.k4(0, str, "confirm");
    }
}
