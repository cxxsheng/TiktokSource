package X;

import com.ss.android.ugc.aweme.account.service.AccountVerifyInfo;
import com.ss.android.ugc.aweme.account.service.AccountVerifyType;
import com.ss.android.ugc.aweme.account.service.IAccountPrivilegesService;
import com.ss.android.ugc.aweme.account.service.VerifyStyleParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.utils.UserVerify;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y4b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847700y4b implements IAccountPrivilegesService {
    public static final C1847700y4b LIZ = new C1847700y4b();

    @Override // com.ss.android.ugc.aweme.account.service.IAccountPrivilegesService
    public final AccountVerifyInfo getAccountVerifyInfoFromUser(User user, Function1<? super VerifyStyleParams, Unit> styleParam) {
        AccountVerifyInfo accountVerifyInfoFromCertInfo;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(styleParam, "styleParam");
        UserCertInfo accountCertInfoStruct = user.getAccountCertInfoStruct();
        if (accountCertInfoStruct == null || (accountVerifyInfoFromCertInfo = LIZ.getAccountVerifyInfoFromCertInfo(accountCertInfoStruct, styleParam)) == null) {
            return null;
        }
        return accountVerifyInfoFromCertInfo;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountPrivilegesService
    public final AccountVerifyInfo LIZIZ(Aweme aweme, Function1<? super VerifyStyleParams, Unit> styleParam) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(styleParam, "styleParam");
        if (aweme.certLabelStyle <= 0) {
            return null;
        }
        return getAccountVerifyInfoFromCertInfo(new UserCertInfo(null, Integer.valueOf(aweme.certLabelStyle), null), styleParam);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountPrivilegesService
    public final AccountVerifyInfo getAccountVerifyInfoFromCertInfo(UserCertInfo userCertInfo, Function1<? super VerifyStyleParams, Unit> styleParam) {
        Intrinsics.checkNotNullParameter(userCertInfo, "userCertInfo");
        Intrinsics.checkNotNullParameter(styleParam, "styleParam");
        VerifyStyleParams verifyStyleParams = new VerifyStyleParams();
        styleParam.invoke(verifyStyleParams);
        Map<Integer, C880190YYc> map = C880180YYb.LIZ;
        Pair pairLIZ = C880180YYb.LIZ(new UserVerify(null, null, null, -1, null, userCertInfo), verifyStyleParams.LIZ, verifyStyleParams.LIZIZ, verifyStyleParams.LIZJ);
        if (pairLIZ == null) {
            return null;
        }
        int iIntValue = ((Number) pairLIZ.getFirst()).intValue();
        Integer num = (Integer) pairLIZ.getSecond();
        if (num == null) {
            return null;
        }
        if (num.intValue() != 1 && num.intValue() != 3 && num.intValue() != 4) {
            if (num.intValue() != 2 && num.intValue() != 5 && num.intValue() != 6) {
                if (num.intValue() != 7) {
                    return null;
                }
                return new AccountVerifyInfo(AccountVerifyType.BLUE_V, iIntValue, userCertInfo.getLabelText());
            }
            return new AccountVerifyInfo(AccountVerifyType.BLUE_V, iIntValue, userCertInfo.getLabelText());
        }
        return new AccountVerifyInfo(AccountVerifyType.YELLOW_V, iIntValue, userCertInfo.getLabelText());
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    @Override // com.ss.android.ugc.aweme.account.service.IAccountPrivilegesService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.profile.model.UserCertInfo r12, java.lang.String r13, com.ss.android.ugc.aweme.account.service.VipIconSource r14, java.lang.String r15) {
        /*
            r11 = this;
            java.lang.String r0 = "userCertInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "sceneId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r4 = "vip_tag_show"
            X.0Uy0 r2 = new X.0Uy0
            r2.<init>()
            java.lang.String r0 = "enter_from"
            r2.LJFF(r0, r13)
            java.lang.String r0 = "author_id"
            r2.LJFF(r0, r15)
            java.lang.String r1 = r14.getValue()
            java.lang.String r0 = "scene"
            r2.LJFF(r0, r1)
            java.lang.Integer r3 = r12.getLabelStyle()
            if (r3 == 0) goto L7a
            int r1 = r3.intValue()
            r0 = 2
            if (r1 != r0) goto L48
            java.lang.String r1 = "B0"
        L33:
            java.lang.String r0 = "tag_type"
            r2.LJFF(r0, r1)
            java.util.Map<java.lang.String, java.lang.String> r5 = r2.LIZ
            java.lang.String r6 = "com.ss.android.ugc.aweme.account.service.AccountPrivilegesServiceImpl"
            java.lang.String r7 = "com.ss.android.ugc.aweme.account.service.AccountPrivilegesServiceImpl"
            java.lang.String r8 = "mobVipIconShow"
            java.lang.String r9 = "(Lcom/ss/android/ugc/aweme/profile/model/UserCertInfo;Ljava/lang/String;Lcom/ss/android/ugc/aweme/account/service/VipIconSource;Ljava/lang/String;)V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
            return
        L48:
            int r1 = r3.intValue()
            r0 = 5
            if (r1 != r0) goto L52
            java.lang.String r1 = "B1"
            goto L33
        L52:
            int r1 = r3.intValue()
            r0 = 6
            if (r1 != r0) goto L5c
            java.lang.String r1 = "B2"
            goto L33
        L5c:
            int r1 = r3.intValue()
            r0 = 1
            if (r1 != r0) goto L66
            java.lang.String r1 = "Y0"
            goto L33
        L66:
            int r1 = r3.intValue()
            r0 = 3
            if (r1 != r0) goto L70
            java.lang.String r1 = "Y1"
            goto L33
        L70:
            int r1 = r3.intValue()
            r0 = 4
            if (r1 != r0) goto L7a
            java.lang.String r1 = "Y2"
            goto L33
        L7a:
            java.lang.String r1 = ""
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1847700y4b.LIZ(com.ss.android.ugc.aweme.profile.model.UserCertInfo, java.lang.String, com.ss.android.ugc.aweme.account.service.VipIconSource, java.lang.String):void");
    }
}
