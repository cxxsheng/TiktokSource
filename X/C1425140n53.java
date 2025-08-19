package X;

import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n53, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1425140n53 {
    public static final Map<String, Long> LIZ = new LinkedHashMap();
    public static final Map<String, Long> LIZIZ = new LinkedHashMap();

    @JvmStatic
    public static final void LIZ(Sticker sticker, LiveEffectContextFactoryDelegate$Type type) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(type, "type");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, Long> map = LIZ;
        Long l = (Long) ((LinkedHashMap) map).get(sticker.getEffectId());
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        LIZIZ(sticker, "live_voice_resource_download", type, MapsKt__MapsKt.hashMapOf(TuplesKt.to("duration_ms", String.valueOf((jCurrentTimeMillis - jLongValue) * 1.0f))));
        map.put(sticker.getEffectId(), 0L);
    }

    public static void LIZIZ(Sticker sticker, String str, LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type, HashMap map) {
        map.put("effect_id", sticker.getEffectId());
        String name = sticker.getName();
        if (name != null) {
            map.put("effect_name", name);
        }
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LJII().sendLog(str, map);
    }
}
