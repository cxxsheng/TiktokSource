package X;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Kqt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534440Kqt extends AbstractC1506330pC0 {
    public final String a;
    public IBridgeMethod.Access b;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final boolean canRunInBackground() {
        return true;
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.b = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C534440Kqt(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "uniUserInfo";
        this.b = IBridgeMethod.Access.PROTECT;
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException, NumberFormatException {
        String uniqueId;
        String bindPhone;
        long j;
        String str;
        EnterpriseUserInfo enterpriseUserInfo;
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
        jSONObject.put("code", 1);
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
