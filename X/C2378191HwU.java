package X;

import Y.AObjectS187S0100000_52;
import com.GlobalProxyLancet;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1HwU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2378191HwU implements MessageCenter.Listener {
    public String a = "";
    public AObjectS187S0100000_52 b;
    public ILinkServiceExternal c;
    public final TransmitHandler d;
    public InterfaceC2378211HwW e;

    public C2378191HwU() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GiftEffectMsgController_<init>_mainHandler");
        this.d = transmitHandler;
    }

    @Override // com.bef.effectsdk.message.MessageCenter.Listener
    public final void onMessageReceived(int i, final int i2, int i3, final String str) {
        if (i == 57) {
            GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.06AN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Map map;
                    InterfaceC1162204Zt<Room> room;
                    Room value;
                    String str2;
                    int i4 = i2;
                    if (i4 != 2) {
                        if (i4 == 3 && (str2 = str) != null) {
                            C2378191HwU c2378191HwU = this;
                            c2378191HwU.getClass();
                            Map map2 = (Map) GsonProtectorUtils.fromJson(GsonHelper.get(), str2, Map.class);
                            if (map2 != null && map2.get("action") != null && Intrinsics.areEqual(String.valueOf(map2.get("action")), "close_web_view")) {
                                ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).sendEventToAllJsBridges("H5_webcastNotification", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("eventName", "gift_sticker_close_webview")));
                                PluginProperty<List<String>> pluginProperty = LivePluginProperties.LIVE_GESTURE_GIFT_RECOGNIZED_MAP;
                                pluginProperty.LIZ().add(c2378191HwU.a);
                                C289910BHu.LJ(pluginProperty, pluginProperty.LIZ());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    String str3 = str;
                    if (str3 == null) {
                        return;
                    }
                    C2378191HwU c2378191HwU2 = this;
                    c2378191HwU2.getClass();
                    Map map3 = (Map) GsonProtectorUtils.fromJson(GsonHelper.get(), str3, Map.class);
                    if (map3 == null || map3.get("event") == null) {
                        return;
                    }
                    HashMap map4 = new HashMap();
                    CommonRoomContext commonRoomContext = (CommonRoomContext) C183P.LJFF(RoomContext.class);
                    if (commonRoomContext != null && (room = commonRoomContext.getRoom()) != null && (value = room.getValue()) != null) {
                        map4.put("room_id", String.valueOf(value.getId()));
                        map4.put("anchor_id", value.getOwnerUserIdString());
                    }
                    Object obj = map3.get("params");
                    if (obj instanceof Map) {
                        map = (Map) obj;
                    } else {
                        map = null;
                    }
                    if (map != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            if ((entry.getValue() instanceof Number) && StringsKt__StringsJVMKt.endsWith$default(String.valueOf(entry.getValue()), ".0", false, 2, null)) {
                                String strValueOf = String.valueOf(entry.getKey());
                                Object value2 = entry.getValue();
                                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.Number");
                                map4.put(strValueOf, String.valueOf(((Number) value2).intValue()));
                            } else {
                                map4.put(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
                            }
                        }
                    }
                    map4.put("gift_id", c2378191HwU2.a);
                    C2359291HGy.LIZLLL().sendLog(String.valueOf(map3.get("event")), map4, C274780Aj3.class, Room.class);
                }
            });
        }
    }
}
