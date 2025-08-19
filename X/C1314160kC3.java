package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.profile.api.model.DeviceTeenResponse;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kC3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1314160kC3 {
    public static final TeenUserSelf LIZJ(DeviceTeenResponse deviceTeenResponse) {
        Intrinsics.checkNotNullParameter(deviceTeenResponse, "<this>");
        return new TeenUserSelf(null, deviceTeenResponse.LJJLIIJ(), null, null, null, null, null, 0, 0, false, null, null, 0, 0, null, null, deviceTeenResponse.LJJLIIIJLJLI(), 0, deviceTeenResponse.LJJLJ(), false, null, null, null, false, null, 0, null, null, null, null, 0, 0, 0, false, null, deviceTeenResponse.LJJLIIIJLLLLLLLZ(), null);
    }

    public static final TeenUserSelf LIZIZ(User user) {
        Intrinsics.checkNotNullParameter(user, "<this>");
        String shortId = user.getShortId();
        String birthday = user.getBirthday();
        List<UrlModel> coverUrls = user.getCoverUrls();
        UrlModel avatarLarger = user.getAvatarLarger();
        UrlModel avatarThumb = user.getAvatarThumb();
        UrlModel avatarMedium = user.getAvatarMedium();
        String secUid = user.getSecUid();
        String signatureLanguage = user.getSignatureLanguage();
        String str = user.avatarUri;
        int favoritingCount = user.getFavoritingCount();
        int tabType = user.getTabType();
        String uid = user.getUid();
        String uniqueId = user.getUniqueId();
        int age = user.getAge();
        int i = user.teenCollectionCount;
        int gender = user.getGender();
        boolean z = user.showUserBanDialog;
        UrlModel urlModel = user.avatar300x300;
        String nickname = user.getNickname();
        Integer num = user.status;
        UrlModel urlModel2 = user.avatar168x168;
        int minorSubscribedCount = user.getMinorSubscribedCount();
        String signature = user.getSignature();
        String language = user.getLanguage();
        List<UrlModel> whiteCoverUrl = user.getWhiteCoverUrl();
        String bindPhone = user.getBindPhone();
        int minorSubscribeStatus = user.getMinorSubscribeStatus();
        int birthdayHideLevel = user.getBirthdayHideLevel();
        int showGenderStrategy = user.getShowGenderStrategy();
        boolean zIsSecret = user.isSecret();
        return new TeenUserSelf(shortId, birthday, coverUrls, avatarLarger, avatarThumb, avatarMedium, secUid, 0, Integer.valueOf(zIsSecret ? 1 : 0), user.isUserCancelled(), signatureLanguage, str, favoritingCount, tabType, uid, uniqueId, age, i, gender, z, urlModel, nickname, num, user.isAcceptPrivatePolicy(), urlModel2, minorSubscribedCount, signature, language, whiteCoverUrl, bindPhone, minorSubscribeStatus, birthdayHideLevel, showGenderStrategy, true, null, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.profile.model.User LIZLLL(com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf r3) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.ss.android.ugc.aweme.profile.model.User r2 = new com.ss.android.ugc.aweme.profile.model.User
            r2.<init>()
            java.lang.String r0 = r3.getShortId()
            r2.setShortId(r0)
            java.lang.String r0 = r3.getBirthday()
            r2.setBirthday(r0)
            java.util.List r0 = r3.getCoverUrls()
            r2.setCoverUrls(r0)
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r3.getAvatarLarger()
            r2.setAvatarLarger(r0)
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r3.getAvatarThumb()
            r2.setAvatarThumb(r0)
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r3.getAvatarMedium()
            r2.setAvatarMedium(r0)
            java.lang.String r0 = r3.getSecUid()
            r2.setSecUid(r0)
            java.lang.String r0 = r3.getSignatureLanguage()
            r2.setSignatureLanguage(r0)
            java.lang.String r0 = r3.getAvatarUri()
            r2.avatarUri = r0
            int r0 = r3.getFavoritingCount()
            r2.setFavoritingCount(r0)
            int r0 = r3.getTabType()
            r2.setTabType(r0)
            java.lang.String r0 = r3.getUid()
            r2.setUid(r0)
            java.lang.String r0 = r3.getUniqueId()
            r2.setUniqueId(r0)
            int r0 = r3.getAge()
            r2.setAge(r0)
            int r0 = r3.getTeenCollectionCount()
            r2.teenCollectionCount = r0
            int r0 = r3.getGender()
            r2.setGender(r0)
            boolean r0 = r3.getShowUserBanDialog()
            r2.showUserBanDialog = r0
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r3.getAvatar300x300()
            r2.avatar300x300 = r0
            java.lang.String r0 = r3.getNickname()
            r2.setNickname(r0)
            java.lang.Integer r0 = r3.getStatus()
            r2.status = r0
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r3.getAvatar168x168()
            r2.avatar168x168 = r0
            int r0 = r3.getMinorSubscribedCount()
            r2.setMinorSubscribedCount(r0)
            java.lang.String r0 = r3.getSignature()
            r2.setSignature(r0)
            java.lang.String r0 = r3.getLanguage()
            r2.setLanguage(r0)
            java.util.List r0 = r3.getWhiteCoverUrl()
            r2.setWhiteCoverUrl(r0)
            java.lang.String r0 = r3.getBindPhone()
            r2.setBindPhone(r0)
            int r0 = r3.getMinorSubscribeStatus()
            r2.setMinorSubscribeStatus(r0)
            int r0 = r3.getBirthdayHideLevel()
            r2.setBirthdayHideLevel(r0)
            int r0 = r3.getShowGenderStrategy()
            r2.setShowGenderStrategy(r0)
            java.lang.Integer r0 = r3.getSecret()
            if (r0 == 0) goto Lee
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto Lee
        Ldc:
            r2.setSecret(r1)
            boolean r0 = r3.getUserCancelled()
            r2.setUserCancelled(r0)
            boolean r0 = r3.getAcceptPrivatePolicy()
            r2.setAcceptPrivatePolicy(r0)
            return r2
        Lee:
            r1 = 0
            goto Ldc
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1314160kC3.LIZLLL(com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf):com.ss.android.ugc.aweme.profile.model.User");
    }

    public static final boolean LIZ(UrlModel urlModel, UrlModel urlModel2) {
        String uri;
        String uri2 = null;
        if (urlModel2 != null) {
            uri = urlModel2.getUri();
        } else {
            uri = null;
        }
        if (urlModel != null) {
            uri2 = urlModel.getUri();
        }
        return Intrinsics.areEqual(uri, uri2);
    }
}
