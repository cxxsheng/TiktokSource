package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v27, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1730840v27 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static String LIZ(int i, BaseEmoji baseEmoji, String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1081063423:
                    if (str.equals("lite_interaction")) {
                        return "lite_interaction";
                    }
                    break;
                case -906336856:
                    if (str.equals("search")) {
                        return "search";
                    }
                    break;
                case -598216930:
                    if (str.equals("emoji_self_recommend_method")) {
                        return "favorite_recommend";
                    }
                    break;
                case 103501:
                    if (str.equals("hot")) {
                        return "hot";
                    }
                    break;
                case 3005871:
                    if (str.equals("auto")) {
                        return "auto";
                    }
                    break;
                case 75624342:
                    if (str.equals("similar_reply")) {
                        return "similar_reply";
                    }
                    break;
                case 1487191546:
                    if (str.equals("online_board")) {
                        return "online_board";
                    }
                    break;
                case 1852186250:
                    if (str.equals("action_bar")) {
                        return "action_bar";
                    }
                    break;
                case 2093667819:
                    if (str.equals("similar")) {
                        return "similar";
                    }
                    break;
            }
        }
        Lazy lazy = EmojiBusinessMobHelper.LIZ;
        return EmojiBusinessMobHelper.LJ(i, baseEmoji);
    }

    public static void LIZIZ(String conversationId, C1739000vFH mobParams, BaseEmoji baseEmoji, int i, int i2) {
        String str;
        String searchKeyword;
        String str2;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(baseEmoji, "baseEmoji");
        long jLJ = C1754620veT.LJ(conversationId);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII == null) {
            return;
        }
        if (jLJ <= 0) {
            str = "group";
        } else {
            str = "private";
        }
        HashMap map = new HashMap();
        if (Intrinsics.areEqual(str, "group")) {
            if (ConversationExtKt.LJZI(conversationLJII)) {
                str2 = "creator_fans";
            } else if (ConversationExtKt.LLIIJI(conversationLJII)) {
                str2 = "fans";
            } else if (ConversationExtKt.LLIIZ(conversationLJII)) {
                str2 = "nearby_group";
            } else {
                str2 = LiveAudienceAvatarConfig.DEFAULT;
            }
            map.put("group_type", str2);
        }
        mobParams.LJIIIIZZ = conversationId;
        mobParams.LJIIJ = str;
        mobParams.LJIIL = Long.parseLong(C0FQE.LIZ());
        mobParams.LJIIJJI = jLJ;
        mobParams.LJIILLIIL = "chat";
        Emoji detailEmoji = baseEmoji.getDetailEmoji();
        if (detailEmoji == null || (searchKeyword = detailEmoji.getSearchKeyword()) == null) {
            searchKeyword = "";
        }
        if (searchKeyword.length() > 0) {
            mobParams.LJIJJ = searchKeyword;
            mobParams.LJIL = searchKeyword;
        }
        String str3 = mobParams.LIZ;
        if (str3 == null || str3.length() == 0) {
            mobParams.LIZ = "chat";
        }
        String str4 = mobParams.LJJIFFI;
        if (str4 == null || str4.length() == 0) {
            mobParams.LJJIFFI = LIZ(i, baseEmoji, mobParams.LIZLLL);
        }
        if (ABIMEmojiMobOpt.LIZ() && IMExtensionsKt.isNonNullOrEmpty(baseEmoji.LJIIIIZZ)) {
            mobParams.LIZLLL = baseEmoji.LJIIIIZZ;
        }
        EmojiBusinessMobHelper.LJIIIZ(i, mobParams, baseEmoji, i2);
    }
}
