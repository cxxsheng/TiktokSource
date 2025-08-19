package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.exp.IMTickleExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.settings.IMPetAITickleSettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.settings.IMTickleSafeSwitch;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0utM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725410utM {
    public static final C1725410utM LIZ = new C1725410utM();

    public static boolean LIZIZ() {
        if (((Number) IMTickleExp.LIZ.getValue()).intValue() == 0) {
            IMKevaConfig.Companion.getClass();
            if (C1750190vXK.LIZ().getTickleAllUpgraded()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJFF() {
        if (!LIZLLL(false)) {
            IMLog2.LIZJ(IMModuleTag.IM_TICKLE, "supportBaseTickle is false");
            return false;
        }
        if (!IMTickleExp.LIZ() && !LIZIZ()) {
            return false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hit exp: ");
        sb.append(IMTickleExp.LIZ());
        sb.append(", isTickleUpgraded: ");
        sb.append(LIZIZ());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return true;
    }

    public final boolean LIZLLL(boolean z) {
        if (!IMTickleSafeSwitch.LIZ()) {
            IMLog2.LIZJ(IMModuleTag.IM_TICKLE, "tickle safe switch is close");
            return false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tickle exp value is ");
        Lazy lazy = IMTickleExp.LIZ;
        sb.append(((Number) lazy.getValue()).intValue());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (z) {
            if (!IMTickleExp.LIZ() && ((Number) lazy.getValue()).intValue() != 0 && IMPetAITickleSettings.LIZ().LIZ() != 1 && IMPetAITickleSettings.LIZ().LIZLLL() != 1) {
                return false;
            }
        } else if (!IMTickleExp.LIZ() && ((Number) lazy.getValue()).intValue() != 0) {
            return false;
        }
        return true;
    }

    public final boolean LJII(MessageBody msgBody) {
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        if (!IMTickleSafeSwitch.LIZ()) {
            IMLog2.LIZJ(IMModuleTag.IM_TICKLE, "tickle safe switch is close");
            return false;
        }
        if (IMTickleExp.LIZ() || ((Number) IMTickleExp.LIZ.getValue()).intValue() == 0) {
            return true;
        }
        String str = msgBody.ext.get("a:tickle_type");
        if (str != null) {
            if (Intrinsics.areEqual(str, ProfileManager.VERSION) && IMPetAITickleSettings.LIZ().LIZ() == 1) {
                return true;
            }
            if (Intrinsics.areEqual(str, "2") && IMPetAITickleSettings.LIZ().LIZLLL() == 1) {
                return true;
            }
        }
        return false;
    }

    public final boolean LJI(String str, String str2) {
        if (!LJFF()) {
            IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("supportAllTickle is false convId: ");
            sb.append(str);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return false;
        }
        if (!LIZ(str, true) || !LIZJ(str, true) || !LJIIIZ(str, str2, true)) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(String str, boolean z) {
        List<Long> roleIds;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null) {
            return false;
        }
        if (ConversationExtKt.LLJIJIL(conversationLJII)) {
            IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("selfUserValid is false because of isSilent convId: ");
            sb.append(str);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return false;
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        c0ff8.LIZ.LIZIZ = C0FQE.LIZIZ().getSecUid();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "supportAllTickleInConversation";
        IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
        if (z) {
            if (iMUserLJJ != null) {
                roleIds = iMUserLJJ.getRoleIds();
            } else {
                roleIds = null;
            }
            if (C1748700vUv.LJIJJLI(roleIds)) {
                IMModuleTag iMModuleTag2 = IMModuleTag.IM_TICKLE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("selfUserValid is false because of isSupportServiceManager convId: ");
                sb2.append(str);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean LIZ(String str, boolean z) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null) {
            IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("conversationValid is false because of conversation is null: ");
            sb.append(str);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return false;
        }
        if (C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversationLJII)) {
            IMModuleTag iMModuleTag2 = IMModuleTag.IM_TICKLE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("conversationValid is false because of isGroupInvalid convId: ");
            sb2.append(str);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            return false;
        }
        if (conversationLJII.isStranger()) {
            IMModuleTag iMModuleTag3 = IMModuleTag.IM_TICKLE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("conversationValid is false because of isStranger convId: ");
            sb3.append(str);
            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
            return false;
        }
        if (conversationLJII.isConsultChat()) {
            IMModuleTag iMModuleTag4 = IMModuleTag.IM_TICKLE;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("conversationValid is false because of isConsultChat convId: ");
            sb4.append(str);
            IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
            return false;
        }
        if (conversationLJII.isThreadChat()) {
            IMModuleTag iMModuleTag5 = IMModuleTag.IM_TICKLE;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("conversationValid is false because of isThreadChat convId: ");
            sb5.append(str);
            IMLog2.LJIIJ(iMModuleTag5, StringBuilderCache.release(sb5), null);
            return false;
        }
        if (ConversationExtKt.LLJJIJIL(conversationLJII)) {
            IMModuleTag iMModuleTag6 = IMModuleTag.IM_TICKLE;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("conversationValid is false because of isVirtualAI convId: ");
            sb6.append(str);
            IMLog2.LJIIJ(iMModuleTag6, StringBuilderCache.release(sb6), null);
            return false;
        }
        if (ConversationExtKt.LLJILJIL(conversationLJII, true)) {
            IMModuleTag iMModuleTag7 = IMModuleTag.IM_TICKLE;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("conversationValid is false because of isSingleFormatChat convId: ");
            sb7.append(str);
            IMLog2.LJIIJ(iMModuleTag7, StringBuilderCache.release(sb7), null);
            return false;
        }
        if (LJIIIZ(str, ConversationExtKt.LJIJ(C1723450uqC.LIZ().LJII(str)), z)) {
            return true;
        }
        IMModuleTag iMModuleTag8 = IMModuleTag.IM_TICKLE;
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("conversationValid is false because of checkSingleChatTargetUserValid convId: ");
        sb8.append(str);
        IMLog2.LJIIJ(iMModuleTag8, StringBuilderCache.release(sb8), null);
        return false;
    }

    public static boolean LJIIIIZZ(String str, String tickleType) {
        Intrinsics.checkNotNullParameter(tickleType, "tickleType");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null) {
            IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("petai false conversation is null convId: ");
            sb.append(str);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return false;
        }
        if (!IMTickleSafeSwitch.LIZ() || !C01N7.LIZ) {
            return false;
        }
        if (!Intrinsics.areEqual(tickleType, ProfileManager.VERSION) ? !(!Intrinsics.areEqual(tickleType, "2") || IMPetAITickleSettings.LIZ().LIZLLL() != 1) : IMPetAITickleSettings.LIZ().LIZ() == 1) {
            if (!LIZ(str, false)) {
                IMModuleTag iMModuleTag2 = IMModuleTag.IM_TICKLE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("petai false conversationValid convId: ");
                sb2.append(str);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                return false;
            }
            if (!LIZJ(str, false)) {
                IMModuleTag iMModuleTag3 = IMModuleTag.IM_TICKLE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("petai false selfUserValid false convId: ");
                sb3.append(str);
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                return false;
            }
            if (C1719990ukc.LIZIZ.LIZIZ().LIZLLL(conversationLJII)) {
                return true;
            }
            IMModuleTag iMModuleTag4 = IMModuleTag.IM_TICKLE;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("petai false isAdaptHasPetAIBot false convId: ");
            sb4.append(str);
            IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
            return false;
        }
        IMModuleTag iMModuleTag5 = IMModuleTag.IM_TICKLE;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("supportPetAIAllTickleInConversation is false tickleType: ");
        sb5.append(tickleType);
        IMLog2.LJIIJ(iMModuleTag5, StringBuilderCache.release(sb5), null);
        return false;
    }

    public final boolean LJ(String str, boolean z, boolean z2) {
        if (!LIZLLL(z)) {
            IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("supportBaseTickle is false convId: ");
            sb.append(str);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return false;
        }
        if (!LIZ(str, z2)) {
            return false;
        }
        return true;
    }

    public static boolean LJIIIZ(String str, String str2, boolean z) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null) {
            return false;
        }
        if (str2 != null && str2.length() != 0) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            c0ff8.LIZ.LIZIZ = str2;
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "supportAllTickleInConversation";
            IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
            if (iMUserLJJ == null) {
                return true;
            }
            if (!ConversationExtKt.LLJJJIL(iMUserLJJ) && !IMUserExtKt.LJ(iMUserLJJ)) {
                if (z && (C1748700vUv.LJIJJLI(iMUserLJJ.getRoleIds()) || iMUserLJJ.isEnterprise())) {
                    IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("targetUserValid is false  because of isSupportServiceManager or isEnterprise convId: ");
                    sb.append(str);
                    sb.append(" targetSecUid: ");
                    sb.append(str2);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    return false;
                }
                if (conversationLJII.isSingleChat() && iMUserLJJ.getFollowStatus() != 2) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.IM_TICKLE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("targetUserValid is false  because of followStatus != FOLLOW_EACH_OTHER convId: ");
                    sb2.append(str);
                    sb2.append(" targetSecUid: ");
                    sb2.append(str2);
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    return false;
                }
            } else {
                IMModuleTag iMModuleTag3 = IMModuleTag.IM_TICKLE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("targetUserValid is false  because of isAI convId: ");
                sb3.append(str);
                sb3.append(" targetSecUid: ");
                sb3.append(str2);
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                return false;
            }
        }
        return true;
    }
}
