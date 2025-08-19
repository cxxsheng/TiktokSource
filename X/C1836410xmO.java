package X;

import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xmO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1836410xmO extends C398670FdO {
    public static final C1836410xmO LIZIZ = new C1836410xmO();

    public static void LIZIZ(Integer num, String str, Integer num2, String str2, String enterFrom, String scene, String domain) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(domain, "domain");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJJIFFI("group_create_type", str2);
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, scene);
        c1849320y7D.LJJIFFI("domain", domain);
        c1849320y7D.LJI(num, "error_code");
        c1849320y7D.LJI(num2, "status_code");
        C1866710yZG.LJFF("im_group_share_fail_event", c1849320y7D.builder());
    }
}
