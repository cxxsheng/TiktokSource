package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUserActiveMonitorSetting;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yFM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1854370yFM {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(long j, String scene, String str, int i) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (((Boolean) ImUserActiveMonitorSetting.LIZ.getValue()).booleanValue()) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIJJLI(System.currentTimeMillis() - j, "req_duration");
            c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, scene);
            if (str == null) {
                str = "";
            }
            c1849320y7D.LJJIFFI("source", str);
            c1849320y7D.LJIL(0, "task_error_code");
            c1849320y7D.LJIL(i, "status");
            C1866710yZG.LJFF("im_active_user_network", c1849320y7D.builder());
        }
    }
}
