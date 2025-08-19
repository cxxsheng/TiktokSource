package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.feelgood.serviceimpl.FeelGoodServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0hEs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200590hEs extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "showFeelGood";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1200590hEs(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        FeelGoodServiceImpl.LIZIZ().LIZ();
        C1214360hb5 c1214360hb5 = C818840VxX.LIZ;
        c1214360hb5.LIZIZ = new C1214390hb8(params.optString("app_key"), params.optString("device_id"), params.optString("user_id"), params.optString("user_name"), String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode()));
        C1196760h8h c1196760h8h = new C1196760h8h(getContext(), params.optBoolean("need_loading"));
        String strOptString = params.optString("task_id");
        c1196760h8h.LIZJ = params.optDouble("timeout");
        if (!Intrinsics.areEqual(params.optString("bg_color"), "")) {
            c1196760h8h.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(params.optString("bg_color"));
        }
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() > 0) {
            c1196760h8h.LJFF = strOptString;
            C818840VxX.LIZ.LIZIZ(new InterfaceC1214530hbM() { // from class: X.0hEv
                @Override // X.InterfaceC1214530hbM
                public final void LIZ() {
                }

                @Override // X.InterfaceC1214530hbM
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1214530hbM
                public final void LIZJ() {
                }

                @Override // X.InterfaceC1214530hbM
                public final void LIZLLL(boolean z) {
                }

                @Override // X.InterfaceC1214530hbM
                public final void LJ(int i, String str) {
                }

                @Override // X.InterfaceC1214530hbM
                public final void LJFF(boolean z, C1214500hbJ c1214500hbJ, int i, String str) {
                    if (z) {
                        iReturn.onSuccess(GsonProtectorUtils.toJson(new Gson(), c1214500hbJ));
                    } else {
                        iReturn.onFailed(i, str);
                    }
                }
            }, c1196760h8h);
        } else {
            String strOptString2 = params.optString("event_id");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            c1214360hb5.LJ(strOptString2, c1196760h8h, new InterfaceC1214530hbM() { // from class: X.0hEr
                @Override // X.InterfaceC1214530hbM
                public final void LIZ() {
                }

                @Override // X.InterfaceC1214530hbM
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1214530hbM
                public final void LIZJ() {
                }

                @Override // X.InterfaceC1214530hbM
                public final void LIZLLL(boolean z) {
                }

                @Override // X.InterfaceC1214530hbM
                public final void LJ(int i, String str) {
                }

                @Override // X.InterfaceC1214530hbM
                public final void LJFF(boolean z, C1214500hbJ c1214500hbJ, int i, String str) {
                    if (z) {
                        iReturn.onSuccess(GsonProtectorUtils.toJson(new Gson(), c1214500hbJ));
                    } else {
                        iReturn.onFailed(i, str);
                    }
                }
            });
        }
    }
}
