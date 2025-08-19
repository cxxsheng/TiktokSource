package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0br6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993650br6 {
    public static final Map<String, C970380bFZ> LIZ = new LinkedHashMap();
    public static final Map<String, C970380bFZ> LIZIZ = new LinkedHashMap();
    public static final Set<String> LIZJ = new LinkedHashSet();
    public static boolean LIZLLL;

    public static void LIZIZ() {
        Map<String, C970380bFZ> linkedHashMap;
        if (LIZLLL) {
            return;
        }
        C390001Wt c390001Wt = (C390001Wt) SettingsManager.getInstance().getValueSafely("poi_biz_enter_id_config", C390001Wt.class, null);
        if (c390001Wt == null || (linkedHashMap = c390001Wt.LIZ()) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        for (Map.Entry<String, C970380bFZ> entry : linkedHashMap.entrySet()) {
            String key = entry.getKey();
            C970380bFZ value = entry.getValue();
            Map<String, C970380bFZ> map = LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(value.LIZ());
            sb.append('_');
            sb.append(key);
            map.put(StringBuilderCache.release(sb), value);
            Map<String, C970380bFZ> map2 = LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(value.LIZIZ());
            sb2.append('_');
            sb2.append(key);
            map2.put(StringBuilderCache.release(sb2), value);
            Set<String> set = LIZJ;
            set.add(value.LIZ());
            set.add(value.LIZIZ());
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("init config done");
        sb3.append(FormatExtensionKtKt.toJSONString(LIZ));
        C981310bXC.LIZ(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("init config done");
        sb4.append(FormatExtensionKtKt.toJSONString(LIZIZ));
        C981310bXC.LIZ(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("init config done");
        sb5.append(FormatExtensionKtKt.toJSONString(LIZJ));
        C981310bXC.LIZ(StringBuilderCache.release(sb5));
        LIZLLL = true;
    }

    public static void LIZ(C1002320c55 c1002320c55) {
        if (c1002320c55 == null) {
            return;
        }
        for (Map.Entry entry : ((LinkedHashMap) C993640br5.LIZ()).entrySet()) {
            c1002320c55.LIZIZ.LIZ(entry.getValue(), (String) entry.getKey());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004d A[PHI: r0
      0x004d: PHI (r0v22 java.lang.String) = (r0v8 java.lang.String), (r0v25 java.lang.String) binds: [B:31:0x004b, B:23:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(android.content.Context r18, java.lang.String r19, java.util.Map r20, X.C1002320c55 r21, kotlin.jvm.functions.Function1 r22, int r23) {
        /*
            Method dump skipped, instructions count: 719
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C993650br6.LIZJ(android.content.Context, java.lang.String, java.util.Map, X.0c55, kotlin.jvm.functions.Function1, int):void");
    }
}
