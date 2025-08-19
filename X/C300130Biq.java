package X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Biq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C300130Biq extends BaseStatefulMethod<C300150Bis, JSONObject> {
    public final List<String> a;
    public final Map<String, List<String>> b;
    public TokenCert c;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    public C300130Biq() {
        List<String> listEmptyList;
        if (Build.VERSION.SDK_INT < 29) {
            listEmptyList = CollectionsKt__CollectionsJVMKt.listOf("android.permission.WRITE_EXTERNAL_STORAGE");
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.a = listEmptyList;
        this.b = MapsKt__MapsKt.mapOf(TuplesKt.to("location", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})), TuplesKt.to("writeStorage", listEmptyList));
        this.c = TokenCert.Companion.with("bpea-live_authPermissionMethod_jsb_get_location_or_write_storage_permission");
    }

    public static JSONObject LJIIIIZZ(boolean z) {
        return new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("code", 1), TuplesKt.to("isAuthorization", Integer.valueOf(z ? 1 : 0))));
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C300150Bis c300150Bis, final CallContext context) {
        C300150Bis params = c300150Bis;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        final List<String> list = this.b.get(params.LIZJ());
        if (list != null) {
            String str = params.LIZ().get("method");
            String str2 = params.LIZ().get("value");
            String strLIZIZ = params.LIZIZ();
            if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
                this.c = TokenCert.Companion.with(strLIZIZ);
            }
            if (Intrinsics.areEqual(str, FetchV3Method.METHOD_GET)) {
                finishWithResult(LJIIIIZZ(C197309121o.LIZLLL(context.getContext(), list)));
                return;
            }
            if (Intrinsics.areEqual(str, "set")) {
                if (!Intrinsics.areEqual(str2, "open")) {
                    return;
                }
                TokenCert tokenCert = this.c;
                Context context2 = context.getContext();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                SettingKey<Boolean> settingKey = C0WW3.LIZ;
                new C21244117y8((Activity) context2).LIZ(new InterfaceC1774330wAG() { // from class: X.0Bir
                    @Override // X.InterfaceC1774330wAG
                    public final void LIZ(String... permissions) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        context.sendJsEvent("H5_authorizationChange", MapsKt__MapsKt.mapOf(TuplesKt.to("code", 1), TuplesKt.to("type", list.toString()), TuplesKt.to("isAuthorization", Boolean.FALSE)));
                        C300130Biq c300130Biq = this;
                        c300130Biq.getClass();
                        c300130Biq.finishWithResult(C300130Biq.LJIIIIZZ(false));
                    }

                    @Override // X.InterfaceC1774330wAG
                    public final void LIZJ(String... permissions) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        context.sendJsEvent("H5_authorizationChange", MapsKt__MapsKt.mapOf(TuplesKt.to("code", 1), TuplesKt.to("type", list.toString()), TuplesKt.to("isAuthorization", Boolean.TRUE)));
                        C300130Biq c300130Biq = this;
                        c300130Biq.getClass();
                        c300130Biq.finishWithResult(C300130Biq.LJIIIIZZ(true));
                    }
                }, tokenCert, list);
                return;
            }
            throw new IllegalArgumentException("Unsupported permission operation");
        }
        throw new IllegalArgumentException("Unsupported permission type");
    }
}
