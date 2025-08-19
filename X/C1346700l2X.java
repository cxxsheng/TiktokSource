package X;

import O.O;
import Y.AContinuationS663S0100000_12;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.favorites.api.UserFavoritesApi;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0l2X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346700l2X extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1346700l2X(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "musicCollect";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException, NumberFormatException {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONObject jSONObject = new JSONObject();
        if (!AccountProxyService.userService().isLogin()) {
            jSONObject.put("status", -2);
            jSONObject.put("msg", "not login");
            iReturn.onSuccess(jSONObject);
            return;
        }
        String strOptString = params.optString("music_id", "");
        String strOptString2 = params.optString("collect_type", "");
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Intrinsics.checkNotNull(strOptString2);
            if (strOptString2.length() != 0) {
                try {
                    Task<BaseResponse> taskCollectMusic = UserFavoritesApi.LIZ.collectMusic(strOptString, Integer.parseInt(strOptString2), "");
                    if (taskCollectMusic != null) {
                        taskCollectMusic.continueWith(new AContinuationS663S0100000_12(iReturn, 2), Task.UI_THREAD_EXECUTOR);
                        return;
                    }
                    return;
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.com.mus118", "h", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    jSONObject.put("status", -1);
                    jSONObject.put("msg", O.C("collectType is illegal: ", strOptString2));
                    iReturn.onSuccess(jSONObject);
                    return;
                }
            }
        }
        jSONObject.put("status", -1);
        jSONObject.put("msg", "musicID or collectType is illegal");
        iReturn.onSuccess(jSONObject);
    }
}
