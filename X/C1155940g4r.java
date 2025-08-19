package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.lynx.BulletTaskTabFragment;
import com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatContainerIDManager;
import com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxTransparentActivity;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.route.TigerBlockRequestInterceptor;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g4r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155940g4r {
    public static InterfaceC1154250g28 LIZLLL() {
        if (!C0WDG.LIZ.LIZIZ) {
            LIZ();
        }
        if (LuckyCatConfigManager.getInstance().enableLuckyCatLynxTab()) {
            if (LuckyCatConfigManager.getInstance().enableBulletContainerForTab(LuckyCatConfigManager.getInstance().getLynxTabTaskUrl())) {
                return new BulletTaskTabFragment();
            }
            C1155150g3a c1155150g3a = new C1155150g3a();
            c1155150g3a.uV();
            return c1155150g3a;
        }
        C1154290g2C c1154290g2C = new C1154290g2C();
        c1154290g2C.uV();
        return c1154290g2C;
    }

    public static void LIZ() {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        C1154750g2w c1154750g2w = C0WDG.LIZ;
        if (c1154750g2w.LIZIZ) {
            C1160410gC4.LIZJ("LuckyCatManager", "has init, return");
            return;
        }
        synchronized (c1154750g2w) {
            try {
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.luckycat.LuckyCatInitializer");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.LuckyCatManager", "enssdin", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null) {
                return;
            }
            Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
            if (objNewInstance instanceof InterfaceC780430Ucg) {
                ((InterfaceC780430Ucg) objNewInstance).initSDK();
                C1160410gC4.LIZJ("LuckyCatManager", "init success");
                return;
            }
            throw new RuntimeException("com.bytedance.ug.sdk.luckycat.LuckyCatInitializer error");
        }
    }

    public static void LJIIIZ(boolean z) {
        if (!LuckyCatConfigManager.getInstance().isDisable()) {
            C1146860fqD.LIZ.LJ = z;
        }
    }

    public static String LIZIZ(String str) {
        InterfaceC1156210g5I geckoClient;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C1156280g5P c1156280g5P = C1156280g5P.b;
        String defaultGeckoKey = c1156280g5P.getDefaultGeckoKey();
        if (TextUtils.isEmpty(defaultGeckoKey) || (geckoClient = c1156280g5P.getGeckoClient(defaultGeckoKey)) == null) {
            return null;
        }
        return geckoClient.getGeckoOfflinePath(str);
    }

    public static List<Class<? extends XBridgeMethod>> LIZJ(boolean z) {
        List registeredXBridge = LuckyCatConfigManager.getInstance().getRegisteredXBridge(z);
        if (registeredXBridge == null) {
            registeredXBridge = new ArrayList();
        }
        List<Class<? extends XBridgeMethod>> xBridge = C1156000g4x.b.getXBridge();
        if (xBridge != null && xBridge.size() > 0) {
            registeredXBridge.addAll(xBridge);
        }
        return registeredXBridge;
    }

    public static boolean LJII(Context context, String str) {
        return C1155580g4H.LIZJ(context, str, null, new C1155520g4B(), null);
    }

    public static boolean LJFF(String str, String... strArr) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if (!"sslocal".equals(scheme)) {
            if (strArr == null) {
                return false;
            }
            for (String str2 : strArr) {
                if (str2 != null) {
                    if (!str2.equals(scheme)) {
                    }
                } else if (scheme != null) {
                }
            }
            return false;
        }
        if (!"polaris".equals(uri.getHost())) {
            return false;
        }
        return true;
    }

    public static void LJIIIIZZ(String str, JSONObject jSONObject) {
        InterfaceC1152050fya interfaceC1152050fya;
        InterfaceC1155450g44 luckyCatView;
        if (!LuckyCatConfigManager.getInstance().isDisable() && !TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get current visible container ");
            sb.append(LuckyCatContainerIDManager.LIZJ);
            StringBuilderCache.release(sb);
            String str2 = LuckyCatContainerIDManager.LIZJ;
            if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("containe id : ");
                Map<String, WeakReference<InterfaceC1152050fya>> map = LuckyCatContainerIDManager.LIZ;
                sb2.append(map.containsKey(str2));
                StringBuilderCache.release(sb2);
                Reference reference = (Reference) ((LinkedHashMap) map).get(str2);
                if (reference != null && (interfaceC1152050fya = (InterfaceC1152050fya) reference.get()) != null && (luckyCatView = interfaceC1152050fya.getLuckyCatView()) != null) {
                    luckyCatView.sendEvent(str, jSONObject);
                }
            }
            C1155410g40.b.sendEventToLynxView(str, jSONObject);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0271  */
    /* JADX WARN: Type inference failed for: r0v77, types: [X.0HR6] */
    /* JADX WARN: Type inference failed for: r7v4, types: [X.0g4t, java.util.TimerTask] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(final android.app.Application r10, X.C1158600g99 r11) {
        /*
            Method dump skipped, instructions count: 748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1155940g4r.LJ(android.app.Application, X.0g99):void");
    }

    public static boolean LJI(Context context, String str, JSONObject jSONObject) throws JSONException {
        TigerBlockRequestInterceptor tigerBlockRequestInterceptor = C1155580g4H.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open luckycat lynx page with initData url : ");
        sb.append(str);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("open luckycat lynx page with initData url : ");
        sb2.append(str);
        C1160410gC4.LIZJ("luckycat_lynx", StringBuilderCache.release(sb2));
        if (context != null && !TextUtils.isEmpty(str)) {
            C1155580g4H.LIZ(str);
            Intent intent = new Intent(context, (Class<?>) LuckyCatLynxTransparentActivity.class);
            intent.addFlags(268435456);
            intent.setData(Uri.parse(str));
            if (jSONObject != null) {
                intent.putExtra("luckycat_init_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            return true;
        }
        return false;
    }
}
