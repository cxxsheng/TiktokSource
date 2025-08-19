package X;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0LJb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C545040LJb extends AbstractC1506330pC0 {
    public String a;
    public String b;
    public boolean c;
    public InterfaceC537170KvI d;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "of.showRealNamePage";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C545040LJb(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    public final void LIZIZ(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        jSONObject.put("errorMsg", str);
        InterfaceC537170KvI interfaceC537170KvI = this.d;
        if (interfaceC537170KvI != null) {
            interfaceC537170KvI.onRawSuccess(jSONObject);
        }
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        FragmentActivity fragmentActivity;
        ContextWrapper contextWrapper;
        FragmentActivity fragmentActivity2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.handle(params, iReturn);
        this.d = iReturn;
        if (params.has("client_key")) {
            this.a = params.optString("client_key");
        }
        if (this.a == null) {
            LIZIZ("clientKey is empty");
            return;
        }
        if (params.has("source_from")) {
            this.b = params.optString("source_from");
        }
        if (this.b == null) {
            LIZIZ("source is empty");
            return;
        }
        if (params.has("is_landspace")) {
            this.c = params.optBoolean("is_landspace");
        }
        boolean z = !this.c;
        String str = this.a;
        Intrinsics.checkNotNull(str);
        Bundle bundle = new Bundle();
        bundle.putString("_bytedance_params_client_key", this.a);
        C0LJS c0ljs = new C0LJS(z, str, bundle, AuthJsbType.AUTH_NORMAL);
        if (getContext() != null) {
            Context context = getContext();
            Context baseContext = null;
            if ((context instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) context) != null) {
                fragmentActivity = fragmentActivity2;
            } else {
                Context context2 = getContext();
                if ((context2 instanceof ContextWrapper) && (contextWrapper = (ContextWrapper) context2) != null) {
                    baseContext = contextWrapper.getBaseContext();
                }
                if (!(baseContext instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) baseContext) == null) {
                    LIZIZ("unknown");
                    return;
                }
            }
            OpenPlatformServiceImpl.LJJIII().LJIJI(fragmentActivity, c0ljs, new C0LIX() { // from class: X.0LJc
                @Override // X.C0LIX
                public final void onResult(boolean z2, int i, String str2, JSONObject jSONObject) throws JSONException {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    if (z2) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("code", 1);
                        jSONObject2.put("errorMsg", "success");
                        if (jSONObject != null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        } else {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                        }
                        jSONObject2.put("response", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        InterfaceC537170KvI interfaceC537170KvI = this.LIZ.d;
                        if (interfaceC537170KvI != null) {
                            interfaceC537170KvI.onRawSuccess(jSONObject2);
                            return;
                        }
                        return;
                    }
                    C545040LJb c545040LJb = this.LIZ;
                    if (str2 == null) {
                        str2 = "unknown";
                    }
                    c545040LJb.LIZIZ(str2);
                }
            });
        }
    }
}
