package X;

import com.bytedance.android.livesdk.utils.OrientationUtils;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BRc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C292330BRc {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String drawerPage, String enterFromMerge, String actionType) {
        String str;
        Intrinsics.checkNotNullParameter(drawerPage, "drawerPage");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        HashMap map = new HashMap();
        map.put("action_type", actionType);
        map.put("drawer_page", drawerPage);
        map.put("enter_from_merge", enterFromMerge);
        map.put("enter_method", "drawer_over");
        if (OrientationUtils.LJIIL()) {
            str = "landscape";
        } else {
            str = "portrait";
        }
        map.put("screen_direction", str);
        map.put("drawer_tab", enterFromMerge);
        if (i == 11) {
            map.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_drawer_tab", map, new Object[0]);
    }
}
