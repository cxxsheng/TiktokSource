package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.utils.SocialShareExt;
import java.util.Map;

/* renamed from: X.15nW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20668715nW {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(TokenShareDialogParams tokenShareDialogParams, boolean z) {
        String enterFrom;
        String enterMethod;
        String str;
        String targetChannelKey;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String targetChannelKey2 = null;
        if (tokenShareDialogParams != null) {
            enterFrom = tokenShareDialogParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        if (tokenShareDialogParams != null) {
            enterMethod = tokenShareDialogParams.getEnterMethod();
        } else {
            enterMethod = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        if (z) {
            str = "picture";
        } else {
            str = "text";
        }
        eventMapBuilderNewBuilder.appendParam("token_type", str);
        if (tokenShareDialogParams != null) {
            String targetChannelKey3 = tokenShareDialogParams.getTargetChannelKey();
            if (targetChannelKey3 != null && targetChannelKey3.length() != 0) {
                if (tokenShareDialogParams != null) {
                    targetChannelKey = tokenShareDialogParams.getTargetChannelKey();
                } else {
                    targetChannelKey = null;
                }
                eventMapBuilderNewBuilder.appendParam("platform", targetChannelKey);
                if (tokenShareDialogParams != null) {
                    targetChannelKey2 = tokenShareDialogParams.getTargetChannelKey();
                }
                eventMapBuilderNewBuilder.appendParam("account_type", targetChannelKey2);
            }
            if (tokenShareDialogParams != null && tokenShareDialogParams.isMyProfileToken()) {
                for (Map.Entry entry : C785020Uk5.LIZIZ(AccountProxyService.userService().getCurUser()).entrySet()) {
                    eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
                }
                C20668515nU c20668515nU = SocialShareExt.Companion;
                User curUser = AccountProxyService.userService().getCurUser();
                String socialShareId = tokenShareDialogParams.getSocialShareId();
                c20668515nU.getClass();
                SocialShareExt socialShareExtLIZ = C20668515nU.LIZ(curUser, socialShareId);
                String shareId = socialShareExtLIZ.getShareId();
                if (shareId == null) {
                    shareId = "";
                }
                tokenShareDialogParams.setSocialShareId(shareId);
                tokenShareDialogParams.setActivityInfoParam(socialShareExtLIZ.toParamMap());
                eventMapBuilderNewBuilder.appendParam("share_id", tokenShareDialogParams.getSocialShareId());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_token", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.textcode.ShareTokenMobHelper", "com.ss.android.ugc.aweme.backflow.textcode.ShareTokenMobHelper", "mobShareTokenDialogShow", "(Lcom/ss/android/ugc/aweme/friends/model/TokenShareDialogParams;Z)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031 A[PHI: r1
      0x0031: PHI (r1v4 java.lang.String) = (r1v3 java.lang.String), (r1v8 java.lang.String) binds: [B:8:0x0027, B:10:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams r8, java.lang.String r9, boolean r10) {
        /*
            if (r8 != 0) goto L3
            return
        L3:
            java.lang.String r4 = "add_profile_friends"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = new com.ss.android.ugc.aweme.app.event.EventMapBuilder
            r3.<init>()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = r8.getEnterFrom()
            r3.appendParam(r1, r0)
            java.lang.String r1 = r8.getEnterMethod()
            java.lang.String r2 = ""
            if (r1 != 0) goto L1c
            r1 = r2
        L1c:
            java.lang.String r0 = "enter_method"
            r3.appendParam(r0, r1)
            java.lang.String r1 = "weixin"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r1)
            if (r0 != 0) goto L31
            java.lang.String r1 = "qq"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r1)
            if (r0 == 0) goto L32
        L31:
            r2 = r1
        L32:
            java.lang.String r0 = "platform"
            r3.appendParam(r0, r2)
            if (r10 == 0) goto L52
            java.lang.String r1 = "picture"
        L3b:
            java.lang.String r0 = "token_type"
            r3.appendParam(r0, r1)
            java.util.Map r5 = r3.builder()
            java.lang.String r6 = "com.ss.android.ugc.aweme.backflow.textcode.ShareTokenMobHelper"
            java.lang.String r7 = "com.ss.android.ugc.aweme.backflow.textcode.ShareTokenMobHelper"
            java.lang.String r8 = "mobShareTokenDialogClickShare"
            java.lang.String r9 = "(Lcom/ss/android/ugc/aweme/friends/model/TokenShareDialogParams;ZLjava/lang/String;)V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
            return
        L52:
            java.lang.String r1 = "text"
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20668715nW.LIZ(com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams, java.lang.String, boolean):void");
    }
}
