package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17ld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21166617ld {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        HashMap map = new HashMap();
        map.put("click_type", clickType);
        C1148780ftJ.LIZLLL("livesdk_auto_exchange_click", map, IRoom.class, C274780Aj3.class);
    }

    public static void LJFF(int i) {
        HashMap map = new HashMap();
        map.put("exchange_reason", String.valueOf(i));
        C1148780ftJ.LIZLLL("livesdk_exchange_paypopup_show", map, IRoom.class, C274780Aj3.class);
    }

    public static void LIZ(Throwable th) {
        Object objValueOf;
        IRoom room;
        String ownerUserIdString;
        IRoom room2;
        HashMap map = new HashMap();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        String str = "";
        if (interfaceC1642330sjM == null || (room2 = interfaceC1642330sjM.getRoom()) == null) {
            objValueOf = "";
        } else {
            objValueOf = Long.valueOf(room2.getRoomId());
        }
        map.put("room_id", objValueOf);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null && (ownerUserIdString = room.getOwnerUserIdString()) != null) {
            str = ownerUserIdString;
        }
        map.put("anchor_id", str);
        if (th != null && (th instanceof ApiException)) {
            ApiException apiException = (ApiException) th;
            map.put("error_code", String.valueOf(apiException.getErrorCode()));
            map.put(PushMessageHelper.ERROR_MESSAGE, String.valueOf(apiException.getMessage()));
        }
        C936910aNa.LJII("ttlive_income_exchange_error", 12, map);
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            try {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rec5.exc4.saa1.liv588", "matj", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        C20878916gK.LIZIZ("ttlive_exchange", String.valueOf(jSONObject), null);
    }

    public static void LJI(Long l, String str) {
        HashMap map = new HashMap();
        if (str == null) {
            str = "";
        }
        map.put("request_page", str);
        map.put("charge_reason", "exchange_diamond");
        map.put("money", String.valueOf(l));
        C1148780ftJ.LIZLLL("livesdk_recharge_success", map, IRoom.class, C274780Aj3.class);
    }

    public static void LIZJ(long j, long j2, int i, int i2, Boolean bool) {
        HashMap map = new HashMap();
        map.put("exchange_reason", String.valueOf(i));
        map.put("exchange_gift_confirm", String.valueOf(i2));
        map.put("money_paid", String.valueOf(j));
        map.put("money_exchanged", String.valueOf(j2));
        map.put("remind", String.valueOf(bool));
        C1148780ftJ.LIZLLL("livesdk_exchange_paypopup_click", map, IRoom.class, C274780Aj3.class);
    }

    public static void LIZLLL(long j, long j2, int i, int i2, Boolean bool) {
        HashMap map = new HashMap();
        map.put("exchange_reason", String.valueOf(i));
        map.put("exchange_gift_confirm", String.valueOf(i2));
        map.put("money_paid", String.valueOf(j));
        map.put("money_exchanged", String.valueOf(j2));
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            map.put("is_auto_exchange", String.valueOf(1));
        } else {
            map.put("is_auto_exchange", String.valueOf(0));
        }
        C1148780ftJ.LIZLLL("livesdk_exchange_paypopup_click", map, IRoom.class, C274780Aj3.class);
    }

    public static void LJ(long j, long j2, int i, Boolean bool, Integer num, String clickArea) {
        String str;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        HashMap map = new HashMap();
        map.put("exchange_gift_confirm", String.valueOf(i));
        map.put("money_paid", String.valueOf(j));
        map.put("money_exchanged", String.valueOf(j2));
        map.put("given_coins", String.valueOf(num));
        map.put("click_area", clickArea);
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        if (C21167617ln.LIZJ()) {
            map.put("is_close_notice", str);
        } else {
            map.put("is_auto_exchange", str);
        }
        C1148780ftJ.LIZLLL("livesdk_exchange_paypopup_click", map, IRoom.class, C274780Aj3.class, C1148810ftM.class);
    }
}
