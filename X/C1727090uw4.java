package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbTestStrangeGarbage;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uw4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1727090uw4 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("event_type", str);
        c1849320y7D.LJJIFFI("enter_from", "stranger_message");
        C1866710yZG.LJFF("clear_stranger_message", c1849320y7D.builder());
    }

    public static boolean LIZ(Conversation conversation) {
        ConversationSettingInfo settingInfo;
        if (!AbTestStrangeGarbage.INSTANCE.enable() || conversation == null || (settingInfo = conversation.getSettingInfo()) == null || !ConversationExtKt.LLJJIJI(conversation) || !Intrinsics.areEqual(settingInfo.getExt().get("is_garbage_conv"), ProfileManager.VERSION)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("garbage Conversation() : ");
        sb.append(conversation.getConversationId());
        IMLog.i(StringBuilderCache.release(sb));
        return true;
    }
}
