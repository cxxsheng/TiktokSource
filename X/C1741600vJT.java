package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;

/* renamed from: X.0vJT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741600vJT {
    public final long LIZ = System.currentTimeMillis();
    public long LIZIZ;
    public long LIZJ;

    public final void LIZ(String str, HashMap map, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJIJJLI(this.LIZJ - this.LIZIZ, "request_duration");
        c1849320y7DLJI.LJIL(z ? 1 : 0, "is_success");
        String str2 = (String) map.get("conversation_short_id");
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        c1849320y7DLJI.LJJIFFI("conversation_short_id", str2);
        String str4 = (String) map.get(Scene.SCENE_SERVICE);
        if (str4 == null) {
            str4 = "";
        }
        c1849320y7DLJI.LJJIFFI(Scene.SCENE_SERVICE, str4);
        String str5 = (String) map.get("is_loading");
        if (str5 != null) {
            str3 = str5;
        }
        c1849320y7DLJI.LJJIFFI("is_loading", str3);
        if (!z && str != null && str.length() != 0) {
            c1849320y7DLJI.LJJIFFI(MiPushCommandMessage.KEY_REASON, str);
        }
        if (map.get("error_code") != null) {
            c1849320y7DLJI.LJJIFFI("error_code", (String) map.get("error_code"));
        }
        platformAbility.getMobEvent().onEventV3("event_elf_emoji", c1849320y7DLJI.builder());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(", reportMs: ");
        sb.append(jCurrentTimeMillis);
        sb.append(", success: ");
        sb.append(z);
        sb.append(", startQueueMs = ");
        sb.append(this.LIZ);
        sb.append(", startFetchMs = ");
        sb.append(this.LIZIZ);
        sb.append(", finishFetchMs = ");
        sb.append(this.LIZJ);
        sb.append(", ");
        CrashlyticsWrapper.log("GroupAiDoubleMonitor", StringBuilderCache.release(sb));
    }
}
