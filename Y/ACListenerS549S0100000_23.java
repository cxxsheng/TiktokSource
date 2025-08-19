package Y;

import X.C0L2B;
import X.C1002310c54;
import X.C1006130cBE;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.android.ui.ec.widget.dialog.ECAlertDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import kotlin.jvm.functions.Function0;

/* loaded from: classes17.dex */
public class ACListenerS549S0100000_23 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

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

    public ACListenerS549S0100000_23(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS549S0100000_23 aCListenerS549S0100000_23, DialogInterface dialogInterface, int i) {
        ((ECAlertDialog) aCListenerS549S0100000_23.l0).dismiss();
    }

    public static final void onClick$1(ACListenerS549S0100000_23 aCListenerS549S0100000_23, DialogInterface dialogInterface, int i) {
        Function0 function0 = (Function0) aCListenerS549S0100000_23.l0;
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("location_permission");
        mobClickObtain.setLabelName("click_no");
        MobClickHelper.onEvent(mobClickObtain);
        if (function0 != null) {
            function0.invoke();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_fresh");
        eventMapBuilderNewBuilder.appendParam("is_allow", "0");
        C1002310c54.LIZJ("location_permission_result", eventMapBuilderNewBuilder.builder());
        C1006130cBE.LIZIZ = true;
    }

    public static final void onClick$3(ACListenerS549S0100000_23 aCListenerS549S0100000_23, DialogInterface dialogInterface, int i) {
        C0L2B c0l2b = (C0L2B) aCListenerS549S0100000_23.l0;
        if (c0l2b != null) {
            c0l2b.onPermissionDenied();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_fresh");
        eventMapBuilderNewBuilder.appendParam("is_allow", "0");
        C1002310c54.LIZJ("location_setting_result", eventMapBuilderNewBuilder.builder());
        C1006130cBE.LIZIZ = true;
    }

    public static final void onClick$2(ACListenerS549S0100000_23 aCListenerS549S0100000_23, DialogInterface dialogInterface, int i) {
        Activity activity = (Activity) aCListenerS549S0100000_23.l0;
        Intent intent = new Intent();
        intent.setAction("android.settings.LOCATION_SOURCE_SETTINGS");
        boolean z = false;
        if (intent.resolveActivityInfo(activity.getPackageManager(), 0) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
            z = true;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_fresh");
        String str = ProfileManager.VERSION;
        eventMapBuilderNewBuilder.appendParam("is_allow", ProfileManager.VERSION);
        if (!z) {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("page_valid", str);
        C1002310c54.LIZJ("location_setting_result", eventMapBuilderNewBuilder.builder());
        C1006130cBE.LIZIZ = true;
    }
}
