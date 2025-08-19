package X;

import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dfb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2265801Dfb {
    public static String LIZ = "";
    public static InterfaceC2265821Dfd LIZIZ;

    public static void LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (TextUtils.equals(scene, "nearby") || TextUtils.equals(scene, "homepage_fresh")) {
            scene = "timeline_list";
        }
        LIZ = scene;
        InterfaceC2265821Dfd interfaceC2265821Dfd = LIZIZ;
        if (interfaceC2265821Dfd != null) {
            interfaceC2265821Dfd.LIZ(scene);
        }
    }
}
