package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ulb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720600ulb extends C398670FdO {
    public static final C1720600ulb LIZIZ = new C1720600ulb();

    public static void LIZLLL(long j, String str, String chatType, String str2, String anchorType) {
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        Intrinsics.checkNotNullParameter(anchorType, "anchorType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("cid", str);
        c1849320y7D.LJJIFFI("chat_type", chatType);
        c1849320y7D.LJJIFFI("group_create_type", str2);
        c1849320y7D.LJIJJLI(j, "unread_count");
        c1849320y7D.LJJIFFI("anchor_type", anchorType);
        C1866710yZG.LJFF("im_message_list_top_anchor_show", c1849320y7D.builder());
    }

    public static void LIZIZ(String scene, String str, long j, boolean z, Integer num, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(scene, "scene");
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        C561120Lsp.LIZ(interfaceC559030LpSLIZLLL, str);
        C561120Lsp.LIZIZ(interfaceC559030LpSLIZLLL, str);
        C1849320y7D c1849320y7DLJJIFFI = interfaceC559030LpSLIZLLL.LJJIFFI(Scene.SCENE_SERVICE, scene);
        c1849320y7DLJJIFFI.LJJIFFI(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/aweme/v2/im/conversation/info/other/scene");
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        c1849320y7DLJJIFFI.LJJIFFI("is_success", str3);
        c1849320y7DLJJIFFI.LJI(num, "status_code");
        c1849320y7DLJJIFFI.LJJIFFI("status_message", str2);
        c1849320y7DLJJIFFI.LJIJJLI(j, "duration");
        C561100Lsn.LIZ(c1849320y7DLJJIFFI, "im_group_monitor_api");
    }

    public final void LIZJ(String str, String chatType, String str2, long j, long j2, boolean z, String anchorType) {
        String str3;
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        Intrinsics.checkNotNullParameter(anchorType, "anchorType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("cid", str);
        c1849320y7D.LJJIFFI("chat_type", chatType);
        c1849320y7D.LJJIFFI("group_create_type", str2);
        c1849320y7D.LJIJJLI(j2, "unread_count");
        c1849320y7D.LJJIFFI("anchor_type", anchorType);
        c1849320y7D.LJIJJLI(j, "duration");
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        c1849320y7D.LJJIFFI("success", str3);
        LIZ("im_message_list_top_anchor_click", str, c1849320y7D.builder());
    }
}
