package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.IndexType;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uXF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711700uXF {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(IndexType indexType) {
        switch (C1711710uXG.LIZ[indexType.ordinal()]) {
            case 1:
                return "a:key_special_emoji_check_message_index";
            case 2:
                return "a:key_danmu_emoji_check_message_index";
            case 3:
                return "a:key_special_emoji_check_suc_message_index";
            case 4:
                return "a:last_show_two_combine_emoji_index";
            case 5:
                return "a:last_show_continuous_combine_emoji_index";
            case 6:
                return "a:last_show_tickle_anim_index";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static long LIZ(String str, IndexType indexType) {
        Intrinsics.checkNotNullParameter(indexType, "indexType");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null) {
            Map<String, String> localExt = conversationLJII.getLocalExt();
            if (localExt == null) {
                localExt = new LinkedHashMap<>();
            }
            String str2 = localExt.get(LIZIZ(indexType));
            if (str2 != null) {
                return Long.parseLong(str2);
            }
            return 0L;
        }
        return 0L;
    }

    public static void LIZJ(String str, IndexType indexType, long j) {
        long j2;
        Intrinsics.checkNotNullParameter(indexType, "indexType");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null) {
            Map<String, String> localExt = conversationLJII.getLocalExt();
            if (localExt == null) {
                localExt = new LinkedHashMap<>();
            }
            String strLIZIZ = LIZIZ(indexType);
            String str2 = localExt.get(strLIZIZ);
            if (str2 != null) {
                j2 = Long.parseLong(str2);
            } else {
                j2 = 0;
            }
            if (j > j2) {
                localExt.put(strLIZIZ, String.valueOf(j));
                conversationLJII.setLocalExt(localExt);
                String conversationId = conversationLJII.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                C1754620veT.LIZ(conversationId).LJJ(localExt, null);
                IMLog.LIZIZ("GlobalEmojiIndexManager", "updateIndex saveData finish");
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recordIndex return,error status，indexType=");
            sb.append(indexType);
            sb.append(" index=");
            sb.append(j);
            IMLog.e("GlobalEmojiIndexManager", StringBuilderCache.release(sb));
        }
    }
}
