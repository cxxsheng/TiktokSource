package X;

import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vLl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743020vLl {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(int i, long j, String scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, scene);
        map.put("req_duration", String.valueOf(j));
        map.put("status", String.valueOf(i));
        map.put("task_error_code", str);
        PlatformAbility.LIZIZ.getMobEvent().onEventV3("im_aimoji_tech", map);
    }

    public static void LIZ(String str, Integer num, String str2, String str3, String str4, String str5, String str6, String str7) {
        HashMap map = new HashMap();
        map.put("enter_method", str2);
        map.put("ai_style", str3);
        map.put("enter_from", str4);
        if (str5 != null) {
            map.put("is_retake", str5);
        }
        if (str6 != null) {
            map.put("status", str6);
        }
        if (num != null) {
            map.put("emoji_cnt", num.toString());
        }
        if (str7 != null) {
            map.put("params_for_activity", str7);
        }
        PlatformAbility.LIZIZ.getMobEvent().onEventV3(str, map);
    }
}
