package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.ss.android.ugc.aweme.im.abtest.AbTestStrangerBarExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uj4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1719030uj4 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL(SessionInfo sessionInfo) {
        IMUser singleChatFromUser;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (!C962700b3B.LIZLLL || (singleChatFromUser = sessionInfo.getSingleChatFromUser()) == null || singleChatFromUser.getFollowStatus() == 2) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(Conversation conversation) {
        boolean z;
        boolean z2;
        String str;
        Map<String, String> ext;
        if (conversation == null) {
            return false;
        }
        if (C1727090uw4.LIZ(conversation) && Intrinsics.areEqual(((C1718950uiw) AbTestStrangerBarExp.LIZIZ.getValue()).LIZ(), Boolean.TRUE)) {
            z = true;
        } else {
            z = false;
        }
        if (!C1727090uw4.LIZ(conversation) && conversation.isStranger() && Intrinsics.areEqual(((C1718950uiw) AbTestStrangerBarExp.LIZIZ.getValue()).LIZIZ(), Boolean.TRUE)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        ConversationSettingInfo settingInfo = conversation.getSettingInfo();
        if (settingInfo != null && (ext = settingInfo.getExt()) != null) {
            str = ext.get("has_accepted_opposite_message");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0041, code lost:
    
        if (r0 != false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(com.bytedance.im.core.model.Conversation r5, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r6) {
        /*
            java.lang.String r0 = "sessionInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = X.C193600i3.LIZ
            r4 = 0
            if (r0 != 0) goto L43
            boolean r0 = X.C198300io.LIZ
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.im.service.model.IMUser r3 = r6.getSingleChatFromUser()
            if (r3 == 0) goto L68
            com.ss.android.ugc.aweme.profile.model.User r1 = X.C0FQE.LIZIZ()
            com.ss.android.ugc.aweme.profile.model.UserCertInfo r0 = r1.getAccountCertInfoStruct()
            r2 = 1
            if (r0 == 0) goto L60
            java.lang.Integer r0 = r0.isBizAccount()
            if (r0 == 0) goto L60
            int r0 = r0.intValue()
            if (r0 != r2) goto L60
        L2b:
            r1 = 0
        L2c:
            com.ss.android.ugc.aweme.profile.model.UserCertInfo r0 = r3.getCertInfo()
            if (r0 == 0) goto L58
            java.lang.Integer r0 = r0.isBizAccount()
            if (r0 == 0) goto L58
            int r0 = r0.intValue()
            if (r0 != r2) goto L58
        L3e:
            r0 = 1
        L3f:
            if (r1 == 0) goto L68
            if (r0 == 0) goto L68
        L43:
            if (r5 != 0) goto L53
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r6.getConversationId()
            com.bytedance.im.core.model.Conversation r5 = r1.LJII(r0)
            if (r5 == 0) goto L57
        L53:
            boolean r4 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJJIJI(r5)
        L57:
            return r4
        L58:
            boolean r0 = r3.isEnterprise()
            if (r0 != 0) goto L3e
            r0 = 0
            goto L3f
        L60:
            boolean r0 = r1.isUserEnterprise()
            if (r0 == r2) goto L2b
            r1 = 1
            goto L2c
        L68:
            boolean r0 = r6.isStrangerChat()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1719030uj4.LIZIZ(com.bytedance.im.core.model.Conversation, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo):boolean");
    }

    public static boolean LIZJ(Conversation conversation, SessionInfo sessionInfo) {
        boolean z;
        boolean z2;
        String str;
        ConversationSettingInfo settingInfo;
        Map<String, String> ext;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (C1727090uw4.LIZ(conversation) && Intrinsics.areEqual(((C1718950uiw) AbTestStrangerBarExp.LIZIZ.getValue()).LIZ(), Boolean.TRUE)) {
            z = true;
        } else {
            z = false;
        }
        if (!C1727090uw4.LIZ(conversation) && LIZIZ(conversation, sessionInfo) && Intrinsics.areEqual(((C1718950uiw) AbTestStrangerBarExp.LIZIZ.getValue()).LIZIZ(), Boolean.TRUE)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2) {
            if (conversation != null && (settingInfo = conversation.getSettingInfo()) != null && (ext = settingInfo.getExt()) != null) {
                str = ext.get("has_accepted_opposite_message");
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
