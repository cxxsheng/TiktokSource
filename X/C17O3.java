package X;

import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;

/* renamed from: X.17O3, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17O3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Integer num, String str) {
        HashMap map = new HashMap();
        map.put("request_page", str);
        map.put("charge_reason", "exchange_diamond");
        map.put("available_exchange_diamond", String.valueOf(num));
        C1148780ftJ.LIZLLL("livesdk_exchange_entrance_show", map, IRoom.class, C274780Aj3.class);
    }

    public static void LIZ(String str, boolean z) {
        String str2;
        HashMap map = new HashMap();
        map.put("request_page", str);
        map.put("charge_reason", "exchange_diamond");
        map.put("available_exchange_diamond", String.valueOf(((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().getExchangeInfo().getExchangeDiamond()));
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_click_success", str2);
        C1148780ftJ.LIZLLL("livesdk_exchange_entrance_click", map, IRoom.class, C274780Aj3.class);
    }
}
