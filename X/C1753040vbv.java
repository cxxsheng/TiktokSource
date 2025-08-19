package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.abtest.ImGroupChatMonitorSampleSetting;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vbv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753040vbv extends C398670FdO {
    public static final C1753040vbv LIZIZ = new C1753040vbv();

    public static void LIZJ(String str, String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, str);
        c1849320y7D.LJJIFFI("uid", uid);
        C1866710yZG.LJFF("im_fetch_group_member_imuser_error", c1849320y7D.builder());
    }

    public final void LJ(int i, String conversationId, String str, long j, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (C1753510vcg.LIZ.nextInt(100000) < ((C1753060vbx) ImGroupChatMonitorSampleSetting.LIZIZ.getValue()).LIZJ() * 100000) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", conversationId);
            c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, str);
            c1849320y7D.LJIJJLI(j, "cost_time");
            if (z) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            c1849320y7D.LJJIFFI("success", str2);
            c1849320y7D.LJIL(i, "count");
            LIZ("im_real_fetch_group_member_list", conversationId, c1849320y7D.builder());
        }
    }

    public final void LIZLLL(String conversationId, int i, boolean z, boolean z2, String str, long j) {
        String str2;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (C1753510vcg.LIZ.nextInt(100000) < ((C1753060vbx) ImGroupChatMonitorSampleSetting.LIZIZ.getValue()).LIZIZ() * 100000) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", conversationId);
            c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, str);
            c1849320y7D.LJIJJLI(j, "cost_time");
            String str3 = ProfileManager.VERSION;
            if (!z) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            c1849320y7D.LJJIFFI("member_success", str2);
            if (!z2) {
                str3 = "0";
            }
            c1849320y7D.LJJIFFI("user_success", str3);
            c1849320y7D.LJIL(i, "count");
            LIZ("im_fetch_group_member_list_and_user", conversationId, c1849320y7D.builder());
        }
    }

    public final void LIZIZ(long j, long j2, long j3, String conversationId, String str, boolean z, boolean z2) {
        String str2;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (C1753510vcg.LIZ.nextInt(100000) < ((C1753060vbx) ImGroupChatMonitorSampleSetting.LIZIZ.getValue()).LIZLLL() * 100000) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", conversationId);
            c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, str);
            String str3 = ProfileManager.VERSION;
            if (!z) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            c1849320y7D.LJJIFFI("is_main", str2);
            c1849320y7D.LJIJJLI(j, "cost_time");
            if (!z2) {
                str3 = "0";
            }
            c1849320y7D.LJJIFFI("success", str3);
            c1849320y7D.LJIJJLI(j2, "member_cost_time");
            c1849320y7D.LJIJJLI(j3, "imuser_cost_time");
            LIZ("im_fetch_group_member", conversationId, c1849320y7D.builder());
        }
    }
}
