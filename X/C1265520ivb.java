package X;

import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.ICommonParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0ivb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265520ivb extends C1265600ivj {
    public final ICommonParams LJ;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public final RunnableC1265920iwF LJIIJJI;
    public final C1265960iwJ LJFF = new C1265960iwJ();
    public final C1265960iwJ LJI = new C1265960iwJ();
    public final C1265960iwJ LJII = new C1265960iwJ();
    public int LJIIJ = 3;

    @Override // X.C1265510iva, com.bytedance.crash.monitor.EventMonitor
    public final String getAppId() {
        if (this.mAppId == null) {
            LJIIIIZZ();
        }
        return super.getAppId();
    }

    @Override // X.C1265510iva, com.bytedance.crash.monitor.EventMonitor
    public final String getChannel() {
        if (this.mChannel == null) {
            LJIIIIZZ();
        }
        return super.getChannel();
    }

    public final void LJFF() {
        try {
            String deviceId = this.LJ.getDeviceId();
            if (deviceId != null) {
                setDeviceId(deviceId);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.mon.InnerAppMonitor", "doUpdateDeviceId", "java/lang/Throwable", ProfileManager.VERSION);
            C1263980it7.LIZLLL(th);
        }
    }

    public final void LJI() {
        try {
            long userId = this.LJ.getUserId();
            if (userId != 0) {
                setUserId(userId);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.mon.InnerAppMonitor", "doUpdateUserId", "java/lang/Throwable", ProfileManager.VERSION);
            C1263980it7.LIZLLL(th);
        }
    }

    public final void LJIIIIZZ() {
        if (HandlerThreadC1252510iac.LJ() == ThreadMethodProxy.currentThread()) {
            LJ();
        } else {
            HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0iwq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJ();
                    C1265960iwJ c1265960iwJ = this.a.LJFF;
                    synchronized (c1265960iwJ) {
                        c1265960iwJ.notifyAll();
                    }
                }
            });
            this.LJFF.LIZ(200L);
        }
    }

    @Override // X.C1265510iva, com.bytedance.crash.monitor.EventMonitor
    public final long getManifestVersionCode() {
        if (this.mVersionName == null || this.mVersionCode == 0) {
            LJIIIIZZ();
        }
        return super.getManifestVersionCode();
    }

    @Override // X.C1265510iva, com.bytedance.crash.monitor.EventMonitor
    public final long getUpdateVersionCode() {
        if (this.mVersionName == null || this.mVersionCode == 0) {
            LJIIIIZZ();
        }
        return super.getUpdateVersionCode();
    }

    @Override // X.C1265510iva, com.bytedance.crash.monitor.EventMonitor
    public final C1266670ixS getVersion() {
        if (this.mVersionName == null || this.mVersionCode == 0) {
            LJIIIIZZ();
        }
        return super.getVersion();
    }

    @Override // X.C1265510iva, com.bytedance.crash.monitor.EventMonitor
    public final long getVersionCode() {
        if (this.mVersionName == null || this.mVersionCode == 0) {
            LJIIIIZZ();
        }
        return super.getVersionCode();
    }

    @Override // X.C1265510iva, com.bytedance.crash.monitor.EventMonitor
    public final String getVersionName() {
        if (this.mVersionName == null || this.mVersionCode == 0) {
            LJIIIIZZ();
        }
        return super.getVersionName();
    }

    @Override // X.C1265510iva, com.bytedance.crash.monitor.EventMonitor
    public final long getUserId() {
        if (this.mUserId == 0) {
            if (HandlerThreadC1252510iac.LJ() == ThreadMethodProxy.currentThread()) {
                LJI();
            } else {
                HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0iws
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJI();
                        C1265960iwJ c1265960iwJ = this.a.LJII;
                        synchronized (c1265960iwJ) {
                            c1265960iwJ.notifyAll();
                        }
                    }
                });
                this.LJII.LIZ(200L);
            }
        }
        return super.getUserId();
    }

    @Override // X.C1265600ivj, com.bytedance.crash.monitor.EventMonitor
    public final Map<String, Object> getCommParams() {
        ICommonParams iCommonParams = this.LJ;
        HashMap map = null;
        if (iCommonParams != null) {
            Map<String, Object> commonParams = iCommonParams.getCommonParams();
            if (commonParams != null) {
                map = new HashMap(commonParams);
                if (map.containsKey("version_name")) {
                    try {
                        if (!map.containsKey(Constants.EXTRA_KEY_APP_VERSION)) {
                            map.put(Constants.EXTRA_KEY_APP_VERSION, map.get("version_name"));
                            map.put("app_version_from_name", ProfileManager.VERSION);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.cr.mon.InnerAppMonitor", "getCommParams", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                map.remove("release_build");
            }
            String sessionId = this.LJ.getSessionId();
            long userId = this.LJ.getUserId();
            if (sessionId != null || userId > 0) {
                if (map == null) {
                    map = new HashMap();
                }
                if (sessionId != null) {
                    map.put("session_id", sessionId);
                }
                if (userId > 0) {
                    map.put("user_id", Long.valueOf(userId));
                }
            }
        }
        return map;
    }

    public final void LJ() {
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        Object objValueOf;
        Object obj;
        try {
            Map<String, Object> commonParams = this.LJ.getCommonParams();
            if (this.mAppId == null && (obj = commonParams.get("aid")) != null) {
                String strValueOf = String.valueOf(obj);
                this.mAppId = strValueOf;
                this.LIZ.LJII(strValueOf);
            }
            LIZLLL(commonParams);
            if (this.mChannel == null) {
                Object obj2 = commonParams.get("channel");
                if (obj2 instanceof String) {
                    setChannel((String) obj2);
                }
            }
            if (this.mVersionName == null || this.mVersionCode == 0 || this.LJIIIIZZ == null) {
                Object obj3 = commonParams.get(Constants.EXTRA_KEY_APP_VERSION);
                Object objValueOf2 = commonParams.get("version_code");
                Object obj4 = commonParams.get("version_name");
                if (obj4 instanceof String) {
                    this.LJIIIIZZ = (String) obj4;
                }
                String str = this.LJIIIIZZ;
                if (str != null) {
                    obj3 = str;
                }
                if (!(obj3 instanceof String)) {
                    return;
                }
                if (objValueOf2 != null) {
                    packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = null;
                } else {
                    packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(C1264990iuk.LJ().getPackageManager(), C1264990iuk.LJ().getPackageName(), 128);
                    objValueOf2 = Integer.valueOf(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode);
                }
                long jLJII = LJII(commonParams.get("manifest_version_code"));
                long jLJII2 = LJII(commonParams.get("update_version_code"));
                if (jLJII2 == 0) {
                    if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null) {
                        try {
                            packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(C1264990iuk.LJ().getPackageManager(), C1264990iuk.LJ().getPackageName(), 128);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.cr.mon.InnerAppMonitor", "doUpdateCommonParams", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                    Bundle bundle = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo.metaData;
                    if (bundle == null || (objValueOf = bundle.get("UPDATE_VERSION_CODE")) == null) {
                        objValueOf = Long.valueOf(LJII(commonParams.get("version_code")));
                    }
                    jLJII2 = LJII(objValueOf);
                }
                if ((objValueOf2 instanceof Long) || (objValueOf2 instanceof Integer) || (objValueOf2 instanceof String)) {
                    try {
                        long jLJII3 = LJII(objValueOf2);
                        if (jLJII <= 0) {
                            jLJII = jLJII3;
                        }
                        String str2 = (String) obj3;
                        this.mUpdateVersionCode = jLJII2;
                        this.mVersionCode = jLJII3;
                        this.mVersionName = str2;
                        this.mManifestVersionCode = jLJII;
                        this.LIZ.LJIIIIZZ(jLJII3, jLJII2, jLJII, str2);
                        C1264990iuk.LJI(jLJII3, jLJII2, jLJII, str2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.cr.mon.InnerAppMonitor", "doUpdateCommonParams", "java/lang/Throwable", ProfileManager.VERSION);
                        C1263980it7.LIZLLL(th2);
                    }
                }
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.cr.mon.InnerAppMonitor", "doUpdateCommonParams", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static long LJII(Object obj) {
        if (obj == null) {
            return 0L;
        }
        try {
            return Long.parseLong(String.valueOf(obj));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.mon.InnerAppMonitor", "palon", "java/lang/Exception", ProfileManager.VERSION);
            return 0L;
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0iwF, java.lang.Runnable] */
    public C1265520ivb(ICommonParams iCommonParams) {
        ?? r2 = new Runnable() { // from class: X.0iwF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                r1.LJIIJ--;
                if (this.a.mUserId == 0) {
                    this.a.LJI();
                }
                C1265520ivb c1265520ivb = this.a;
                if (c1265520ivb.LJIIJ > 0 && c1265520ivb.mUserId == 0) {
                    HandlerThreadC1252510iac.postDelayed(this.a.LJIIJJI, PageSessionHandleDelay.DEFAULT);
                }
            }
        };
        this.LJIIJJI = r2;
        this.LJ = iCommonParams;
        HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0iw7
            public CallbackRunnable _d_p;
            public int a;

            @Override // java.lang.Runnable
            public final void run() {
                long j;
                if (this.b.mDeviceId == null) {
                    this.b.LJFF();
                }
                if (this.b.mAppId == null || this.b.mChannel == null || this.b.mVersionName == null || this.b.mVersionCode == 0 || this.b.LJIIIIZZ == null) {
                    this.b.LJ();
                }
                if (this.b.mDeviceId != null && this.b.mAppId != null && this.b.mChannel != null) {
                    C1265520ivb c1265520ivb = this.b;
                    if (c1265520ivb.LJIIIIZZ != null && c1265520ivb.mVersionName != null && this.b.mVersionCode != 0) {
                        return;
                    }
                }
                int i = this.a + 1;
                this.a = i;
                if (i <= 120) {
                    if (i < 30) {
                        j = 2000;
                    } else if (i < 60) {
                        j = 5000;
                    } else {
                        j = 600000;
                    }
                    HandlerThreadC1252510iac.postDelayed(this, j);
                }
            }
        });
        HandlerThreadC1252510iac.postDelayed(r2, PageSessionHandleDelay.DEFAULT);
    }

    @Override // X.C1265510iva, com.bytedance.crash.monitor.EventMonitor
    public final String getDeviceId(String str) {
        if (TextUtils.isEmpty(this.mDeviceId)) {
            if (HandlerThreadC1252510iac.LJ() == ThreadMethodProxy.currentThread()) {
                LJFF();
            } else {
                HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0iwr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJFF();
                        C1265960iwJ c1265960iwJ = this.a.LJI;
                        synchronized (c1265960iwJ) {
                            c1265960iwJ.notifyAll();
                        }
                    }
                });
                this.LJI.LIZ(100L);
            }
        }
        return super.getDeviceId(str);
    }

    public final void LIZLLL(Map<String, Object> map) {
        Object obj;
        long jLongValue;
        try {
            if (this.LJIIIZ || (obj = map.get("app_start_time")) == null) {
                return;
            }
            long jLJII = LJII(obj);
            if (jLJII > 0) {
                this.LJIIIZ = true;
                Long lValueOf = Long.valueOf(jLJII);
                C1264990iuk c1264990iukLIZ = C1264990iuk.LIZ();
                if (lValueOf.longValue() < C1264990iuk.LIZ().LIZLLL) {
                    jLongValue = lValueOf.longValue();
                } else {
                    jLongValue = C1264990iuk.LIZ().LIZLLL;
                }
                c1264990iukLIZ.LIZLLL = jLongValue;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.mon.InnerAppMonitor", "doUpdateAppStartTime", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
