package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cTL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017360cTL extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "uniUserInfo";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) throws JSONException, NumberFormatException {
        String uniqueId;
        String bindPhone;
        long j;
        String str;
        EnterpriseUserInfo enterpriseUserInfo;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONObject jSONObject = new JSONObject();
        User curUser = AccountProxyService.userService().getCurUser();
        boolean z = false;
        String str2 = "";
        if (curUser == null || !AccountProxyService.userService().isLogin()) {
            uniqueId = "";
            bindPhone = "";
            j = -1;
            str = "";
        } else {
            j = Long.parseLong(AccountProxyService.userService().getCurUserId());
            String nickname = curUser.getNickname();
            if (nickname == null) {
                nickname = "";
            }
            if (!TextUtils.isEmpty(curUser.getUniqueId()) ? (uniqueId = curUser.getUniqueId()) == null : (uniqueId = curUser.getShortId()) == null) {
                uniqueId = "";
            }
            bindPhone = curUser.getBindPhone();
            if (bindPhone == null) {
                bindPhone = "";
            }
            String secUid = curUser.getSecUid();
            if (secUid != null) {
                str2 = secUid;
            }
            UrlModel avatarMedium = curUser.getAvatarMedium();
            if (avatarMedium != null && avatarMedium.getUrlList() != null) {
                List<String> urlList = avatarMedium.getUrlList();
                Intrinsics.checkNotNull(urlList);
                if (!urlList.isEmpty()) {
                    List<String> urlList2 = avatarMedium.getUrlList();
                    Intrinsics.checkNotNull(urlList2);
                    jSONObject.put("avatar_url", urlList2.get(0));
                }
            }
            z = true;
            str = str2;
            str2 = nickname;
        }
        jSONObject.put("is_login", z);
        jSONObject.put("success", z);
        jSONObject.put("user_id", String.valueOf(j));
        jSONObject.put("nickname", str2);
        jSONObject.put("unique_id", uniqueId);
        jSONObject.put("bind_phone", bindPhone);
        jSONObject.put("sec_user_id", str);
        if (curUser != null) {
            enterpriseUserInfo = curUser.getEnterpriseUserInfo();
        } else {
            enterpriseUserInfo = null;
        }
        jSONObject.put("enterprise_user_info", GsonUtil.toJson(enterpriseUserInfo));
        iReturn.onSuccess(jSONObject);
    }
}
