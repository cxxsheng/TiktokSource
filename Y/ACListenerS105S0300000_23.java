package Y;

import X.C0L2B;
import X.C1006000cB1;
import X.C978470bSc;
import X.C995390btu;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import androidx.core.app.ActivityCompat;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.timon.permission_keeper.PermissionKeeperBusinessService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.guide.LowActiveUserGuide;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes17.dex */
public class ACListenerS105S0300000_23 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final void onClick$0(ACListenerS105S0300000_23 aCListenerS105S0300000_23, DialogInterface dialogInterface, int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("click_position", "open");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("location_obtain_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.flow.location.LocationUtilsKt", "com.ss.android.ugc.aweme.profile.guide.flow.location.LocationUtilsKt$checkoutLocationPermissionAndRequest$dialog$1", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
        SimpleLocationHelper instance = SimpleLocationHelper.Companion.getINSTANCE();
        final Activity activity = (Activity) aCListenerS105S0300000_23.l0;
        TokenCert tokenCert = (TokenCert) aCListenerS105S0300000_23.l1;
        final Function0 function0 = (Function0) aCListenerS105S0300000_23.l2;
        instance.requestLocationPermissionWithCertification(activity, tokenCert, new C0L2B() { // from class: X.0LLv
            @Override // X.C0L2B
            public final void onPermissionGranted() {
                function0.invoke();
            }

            @Override // X.C0L2B
            public final void onPermissionDenied() {
                if (!ActivityCompat.shouldShowRequestPermissionRationale(activity, "android.permission.ACCESS_FINE_LOCATION")) {
                    Intent intentLIZIZ = PermissionKeeperBusinessService.LIZ().LIZIZ();
                    if (intentLIZIZ == null) {
                        intentLIZIZ = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intentLIZIZ.setData(Uri.fromParts("package", activity.getPackageName(), null));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intentLIZIZ);
                }
            }
        });
    }

    public static final void onClick$1(ACListenerS105S0300000_23 aCListenerS105S0300000_23, DialogInterface dialogInterface, int i) {
        C1006000cB1 c1006000cB1 = (C1006000cB1) aCListenerS105S0300000_23.l0;
        C978470bSc c978470bSc = (C978470bSc) aCListenerS105S0300000_23.l1;
        NearbyCities.CityBean cityBean = (NearbyCities.CityBean) aCListenerS105S0300000_23.l2;
        c1006000cB1.getClass();
        c978470bSc.LIZJ("click_method", "2", NearbyMonitorParameterType.CATEGORY);
        c978470bSc.LJ();
        EventBusWrapper.post(new C995390btu(cityBean, true, NearbyPageType.TAB_NEARBY, true));
        c1006000cB1.M = false;
        dialogInterface.dismiss();
        LowActiveUserGuide lowActiveUserGuide = c1006000cB1.Q;
        if (lowActiveUserGuide != null) {
            lowActiveUserGuide.LJI = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS105S0300000_23(Object obj, Activity activity, TokenCert tokenCert, Function0<Unit> function0) {
        this.$t = function0;
        this.l0 = obj;
        this.l1 = activity;
        this.l2 = tokenCert;
    }
}
