package X;

import android.content.Context;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.HashMap;

/* renamed from: X.0nSC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1439490nSC extends BaseStatefulMethod<C1439480nSB, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C1439480nSB c1439480nSB, CallContext callContext) {
        boolean z;
        String str;
        String str2;
        C1439480nSB c1439480nSB2 = c1439480nSB;
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GEN_PLAY_OPEN;
        if (c1439480nSB2.LIZ == 1) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        HashMap map = new HashMap();
        if (c1439480nSB2.LIZ == 1) {
            str = "open";
        } else {
            str = "close";
        }
        map.put("is_open", str);
        map.put("request_page", "live_end");
        Context context = callContext.getContext();
        if (context != null && context.getResources().getConfiguration().orientation == 1) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        map.put("room_orientation", str2);
        map.put("live_type", C1773706qK.LIZ(null));
        C2359291HGy.LIZLLL().sendLog("livesdk_live_record_status", map, new Object[0]);
    }
}
