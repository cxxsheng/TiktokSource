package X;

import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.prefetchv2.PrefetchConfigKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0Zxc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920810Zxc implements InterfaceC2359281HGx {
    public static long b;
    public static final C920810Zxc a = new C920810Zxc();
    public static final Map<String, String> c = new LinkedHashMap();

    @Override // X.InterfaceC2359281HGx
    public final void A1() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void LJJJLIIL() {
    }

    public static String LIZ() {
        IGiftCoreService iGiftCoreService = (IGiftCoreService) ServiceManager.getService(IGiftCoreService.class);
        if (iGiftCoreService != null && iGiftCoreService.checkGroupContainerType(6)) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public final void LIZIZ(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Map<String, String> stringMap;
        if (str != null && str.length() > 0 && new SSettingKey<Boolean>() { // from class: X.0Onk
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && 1 != 0 && (jSONObjectOptJSONObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str).optJSONObject("group_live")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(MiPushMessage.KEY_EXTRA)) != null) {
            Long lValueOf = Long.valueOf(jSONObjectOptJSONObject2.optLong("ts"));
            if (lValueOf.longValue() > b) {
                long jLongValue = lValueOf.longValue();
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("game_event_params");
                if (jSONObjectOptJSONObject3 != null && (stringMap = PrefetchConfigKt.toStringMap(jSONObjectOptJSONObject3)) != null) {
                    b = jLongValue;
                    Map<String, String> map = c;
                    ((LinkedHashMap) map).clear();
                    map.putAll(stringMap);
                    C2359291HGy.LIZLLL().sendLog("livesdk_group_live_playmode_watch", IRoom.class, C274780Aj3.class);
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0104  */
    @Override // X.InterfaceC2359281HGx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f9(java.lang.String r12, java.util.Map<java.lang.String, java.lang.String> r13) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C920810Zxc.f9(java.lang.String, java.util.Map):void");
    }
}
