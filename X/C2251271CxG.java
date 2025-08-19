package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.1CxG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2251271CxG {
    public static C1585380rFV LIZ(IMContact iMContact) {
        String conversationId;
        if (iMContact instanceof IMUser) {
            conversationId = ((IMUser) iMContact).getUid();
        } else if (iMContact instanceof IMConversation) {
            conversationId = ((IMConversation) iMContact).getConversationId();
        } else {
            conversationId = "";
        }
        return new C1585380rFV(iMContact, iMContact.getType(), iMContact instanceof IMUser, iMContact.isStickTop(), iMContact.getDisplayName(), LJ(iMContact.getDisplayAvatar()), conversationId);
    }

    public static UrlModel LIZJ(ImageModel imageModel) {
        if (imageModel == null) {
            return null;
        }
        UrlModel urlModel = new UrlModel();
        urlModel.setWidth(Integer.valueOf(imageModel.getWidth()));
        urlModel.setHeight(Integer.valueOf(imageModel.getHeight()));
        urlModel.setUri(imageModel.getUri());
        urlModel.setUrlList(imageModel.getUrls());
        return urlModel;
    }

    public static ImageModel LJ(UrlModel urlModel) {
        if (urlModel == null) {
            return null;
        }
        ImageModel imageModel = new ImageModel();
        imageModel.width = urlModel.getWidth().intValue();
        imageModel.height = urlModel.getHeight().intValue();
        imageModel.setUri(urlModel.getUri());
        imageModel.setUrls(urlModel.getUrlList());
        return imageModel;
    }

    public static User LIZLLL(com.bytedance.android.live.base.model.user.User user) {
        if (user == null) {
            return null;
        }
        User user2 = new User();
        user2.setNickname(user.getNickName());
        user2.setAvatarThumb(LIZJ(user.getAvatarThumb()));
        user2.setAvatarMedium(LIZJ(user.getAvatarMedium()));
        user2.setAvatarLarger(LIZJ(user.getAvatarLarge()));
        user2.setCity(user.getCity());
        user2.setUid(user.getIdString());
        user2.setShortId(String.valueOf(user.getShortId()));
        user2.setFollowStatus(user2.getFollowStatus());
        user2.setSecUid(user.getSecUid());
        FollowInfo followInfo = user.getFollowInfo();
        if (followInfo != null) {
            try {
                user2.setFollowerCount((int) followInfo.getFollowerCount());
                user2.setFollowingCount((int) followInfo.getFollowingCount());
                return user2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv139", "livustdou2us", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return user2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:5|(2:7|(2:9|(20:11|12|54|17|(1:19)(1:20)|21|52|24|(1:26)|27|30|(1:51)(1:36)|37|(1:39)|40|(1:42)|43|(2:45|(1:47)(1:50))|48|49)(1:13))(1:15))(1:14)|16|12|54|17|(0)(0)|21|52|24|(0)|27|30|(2:32|51)(0)|37|(0)|40|(0)|43|(0)|48|49) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0085, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0086, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.u.aw.l.liv3.liv139", "dou2ustlivus", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        X.C1EWF.LIZJ("LiveHostDataConverter", null, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009f, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.u.aw.l.liv3.liv139", "dou2ustlivus", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        X.C1EWF.LIZJ("LiveHostDataConverter", null, r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d A[Catch: Exception -> 0x0085, TryCatch #1 {Exception -> 0x0085, blocks: (B:17:0x0075, B:21:0x0081, B:20:0x007d), top: B:54:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092 A[Catch: Exception -> 0x009e, TryCatch #0 {Exception -> 0x009e, blocks: (B:24:0x008c, B:26:0x0092, B:27:0x0096), top: B:52:0x008c }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.base.model.user.User LIZIZ(com.ss.android.ugc.aweme.profile.model.User r9) {
        /*
            java.lang.String r1 = "0"
            java.lang.String r8 = "LiveHostDataConverter"
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Exception"
            java.lang.String r5 = "dou2ustlivus"
            java.lang.String r4 = "c.s.a.u.aw.l.liv3.liv139"
            r3 = 0
            if (r9 != 0) goto L10
            return r3
        L10:
            com.bytedance.android.live.base.model.user.User r2 = new com.bytedance.android.live.base.model.user.User
            r2.<init>()
            java.lang.String r0 = r9.getNickname()
            r2.setNickName(r0)
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r9.getAvatarMedium()
            if (r0 != 0) goto L67
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r9.getAvatarLarger()
            if (r0 != 0) goto L6c
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r9.getAvatarThumb()
            if (r0 != 0) goto L62
            r0 = r3
        L2f:
            r2.setAvatarUrl(r0)
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r9.getAvatarThumb()
            com.bytedance.android.live.base.model.ImageModel r0 = LJ(r0)
            r2.setAvatarThumb(r0)
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r9.getAvatarMedium()
            com.bytedance.android.live.base.model.ImageModel r0 = LJ(r0)
            r2.setAvatarMedium(r0)
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r9.getAvatarLarger()
            com.bytedance.android.live.base.model.ImageModel r0 = LJ(r0)
            r2.setAvatarLarge(r0)
            java.lang.String r0 = r9.getCity()
            r2.setCity(r0)
            java.lang.String r0 = r9.getUid()
            r2.setIdString(r0)
            goto L75
        L62:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r9.getAvatarThumb()
            goto L70
        L67:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r9.getAvatarMedium()
            goto L70
        L6c:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r9.getAvatarLarger()
        L70:
            java.lang.String r0 = r0.getUri()
            goto L2f
        L75:
            java.lang.String r0 = r9.getUid()     // Catch: java.lang.Exception -> L85
            if (r0 != 0) goto L7d
            r0 = r1
            goto L81
        L7d:
            java.lang.String r0 = r9.getUid()     // Catch: java.lang.Exception -> L85
        L81:
            r2.setIdStr(r0)     // Catch: java.lang.Exception -> L85
            goto L8c
        L85:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            X.C1EWF.LIZJ(r8, r3, r0)
        L8c:
            java.lang.String r0 = r9.getShortId()     // Catch: java.lang.Exception -> L9e
            if (r0 == 0) goto L96
            java.lang.String r1 = r9.getShortId()     // Catch: java.lang.Exception -> L9e
        L96:
            long r0 = java.lang.Long.parseLong(r1)     // Catch: java.lang.Exception -> L9e
            r2.setShortId(r0)     // Catch: java.lang.Exception -> L9e
            goto La5
        L9e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            X.C1EWF.LIZJ(r8, r3, r0)
        La5:
            int r0 = r9.getFollowStatus()
            r2.setFollowStatus(r0)
            java.lang.String r0 = r9.getSecUid()
            r2.setSecUid(r0)
            boolean r0 = r9.isLiveCommerce()
            if (r0 == 0) goto L110
            boolean r0 = r9.isWithCommerceEntry()
            if (r0 == 0) goto L110
            boolean r0 = r9.isWithFusionShopEntry()
            if (r0 == 0) goto L110
            r0 = 1
        Lc6:
            r2.setWithCommercePermission(r0)
            int r0 = r9.getCommerceUserLevel()
            r2.setCommerceUserLevel(r0)
            com.ss.android.ugc.aweme.profile.model.CommercePermissionStruct r0 = r9.getCommercePermission()
            if (r0 == 0) goto Ldf
            com.ss.android.ugc.aweme.profile.model.CommercePermissionStruct r0 = r9.getCommercePermission()
            int r0 = r0.enterprise
            r2.setEnterprise(r0)
        Ldf:
            com.bytedance.android.live.base.model.user.AuthenticationInfo r1 = new com.bytedance.android.live.base.model.user.AuthenticationInfo
            r1.<init>()
            boolean r0 = r9.isUserEnterprise()
            if (r0 == 0) goto Lf0
            java.lang.String r0 = r9.getEnterpriseVerifyReason()
            r1.enterpriseVerifyReason = r0
        Lf0:
            boolean r0 = r9.isUserVerified()
            if (r0 == 0) goto L106
            java.lang.String r0 = r9.getCustomVerify()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L109
            java.lang.String r0 = r9.getCustomVerify()
            r1.customVerify = r0
        L106:
            r2.mAuthenticationInfo = r1
            return r2
        L109:
            java.lang.String r0 = r9.getWeiboVerify()
            r1.customVerify = r0
            goto L106
        L110:
            r0 = 0
            goto Lc6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2251271CxG.LIZIZ(com.ss.android.ugc.aweme.profile.model.User):com.bytedance.android.live.base.model.user.User");
    }
}
