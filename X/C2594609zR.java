package X;

import com.bytedance.android.live.base.model.message.ITrayEffectMessage;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.09zR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2594609zR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, ITrayEffectMessage iTrayEffectMessage) {
        boolean z;
        Object obj;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        HashMap map = new HashMap();
        String scene = iTrayEffectMessage.getScene();
        String str2 = "";
        if (scene == null) {
            scene = "";
        }
        map.put(Scene.SCENE_SERVICE, scene);
        String subScene = iTrayEffectMessage.getSubScene();
        if (subScene != null) {
            str2 = subScene;
        }
        map.put("sub_scene", str2);
        map.put("duration", String.valueOf(C2594709zS.LIZ(iTrayEffectMessage)));
        ITrayEffectMessage.DynamicConfig dynamicConfig = iTrayEffectMessage.getDynamicConfig();
        if (dynamicConfig != null) {
            z = dynamicConfig.isAssemble;
        } else {
            z = false;
        }
        String str3 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_assemble", obj);
        ITrayEffectMessage.DynamicConfig dynamicConfig2 = iTrayEffectMessage.getDynamicConfig();
        if (dynamicConfig2 == null || dynamicConfig2.comboInfo == null) {
            str3 = "0";
        }
        map.put("has_combo", str3);
        ITrayEffectMessage.DynamicConfig dynamicConfig3 = iTrayEffectMessage.getDynamicConfig();
        if (dynamicConfig3 != null) {
            i = dynamicConfig3.displayEffectType;
        } else {
            i = 0;
        }
        map.put("display_effect_type", String.valueOf(i));
        ITrayEffectMessage.PriorityConfig priorityConfig = iTrayEffectMessage.getPriorityConfig();
        if (priorityConfig != null) {
            i2 = priorityConfig.priority;
        } else {
            i2 = 0;
        }
        map.put("priority", String.valueOf(i2));
        ITrayEffectMessage.PriorityConfig priorityConfig2 = iTrayEffectMessage.getPriorityConfig();
        if (priorityConfig2 != null) {
            i3 = priorityConfig2.priorityLowerStrategy;
        } else {
            i3 = 0;
        }
        map.put("priority_lower_strategy", String.valueOf(i3));
        ITrayEffectMessage.PriorityConfig priorityConfig3 = iTrayEffectMessage.getPriorityConfig();
        if (priorityConfig3 != null) {
            i4 = priorityConfig3.priorityEqualStrategy;
        } else {
            i4 = 1;
        }
        map.put("priority_equal_strategy", String.valueOf(i4));
        ITrayEffectMessage.PriorityConfig priorityConfig4 = iTrayEffectMessage.getPriorityConfig();
        if (priorityConfig4 != null) {
            i5 = priorityConfig4.priorityHigherStrategy;
        } else {
            i5 = 2;
        }
        map.put("priority_higher_strategy", String.valueOf(i5));
        Map<String, String> eventParams = iTrayEffectMessage.getEventParams();
        if (eventParams == null) {
            eventParams = MapsKt__MapsKt.emptyMap();
        }
        map.putAll(eventParams);
        MiddlewareLiveLogger.inst().sendLog(str, map, IRoom.class, C274780Aj3.class);
    }
}
