package Y;

import X.AbstractC2251971CyO;
import X.C1671190tTu;
import X.C21616919c4;
import X.C2251571Cxk;
import X.C856600XcF;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.DialogInterface;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.xrsdk.api.sdk.IXrRingToneService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService;
import com.ss.android.ugc.aweme.service.PizzaPopViewExtendService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.permission.PermissionUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class ADListenerS441S0200000_48 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$0(ADListenerS441S0200000_48 aDListenerS441S0200000_48, DialogInterface dialogInterface) {
        if (((AbstractC2251971CyO) aDListenerS441S0200000_48.l0).LIZIZ.get("im_voip_ring_tone") != null) {
            ComponentCallbacks2 componentCallbacks2 = (Activity) aDListenerS441S0200000_48.l1;
            Hive.INSTANCE.getClass();
            IXrRingToneService iXrRingToneService = (IXrRingToneService) Hive.LIZIZ(IXrRingToneService.class);
            if (iXrRingToneService != null) {
                Intrinsics.checkNotNull(componentCallbacks2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                iXrRingToneService.LIZLLL((LifecycleOwner) componentCallbacks2);
            }
        }
    }

    public static final void onDismiss$1(ADListenerS441S0200000_48 aDListenerS441S0200000_48, DialogInterface dialogInterface) {
        String str;
        String str2;
        if ((PermissionUtils.LIZIZ((Activity) aDListenerS441S0200000_48.l0) != 0 || !C21616919c4.LIZ("android.permission.ACCESS_FINE_LOCATION")) && !((C2251571Cxk) aDListenerS441S0200000_48.l1).i.hasReadPhoneStateRequested()) {
            if (!((C2251571Cxk) aDListenerS441S0200000_48.l1).i.getShouldShowPrivacyPolicyDialog(true)) {
                EventBusWrapper.post(new C1671190tTu((C2251571Cxk) aDListenerS441S0200000_48.l1));
            } else {
                C856600XcF c856600XcF = ((C2251571Cxk) aDListenerS441S0200000_48.l1).j;
                if (c856600XcF != null) {
                    c856600XcF.LIZIZ();
                }
            }
        } else {
            C856600XcF c856600XcF2 = ((C2251571Cxk) aDListenerS441S0200000_48.l1).j;
            if (c856600XcF2 != null) {
                c856600XcF2.LIZIZ();
            }
        }
        EventBusWrapper.unregister(((C2251571Cxk) aDListenerS441S0200000_48.l1).e);
        try {
            if (!((C2251571Cxk) aDListenerS441S0200000_48.l1).i.getShouldShowPrivacyPolicyDialog(true)) {
                IPizzaPopViewExtendService iPizzaPopViewExtendServiceLJI = PizzaPopViewExtendService.LJI();
                C856600XcF c856600XcF3 = ((C2251571Cxk) aDListenerS441S0200000_48.l1).j;
                String str3 = "";
                if (c856600XcF3 == null || (str = c856600XcF3.LIZIZ) == null) {
                    str = "";
                }
                C856600XcF c856600XcF4 = ((C2251571Cxk) aDListenerS441S0200000_48.l1).j;
                if (c856600XcF4 != null && (str2 = c856600XcF4.LIZJ) != null) {
                    str3 = str2;
                }
                iPizzaPopViewExtendServiceLJI.LIZLLL(str, str3);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.gui1.PrivacyDialogTask$show$1$2", "odis", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ADListenerS441S0200000_48(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
