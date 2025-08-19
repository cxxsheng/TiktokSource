package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VQS, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VQS {
    @JvmStatic
    public static C801500VPl LIZ(C810030VjK u) {
        boolean zOptBoolean;
        String strOptString;
        String strOptString2;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(u, "u");
        String strValueOf = String.valueOf(u.LIZ);
        String str = u.LJIIZILJ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = u.LJIJI;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = u.LJ;
        if (str4 == null) {
            str4 = "";
        }
        long j = u.LJJJJIZL;
        JSONObject jSONObject = u.LJIILJJIL;
        int iOptInt = 0;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("app_user_info")) != null) {
            zOptBoolean = jSONObjectOptJSONObject.optBoolean("assist_register");
        } else {
            zOptBoolean = false;
        }
        JSONObject jSONObject2 = u.LJIILJJIL;
        if (jSONObject2 != null) {
            iOptInt = jSONObject2.optInt("passport_enterprise_user_type", 0);
        }
        JSONObject jSONObject3 = u.LJIILJJIL;
        if (jSONObject3 == null || (strOptString = jSONObject3.optString("business_identity_name")) == null) {
            strOptString = "";
        }
        JSONObject jSONObject4 = u.LJIILLIIL;
        if (jSONObject4 != null && (strOptString2 = jSONObject4.optString("relation_user_token")) != null) {
            str2 = strOptString2;
        }
        return new C801500VPl(strValueOf, "", "", str, str3, str4, j, Boolean.valueOf(zOptBoolean), true, str2, iOptInt, strOptString, null, null);
    }

    public static C801500VPl LIZIZ(User u) {
        String str;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(u, "u");
        String uid = u.getUid();
        String str2 = "";
        if (uid == null) {
            uid = "";
        }
        String shortId = u.getShortId();
        if (shortId == null) {
            shortId = "";
        }
        String uniqueId = u.getUniqueId();
        if (uniqueId == null) {
            uniqueId = "";
        }
        String nickname = u.getNickname();
        if (nickname == null) {
            nickname = "";
        }
        UrlModel avatarThumb = u.getAvatarThumb();
        if (avatarThumb == null || (urlList = avatarThumb.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
            str = "";
        }
        String secUid = u.getSecUid();
        if (secUid == null) {
            secUid = "";
        }
        IAccountUserService iAccountUserServiceUserService = AccountService.LIZLLL().userService();
        String uid2 = u.getUid();
        if (uid2 == null) {
            uid2 = "";
        }
        int enterpriseUserType = iAccountUserServiceUserService.getEnterpriseUserType(uid2);
        IAccountUserService iAccountUserServiceUserService2 = AccountService.LIZLLL().userService();
        String uid3 = u.getUid();
        if (uid3 != null) {
            str2 = uid3;
        }
        String businessIdentityName = iAccountUserServiceUserService2.getBusinessIdentityName(str2);
        Intrinsics.checkNotNullExpressionValue(businessIdentityName, "getBusinessIdentityName(...)");
        return new C801500VPl(uid, shortId, uniqueId, nickname, str, secUid, AppContextManager.INSTANCE.getAppId(), null, true, "", enterpriseUserType, businessIdentityName, null, null);
    }
}
