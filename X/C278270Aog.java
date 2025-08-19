package X;

import java.util.Map;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Aog, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278270Aog extends AbstractC1816306xC<C278280Aoh> {
    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map map, Object obj) {
        C278280Aoh c278280Aoh = (C278280Aoh) obj;
        super.filter(map, c278280Aoh);
        if (c278280Aoh != null) {
            String str = c278280Aoh.LIZIZ;
            if ((!StringsKt__StringsKt.isBlank(str)) && str != null && map != null) {
                map.put("action_type", str);
            }
            String str2 = c278280Aoh.LIZ;
            if ((!StringsKt__StringsKt.isBlank(str2)) && str2 != null && map != null) {
                map.put("game_tab", str2);
            }
            String str3 = c278280Aoh.LIZJ;
            if ((!StringsKt__StringsKt.isBlank(str3)) && str3 != null && map != null) {
                map.put("first_game_live_tab", str3);
            }
            String str4 = c278280Aoh.LIZLLL;
            if ((!StringsKt__StringsKt.isBlank(str4)) && str4 != null && map != null) {
                map.put("second_game_live_tab", str4);
            }
        }
    }
}
