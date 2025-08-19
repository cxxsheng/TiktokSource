package X;

import Y.AContinuationS676S0100000_28;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.music.api.MusicDetailApi;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0l2S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346650l2S extends AbstractC1506330pC0 {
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
    public C1346650l2S(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "musicCollectStatus";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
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
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() == 0) {
            jSONObject.put("status", -1);
            jSONObject.put("msg", "musicID or collectType is illegal");
            iReturn.onSuccess(jSONObject);
        } else {
            Task<MusicDetail> taskQueryMusicById = MusicDetailApi.LIZ().queryMusicById(strOptString);
            if (taskQueryMusicById == null) {
                return;
            }
            taskQueryMusicById.continueWith(new AContinuationS676S0100000_28(iReturn, 1), Task.UI_THREAD_EXECUTOR);
        }
    }
}
