package Y;

import X.C2359291HGy;
import X.C274780Aj3;
import X.C929680aBv;
import X.C929690aBw;
import X.InterfaceC1034210cuW;
import X.InterfaceC1415590mpe;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.verify.interceptor.MinorInterceptor;
import com.bytedance.android.live.core.verify.monitor.RealNameFullMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.recharge.model.RechargeVerifyTraceStep;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes25.dex */
public class ACListenerS13S1201000_30 implements DialogInterface.OnClickListener {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS13S1201000_30 aCListenerS13S1201000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        final StartLiveWidgetBase startLiveWidgetBase = (StartLiveWidgetBase) aCListenerS13S1201000_30.l1;
        final ApiServerException apiServerException = (ApiServerException) aCListenerS13S1201000_30.l2;
        final String str = aCListenerS13S1201000_30.s0;
        InterfaceC1034210cuW interfaceC1034210cuW = new InterfaceC1034210cuW() { // from class: X.0mvm
            @Override // X.InterfaceC1034210cuW
            public final void LIZ(boolean z) throws Resources.NotFoundException {
                if (z) {
                    startLiveWidgetBase.Oh().mc1();
                    return;
                }
                StartLiveWidgetBase startLiveWidgetBase2 = startLiveWidgetBase;
                Context context = startLiveWidgetBase2.context;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                ApiServerException apiServerException2 = apiServerException;
                String str2 = str;
                if (str2 == null) {
                    str2 = "";
                }
                startLiveWidgetBase2.Rh(context, apiServerException2, str2);
            }
        };
        int i2 = aCListenerS13S1201000_30.i3;
        if (i2 == 20089) {
            IHostApp iHostApp = (IHostApp) ServiceManager.LJIIJ(IHostApp.class);
            Context context = ((StartLiveWidgetBase) aCListenerS13S1201000_30.l1).context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            iHostApp.startBindMobileFullFragment((Activity) context, "start_live", "start_live", interfaceC1034210cuW);
            return;
        }
        if (i2 == 4002168) {
            IHostApp iHostApp2 = (IHostApp) ServiceManager.LJIIJ(IHostApp.class);
            Context context2 = ((StartLiveWidgetBase) aCListenerS13S1201000_30.l1).context;
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            iHostApp2.startBindSafeMobileFullFragment((Activity) context2, "start_live", "start_live", null, interfaceC1034210cuW);
            return;
        }
        IHostApp iHostApp3 = (IHostApp) ServiceManager.LJIIJ(IHostApp.class);
        Context context3 = ((StartLiveWidgetBase) aCListenerS13S1201000_30.l1).context;
        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        iHostApp3.startBindMobileFullFragment((Activity) context3, "start_live", "start_live", interfaceC1034210cuW);
    }

    public static final void onClick$1(ACListenerS13S1201000_30 aCListenerS13S1201000_30, DialogInterface dialogInterface, int i) throws JSONException {
        String str;
        MinorInterceptor minorInterceptor = MinorInterceptor.LIZ;
        int i2 = aCListenerS13S1201000_30.i3;
        String str2 = aCListenerS13S1201000_30.s0;
        InterfaceC1415590mpe interfaceC1415590mpe = (InterfaceC1415590mpe) aCListenerS13S1201000_30.l1;
        minorInterceptor.getClass();
        Boolean value = C929690aBw.LIZ.getValue();
        String str3 = ProfileManager.VERSION;
        if (i2 == 42201) {
            HashMap map = new HashMap();
            map.put("button_type", "confirm");
            if (!value.booleanValue()) {
                str3 = "0";
            }
            map.put("is_cert_v3", str3);
            C2359291HGy.LIZLLL().sendLog("livesdk_name_verification_popup_click", map, C274780Aj3.class, Room.class);
        } else {
            HashMap map2 = new HashMap();
            map2.put("request_page", str2);
            if (interfaceC1415590mpe == null) {
                str = "consume";
            } else {
                str = "recharge";
            }
            map2.put("popup_source", str);
            map2.put("click_result", "confirm");
            if (!value.booleanValue()) {
                str3 = "0";
            }
            map2.put("is_cert_v3", str3);
            C2359291HGy.LIZLLL().sendLog("livesdk_popup_for_identification_click", map2, C274780Aj3.class, Room.class);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verify dialog click confirm， statusCode：");
        sb.append(i2);
        sb.append(", isUsing cert version 3.0: ");
        sb.append(value);
        ALogger.i("MinorInterceptor", StringBuilderCache.release(sb));
        RealNameFullMonitor.LIZLLL(aCListenerS13S1201000_30.i3, "sure");
        ((Function0) aCListenerS13S1201000_30.l2).invoke();
        C929680aBv.LIZ(RechargeVerifyTraceStep.STEP_RECHARGE_VERIFY_CONFIRM_CLICK, aCListenerS13S1201000_30.i3, "", "", "", MapsKt__MapsKt.emptyMap());
        dialogInterface.dismiss();
    }

    public ACListenerS13S1201000_30(int i, Object obj, Object obj2, String str, int i2) {
        this.$t = i2;
        this.i3 = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
