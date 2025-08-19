package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.commercialize.ab.AdOpenBrowserJsbWhiteListSettings;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qKX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1550060qKX extends AbstractC1506330pC0 {
    public final String a;
    public IBridgeMethod.Access b;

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
    public C1550060qKX(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "openBrowser";
        this.b = IBridgeMethod.Access.PROTECT;
    }

    public final void LIZJ(JSONObject jSONObject) throws JSONException {
        String string = JSONObjectProtectorUtils.getString(jSONObject, "url");
        Context context = getContext();
        if (context != null && jSONObject.optBoolean("use_external_browser", false)) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(string));
            intent.addFlags(268435456);
            intent.addCategory("android.intent.category.BROWSABLE");
            ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
            if (resolveInfoResolveActivity != null) {
                ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
                intent.setClassName(activityInfo.packageName, activityInfo.name);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                return;
            }
        }
        jSONObject.put("type", "webview");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("url", string);
        jSONObject.put("args", jSONObject2);
        C815780Vsb.LIZIZ(context, jSONObject);
    }

    public static String LIZIZ(String str) {
        String str2;
        Iterator it = ((List) AdOpenBrowserJsbWhiteListSettings.LIZIZ.getValue()).iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, (String) it.next(), false, 2, null)) {
                Map<String, Float> map = CommonAdUtilsKt.LIZ;
                if (str.length() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('&');
                    sb.append("from_open_browser_jsb");
                    sb.append('=');
                    if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) StringBuilderCache.release(sb), false, 2, (Object) null)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append('?');
                        sb2.append("from_open_browser_jsb");
                        sb2.append('=');
                        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) StringBuilderCache.release(sb2), false, 2, (Object) null)) {
                            if (StringsKt__StringsKt.contains$default((CharSequence) str, '?', false, 2, (Object) null)) {
                                str2 = "&";
                            } else {
                                str2 = "?";
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(str);
                            sb3.append(str2);
                            sb3.append("from_open_browser_jsb");
                            sb3.append('=');
                            sb3.append(ProfileManager.VERSION);
                            return StringBuilderCache.release(sb3);
                        }
                        return str;
                    }
                    return str;
                }
                return str;
            }
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ff  */
    @Override // X.AbstractC1506330pC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r18, X.InterfaceC537170KvI r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1550060qKX.handle(org.json.JSONObject, X.0KvI):void");
    }
}
