package X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0fuY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1149550fuY extends AbstractC1149570fua implements StatefulMethod {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod
    public final <T> T provideContext(Class<T> clz) {
        ContextProviderFactory contextProviderFactory;
        T t2;
        Intrinsics.checkNotNullParameter(clz, "clz");
        XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
        if (contextProviderFactory2 != null && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) != null && (t2 = (T) contextProviderFactory.provideInstance(clz)) != null) {
            return t2;
        }
        XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
        if (contextProviderFactory3 == null) {
            return null;
        }
        return (T) contextProviderFactory3.provideInstance(clz);
    }

    public static boolean LIZ(Context context, String str) {
        String string;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (str == null || (string = StringsKt__StringsKt.trim((CharSequence) str).toString()) == null) {
                string = "";
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, string, 0) == null) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.bri.cam14", "isins3app", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("CampaignGetInstalledAppListMethod", "installed app error " + e + ", packageName: " + str);
            return false;
        }
    }
}
