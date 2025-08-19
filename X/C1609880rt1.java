package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeDimension;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeScene;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rt1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609880rt1 {
    public static final boolean LIZ;

    static {
        Boolean value = new SettingKey<Boolean>() { // from class: X.081z
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZ = value.booleanValue();
    }

    public static void LIZIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!LIZ) {
            return;
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_interactivity_degrade_recieve_request", MapsKt__MapsKt.mapOf(TuplesKt.to("degrade_scene", "VALUE_ANIMATOR_FALLBACK"), TuplesKt.to("degrade_level", DegradeSceneLevel.Default.NONE.logName()), TuplesKt.to("degrade_dimension", "ROOM"), TuplesKt.to("trigger_source", source)), new Object[0]);
    }

    public static void LIZ(C1609910rt4 degradeRequest, Map extraInfo) {
        String str;
        Intrinsics.checkNotNullParameter(degradeRequest, "degradeRequest");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        if (!LIZ) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("degrade_scene", degradeRequest.LIZ.name());
        linkedHashMap.put("degrade_level", degradeRequest.LIZIZ.logName());
        if (degradeRequest.LIZJ == DegradeDimension.ROOM) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        linkedHashMap.put("degrade_dimension", str);
        if (degradeRequest.LIZ == DegradeScene.PERFORMANCE_FRAME) {
            linkedHashMap.putAll(extraInfo);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_interactivity_degrade_recieve_request", linkedHashMap, IRoom.class, C274780Aj3.class);
    }
}
