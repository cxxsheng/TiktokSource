package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.utils.netdowngrade.IMNetSceneTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CsX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248341CsX {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:92:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZ(com.ss.android.ugc.aweme.utils.netdowngrade.IMNetSceneTag r14, java.lang.String r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2248341CsX.LIZ(com.ss.android.ugc.aweme.utils.netdowngrade.IMNetSceneTag, java.lang.String, boolean):kotlin.Pair");
    }

    public static void LIZIZ(IMNetSceneTag sceneType, boolean z, String path, String method, String str) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(method, "method");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, sceneType.getTagValue());
        c1849320y7D.LJJIFFI("url", path);
        c1849320y7D.LJJIFFI("type", method);
        c1849320y7D.LJI(Boolean.valueOf(z), "real_drop");
        if (str != null) {
            c1849320y7D.LJJIFFI("rule_id", str);
        }
        C1866710yZG.LJFF("im_network_downgrade_monitor", c1849320y7D.builder());
    }
}
