package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uRZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708180uRZ {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(IMUser iMUser) {
        String displayName;
        if (iMUser == null) {
            return null;
        }
        String aiAliasNickName = iMUser.getAiAliasNickName();
        if (C1748690vUu.LIZ(aiAliasNickName)) {
            return aiAliasNickName;
        }
        C0FF8 c0ff8 = new C0FF8();
        String aiDoubleAscriptionSecUid = iMUser.getAiDoubleAscriptionSecUid();
        if (aiDoubleAscriptionSecUid == null) {
            aiDoubleAscriptionSecUid = "";
        }
        c0ff8.LIZ.LIZIZ = aiDoubleAscriptionSecUid;
        c0ff8.LIZ.LJ = "AIDoubleNameTagHelper-getFormatUserName";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(c0ff8.LIZ, null);
        if (iMUserLJIILJJIL == null || (displayName = iMUserLJIILJJIL.getDisplayName()) == null || displayName.length() == 0) {
            return null;
        }
        return displayName;
    }

    public static void LIZ(Conversation conversation, InterfaceC559030LpS builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (conversation != null && ConversationExtKt.LLJILJIL(conversation, true)) {
            String str = conversation.getLocalExt().get("format_id");
            String str2 = conversation.getLocalExt().get("format_owner_id");
            String strLJIL = ConversationExtKt.LJIL(conversation);
            C1849320y7D c1849320y7DLJJIFFI = builder.LJJIFFI("format_id", str);
            c1849320y7DLJJIFFI.LJJIFFI("format_owner_id", str2);
            c1849320y7DLJJIFFI.LJJIFFI("format_digital_human_id", strLJIL);
        }
    }

    public static void LIZJ(HashMap map, Conversation conversation) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (conversation != null && ConversationExtKt.LLJILJIL(conversation, true)) {
            String str = conversation.getLocalExt().get("format_id");
            String str2 = conversation.getLocalExt().get("format_owner_id");
            map.put("chat_type", "ai_private");
            if (!TextUtils.isEmpty(str)) {
                if (str == null) {
                    str = "";
                }
                map.put("format_id", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                if (str2 == null) {
                    str2 = "";
                }
                map.put("format_owner_id", str2);
            }
            map.put("is_format", ProfileManager.VERSION);
        }
    }
}
