package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vUl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748600vUl {
    public static final C1748600vUl LIZ = new C1748600vUl();

    public static long LIZJ() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        Calendar.getInstance().set(calendar.get(1), calendar.get(2), calendar.get(5), 0, 0, 0);
        return (int) ((calendar.getTimeInMillis() - r4.getTimeInMillis()) / 1000);
    }

    public static void LJI(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        IMLog2.LIZJ(IMModuleTag.CONSECUTIVE_CHAT, message);
    }

    public static void LIZLLL(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        IMModuleTag iMModuleTag = IMModuleTag.STREAK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewStreak ");
        sb.append(info);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public static void LJ(String info, String str) {
        Intrinsics.checkNotNullParameter(info, "info");
        IMModuleTag iMModuleTag = IMModuleTag.STREAK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" ## NewStreak ");
        sb.append(info);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
    }

    public final String LIZIZ(String str, String str2) {
        boolean z;
        List<String> urlList;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        if (str2 != null && str2.length() != 0) {
            EncryptUrlModel encryptUrlModel = new EncryptUrlModel();
            encryptUrlModel.setThumbUrlList(CollectionsKt__CollectionsKt.mutableListOf(str));
            encryptUrlModel.setSkey(str2);
            UrlModel urlModelConvert = EncryptUrlModel.convert(encryptUrlModel, "thumb");
            if (urlModelConvert == null || (urlList = urlModelConvert.getUrlList()) == null) {
                return null;
            }
            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        }
        LJFF(this, "generateUrl failed, skey is empty", null, 6);
        return null;
    }

    public static void LIZ(JSONObject jSONObject, C970260bFN c970260bFN) throws JSONException {
        Conversation conversation;
        String string;
        boolean z;
        Object obj;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (c970260bFN != null && (conversation = c970260bFN.LIZ) != null && (string = Long.valueOf(conversation.getConversationShortId()).toString()) != null) {
            IMKevaConfig.Companion.getClass();
            long petELfConvShowWidgetDay = C1750190vXK.LIZ().getPetELfConvShowWidgetDay(string);
            long jLIZIZ = C20568815Tv.LIZIZ(System.currentTimeMillis() / 1000);
            boolean z2 = false;
            if (petELfConvShowWidgetDay != 0 && petELfConvShowWidgetDay != jLIZIZ) {
                z = false;
            } else {
                z = true;
                if (petELfConvShowWidgetDay == 0) {
                    C1750190vXK.LIZ().setPetELfConvShowWidgetDay(string, jLIZIZ);
                }
            }
            long firstDayUserUseDay = C1750190vXK.LIZ().getFirstDayUserUseDay();
            if (firstDayUserUseDay == 0 || firstDayUserUseDay == jLIZIZ) {
                z2 = true;
                if (firstDayUserUseDay == 0) {
                    C1750190vXK.LIZ().setFirstDayUserUseDay(jLIZIZ);
                }
            }
            String str = ProfileManager.VERSION;
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            jSONObject.put("is_first_day", obj);
            if (!z2) {
                str = "0";
            }
            jSONObject.put("is_first_day_user", str);
            jSONObject.put("user_id", C1857550yKU.LIZ().getUid());
            jSONObject.put("enter_from", "chat");
            jSONObject.put("enter_method", "chat");
            jSONObject.put("chat_type", ConversationExtKt.LJJLIIIJJIZ(conversation));
            jSONObject.put("conversation_id", conversation.getConversationId());
            jSONObject.put("conversation_short_id", conversation.getConversationShortId());
            jSONObject.put("streak_status", C1750640vY3.LIZJ(c970260bFN.LIZIZ.a));
            jSONObject.put("params_for_special", "douyin_social_game,hamlet");
            IMModuleTag iMModuleTag = IMModuleTag.STREAK;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onWidgetShow saveFirstShowDay");
            sb.append(petELfConvShowWidgetDay);
            sb.append(" saveFirstUserDay");
            sb.append(firstDayUserUseDay);
            sb.append(" chatDay");
            sb.append(jLIZIZ);
            sb.append(" conversationId");
            sb.append(conversation.getConversationId());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
    }

    public static void LJFF(C1748600vUl c1748600vUl, String info, String str, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        c1748600vUl.getClass();
        Intrinsics.checkNotNullParameter(info, "info");
        IMModuleTag iMModuleTag = IMModuleTag.STREAK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewStreak ");
        sb.append(info);
        C1749990vX0.LIZ(iMModuleTag, StringBuilderCache.release(sb), str, null, 16);
    }
}
