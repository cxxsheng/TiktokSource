package X;

import android.app.Activity;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.bullet.bridge.framework.ShareMethod;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.WebSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15ph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20682215ph {
    public static final void LIZ(Activity activity, WebSharePackage sharePackage, String str, String str2, final InterfaceC537170KvI interfaceC537170KvI, final ShareMethod shareMethod, ITipParams iTipParams) {
        int i;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(activity, "", "click_shareim_button");
            if (interfaceC537170KvI != null) {
                interfaceC537170KvI.onFailed(0, "has not login");
                return;
            }
            return;
        }
        String url = sharePackage.getUrl();
        if (!TextUtils.isEmpty(str2)) {
            if (str2 == null) {
                str2 = "";
            }
            url = str2;
        } else if (!TextUtils.isEmpty(str)) {
            if (str == null) {
                str = "";
            }
            url = str;
        }
        if (!TextUtils.equals(url, sharePackage.getUrl())) {
            SharePackage.Builder builder = sharePackage.toBuilder();
            builder.LJII(url);
            sharePackage = new WebSharePackage(builder);
        }
        int i2 = 1;
        if (sharePackage.getExtras().getBoolean("half_screen")) {
            i = 24;
        } else {
            i = 1;
        }
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(i, null);
        if (i != 24) {
            i2 = -1;
        }
        EnterRelationParams enterRelationParams = builderLIZ.LIZ;
        enterRelationParams.f10894Y = i2;
        enterRelationParams.b = sharePackage;
        enterRelationParams.W = iTipParams;
        builderLIZ.setCallback(new Callback() { // from class: X.15pj
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) throws JSONException {
                RelationPanelData relationPanelData = (RelationPanelData) obj;
                InterfaceC537170KvI interfaceC537170KvI2 = interfaceC537170KvI;
                if (interfaceC537170KvI2 != null) {
                    ShareMethod shareMethod2 = shareMethod;
                    JSONObject jSONObject = new JSONObject();
                    if (relationPanelData.getShareStatus() == 1) {
                        interfaceC537170KvI2.onSuccess("", relationPanelData.getShareStatus(), "share succeed");
                        jSONObject.put("code", 1);
                    } else {
                        interfaceC537170KvI2.onFailed(relationPanelData.getShareStatus(), "share failed");
                        jSONObject.put("code", -1);
                    }
                    if (shareMethod2 != null) {
                        shareMethod2.sendEvent("shareChatClose", jSONObject);
                    }
                }
            }
        });
        IMProxy.get().getContactSelectPanelService().enterChooseContact(activity, builderLIZ.LIZ);
        ShareUtilImpl.LJJJLIIL().recordLastShareType(ImChannel.k);
    }
}
