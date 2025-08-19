package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ls2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560630Ls2 {
    public static final Map<String, Boolean> LIZ = new LinkedHashMap();

    public static void LIZIZ(long j, long j2, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_method", enterMethod);
        c1849320y7D.LJIJJLI(j, "show_cover_cost");
        c1849320y7D.LJIJJLI(System.currentTimeMillis() - j2, "first_frame_cost");
        C1866710yZG.LJFF("im_album_preview_first_frame", c1849320y7D.builder());
    }

    public static void LIZ(C560640Ls3 c560640Ls3, long j, long j2) {
        boolean zBooleanValue;
        String str;
        if (c560640Ls3 != null && c560640Ls3.LIZIZ == 0 && c560640Ls3.LJFF) {
            Map<String, Boolean> map = LIZ;
            Boolean bool = (Boolean) ((LinkedHashMap) map).get(c560640Ls3.LIZ);
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, c560640Ls3.LIZ);
            c1849320y7D.LJIL(c560640Ls3.LIZIZ, "position");
            c1849320y7D.LJIL(c560640Ls3.LIZLLL, "enter_scene");
            c1849320y7D.LJIJJLI(j, "show_cover_cost");
            c1849320y7D.LJIJJLI(System.currentTimeMillis() - j2, "first_frame_cost");
            if (zBooleanValue) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            c1849320y7D.LJJIFFI("is_first_load", str);
            C1866710yZG.LJFF("im_album_first_frame", c1849320y7D.builder());
            if (zBooleanValue) {
                map.put(c560640Ls3.LIZ, Boolean.FALSE);
            }
        }
    }
}
