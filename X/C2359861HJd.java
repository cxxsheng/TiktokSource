package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.miniapp.entrance.BizType;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginSelector;
import com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.view.BdpTransferActivity;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.view.e;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils.m;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.RouterService_extension;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.1HJd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2359861HJd {
    public static final ArrayList<InterfaceC290330BJk> LIZ;

    static {
        ArrayList<InterfaceC290330BJk> arrayList = new ArrayList<>();
        LIZ = arrayList;
        arrayList.add(new InterfaceC290330BJk() { // from class: X.1CFN
            @Override // X.InterfaceC290330BJk
            public final boolean match(String schema) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                String host = Uri.parse(schema).getHost();
                if (host == null) {
                    host = "";
                }
                if (!Intrinsics.areEqual(host, "lynxview_popup") && (!Intrinsics.areEqual(host, "webview_popup") || !StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "miniapp_open_webview_popup=1", false, 2, (Object) null))) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC290330BJk
            public final void LIZIZ(Activity activity, String str, String str2, Function2 function2, JSONObject jSONObject) {
                C290320BJj.LIZ(this, activity, str, str2, function2, jSONObject);
            }

            @Override // X.InterfaceC290330BJk
            public final boolean LIZ(Activity activity, String schema, String str, boolean z, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intent intent = new Intent();
                intent.putExtra("schema", schema);
                BdpTransferActivity.W3(activity, intent, 2, new e());
                return true;
            }
        });
        arrayList.add(new C21689219nj());
        arrayList.add(new C290310BJi());
        arrayList.add(new InterfaceC290330BJk() { // from class: X.0kFk
            public final Set<String> LIZ = SetsKt__SetsKt.mutableSetOf("cjpay");

            @Override // X.InterfaceC290330BJk
            public final boolean match(String schema) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                return true;
            }

            @Override // X.InterfaceC290330BJk
            public final void LIZIZ(Activity activity, String str, String str2, Function2 function2, JSONObject jSONObject) {
                C290320BJj.LIZ(this, activity, str, str2, function2, jSONObject);
            }

            @Override // X.InterfaceC290330BJk
            public final boolean LIZ(Activity activity, String schema, String str, boolean z, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(schema, "schema");
                String host = Uri.parse(schema).getHost();
                if (host == null) {
                    host = "";
                }
                Object[] objArr = (Object[]) SettingsManager.getInstance().getValueSafely("bdp_openSchema_replace_scheme_blacklist", String[].class, null);
                if (objArr != null) {
                    CollectionsKt__MutableCollectionsKt.addAll(this.LIZ, objArr);
                }
                boolean z2 = false;
                for (String str2 : this.LIZ) {
                    if (!TextUtils.isEmpty(host) && StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) str2, false, 2, (Object) null)) {
                        z2 = true;
                    }
                }
                if (z2) {
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, schema);
                    Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
                    RouterService_extension.open(smartRouteBuildRoute, new OfgAppIdToken(ClientKey.MicroApp, str));
                    return true;
                }
                SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(activity, StringsKt__StringsJVMKt.replace$default(schema, "sslocal", "aweme", false, 4, (Object) null));
                Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute2, "buildRoute(...)");
                RouterService_extension.open(smartRouteBuildRoute2, new OfgAppIdToken(ClientKey.MicroApp, str));
                return true;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ExtraParams LIZJ(ExtraParams extraParams) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = extraParams;
        }
        return (ExtraParams) callScope.getCallResult().value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZLLL(String str) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = str;
        }
        return (String) callScope.getCallResult().value;
    }

    public static boolean LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            BdpLogger.e("RouterHelper", "interceptGameSchema: pass, empty schema");
            return false;
        }
        SchemaInfo schemaInfoBuild = SchemaInfo.Companion.parse(str);
        if (schemaInfoBuild == null && (schemaInfoBuild = new SchemaInfo.Builder(str).build()) == null) {
            BdpLogger.e("RouterHelper", "interceptGameSchema: pass, null schemaInfo");
            return false;
        }
        if (schemaInfoBuild.isGame()) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interceptGameSchema: pass, not helium or uc game ");
        sb.append(schemaInfoBuild.getTechType());
        BdpLogger.i("RouterHelper", StringBuilderCache.release(sb));
        return false;
    }

    public static boolean LIZIZ(Activity activity, String schema, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (TextUtils.isEmpty(schema)) {
            BdpLogger.e("RouterHelper", "interceptGameSchema: pass, empty schema");
        } else {
            SchemaInfo schemaInfoBuild = SchemaInfo.Companion.parse(schema);
            if (schemaInfoBuild == null && (schemaInfoBuild = new SchemaInfo.Builder(schema).build()) == null) {
                BdpLogger.e("RouterHelper", "interceptGameSchema: pass, null schemaInfo");
            } else if (!schemaInfoBuild.isGame()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("interceptGameSchema: pass, not mini game ");
                sb.append(schemaInfoBuild.getTechType());
                BdpLogger.i("RouterHelper", StringBuilderCache.release(sb));
            } else if (!MiniGameServiceProxy.inst().getService().checkMiniAppEnable(activity)) {
                MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
                BizType bizType = BizType.MINI_GAME;
                miniAppPluginSelector.getClass();
                m.LIZ(MiniAppPluginSelector.LIZ(bizType).LIZJ(), false, new PluginInstallCallback() { // from class: X.1HJf
                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback
                    public final void onSuccess(String str2, boolean z) {
                        BdpLogger.e("RouterHelper", "load minigame plugin succeed.");
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback
                    public final void onCancel(String str2, boolean z, int i) {
                        BdpLogger.e("RouterHelper", "load minigame plugin canceled.");
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback
                    public final void onFailed(String str2, boolean z, int i) {
                        BdpLogger.e("RouterHelper", "load minigame plugin failed.");
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback
                    public final void onFailedWithMessage(String str2, boolean z, int i, Throwable th) {
                        BdpLogger.e("RouterHelper", "load minigame plugin failed.");
                    }
                });
                BdpLogger.i("RouterHelper", "interceptGameSchema: pass, game plugin not installed");
            } else {
                MiniGameServiceProxy.inst().getService().openMiniApp(activity, schema, (ExtraParams) null);
                BdpLogger.i("RouterHelper", "interceptGameSchema: intercepted to game plugin");
                return true;
            }
        }
        if (TextUtils.isEmpty(schema)) {
            return false;
        }
        try {
            Iterator<InterfaceC290330BJk> it = LIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                InterfaceC290330BJk next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                InterfaceC290330BJk interfaceC290330BJk = next;
                if (interfaceC290330BJk.match(schema)) {
                    return interfaceC290330BJk.LIZ(activity, schema, str, true, null);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.ro.RouterHelper", "opsc", "java/lang/Exception", ProfileManager.VERSION);
        }
        return false;
    }
}
