package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I92, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0I92 implements C0I95 {
    public static C0I94 LJIJI;
    public static volatile C0I96 LJIJJ;
    public static volatile long LJJII;
    public static C0I95 LJJIII;
    public volatile boolean LIZIZ;
    public int LIZJ;
    public volatile int LIZLLL;
    public final InterfaceC465730I8a LJ;
    public final Context LJFF;
    public final SharedPreferences LJI;
    public JSONObject LJII;
    public String LJIIJ;
    public String LJIIJJI;
    public C466220I9x LJIIL;
    public volatile InterfaceC466570IBg LJIILIIL;
    public C0H01 LJIILJJIL;
    public final boolean LJIILL;
    public final C0I93 LJIILLIIL;
    public C0I8Y LJIIZILJ;
    public static final Object LJIJ = new Object();
    public static final Bundle LJIJJLI = new Bundle();
    public static volatile boolean LJIL = false;
    public static volatile boolean LJJ = false;
    public static volatile boolean LJJI = false;
    public static long LJJIFFI = 0;
    public static final JSONObject LJJIIJ = new JSONObject();
    public static final List<DeviceRegisterManager.OnDeviceConfigUpdateListener> LJJIIJZLJL = Collections.synchronizedList(new ArrayList());
    public static final ThreadLocal<Boolean> LJJIIZ = new ThreadLocal<>();
    public static boolean LJJIIZI = false;
    public final Object LIZ = new Object();
    public long LJIIIIZZ = 0;
    public long LJIIIZ = 0;

    public static long LIZIZ(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101325, packageInfo)) {
            return packageInfo.firstInstallTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101325, packageInfo, objArr)) {
            return packageInfo.firstInstallTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(1903545475);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.firstInstallTime;
        heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    public final void LJIIIIZZ() {
        synchronized (this.LIZ) {
            this.LIZ.notifyAll();
        }
    }

    public static void LJIIJ() {
        Object obj = LJIJ;
        synchronized (obj) {
            LJJ = false;
            try {
                LJIL = true;
                obj.notifyAll();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dev4.co.RegisterServiceController", "updateWaitDeviceIdLockStatus", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        LJJIIZ.remove();
    }

    public final String LIZJ() {
        C0I93 c0i93 = this.LJIILLIIL;
        if (!TextUtils.isEmpty(c0i93.LIZJ)) {
            return c0i93.LIZJ;
        }
        C21655719iK.LIZ("[egdi] get egdi from sp.");
        String string = c0i93.LIZLLL.getString("klink_egdi", "");
        c0i93.LIZJ = string;
        boolean zIsEmpty = TextUtils.isEmpty(string);
        C466420IAr.LIZ().LIZLLL.LIZJ = !zIsEmpty;
        if (zIsEmpty) {
            C466420IAr.LIZ().LIZLLL.LJII = "sp has no egdi";
        }
        return c0i93.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0I8Y] */
    public final void LJI() {
        if (this.LJIILJJIL == null) {
            this.LJIILJJIL = new C0H01(this.LJFF);
        }
        this.LJIIZILJ = new C0H00() { // from class: X.0I8Y
            @Override // X.C0H00
            public final void LIZ() {
                C21655719iK.LIZ("Retry#监听网络请求，重新发起请求");
                if (TextUtils.isEmpty(((C0I8V) this.LIZ.LJ).LIZJ())) {
                    this.LIZ.LJIIIIZZ();
                }
            }
        };
        C21655719iK.LIZ("Retry#失败3次后监听网络请求");
        C0H01 c0h01 = this.LJIILJJIL;
        C0I8Y c0i8y = this.LJIIZILJ;
        synchronized (c0h01) {
            c0h01.LIZ.add(new WeakReference<>(c0i8y));
            c0h01.LIZ();
        }
    }

    public final JSONArray LIZLLL() throws JSONException {
        boolean z;
        this.LJ.getClass();
        if (!DeviceRegisterManager.isIsEnableIpv6()) {
            return new JSONArray();
        }
        JSONArray jSONArray = new JSONArray();
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.ut.har4", "getIPV6Address", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (C453330HjM.LIZLLL() == null) {
            return new JSONArray();
        }
        Iterator it = Collections.list(C453330HjM.LIZLLL()).iterator();
        while (it.hasNext()) {
            NetworkInterface networkInterface = (NetworkInterface) it.next();
            String name = networkInterface.getName();
            if ("dummy0".equals(name) || "wlan0".equals(name)) {
                Iterator it2 = Collections.list(C453330HjM.LIZJ(networkInterface)).iterator();
                while (it2.hasNext()) {
                    String strLIZIZ = C453330HjM.LIZIZ((InetAddress) it2.next());
                    if (!TextUtils.isEmpty(strLIZIZ)) {
                        if (strLIZIZ.indexOf(58) < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            int iIndexOf = strLIZIZ.indexOf(37);
                            if ("dummy0".equals(name)) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("type", "client_tun");
                                if (iIndexOf >= 0) {
                                    strLIZIZ = strLIZIZ.substring(0, iIndexOf);
                                }
                                jSONObject.put("value", strLIZIZ.toUpperCase());
                                jSONArray.put(jSONObject);
                            } else if ("wlan0".equals(name) || "fe80".equalsIgnoreCase(strLIZIZ.split("::")[0])) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("type", "client_anpi");
                                if (iIndexOf >= 0) {
                                    strLIZIZ = strLIZIZ.substring(0, iIndexOf);
                                }
                                jSONObject2.put("value", strLIZIZ.toUpperCase());
                                jSONArray.put(jSONObject2);
                            }
                        }
                    }
                }
            }
        }
        return jSONArray;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004c A[Catch: Exception -> 0x00a9, TryCatch #1 {Exception -> 0x00a9, blocks: (B:16:0x003e, B:18:0x0046, B:20:0x004c, B:22:0x0061, B:24:0x007b, B:25:0x0080, B:27:0x0087, B:29:0x008e, B:30:0x0096, B:31:0x009d), top: B:44:0x003e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJ() {
        /*
            r11 = this;
            boolean r0 = r11.LIZIZ
            if (r0 == 0) goto L7
            java.lang.String r0 = ""
            return r0
        L7:
            X.0I8a r4 = r11.LJ
            X.0I8V r4 = (X.C0I8V) r4
            r4.getClass()
            java.lang.String r7 = "openudid"
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r0 = X.C0I8V.LJI
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r0)
            if (r0 != 0) goto L20
            java.lang.String r3 = X.C0I8V.LJI
        L1f:
            return r3
        L20:
            android.content.Context r0 = r4.LIZ
            r9 = 0
            android.content.ContentResolver r1 = r0.getContentResolver()     // Catch: java.lang.Exception -> L2e
            java.lang.String r0 = "android_id"
            java.lang.String r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(r1, r0)     // Catch: java.lang.Exception -> L2e
            goto L3a
        L2e:
            r2 = move-exception
            java.lang.String r1 = "c.s.a.dev4.ut.har4"
            java.lang.String r0 = "getSecureAndroidId"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r1, r0, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)
            r3 = r9
        L3a:
            r8 = 13
            if (r3 == 0) goto L4c
            java.lang.String r0 = "9774d56d682e549c"
            boolean r0 = r3.equals(r0)     // Catch: java.lang.Exception -> La9
            if (r0 != 0) goto L4c
            int r0 = r3.length()     // Catch: java.lang.Exception -> La9
            if (r0 >= r8) goto Lb1
        L4c:
            android.content.Context r1 = r4.LIZ     // Catch: java.lang.Exception -> La9
            java.lang.String r0 = X.C0I8S.LIZIZ()     // Catch: java.lang.Exception -> La9
            r10 = 0
            android.content.SharedPreferences r2 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r1, r0, r10)     // Catch: java.lang.Exception -> La9
            java.lang.String r9 = r2.getString(r7, r9)     // Catch: java.lang.Exception -> La9
            boolean r0 = X.C0I8Z.LIZ(r9)     // Catch: java.lang.Exception -> La9
            if (r0 != 0) goto La7
            java.security.SecureRandom r9 = new java.security.SecureRandom     // Catch: java.lang.Exception -> La9
            r9.<init>()     // Catch: java.lang.Exception -> La9
            java.math.BigInteger r1 = new java.math.BigInteger     // Catch: java.lang.Exception -> La9
            r0 = 80
            r1.<init>(r0, r9)     // Catch: java.lang.Exception -> La9
            r0 = 16
            java.lang.String r9 = r1.toString(r0)     // Catch: java.lang.Exception -> La9
            char r1 = r9.charAt(r10)     // Catch: java.lang.Exception -> La9
            r0 = 45
            if (r1 != r0) goto L80
            r0 = 1
            java.lang.String r9 = r9.substring(r0)     // Catch: java.lang.Exception -> La9
        L80:
            int r0 = r9.length()     // Catch: java.lang.Exception -> La9
            int r8 = r8 - r0
            if (r8 <= 0) goto L9d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La9
            r1.<init>()     // Catch: java.lang.Exception -> La9
        L8c:
            if (r8 <= 0) goto L96
            r0 = 70
            r1.append(r0)     // Catch: java.lang.Exception -> La9
            int r8 = r8 + (-1)
            goto L8c
        L96:
            r1.append(r9)     // Catch: java.lang.Exception -> La9
            java.lang.String r9 = r1.toString()     // Catch: java.lang.Exception -> La9
        L9d:
            android.content.SharedPreferences$Editor r0 = r2.edit()     // Catch: java.lang.Exception -> La9
            r0.putString(r7, r9)     // Catch: java.lang.Exception -> La9
            r0.commit()     // Catch: java.lang.Exception -> La9
        La7:
            r3 = r9
            goto Lb1
        La9:
            r2 = move-exception
            java.lang.String r1 = "c.s.a.dev4.AbsDeviceParamsProvider"
            java.lang.String r0 = "getOpenUdid"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r1, r0, r5, r6)
        Lb1:
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r3)
            if (r0 != 0) goto Lc8
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            java.lang.String r0 = r4.LJ
            r1.append(r0)
            java.lang.String r3 = r1.toString()
        Lc8:
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r3)
            if (r0 != 0) goto L1f
            X.C0I8V.LJI = r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0I92.LJ():java.lang.String");
    }

    public static String LJII(Context context) {
        try {
            return ((C0I8V) C0IAI.LIZ(context)).LIZJ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.co.RegisterServiceController", "tryGetDeviceId", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LIZ(JSONObject jSONObject) throws JSONException {
        if (LJIJJ != null) {
            jSONObject.put("pre_installed_channel", LJIJJ.getChannel());
        }
        try {
            int i = 0;
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(this.LJFF.getPackageManager(), this.LJFF.getPackageName(), 0);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                jSONObject.put("apk_first_install_time", LIZIZ(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo));
                if ((packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo.flags & 1) == 1) {
                    i = 1;
                }
                jSONObject.put("is_system_app", i);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dev4.co.RegisterServiceController", "addPreInstallInfo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LJFF(boolean z, boolean z2) {
        int size = LJJIIJZLJL.size();
        for (int i = 0; i < size; i++) {
            DeviceRegisterManager.OnDeviceConfigUpdateListener onDeviceConfigUpdateListener = LJJIIJZLJL.get(i);
            if (onDeviceConfigUpdateListener != null) {
                try {
                    onDeviceConfigUpdateListener.onRemoteConfigUpdate(z, z2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dev4.co.RegisterServiceController", "notifyConfigUpdate", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    public C0I92(Context context, boolean z) {
        boolean z2;
        this.LJFF = context;
        InterfaceC465730I8a interfaceC465730I8aLIZ = C0IAI.LIZ(context);
        this.LJ = interfaceC465730I8aLIZ;
        this.LJI = C0I8S.LIZ(context);
        this.LIZIZ = z;
        if (z) {
            C466420IAr.LIZ().LIZ.LJIIZILJ = 2;
        }
        if (DeviceRegisterManager.getRetryCount() != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJIILL = z2;
        LJJIII = this;
        this.LJIILLIIL = new C0I93(context);
        if (DeviceRegisterManager.isEnableTryWaitDeviceInitMethodOpt() && !StringUtils.isEmpty(((C0I8V) interfaceC465730I8aLIZ).LIZJ())) {
            LJIIJ();
        }
    }

    public static void LJIIIZ(long j, Context context) {
        long j2;
        if (LJJIIZ.get() != null || !StringUtils.isEmpty(LJII(context))) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (LJIJ) {
            if (LJIL) {
                return;
            }
            if (!StringUtils.isEmpty(LJII(context))) {
                return;
            }
            if (!LJJ) {
                j2 = 1500;
            } else {
                j2 = 4000;
            }
            if (j != -1) {
                if (j > 120000) {
                    j = 120000;
                } else if (j < 0) {
                    j = 1000;
                }
                j2 = j;
            }
            long j3 = jCurrentTimeMillis + j2;
            for (long jCurrentTimeMillis2 = j2; jCurrentTimeMillis2 > 0 && !LJIL && StringUtils.isEmpty(LJII(context)); jCurrentTimeMillis2 = j3 - System.currentTimeMillis()) {
                try {
                    LJIJ.wait(jCurrentTimeMillis2);
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dev4.co.RegisterServiceController", "tryWaitDeviceInit", "java/lang/InterruptedException", ProfileManager.VERSION);
                    ThreadMethodProxy.currentThread().interrupt();
                }
            }
            if (DeviceRegisterManager.isEnableTryWaitDeviceInitMethodOpt() && LJIJI != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("params_for_special", "uc_login");
                    jSONObject.putOpt("initial_max_wait_time", Long.valueOf(j2));
                    jSONObject.putOpt("actual_wait_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    jSONObject.putOpt("thread_name", ThreadMethodProxy.currentThread().getName());
                    LJIJI.onDeviceRegisterEvent("event_wait_did", jSONObject);
                    Logger.debug();
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.dev4.co.RegisterServiceController", "tryWaitDeviceInit", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            LJIL = true;
        }
    }
}
