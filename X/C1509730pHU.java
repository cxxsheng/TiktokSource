package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IHostRouterDepend;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0pHU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1509730pHU extends AbstractC1513890pOC {
    public final String b = "openAdLandPageLinks";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        String strOptString = XCollectionsKt.optString(xReadableMap, "url", "");
        if (!C1509720pHT.LIZIZ(strOptString)) {
            XCoreBridgeMethod.onFailure$default(this, callback, -3, "invalid schema format", null, 8, null);
            return;
        }
        if (C1509720pHT.LIZ(strOptString)) {
            if (provideContext(Context.class) != null) {
                C1509720pHT.LIZ(strOptString);
            }
        } else {
            if (StringsKt__StringsKt.contains((CharSequence) strOptString, (CharSequence) "__back_url__", true)) {
                String strOptString2 = XCollectionsKt.optString(xReadableMap, "__back_url__", "");
                if (strOptString2.length() > 0) {
                    strOptString = StringsKt__StringsJVMKt.replace(strOptString, "__back_url__", strOptString2, true);
                }
            }
            Context context = (Context) provideContext(Context.class);
            if (context != null && C1509720pHT.LIZIZ(strOptString)) {
                IHostRouterDepend iHostRouterDepend = C1544500qBZ.LJII;
                if (iHostRouterDepend == null || !iHostRouterDepend.isHostScheme(strOptString) || !iHostRouterDepend.openHostScheme(strOptString)) {
                    Intent intent = new Intent();
                    intent.setData(Uri.parse(strOptString));
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ad.rif.ut.SchemaUtilKt", "opsc", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
                return;
            }
        }
        XCoreBridgeMethod.onFailure$default(this, callback, 0, null, null, 12, null);
    }
}
