package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lsz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561220Lsz extends C398670FdO {
    public static final C561220Lsz LIZIZ = new C561220Lsz();

    public static void LIZIZ(C561220Lsz c561220Lsz, String scene, String str, boolean z, boolean z2, Integer num, Integer num2, long j, long j2, long j3, String str2) {
        String str3;
        c561220Lsz.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        C561120Lsp.LIZ(interfaceC559030LpSLIZLLL, str);
        C561120Lsp.LIZIZ(interfaceC559030LpSLIZLLL, str);
        String str4 = ProfileManager.VERSION;
        if (!z) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        C1849320y7D c1849320y7DLJJIFFI = interfaceC559030LpSLIZLLL.LJJIFFI("is_first_request", str3);
        c1849320y7DLJJIFFI.LJJIFFI(Scene.SCENE_SERVICE, scene);
        c1849320y7DLJJIFFI.LJJIFFI(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "v1/conversation/get_audit_list");
        if (!z2) {
            str4 = "0";
        }
        c1849320y7DLJJIFFI.LJJIFFI("is_success", str4);
        c1849320y7DLJJIFFI.LJI(num, "status_code");
        c1849320y7DLJJIFFI.LJJIFFI("status_message", null);
        c1849320y7DLJJIFFI.LJI(num2, "error_code");
        c1849320y7DLJJIFFI.LJIJJLI(j, "duration");
        c1849320y7DLJJIFFI.LJIJJLI(j3, "duration_user");
        c1849320y7DLJJIFFI.LJIJJLI(j2, "duration_audit");
        c1849320y7DLJJIFFI.LJJIFFI("ext", str2);
        C561100Lsn.LIZ(c1849320y7DLJJIFFI, "im_group_monitor_api");
    }
}
