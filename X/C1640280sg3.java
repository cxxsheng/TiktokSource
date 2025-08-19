package X;

import com.bytedance.android.livesdk.gift.effect.model.EffectMessage;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sg3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640280sg3 {
    public static final ConcurrentHashMap<String, Map<String, Long>> LIZ = new ConcurrentHashMap<>();

    public static void LJFF(String str) {
        if (str != null && str.length() != 0) {
            LIZ.remove(str);
        }
    }

    public static void LIZJ(EffectMessage effectMessage) {
        String str;
        Intrinsics.checkNotNullParameter(effectMessage, "effectMessage");
        if (C1646440spz.LJIILLIIL() && effectMessage.w && (str = effectMessage.y) != null && str.length() != 0) {
            LJFF(effectMessage.y);
        }
    }

    public static void LIZLLL(NormalGiftMessage normalGiftMessage) {
        IGiftMessage iGiftMessageLJIILLIIL;
        String traceId;
        Intrinsics.checkNotNullParameter(normalGiftMessage, "normalGiftMessage");
        if (C1646440spz.LJIILLIIL() && normalGiftMessage.v && (normalGiftMessage.f6520t instanceof IGiftMessage) && (iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL()) != null && (traceId = iGiftMessageLJIILLIIL.getTraceId()) != null && traceId.length() != 0) {
            LJFF(iGiftMessageLJIILLIIL.getTraceId());
        }
    }

    public static long LJ(String str, String timeKey) {
        boolean z;
        Map<String, Long> map;
        Long l;
        Intrinsics.checkNotNullParameter(timeKey, "timeKey");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (map = LIZ.get(str)) == null || (l = map.get(timeKey)) == null) {
            return 0L;
        }
        return l.longValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x02dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.util.Map r36, com.bytedance.android.livesdk.gift.effect.model.EffectMessage r37) {
        /*
            Method dump skipped, instructions count: 800
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1640280sg3.LIZ(java.util.Map, com.bytedance.android.livesdk.gift.effect.model.EffectMessage):void");
    }

    public static void LIZIZ(long j, String str, String key) {
        Map<String, Long> map;
        Intrinsics.checkNotNullParameter(key, "key");
        if (str == null || str.length() == 0 || !C1646440spz.LJIILLIIL()) {
            return;
        }
        ConcurrentHashMap<String, Map<String, Long>> concurrentHashMap = LIZ;
        if (concurrentHashMap.get(str) == null) {
            concurrentHashMap.put(str, new LinkedHashMap());
        }
        if (key.length() != 0 && (map = concurrentHashMap.get(str)) != null) {
            map.put(key, Long.valueOf(j));
        }
    }
}
