package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0pre, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532150pre implements InterfaceC1532160prf {
    public static final C1532150pre LJ = new C1532150pre();
    public static final boolean LJFF = true;
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public final File LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext());

    public final String LJFF() {
        return LJI().getPath();
    }

    public final File LJI() {
        File file = new File(this.LIZLLL, "offlineX");
        FileHelper.LIZLLL(file);
        return file;
    }

    public static boolean LJII() {
        if (!"local_test".equals(GeckoUtils.getGeckoXDeployment()) && !"boe".equals(GeckoUtils.getGeckoXDeployment())) {
            return false;
        }
        return true;
    }

    public final String LIZLLL() {
        File file = new File(LJFF(), LIZ());
        FileHelper.LIZLLL(file);
        return file.getPath();
    }

    public final String LIZ() {
        String str;
        if (TextUtils.isEmpty(this.LIZ)) {
            if (LJII()) {
                String str2 = C1532120prb.LIZ;
                if (((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).enableBoe() && "boe".equals(GeckoUtils.getGeckoXDeployment())) {
                    str = C1532120prb.LIZJ;
                } else {
                    str = C1532120prb.LIZIZ;
                }
            } else {
                str = C1532120prb.LIZ;
            }
            this.LIZ = str;
        }
        return this.LIZ;
    }

    public final String LIZIZ() {
        String str;
        if (TextUtils.isEmpty(this.LIZIZ)) {
            if (LJII()) {
                String str2 = C1532120prb.LIZ;
                if (((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).enableBoe() && "boe".equals(GeckoUtils.getGeckoXDeployment())) {
                    str = "68f927652a5370ec9f4ae1dbaf56fd85";
                } else {
                    str = "36723dc3e85a23e701d1697d57de07ed";
                }
            } else {
                String str3 = C1532120prb.LIZ;
                str = "5fb33cde3ebff01c8433ddc22aac0816";
            }
            this.LIZIZ = str;
        }
        return this.LIZIZ;
    }

    public static List LIZJ() {
        if (C1532120prb.LIZLLL == null) {
            C1532120prb.LIZLLL = new ArrayList();
            List<String> listLIZ = C0IJF.LJIIL().LIZ(AppContextManager.INSTANCE.getApplicationContext(), String.class);
            try {
                if (!CollectionUtils.isEmpty(listLIZ)) {
                    for (String str : listLIZ) {
                        ((ArrayList) C1532120prb.LIZLLL).add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str));
                    }
                    return C1532120prb.LIZLLL;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.web50", "offhospre12", "java/lang/Exception", ProfileManager.VERSION);
                ALog.d("OFFLINE PREFIX EXCEPTION", e.getMessage());
            }
            return C1532120prb.LIZ();
        }
        return C1532120prb.LIZLLL;
    }

    public final String LJ(String str) {
        if (str == null) {
            EnsureManager.ensureNotReachHere("WebOfflineConfig geckoAccessKey is null");
            str = "";
        }
        File file = new File(LJFF(), str);
        FileHelper.LIZLLL(file);
        return file.getPath();
    }
}
