package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vNs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744330vNs {
    public final long LIZ = System.currentTimeMillis();
    public long LIZIZ;
    public long LIZJ;

    public final void LIZ(String bubbleId, String scene, String str, HashMap map, boolean z) {
        Intrinsics.checkNotNullParameter(bubbleId, "bubbleId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        long jCurrentTimeMillis = System.currentTimeMillis();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJIJJLI(this.LIZJ - this.LIZIZ, "request_duration");
        c1849320y7DLJI.LJIL(z ? 1 : 0, "is_success");
        String str2 = (String) map.get("conversation_id");
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        c1849320y7DLJI.LJJIFFI("conversation_id", str2);
        c1849320y7DLJI.LJJIFFI(Scene.SCENE_SERVICE, scene);
        c1849320y7DLJI.LJJIFFI("bubble_id", bubbleId);
        if (!z && str != null && str.length() != 0) {
            c1849320y7DLJI.LJJIFFI(MiPushCommandMessage.KEY_REASON, str);
        }
        if (map.get("error_code") != null) {
            c1849320y7DLJI.LJJIFFI("error_code", (String) map.get("error_code"));
        }
        if (Intrinsics.areEqual(scene, "set")) {
            String str4 = (String) map.get("set_type");
            if (str4 == null) {
                str4 = "";
            }
            c1849320y7DLJI.LJJIFFI("set_type", str4);
        }
        if (map.get("source") != null) {
            String str5 = (String) map.get("source");
            if (str5 == null) {
                str5 = "";
            }
            c1849320y7DLJI.LJJIFFI("source", str5);
        }
        if (map.get("log_id") != null) {
            String str6 = (String) map.get("log_id");
            if (str6 != null) {
                str3 = str6;
            }
            c1849320y7DLJI.LJJIFFI("log_id", str3);
        }
        platformAbility.getMobEvent().onEventV3("im_user_bubble_event", c1849320y7DLJI.builder());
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
