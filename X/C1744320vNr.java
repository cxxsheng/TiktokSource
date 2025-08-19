package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;

/* renamed from: X.0vNr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744320vNr {
    public final long LIZ = System.currentTimeMillis();
    public long LIZIZ;
    public long LIZJ;

    public final void LIZ() {
        this.LIZJ = System.currentTimeMillis();
    }

    public final void LIZIZ(String str, HashMap map, boolean z) {
        String str2;
        String str3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJIJJLI(this.LIZJ - this.LIZIZ, "request_duration");
        c1849320y7DLJI.LJIL(z ? 1 : 0, "is_success");
        String str4 = "";
        if (map == null || (str2 = (String) map.get("conversation_id")) == null) {
            str2 = "";
        }
        c1849320y7DLJI.LJJIFFI("conversation_id", str2);
        if (map != null && (str3 = (String) map.get(Scene.SCENE_SERVICE)) != null) {
            str4 = str3;
        }
        c1849320y7DLJI.LJJIFFI(Scene.SCENE_SERVICE, str4);
        if (!z && str != null && str.length() != 0) {
            c1849320y7DLJI.LJJIFFI(MiPushCommandMessage.KEY_REASON, str);
        }
        if (map != null && map.get("bot_id") != null) {
            c1849320y7DLJI.LJJIFFI("bot_id", (String) map.get("bot_id"));
        }
        if (map != null && map.get("error_code") != null) {
            c1849320y7DLJI.LJJIFFI("error_code", (String) map.get("error_code"));
        }
        if (map != null && map.get("perm") != null) {
            c1849320y7DLJI.LJJIFFI("perm", (String) map.get("perm"));
        }
        platformAbility.getMobEvent().onEventV3("event_manage_aidouble", c1849320y7DLJI.builder());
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
