package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.localize.biz.imbizinfo.ContactMigrateUCSettings;
import com.ss.android.ugc.aweme.localize.biz.imbizinfo.IMUserMigrateUCAssemblePinyinSettings;
import com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eqw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381590Eqw implements InterfaceC378480Elv<LocalizeUserEntity> {
    public static final C381590Eqw LIZ = new C381590Eqw();
    public static final String LIZIZ = "user_detail";

    @Override // X.InterfaceC378830EmU
    public final String getDataType() {
        return LIZIZ;
    }

    @Override // X.InterfaceC378480Elv
    public final void LIZ(IMUser to) {
        Intrinsics.checkNotNullParameter(to, "to");
    }

    public static void LIZJ(IMUser from, LocalizeUserEntity to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        String uid = from.getUid();
        if (uid == null) {
            uid = "";
        }
        to.setUidValue(uid);
        to.setSecUidValue(from.getSecUid());
        to.setShortId(from.getShortId());
        to.setUniqueId(from.getUniqueId());
        to.setNicknameValue(from.getNickname());
        to.setAvatarThumb(from.getAvatarThumb());
        to.setRemarkNameValue(from.getRemarkName());
        to.setFollowerStatus(from.getFollowerStatus());
        to.setSignature(from.getSignature());
        to.setCustomVerify(from.getCustomVerify());
        to.setAccountCertInfo(from.getAccountCertInfo());
        to.setEnterpriseVerifyReason(from.getEnterpriseVerifyReason());
        to.setVerificationType(from.getVerificationType());
        to.setSecret(from.isSecret() ? 1 : 0);
        IMUser.Companion.getClass();
        to.setGender(C19294910Tw.LJ(IMUser.Companion.LIZLLL(from)));
        to.setAvatarSmall(from.getAvatarSmall());
        to.setCommerceUserLevel(from.getCommerceUserLevel());
        to.setMateAddPermission(from.getMateAddPermission());
        to.setNeedBuildFtsIndex(from.getNeedBuildFtsIndex());
    }

    @Override // X.InterfaceC378830EmU
    public final Object LIZIZ(Object from, IMUser iMUser) {
        boolean z;
        String avatarThumbString;
        boolean z2;
        Object objCreateFailure;
        String avatarSmallString;
        Object objCreateFailure2;
        IMUser to = iMUser;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        if (!(from instanceof LocalizeUserEntity)) {
            Object objCreateFailure3 = ResultKt.createFailure(new RuntimeException("input not LocalizeUserEntity"));
            Result.m1866constructorimpl(objCreateFailure3);
            return objCreateFailure3;
        }
        LocalizeUserEntity from2 = (LocalizeUserEntity) from;
        Intrinsics.checkNotNullParameter(from2, "from");
        String uidValue = from2.getUidValue();
        if (uidValue == null) {
            uidValue = "";
        }
        to.setUid(uidValue);
        to.setSecUid(from2.getSecUidValue());
        to.setShortId(from2.getShortId());
        to.setUniqueId(from2.getUniqueId());
        to.setNickName(from2.getNicknameValue());
        to.setRemarkName(from2.getRemarkNameValue());
        to.setFollowerStatus(from2.getFollowerStatus());
        to.setSignature(from2.getSignature());
        to.setCustomVerify(from2.getCustomVerify());
        to.setEnterpriseVerifyReason(from2.getEnterpriseVerifyReason());
        to.setAccountCertInfo(from2.getAccountCertInfo());
        to.setVerificationType(from2.getVerificationType());
        boolean z3 = false;
        if (from2.getSecret() == 1) {
            z = true;
        } else {
            z = false;
        }
        to.setSecret(z);
        to.setGender(from2.getGender());
        to.setCommerceUserLevel(from2.getCommerceUserLevel());
        to.setMateAddPermission(from2.getMateAddPermission());
        Object obj = null;
        if (((C378780EmP) ContactMigrateUCSettings.LIZJ.getValue()).LIZLLL()) {
            if (to.getAvatarThumb() != null && !Intrinsics.areEqual(to.getAvatarStr(), from2.getAvatarThumbString())) {
                to.setAvatarThumb(null);
            }
            to.setAvatarStr(from2.getAvatarThumbString());
        } else {
            to.setAvatarStr(from2.getAvatarThumbString());
            if (to.getAvatarThumb() != null && (avatarThumbString = from2.getAvatarThumbString()) != null) {
                if (avatarThumbString.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    avatarThumbString = null;
                }
                if (avatarThumbString != null) {
                    try {
                        objCreateFailure = (UrlModel) GsonProvider.CC.get().getGson().fromJson(avatarThumbString, UrlModel.class);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.biz1.imcontact.dat.us.UserDetailImUserConverter", "copyToIMUser", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    to.setAvatarThumb((UrlModel) objCreateFailure);
                }
            }
        }
        if (((C378780EmP) ContactMigrateUCSettings.LIZJ.getValue()).LIZLLL()) {
            if (to.getAvatarSmall() != null && !Intrinsics.areEqual(to.getAvatarSmallStr(), from2.getAvatarSmallString())) {
                to.setAvatarSmall(null);
            }
            to.setAvatarSmallStr(from2.getAvatarSmallString());
        } else {
            to.setAvatarSmallStr(from2.getAvatarSmallString());
            if (to.getAvatarSmall() != null && (avatarSmallString = from2.getAvatarSmallString()) != null) {
                if (avatarSmallString.length() > 0) {
                    z3 = true;
                }
                if (!z3) {
                    avatarSmallString = null;
                }
                if (avatarSmallString != null) {
                    try {
                        objCreateFailure2 = (UrlModel) GsonProvider.CC.get().getGson().fromJson(avatarSmallString, UrlModel.class);
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.biz1.imcontact.dat.us.UserDetailImUserConverter", "copyToIMUser", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                        obj = objCreateFailure2;
                    }
                    to.setAvatarSmall((UrlModel) obj);
                }
            }
        }
        if (from2.getInitialLetter() == null && from2.getSortWeight() == null && StringExtKt.isNotNullOrEmpty(from2.getNicknameValue()) && ((Boolean) IMUserMigrateUCAssemblePinyinSettings.LIZ.getValue()).booleanValue()) {
            IMProxy.get().getContactService().LJ().LIZIZ();
            C381600Eqx.LIZ.LIZIZ(from2);
        }
        to.setSortWeight(from2.getSortWeight());
        to.setInitialLetter(from2.getInitialLetter());
        to.setNickNamePinyin(from2.getNickNamePinyin());
        to.setNickNameInitial(from2.getNickNameInitial());
        to.setRemarkPinyin(from2.getRemarkPinyin());
        to.setRemarkInitial(from2.getRemarkInitial());
        to.setNeedBuildFtsIndex(from2.getNeedBuildFtsIndex());
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        return unit;
    }
}
