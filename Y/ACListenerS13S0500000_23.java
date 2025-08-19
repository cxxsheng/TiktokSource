package Y;

import X.C098S;
import X.C1000600c2J;
import X.C1000780c2b;
import X.C1002310c54;
import X.C1002590c5W;
import X.C1006140cBF;
import X.C1009660cGv;
import X.C787900Uoj;
import X.C972830bJW;
import X.C978470bSc;
import X.C994450bsO;
import X.C994460bsP;
import X.C995390btu;
import X.C997300bwz;
import android.content.DialogInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.changecity.CityChangeHandler;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.bizmodule.opt.NearbyLocationReminder;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class ACListenerS13S0500000_23 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static final void onClick$0(ACListenerS13S0500000_23 aCListenerS13S0500000_23, DialogInterface dialogInterface, int i) {
        String name;
        Boolean boolValueOf;
        C1002590c5W.LIZ(((CityChangeHandler) aCListenerS13S0500000_23.l0).LIZJ).post(new C787900Uoj(((CityChangeHandler) aCListenerS13S0500000_23.l0).LIZJ));
        ((C978470bSc) aCListenerS13S0500000_23.l1).LIZIZ("click_method", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
        ((C978470bSc) aCListenerS13S0500000_23.l1).LJ();
        C1000780c2b c1000780c2b = C1000780c2b.LIZ;
        NearbyCities.CityBean cityBeanLIZIZ = C1006140cBF.LIZIZ(((CityChangeHandler) aCListenerS13S0500000_23.l0).LIZJ);
        Intrinsics.checkNotNullExpressionValue(cityBeanLIZIZ, "getCurrentCity(...)");
        C1000780c2b.LIZJ(cityBeanLIZIZ, ((CityChangeHandler) aCListenerS13S0500000_23.l0).LIZJ);
        C1000600c2J c1000600c2J = (C1000600c2J) aCListenerS13S0500000_23.l2;
        c1000600c2J.LIZ = false;
        c1000600c2J.LIZIZ = false;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CityChangeHandler cityChangeHandler = (CityChangeHandler) aCListenerS13S0500000_23.l0;
        NearbyCities.CityBean cityBean = (NearbyCities.CityBean) aCListenerS13S0500000_23.l3;
        NearbyCities.CityBean cityBean2 = (NearbyCities.CityBean) aCListenerS13S0500000_23.l4;
        linkedHashMap.put("life_homepage_fresh_type", C997300bwz.LIZIZ(cityChangeHandler.LIZJ));
        String str = "";
        if (cityBean == null || (name = cityBean.getName()) == null) {
            name = "";
        }
        linkedHashMap.put("from_city_name", name);
        String name2 = cityBean2.getName();
        if (name2 != null) {
            str = name2;
        }
        linkedHashMap.put("to_city_name", str);
        linkedHashMap.put("click_type", "cancel");
        C1002310c54.LIZJ("life_window_city_change_click", linkedHashMap);
        dialogInterface.dismiss();
        C972830bJW<NearbyLocationReminder> c972830bJW = NearbyLocationReminder.LIZIZ;
        NearbyLocationReminder nearbyLocationReminderLIZ = C994450bsO.LIZ(((CityChangeHandler) aCListenerS13S0500000_23.l0).LIZJ);
        if (nearbyLocationReminderLIZ != null) {
            boolValueOf = Boolean.valueOf(nearbyLocationReminderLIZ.LIZ());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZ(boolValueOf)) {
            C1009660cGv.LIZ(new C994460bsP(false, null, ((CityChangeHandler) aCListenerS13S0500000_23.l0).LIZJ, 47));
        }
    }

    public static final void onClick$1(ACListenerS13S0500000_23 aCListenerS13S0500000_23, DialogInterface dialogInterface, int i) {
        String name;
        C1002590c5W.LIZ(((CityChangeHandler) aCListenerS13S0500000_23.l0).LIZJ).post(new C787900Uoj(((CityChangeHandler) aCListenerS13S0500000_23.l0).LIZJ));
        ((C978470bSc) aCListenerS13S0500000_23.l1).LIZIZ("click_method", "2", NearbyMonitorParameterType.METRIC);
        ((C978470bSc) aCListenerS13S0500000_23.l1).LJ();
        C1009660cGv.LIZ(new C995390btu((NearbyCities.CityBean) aCListenerS13S0500000_23.l2, true, ((CityChangeHandler) aCListenerS13S0500000_23.l0).LIZJ, true));
        ((C1000600c2J) aCListenerS13S0500000_23.l3).LIZIZ = false;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CityChangeHandler cityChangeHandler = (CityChangeHandler) aCListenerS13S0500000_23.l0;
        NearbyCities.CityBean cityBean = (NearbyCities.CityBean) aCListenerS13S0500000_23.l4;
        NearbyCities.CityBean cityBean2 = (NearbyCities.CityBean) aCListenerS13S0500000_23.l2;
        linkedHashMap.put("life_homepage_fresh_type", C997300bwz.LIZIZ(cityChangeHandler.LIZJ));
        String str = "";
        if (cityBean == null || (name = cityBean.getName()) == null) {
            name = "";
        }
        linkedHashMap.put("from_city_name", name);
        String name2 = cityBean2.getName();
        if (name2 != null) {
            str = name2;
        }
        linkedHashMap.put("to_city_name", str);
        linkedHashMap.put("click_type", "change");
        C1002310c54.LIZJ("life_window_city_change_click", linkedHashMap);
        dialogInterface.dismiss();
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS13S0500000_23(com.bytedance.locallife.aweme.groupon.bizmodule.common.changecity.CityChangeHandler r2, X.C1000600c2J r3, X.C978470bSc r4, com.ss.android.ugc.aweme.feed.model.NearbyCities.CityBean r5, com.ss.android.ugc.aweme.feed.model.NearbyCities.CityBean r6, int r7) {
        /*
            r1 = this;
            r1.$t = r7
            if (r7 == 0) goto L13
            r0 = r1
            r0.l0 = r2
            r0.l1 = r4
            r0.l2 = r5
            r0.l3 = r3
            r0.l4 = r6
        Lf:
            r0.<init>()
            return
        L13:
            r0 = r1
            r0.l0 = r2
            r0.l1 = r4
            r0.l2 = r3
            r0.l3 = r5
            r0.l4 = r6
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS13S0500000_23.<init>(com.bytedance.locallife.aweme.groupon.bizmodule.common.changecity.CityChangeHandler, X.0c2J, X.0bSc, com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean, com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean, int):void");
    }
}
