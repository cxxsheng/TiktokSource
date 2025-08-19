package Y;

import X.C1000780c2b;
import X.C1006000cB1;
import X.C1006070cB8;
import X.C1006130cBE;
import X.C1006140cBF;
import X.C978470bSc;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.permission_keeper.PermissionKeeperBusinessService;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.guide.LowActiveUserGuide;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.functions.Function0;

/* loaded from: classes17.dex */
public class ACListenerS254S0200000_23 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public ACListenerS254S0200000_23(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }

    public static final void onClick$0(ACListenerS254S0200000_23 aCListenerS254S0200000_23, DialogInterface dialogInterface, int i) {
        C1006000cB1 c1006000cB1 = (C1006000cB1) aCListenerS254S0200000_23.l0;
        C978470bSc c978470bSc = (C978470bSc) aCListenerS254S0200000_23.l1;
        c1006000cB1.getClass();
        c978470bSc.LIZJ("click_method", ProfileManager.VERSION, NearbyMonitorParameterType.CATEGORY);
        c978470bSc.LJ();
        NearbyCities.CityBean cityBeanLIZ = C1006140cBF.LIZ();
        c1006000cB1.f2797t.getClass();
        EventBusWrapper.post(new C1006070cB8(cityBeanLIZ));
        C1000780c2b c1000780c2b = C1000780c2b.LIZ;
        C1000780c2b.LIZJ(C1006140cBF.LIZ(), NearbyPageType.TAB_NEARBY);
        c1006000cB1.M = false;
        dialogInterface.dismiss();
        LowActiveUserGuide lowActiveUserGuide = c1006000cB1.Q;
        if (lowActiveUserGuide != null) {
            lowActiveUserGuide.LJI = true;
        }
    }

    public static final void onClick$1(ACListenerS254S0200000_23 aCListenerS254S0200000_23, DialogInterface dialogInterface, int i) {
        Function0 function0 = (Function0) aCListenerS254S0200000_23.l0;
        Activity activity = (Activity) aCListenerS254S0200000_23.l1;
        if (function0 != null) {
            function0.invoke();
        }
        Intent intentLIZIZ = PermissionKeeperBusinessService.LIZ().LIZIZ();
        if (intentLIZIZ == null) {
            intentLIZIZ = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.fromParts("package", activity.getPackageName(), null));
        }
        try {
            C1006130cBE.LIZ = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intentLIZIZ);
        } catch (ActivityNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas2.loc2.loc10", "lam9nea1bloc1dia6", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
            C1006130cBE.LIZ = -1;
        }
    }
}
