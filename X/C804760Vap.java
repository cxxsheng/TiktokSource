package X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Vap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804760Vap extends AbstractC1506330pC0 {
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
    public C804760Vap(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "rebindMobile";
    }

    public final void LIZIZ(InterfaceC537170KvI interfaceC537170KvI, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", i);
        interfaceC537170KvI.onRawSuccess(jSONObject);
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        if (!AccountProxyService.userService().isLogin()) {
            LIZIZ(iReturn, -1);
            return;
        }
        if (AccountProxyService.userService().getCurUser().isPhoneBinded()) {
            Context context = getContext();
            if (context != null) {
                Activity activityByContext = AhaUtil.Companion.activity().getActivityByContext(context);
                ((C0VMG) AccountProxyService.bindService()).LJIIIZ(activityByContext, "h5", null, new IAccountService.OnLoginAndLogoutResult() { // from class: X.0Vaq
                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                    public final void onResult(int i, int i2, Object obj) throws JSONException {
                        C804760Vap c804760Vap = this.a;
                        InterfaceC537170KvI interfaceC537170KvI = iReturn;
                        c804760Vap.getClass();
                        if (i == 7 && i2 == 1) {
                            c804760Vap.LIZIZ(interfaceC537170KvI, 1);
                        } else {
                            c804760Vap.LIZIZ(interfaceC537170KvI, -1);
                        }
                    }
                });
                return;
            }
            LIZIZ(iReturn, -1);
            return;
        }
        LIZIZ(iReturn, 2);
    }
}
