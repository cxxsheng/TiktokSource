package X;

import Y.ACallableS226S0000000_44;
import Y.AContinuationS98S1100000_44;
import android.content.Context;
import android.content.SharedPreferences;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.sandbox.data.DevelopApp;
import com.tt.miniapp.debug.DebugSettingHelper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;

/* renamed from: X.19Mw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21569919Mw {
    public static volatile C21569919Mw LJFF;
    public C12Z4 LIZ;
    public List<String> LIZIZ;
    public volatile boolean LIZJ;
    public final ConcurrentHashMap<String, C1831060xdl> LIZLLL = new ConcurrentHashMap<>();
    public final ConcurrentLinkedQueue<C15M0> LJ = new ConcurrentLinkedQueue<>();

    public static String LJI() {
        return AccountProxyService.userService().getCurUserId();
    }

    public static C21569919Mw LJ() {
        if (LJFF == null) {
            synchronized (C21569919Mw.class) {
                if (LJFF == null) {
                    LJFF = new C21569919Mw();
                }
            }
        }
        return LJFF;
    }

    public static String LJFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJI());
        sb.append("_sp_develop_mode");
        return StringBuilderCache.release(sb);
    }

    public final List<DevelopApp> LIZLLL() {
        C1831060xdl c1831060xdl = this.LIZLLL.get(LJI());
        if (c1831060xdl != null) {
            return c1831060xdl.LIZIZ();
        }
        return new ArrayList();
    }

    public static boolean LJIIIZ() {
        if (!LJII(ApplicationHolder.getApplication())) {
            return false;
        }
        if (!BdpAppKVUtil.getInstance().getProcessSafeSp(ApplicationHolder.getApplication(), LJFF()).getBoolean("isDevelopMode", false)) {
            return false;
        }
        return true;
    }

    public final List<DevelopApp> LIZJ() {
        if (this.LIZJ) {
            C1831060xdl c1831060xdl = this.LIZLLL.get(LJI());
            if (c1831060xdl != null) {
                return c1831060xdl.LIZJ;
            }
            return new ArrayList();
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final ArrayList arrayList = new ArrayList();
        LJIILIIL("get bind develop app list before init", new C15M0() { // from class: X.15tX
            @Override // X.C15M0
            public final void onFail(int i, String str) {
                countDownLatch.countDown();
            }

            @Override // X.C15M0
            public final void LIZ(List<DevelopApp> list, boolean z) {
                arrayList.addAll(list);
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
            return arrayList;
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.san.dev8", "getBindDevelopAppList", "java/lang/InterruptedException", ProfileManager.VERSION);
            ALog.e("DevelopManager", e);
            return arrayList;
        }
    }

    public static boolean LJII(Context context) {
        try {
            return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null), "develop.flag").exists();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.san.dev8", "hadev2mod1fimar", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static boolean LJIIIIZZ(Context context) {
        if (!LJII(context)) {
            ALog.d("DevelopManager", "not has develop file mark");
            return false;
        }
        return BdpAppKVUtil.getInstance().getProcessSafeSp(context, LJFF()).contains("isDevelopMode");
    }

    public static void LJIIJ(Context context) {
        try {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null), "develop.flag");
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.san.dev8", "makdev2mod1fimar", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.san.dev8", "makdev2mod1fimar", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public final void LJIILJJIL(Context context) {
        ALog.i("DevelopManager", "try enter sandbox net mode");
        if (this.LIZ == null) {
            this.LIZ = new C12Z4(this, context);
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(RetrofitUtils.class.getDeclaredMethod("addInterceptor", Interceptor.class), null, new Object[]{this.LIZ});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.san.dev8", "trensannet1mod1", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("DevelopManager", e);
        }
    }

    public final void LIZ(Context context) {
        ALog.i("DevelopManager", "autoQuitDevelopMode");
        this.LIZLLL.remove(LJI());
        BdpAppKVUtil.getInstance().getProcessSafeSp(context, LJFF()).edit().remove("isDevelopMode").apply();
        BdpAppKVUtil.getInstance().getProcessSafeSp(context, LJFF()).edit().remove("restartAfterBindingSandbox").apply();
        DebugSettingHelper.geDebugConsoleSp(context).edit().clear().apply();
        DebugSettingHelper.getSpecificVersionSp(ApplicationHolder.getApplication()).edit().clear().apply();
    }

    public final void LIZIZ(Context context, boolean z) {
        if (!LJIIIZ()) {
            ALog.i("DevelopManager", "not in develop mode yet,do nothing");
        } else {
            ALog.i("DevelopManager", "exitDevelopMode");
            LJIIL(context, false, true, z);
        }
    }

    public final void LJIILIIL(String str, C15M0 c15m0) {
        if (this.LJ.isEmpty()) {
            this.LJ.add(c15m0);
            Task.callInBackground(new ACallableS226S0000000_44(2)).continueWith(new AContinuationS98S1100000_44(this, str, 1));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("already request app list, request from:");
        sb.append(str);
        sb.append(", wait for previous result, current listener size = ");
        sb.append(this.LJ.size());
        ALog.i("DevelopManager", StringBuilderCache.release(sb));
        this.LJ.add(c15m0);
    }

    public static void LJIIJJI(Context context, String str, boolean z, boolean z2) {
        SharedPreferences sharedPreferencesGeDebugConsoleSp = DebugSettingHelper.geDebugConsoleSp(context);
        if (!z2 && sharedPreferencesGeDebugConsoleSp.contains(str)) {
            return;
        }
        sharedPreferencesGeDebugConsoleSp.edit().putBoolean(str, z).apply();
    }

    public final void LJIIL(Context context, boolean z, boolean z2, boolean z3) {
        SharedPreferences processSafeSp = BdpAppKVUtil.getInstance().getProcessSafeSp(context, LJFF());
        if (!z2 && processSafeSp.contains("isDevelopMode")) {
            return;
        }
        processSafeSp.edit().putBoolean("isDevelopMode", z).apply();
        int size = LIZJ().size();
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("_param_for_special", "micro_app");
        jSONObject.putOpt("mp_id_cnt", Integer.valueOf(size));
        jSONObject.putOpt("is_develop_mode", Integer.valueOf(z ? 1 : 0));
        jSONObject.putOpt("is_user_switch", Integer.valueOf(z3 ? 1 : 0));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_developer_mode_switch", jSONObject, "com.ss.android.ugc.aweme.sandbox.event.DevelopModeEventReporter", "com.ss.android.ugc.aweme.sandbox.event.DevelopModeEventReporter", "mpDevelopModeSwitch", "(IZZ)V", ProfileManager.VERSION);
    }
}
