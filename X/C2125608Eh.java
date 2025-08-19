package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Eh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2125608Eh {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String value, String msg) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Scene.SCENE_SERVICE, "event_check_permission");
        linkedHashMap.put("value", value);
        linkedHashMap.put("msg", msg);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_classroom_tech", linkedHashMap, "com.bytedance.ies.ugc.classroom_host_impl.utils.shortcut_permmission.TechEventUtils", "com.bytedance.ies.ugc.classroom_host_impl.utils.shortcut_permmission.TechEventUtils", "sendTechEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
