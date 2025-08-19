package X;

import android.text.TextUtils;
import android.text.format.DateUtils;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ABIMBirthdayEmojiSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMCellBirthdayEmoji;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.model.BirthdayVerifyResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vXn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750480vXn {
    public static final Set<Long> LIZ = new LinkedHashSet();

    @JvmStatic
    public static final void LIZIZ(String str) {
        if (str == null) {
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.BIRTHDAY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleExit, cid: ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().setBirthdayCellClickTime(str);
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        c1754050vdYLJ.getClass();
        if (!TextUtils.isEmpty(str)) {
            Keva keva = c1754050vdYLJ.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key_birthday_say_hello_has_click");
            sb2.append(str);
            keva.storeBoolean(StringBuilderCache.release(sb2), true);
        }
        C1733930v76.LIZ.getClass();
        C1733930v76.LIZJ(str);
    }

    public static boolean LIZ(Conversation conversation, EntryLightInteractionConf entryLightInteractionConf, String str) {
        long jLJ;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (!ABIMCellBirthdayEmoji.LIZ()) {
            IMLog2.LJIIJ(IMModuleTag.BIRTHDAY, "!ABIMCellBirthdayEmoji.enable", null);
            return false;
        }
        if (entryLightInteractionConf != null && str != null) {
            if (conversation.getUnreadCount() > 0) {
                IMLog2.LJIIJ(IMModuleTag.BIRTHDAY, "has unread, can not show", null);
                return false;
            }
            String conversationId = conversation.getConversationId();
            if (conversationId == null) {
                return false;
            }
            IMModuleTag iMModuleTag = IMModuleTag.BIRTHDAY;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("filter start cid: ");
            sb.append(conversationId);
            sb.append(',');
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversation, "BirthdaySayHelloHelper.canShow");
            if (iMUserLJIJJLI == null) {
                IMLog2.LJIIJ(iMModuleTag, "findSingleChatFromUser == null", null);
                return false;
            }
            if (iMUserLJIJJLI.getFollowStatus() != 2) {
                IMLog2.LJIIJ(iMModuleTag, "findSingleChatFromUser.followStatus != EnumType.FOLLOW_EACH_OTHER", null);
                return false;
            }
            if (!C1713040uZP.LIZIZ(iMUserLJIJJLI)) {
                IMLog2.LJIIJ(iMModuleTag, "!BirthdayHelper.todayIsBirthday", null);
                return false;
            }
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            c1754050vdYLJ.getClass();
            if (!TextUtils.isEmpty(conversationId)) {
                Keva keva = c1754050vdYLJ.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("key_birthday_say_hello_has_click");
                sb2.append(conversationId);
                if (keva.getBoolean(StringBuilderCache.release(sb2), false)) {
                    IMKevaConfig.Companion.getClass();
                    if (DateUtils.isToday(C1750190vXK.LIZ().getBirthdayCellClickTime(conversationId))) {
                        IMLog2.LJIIJ(iMModuleTag, "today has click", null);
                        return false;
                    }
                }
            }
            IMKevaConfig.Companion.getClass();
            IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
            String uid = iMUserLJIJJLI.getUid();
            if (uid != null) {
                jLJ = C522410KUa.LJ(uid);
            } else {
                jLJ = -1;
            }
            if (DateUtils.isToday(iMKevaConfigLIZ.getLastBirthdayEmojiShowTime(jLJ))) {
                IMLog2.LJIIJ(iMModuleTag, "today has show birthday emoji", null);
                return false;
            }
            long lastBirthdayVerifyTime = C1750190vXK.LIZ().getLastBirthdayVerifyTime(conversationId);
            if (lastBirthdayVerifyTime != 0 && System.currentTimeMillis() - lastBirthdayVerifyTime < ((C8155030k) ABIMBirthdayEmojiSetting.LIZIZ.getValue()).LIZ()) {
                IMLog2.LJIIJ(iMModuleTag, "use last verify result", null);
                return C1750190vXK.LIZ().getLastBirthdayVerifyResult(conversationId);
            }
            if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
                IMLog2.LJIIJ(iMModuleTag, "is in main thread, skip verify", null);
                return true;
            }
            BirthdayVerifyResponse birthdayVerifyResponseBlockingFirst = C1750490vXo.LIZ.verifyBirthday(iMUserLJIJJLI.getSecUid(), null).blockingFirst();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("cid: ");
            sb3.append(conversationId);
            sb3.append(", statusCode: ");
            if (birthdayVerifyResponseBlockingFirst != null) {
                numValueOf = Integer.valueOf(birthdayVerifyResponseBlockingFirst.status_code);
            } else {
                numValueOf = null;
            }
            sb3.append(numValueOf);
            sb3.append(", result: ");
            sb3.append(birthdayVerifyResponseBlockingFirst.LJJLIIIJLJLI());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
            if (birthdayVerifyResponseBlockingFirst.status_code != 0) {
                return false;
            }
            C1750190vXK.LIZ().setLastBirthdayVerifyTime(conversationId);
            C1750190vXK.LIZ().setLastBirthdayVerifyResult(conversationId, birthdayVerifyResponseBlockingFirst.LJJLIIIJLJLI());
            return birthdayVerifyResponseBlockingFirst.LJJLIIIJLJLI();
        }
        IMLog2.LJIIJ(IMModuleTag.BIRTHDAY, "confName or url is null", null);
        return false;
    }
}
