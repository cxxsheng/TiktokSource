package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FdR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398700FdR {
    public static final List<InterfaceC393770FPg> LIZ = CollectionsKt__CollectionsKt.arrayListOf(new InterfaceC393770FPg() { // from class: X.0FdT
        @Override // X.InterfaceC393770FPg
        public final void LIZ(String str, HashMap<String, String> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
            if (conversationLJII == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("conversation is null, conversationId = ");
                sb.append(str);
                IMLog.i("IMGroupEventUtils", StringBuilderCache.release(sb));
                return;
            }
            map.put("conversation_type", String.valueOf(conversationLJII.getConversationType()));
            map.put("chat_type", ConversationExtKt.LJJLIIIJJIZ(conversationLJII));
            if (conversationLJII.isGroupChat()) {
                map.put("group_category", ConversationExtKt.LJJJI(conversationLJII));
                map.put("group_create_type", ConversationExtKt.LJJJJ(conversationLJII));
            }
        }
    });

    public static void LJ(String str, String str2, Map map) {
        HashMap<String, String> map2 = new HashMap<>((Map<? extends String, ? extends String>) map);
        Iterator<InterfaceC393770FPg> it = LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(str2, map2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(", conversationId = ");
        sb.append(str2);
        sb.append(", uploadMap=");
        sb.append(map2);
        IMLog.i(StringBuilderCache.release(sb));
        C1866710yZG.LJFF(str, map2);
    }

    public static void LIZ(String str, String str2, boolean z, String str3, Integer num, Integer num2, Long l, String str4) {
        String str5;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str3);
        if (z) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "0";
        }
        c1849320y7D.LJJIFFI("is_success", str5);
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, str2);
        c1849320y7D.LJJIFFI(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
        c1849320y7D.LJI(num, "error_code");
        c1849320y7D.LJI(num2, "status_code");
        c1849320y7D.LJI(l, "duration");
        c1849320y7D.LJJIFFI("ext", str4);
        LJ("im_mix_photo_api", str3, c1849320y7D.builder());
    }

    public static void LIZJ(String str, String str2, String str3, boolean z, String str4, String templateType, String templateId, String errorStage, Integer num, Integer num2, Long l) {
        String str5;
        Intrinsics.checkNotNullParameter(templateType, "templateType");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(errorStage, "errorStage");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", str);
        c1849320y7D.LJJIFFI("enter_method", str2);
        c1849320y7D.LJJIFFI("conversation_id", str4);
        if (z) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "0";
        }
        c1849320y7D.LJJIFFI("is_success", str5);
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, str3);
        c1849320y7D.LJJIFFI("template_id", templateId);
        c1849320y7D.LJJIFFI("template_type", templateType);
        c1849320y7D.LJJIFFI("stage", errorStage);
        c1849320y7D.LJI(num, "error_code");
        c1849320y7D.LJI(num2, "status_code");
        c1849320y7D.LJI(l, "duration");
        LJ("im_mix_photo_process", str4, c1849320y7D.builder());
    }
}
