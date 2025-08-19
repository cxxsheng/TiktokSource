package X;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.116G, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C116G extends AbstractC1506330pC0 {
    public boolean a;
    public boolean b;
    public JSONObject c;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "launchChat";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C116G(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
        String str;
        final int i;
        JSONObject jSONObject;
        Context context;
        final Context context2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        final IMUser iMUser = new IMUser();
        iMUser.setUid(params.optString("uid"));
        iMUser.setNickName(params.optString("nick_name"));
        iMUser.setSignature(params.optString(MiPushMessage.KEY_ALIAS));
        iMUser.setSecUid(params.optString("sec_uid"));
        iMUser.setEnterprise(params.optBoolean("is_enterprise", false));
        iMUser.setFake(true);
        boolean zOptBoolean = params.optBoolean("is_author_service");
        if (zOptBoolean) {
            str = "message";
        } else {
            str = "poi_page";
        }
        if (zOptBoolean) {
            i = 12;
        } else {
            i = 0;
        }
        final String strOptString = params.optString("commerce_scene");
        final String str2 = "";
        if (strOptString == null) {
            strOptString = "";
        }
        final String strOptString2 = params.optString("object_id");
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        final JSONObject jSONObjectOptJSONObject = params.optJSONObject("ad_extra_data");
        final String strOptString3 = params.optString("creative_id");
        if (strOptString3 == null) {
            strOptString3 = "";
        }
        final String strOptString4 = params.optString("log_extra");
        if (strOptString4 == null) {
            strOptString4 = "";
        }
        String strOptString5 = params.optString("cs_biz_params");
        if (strOptString5 != null) {
            str2 = strOptString5;
        }
        this.a = params.optBoolean("load_by_half_screen", false);
        this.b = params.optBoolean("show_live_float", false);
        try {
            jSONObject = new JSONObject(params.optString("extra_data"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.fra1.lau11", "h", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = null;
        }
        this.c = jSONObject;
        if (!AccountProxyService.userService().isLogin()) {
            IBulletActivityWrapper activityWrapper = getActivityWrapper();
            if ((activityWrapper != null && (context2 = activityWrapper.getActivity()) != null) || (context2 = getContext()) != null) {
                AccountProxyService.showLogin(context2, str, "click_chat_button", null, new AccountProxyService.OnLoginCallback() { // from class: X.116I
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        if (this.a.LIZIZ(context2, iMUser, i, strOptString, strOptString2, jSONObjectOptJSONObject, strOptString3, strOptString4, str2)) {
                            iReturn.onSuccess(1);
                        } else {
                            iReturn.onFailed(0, "open chat fail");
                        }
                    }
                });
                return;
            }
            return;
        }
        IBulletActivityWrapper activityWrapper2 = getActivityWrapper();
        if (activityWrapper2 == null || (context = activityWrapper2.getActivity()) == null) {
            context = getContext();
        }
        if (LIZIZ(context, iMUser, i, strOptString, strOptString2, jSONObjectOptJSONObject, strOptString3, strOptString4, str2)) {
            iReturn.onSuccess(1);
        } else {
            iReturn.onFailed(0, "open chat fail");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01a9  */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(android.content.Context r92, com.ss.android.ugc.aweme.im.service.model.IMUser r93, int r94, java.lang.String r95, java.lang.String r96, org.json.JSONObject r97, java.lang.String r98, java.lang.String r99, java.lang.String r100) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C116G.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.im.service.model.IMUser, int, java.lang.String, java.lang.String, org.json.JSONObject, java.lang.String, java.lang.String, java.lang.String):boolean");
    }
}
