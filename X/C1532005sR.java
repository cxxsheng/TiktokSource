package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.room.util.ConvertorKt;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.state.RoomState;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.05sR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1532005sR {
    public static RoomState LIZ(Room room, boolean z, DataCenter dataCenter) {
        boolean z2;
        String value;
        JSONObject jSONObject;
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("EXTRA_IS_D_ROOM", room.isD3Room());
            bundle.putBoolean("EXTRA_BOOL_ROOM_HAS_COMMERCE", room.hasCommerceGoods);
            User owner = room.getOwner();
            if (owner != null && owner.isWithCommercePermission()) {
                z2 = true;
            } else {
                z2 = false;
            }
            bundle.putBoolean("EXTRA_BOOL_ANCHOR_HAS_COMMERCE_PERMISSION", z2);
            if (room.roomCart != null) {
                bundle.putBoolean("EXTRA_BOOL_ROOM_HAS_CART_INFO", true);
                bundle.putBoolean("EXTRA_BOOL_ROOM_HAS_INIT_GOOD", room.roomCart.containCart);
                bundle.putInt("EXTRA_INT_TOTAL_SHOPPING_GOOD", room.roomCart.total);
                bundle.putInt("EXTRA_INT_FLASH_SHOPPING_GOOD", room.roomCart.flashTotal);
                bundle.putString("EXTRA_STRING_CART_ICON", room.roomCart.cartIcon);
                bundle.putInt("EXTRA_INT_SHOW_CART", room.roomCart.getShowCartExt());
            }
            bundle.putBoolean("EXTRA_BOOL_FROM_AD", C1647306Qi.LIZIZ(dataCenter));
            IHostCommerceServiceLive iHostCommerceServiceLive = (IHostCommerceServiceLive) ServiceManager.getService(IHostCommerceServiceLive.class);
            if (iHostCommerceServiceLive != null) {
                bundle.putBoolean("EXTRA_BOOL_FULL_FEATURED_LIVE_COMMERCE", iHostCommerceServiceLive.enableFullLiveCommerce());
            }
            C18486075t c18486075t = new C18486075t(room);
            c18486075t.LIZLLL(C18452074l.LIZJ());
            c18486075t.LJ(C18452074l.LIZLLL());
            c18486075t.LIZ(C18452074l.LIZIZ());
            c18486075t.LJIIIIZZ(C18452074l.LIZ());
            if (!TextUtils.isEmpty(Mob.CC.getValue("is_other_channel", MiddlewareLiveLogger.inst().getFilter(LiveAdLog.class)))) {
                value = Mob.CC.getValue("is_other_channel", MiddlewareLiveLogger.inst().getFilter(LiveAdLog.class));
            } else {
                value = Mob.CC.getValue("is_other_channel", MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class));
            }
            c18486075t.LJI(value);
            c18486075t.LJFF(Mob.CC.getValue("IESLiveEffectAdTrackExtraServiceKey", MiddlewareLiveLogger.inst().getFilter(LiveAdLog.class)));
            c18486075t.LJII(C18452074l.LJ(room.getId()));
            if (DouPlusUtil.LIZJ(dataCenter)) {
                c18486075t.LIZIZ(DouPlusUtil.LJ(dataCenter));
            }
            if (DouPlusUtil.LIZLLL(dataCenter)) {
                c18486075t.LIZJ(DouPlusUtil.LJFF(dataCenter));
            }
            HashMap map = new HashMap();
            if (dataCenter != null) {
                map.put("pop_type", (String) dataCenter.get("data_enter_room_pop_type", ""));
                try {
                    String str = (String) dataCenter.get("data_enter_ecom_live_params", "");
                    if (TextUtils.isEmpty(str)) {
                        jSONObject = new JSONObject();
                    } else {
                        jSONObject = new JSONObject(str);
                    }
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObject.optString(next));
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ut.roo39", "fetrosta1", "org/json/JSONException", ProfileManager.VERSION);
                    ALogger.e("[build_room_state]", e);
                }
            }
            return ConvertorKt.LIZLLL(false, z, bundle, room, c18486075t.LIZ, map, new HashMap(), false);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.ut.roo39", "fetrosta1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }
}
