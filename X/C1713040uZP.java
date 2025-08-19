package X;

import android.text.format.DateUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.abtest.ABIMBirthdayEmoji;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Map;

/* renamed from: X.0uZP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713040uZP {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(IMUser iMUser) {
        if (iMUser == null) {
            return false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.BIRTHDAY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("todayIsBirthday, uid: ");
        sb.append(iMUser.getUid());
        sb.append(", name: ");
        sb.append(iMUser.getDisplayName());
        sb.append(", time: ");
        sb.append(iMUser.getBlessEndTime());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (iMUser.getBlessEndTime() == 0) {
            return false;
        }
        return DateUtils.isToday(iMUser.getBlessEndTime() * 1000);
    }

    public static boolean LIZ(SingleSessionInfo singleSessionInfo) throws NumberFormatException {
        Map<String, String> localExt;
        String str;
        if (!ABIMBirthdayEmoji.LIZ()) {
            IMLog2.LJIIJ(IMModuleTag.BIRTHDAY, "!ABIMBirthdayEmoji.enable", null);
            return false;
        }
        if (singleSessionInfo != null && singleSessionInfo.isSingleChat()) {
            IMUser fromUser = singleSessionInfo.getFromUser();
            if (fromUser != null && fromUser.getFollowStatus() == 2 && !C568800MCl.LJI(singleSessionInfo.getFromUser())) {
                if (!LIZIZ(singleSessionInfo.getFromUser())) {
                    IMLog2.LJIIJ(IMModuleTag.BIRTHDAY, "!todayIsBirthday", null);
                    return false;
                }
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(singleSessionInfo.getConversationId());
                if (conversationLJII != null && (localExt = conversationLJII.getLocalExt()) != null && (str = localExt.get("a:s_awe_birthday_emoji_closed")) != null) {
                    try {
                        long j = Long.parseLong(str);
                        IMModuleTag iMModuleTag = IMModuleTag.BIRTHDAY;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("hasClosed? time: ");
                        sb.append(j);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        if (DateUtils.isToday(j)) {
                            IMLog2.LJIIJ(IMModuleTag.BIRTHDAY, "hasClosed", null);
                            return false;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.BirthdayHelper", "haclo3", "java/lang/Exception", ProfileManager.VERSION);
                        IMModuleTag iMModuleTag2 = IMModuleTag.BIRTHDAY;
                        IMLog2.LJFF(iMModuleTag2, e);
                        IMLog2.LJIIJ(iMModuleTag2, "hasClosed false", null);
                    }
                }
                IMLog2.LJIIJ(IMModuleTag.BIRTHDAY, "canShow", null);
                return true;
            }
            IMLog2.LJIIJ(IMModuleTag.BIRTHDAY, "not follow or self", null);
            return false;
        }
        IMLog2.LJIIJ(IMModuleTag.BIRTHDAY, "sessionInfo?.isSingleChat() != true", null);
        return false;
    }
}
