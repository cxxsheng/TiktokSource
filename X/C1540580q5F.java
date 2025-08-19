package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.GlobalProxyLancet;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.language.RegionHelper;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0q5F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540580q5F {
    public C1554810qSC LIZ;
    public final String LIZIZ;
    public final C1540620q5J LIZJ;

    public final synchronized WebResourceResponse LIZIZ(String str) {
        WebResourceResponse webResourceResponseLIZ;
        webResourceResponseLIZ = null;
        try {
            C1554810qSC c1554810qSC = this.LIZ;
            if (c1554810qSC != null) {
                webResourceResponseLIZ = c1554810qSC.LIZ(null, str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.sd.we.ies9", "shointre", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
        return webResourceResponseLIZ;
    }

    public final void LIZ(List list) {
        String strLIZIZ = RegionHelper.LIZIZ();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        C1540570q5E c1540570q5E = new C1540570q5E(appContextManager.getApplicationContext());
        c1540570q5E.LIZIZ = this.LIZIZ;
        c1540570q5E.LJI = list;
        C1532150pre.LJ.getClass();
        String str = C1532120prb.LIZ;
        c1540570q5E.LJIIIZ = "gecko.zijieapi.com";
        c1540570q5E.LJ = this.LIZJ;
        c1540570q5E.LJFF = GeckoUtils.isNeedServerMonitor();
        c1540570q5E.LJII = Arrays.asList(Uri.fromFile(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(appContextManager.getApplicationContext()), "offlineX")));
        c1540570q5E.LJIIIIZZ = AppLog.getServerDeviceId();
        c1540570q5E.LIZJ = appContextManager.getBussinessVersionName();
        if (TextUtils.isEmpty(strLIZIZ)) {
            strLIZIZ = "unknow";
        }
        c1540570q5E.LJIIJ = strLIZIZ;
        this.LIZ = new C1554810qSC(new C1540590q5G(c1540570q5E));
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0q5I, X.0q5J] */
    public C1540580q5F(String str) {
        ?? r3 = new AbstractC1540630q5K() { // from class: X.0q5J
            @Override // X.AbstractC1540630q5K
            public final void LIZ(String str2, JSONObject jSONObject, JSONObject jSONObject2, Boolean bool) {
                C1GXQ c1gxq = new C1GXQ("geckosdk_resource_load_event");
                c1gxq.LIZIZ = null;
                c1gxq.LIZ = "";
                c1gxq.LIZLLL = jSONObject;
                c1gxq.LJ = jSONObject2;
                c1gxq.LJFF = null;
                c1gxq.LJII = null;
                c1gxq.LJIIIZ = bool.booleanValue();
                c1gxq.LJIIIIZZ = str2;
                HybridMonitor.getInstance().customReport(c1gxq.LIZ());
            }
        };
        this.LIZJ = r3;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        String bussinessVersionName = appContextManager.getBussinessVersionName();
        String serverDeviceId = AppLog.getServerDeviceId();
        if (!TextUtils.isEmpty(str)) {
            String strLIZIZ = RegionHelper.LIZIZ();
            String strSubstring = str.substring(str.lastIndexOf("/") + 1);
            this.LIZIZ = strSubstring;
            C1540570q5E c1540570q5E = new C1540570q5E(applicationContext);
            c1540570q5E.LIZIZ = strSubstring;
            c1540570q5E.LJI = new ArrayList();
            c1540570q5E.LJIIJJI = appContextManager.getAppId();
            c1540570q5E.LJIIIIZZ = serverDeviceId;
            c1540570q5E.LIZJ = bussinessVersionName;
            c1540570q5E.LJIIJ = TextUtils.isEmpty(strLIZIZ) ? "unknow" : strLIZIZ;
            C1532150pre.LJ.getClass();
            String str2 = C1532120prb.LIZ;
            c1540570q5E.LJIIIZ = "gecko.zijieapi.com";
            c1540570q5E.LJ = r3;
            c1540570q5E.LJFF = GeckoUtils.isNeedServerMonitor();
            c1540570q5E.LJII = Arrays.asList(Uri.fromFile(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(appContextManager.getApplicationContext()), "offlineX")));
            this.LIZ = new C1554810qSC(new C1540590q5G(c1540570q5E));
        }
    }
}
