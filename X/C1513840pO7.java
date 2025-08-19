package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;

/* renamed from: X.0pO7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513840pO7 extends AbstractC1513880pOB {
    public final String b = "isAppInstall";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        String strOptString = XCollectionsKt.optString(xReadableMap, "packageName", "");
        Context context = (Context) provideContext(Context.class);
        if (context != null) {
            try {
                if (!StringUtils.isEmpty(strOptString)) {
                    try {
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), strOptString, 16384) != null) {
                            XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
                            return;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ad.rif.br.v1.IsAppInstallMethod$Companion", "isappins2", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.ad.rif.br.v1.IsAppInstallMethod$Companion", "isappins2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            XCoreBridgeMethod.onFailure$default(this, callback, 0, "not installed", null, 8, null);
            return;
        }
        XCoreBridgeMethod.onFailure$default(this, callback, 0, "context missing", null, 8, null);
    }
}
