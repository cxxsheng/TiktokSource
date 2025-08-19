package Y;

import android.content.DialogInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* loaded from: classes13.dex */
public class ACListenerS204S0000000_19 implements DialogInterface.OnClickListener {
    public final int $t;

    public static final void onClick$0(ACListenerS204S0000000_19 aCListenerS204S0000000_19, DialogInterface dialogInterface, int i) {
    }

    public static final void onClick$2(ACListenerS204S0000000_19 aCListenerS204S0000000_19, DialogInterface dialogInterface, int i) {
    }

    public static final void onClick$3(ACListenerS204S0000000_19 aCListenerS204S0000000_19, DialogInterface dialogInterface, int i) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS204S0000000_19(int i) {
        this.$t = i;
    }

    public static final void onClick$1(ACListenerS204S0000000_19 aCListenerS204S0000000_19, DialogInterface dialogInterface, int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        eventMapBuilderNewBuilder.appendParam("status", "cancel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_user_logout_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "lambda$showLogoutDialog$49", "(Landroid/content/DialogInterface;I)V", ProfileManager.VERSION);
    }
}
