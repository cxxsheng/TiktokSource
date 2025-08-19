package X;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.api.lynx.ILuckyCatLynxApi;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0g42, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155430g42 implements ILuckyCatLynxApi {
    public static ILuckyCatLynxApi LIZ;
    public static final C1155430g42 LIZIZ = new C1155430g42();

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.ILuckyCatLynxApi
    public final void initLuckyCatLynxServices() {
        ILuckyCatLynxApi iLuckyCatLynxApiLIZ = LIZ();
        if (iLuckyCatLynxApiLIZ != null) {
            iLuckyCatLynxApiLIZ.initLuckyCatLynxServices();
        }
    }

    public static ILuckyCatLynxApi LIZ() {
        Object objNewInstance;
        ILuckyCatLynxApi iLuckyCatLynxApi = LIZ;
        if (iLuckyCatLynxApi != null) {
            return iLuckyCatLynxApi;
        }
        ILuckyCatLynxApi iLuckyCatLynxApi2 = null;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.luckycat.lynx.LuckyCatLynxImpl");
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
            } else {
                objNewInstance = null;
            }
            if (!(objNewInstance instanceof ILuckyCatLynxApi)) {
                objNewInstance = null;
            }
            iLuckyCatLynxApi2 = (ILuckyCatLynxApi) objNewInstance;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ly.LuckyCatLynxProxy", "getImpl", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
        }
        LIZ = iLuckyCatLynxApi2;
        return iLuckyCatLynxApi2;
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.ILuckyCatLynxApi
    public final void onAppSettingsUpdate(JSONObject jSONObject) {
        ILuckyCatLynxApi iLuckyCatLynxApiLIZ = LIZ();
        if (iLuckyCatLynxApiLIZ != null) {
            iLuckyCatLynxApiLIZ.onAppSettingsUpdate(jSONObject);
        }
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.ILuckyCatLynxApi
    public final Map<? extends String, Object> generateLynxGlobalProperties(Context context) {
        Map<? extends String, Object> mapGenerateLynxGlobalProperties;
        ILuckyCatLynxApi iLuckyCatLynxApiLIZ = LIZ();
        if (iLuckyCatLynxApiLIZ != null && (mapGenerateLynxGlobalProperties = iLuckyCatLynxApiLIZ.generateLynxGlobalProperties(context)) != null) {
            return mapGenerateLynxGlobalProperties;
        }
        return new LinkedHashMap();
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.ILuckyCatLynxApi
    public final InterfaceC1155450g44 getLynxView(Activity activity, InterfaceC1152050fya interfaceC1152050fya, InterfaceC1525420pgn interfaceC1525420pgn, InterfaceC1156830g6I interfaceC1156830g6I, C1157710g7i c1157710g7i, String str, boolean z) {
        ILuckyCatLynxApi iLuckyCatLynxApiLIZ = LIZ();
        if (iLuckyCatLynxApiLIZ != null) {
            return iLuckyCatLynxApiLIZ.getLynxView(activity, interfaceC1152050fya, interfaceC1525420pgn, interfaceC1156830g6I, c1157710g7i, str, z);
        }
        return null;
    }
}
