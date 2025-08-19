package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.IMAIStreamTextTypeSetting;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupSupportAiSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0uMy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1705330uMy {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!C1709040uSx.LIZLLL(msg) || LJI(8, msg)) {
            return false;
        }
        return LIZIZ(8, msg);
    }

    public static boolean LJII(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return Intrinsics.areEqual(message.getExt().get("a:not_break_loading"), ProfileManager.VERSION);
    }

    public static boolean LIZJ(Message message) {
        BaseContent baseContent;
        if (LIZLLL(message) || (message != null && C1709040uSx.LIZLLL(message) && message.getMsgType() == 155 && (baseContent = (BaseContent) CommonExtKt.LJJJZ(message, AIPlogMsgContent.class, true)) != null && baseContent.getType() == 15501)) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!C1709040uSx.LIZLLL(msg)) {
            return false;
        }
        String str = msg.getExt().get("a:robot_ability");
        if (str != null && StringsKt__StringNumberConversionsKt.toIntOrNull(str) != null) {
            if (LJI(2, msg)) {
                return false;
            }
            return LIZIZ(2, msg);
        }
        return C1709040uSx.LJI(msg);
    }

    public static boolean LIZLLL(Message message) {
        Integer numValueOf;
        if (message == null || message.getMsgType() != 7 || !C1709040uSx.LIZLLL(message)) {
            return false;
        }
        BaseContent baseContent = (BaseContent) CommonExtKt.LJJJZ(message, TextContent.class, true);
        int[] iArr = IMAIStreamTextTypeSetting.LIZ;
        if (baseContent == null || (numValueOf = Integer.valueOf(baseContent.getType())) == null) {
            return false;
        }
        numValueOf.intValue();
        if (ArraysKt___ArraysKt.indexOf((int[]) IMAIStreamTextTypeSetting.LIZIZ.getValue(), numValueOf.intValue()) <= -1) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(int i, Message message) {
        int iIntValue;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(message, "<this>");
        String str = message.getExt().get("a:robot_ability");
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        if ((iIntValue & i) != i) {
            return false;
        }
        return true;
    }

    public static boolean LJI(int i, Message message) {
        try {
            JSONObject jSONObject = new JSONObject(new JSONObject(message.getExt().get("a:robot_ability_ctrl")).optString(String.valueOf(i)));
            String strOptString = jSONObject.optString("android_filter_min_version");
            String strOptString2 = jSONObject.optString("android_filter_max_version");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) PlatformAbility.LIZIZ.getApplication().getVersionName(), new String[]{"."}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt__StringNumberConversionsKt.toIntOrNull((String) it.next()));
            }
            if (StringExtKt.isNotNullOrEmpty(strOptString) && StringExtKt.isNotNullOrEmpty(strOptString2)) {
                Intrinsics.checkNotNull(strOptString);
                if (C394501Ym.LIZ(strOptString, arrayList) <= 0) {
                    return false;
                }
                Intrinsics.checkNotNull(strOptString2);
                if (C394501Ym.LIZ(strOptString2, arrayList) < 0) {
                    return false;
                }
                return true;
            }
            if ((strOptString == null || strOptString.length() == 0) && StringExtKt.isNotNullOrEmpty(strOptString2)) {
                Intrinsics.checkNotNull(strOptString2);
                if (C394501Ym.LIZ(strOptString2, arrayList) < 0) {
                    return false;
                }
                return true;
            }
            if (!StringExtKt.isNotNullOrEmpty(strOptString)) {
                return false;
            }
            if (strOptString2 != null && strOptString2.length() != 0) {
                return false;
            }
            Intrinsics.checkNotNull(strOptString);
            if (C394501Ym.LIZ(strOptString, arrayList) > 0) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ai.AIMessageAbility", "needFilterAbility", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    public static boolean LJ(Message currentMessage, SessionInfo mSessionInfo, IMUser iMUser, boolean z) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        Intrinsics.checkNotNullParameter(mSessionInfo, "mSessionInfo");
        if (!C1709040uSx.LIZLLL(currentMessage)) {
            return false;
        }
        String str = currentMessage.getExt().get("a:robot_ability");
        if (str != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        } else {
            intOrNull = null;
        }
        if (intOrNull != null) {
            if (LJI(1, currentMessage)) {
                return false;
            }
            return LIZIZ(1, currentMessage);
        }
        if (mSessionInfo.isGroupChat()) {
            if (iMUser == null) {
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                String conversationId = mSessionInfo.getConversationId();
                long sender = currentMessage.getSender();
                currentMessage.getSecSender();
                IMMember iMMemberLJIILL = GroupMemberManager.LJIILL(sender, null, conversationId, "AIMessageAbility-isAvatarShowAIIcon");
                if (iMMemberLJIILL != null) {
                    iMUser = iMMemberLJIILL.getImUser();
                } else {
                    iMUser = null;
                }
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(mSessionInfo.getConversationId());
            if (!ImGroupSupportAiSetting.INSTANCE.isEnable() || z) {
                return false;
            }
            if (!ConversationExtKt.LJIIIIZZ(conversationLJII, String.valueOf(currentMessage.getSender())) && !C1748700vUv.LJIIL(iMUser)) {
                return false;
            }
            return true;
        }
        if (mSessionInfo.isSingleChat()) {
            if (!C1709040uSx.LJIIJJI(currentMessage)) {
                return false;
            }
            return true;
        }
        if (!mSessionInfo.isShareMerge()) {
            return false;
        }
        if (iMUser == null) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            c0ff8.LIZ.LIZ = String.valueOf(currentMessage.getSender());
            c0ff8.LIZ.LIZIZ = currentMessage.getSecSender();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "AIMessageAbility-isAvatarShowAIIcon";
            iMUser = IMUserRepository.LJIILJJIL(userRequestParam, null);
        }
        if (!C1709040uSx.LIZLLL(currentMessage) && !C1748700vUv.LJIIL(iMUser)) {
            return false;
        }
        return true;
    }
}
