package X;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HjU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453410HjU {
    public static final C453400HjT LIZ = new AbstractC442510HGs<String>() { // from class: X.0HjT
        @Override // X.AbstractC442510HGs
        public final String LIZ(Object[] objArr) {
            Context context = (Context) objArr[0];
            C466050I9g c466050I9g = (C466050I9g) objArr[1];
            if (context != null) {
                if (c466050I9g == null && !C441900HEj.LIZ(context)) {
                    return null;
                }
                return C453310HjK.LIZ(String.valueOf(c466050I9g.LIZ)).LJFF(context, c466050I9g);
            }
            return null;
        }
    };
    public static final C453380HjR LIZIZ = new AbstractC442510HGs<String[]>() { // from class: X.0HjR
        @Override // X.AbstractC442510HGs
        public final String[] LIZ(Object[] objArr) {
            String[] strArrLIZJ;
            Context context = (Context) objArr[0];
            C466050I9g c466050I9g = (C466050I9g) objArr[1];
            if (context == null || C442370HGe.LJ() || ((c466050I9g == null && !C441900HEj.LIZ(context)) || (strArrLIZJ = C453310HjK.LIZ(String.valueOf(c466050I9g.LIZ)).LIZJ(c466050I9g)) == null)) {
                return new String[0];
            }
            return strArrLIZJ;
        }
    };
    public static final C453420HjV LIZJ = new AbstractC442510HGs<JSONArray>() { // from class: X.0HjV
        @Override // X.AbstractC442510HGs
        public final JSONArray LIZ(Object[] objArr) {
            Context context = (Context) objArr[0];
            C466050I9g c466050I9g = (C466050I9g) objArr[1];
            JSONArray jSONArray = new JSONArray();
            if (c466050I9g == null && !C441900HEj.LIZ(context)) {
                return new JSONArray();
            }
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        jSONArray.put(C453410HjU.LIZ(0, C453310HjK.LIZ(String.valueOf(c466050I9g.LIZ)).LJI(0, c466050I9g), "meid"));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bdinstall.uti.SensitiveUtils", "getMultiImeiWithCache", "java/lang/Exception", ProfileManager.VERSION);
                        if (e instanceof SecurityException) {
                            C0I9Q.LIZIZ("读取imei没有权限");
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    try {
                        jSONArray.put(C453410HjU.LIZ(1, C453310HjK.LIZ(String.valueOf(c466050I9g.LIZ)).LJI(1, c466050I9g), "meid"));
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.bdinstall.uti.SensitiveUtils", "getMultiImeiWithCache", "java/lang/Exception", ProfileManager.VERSION);
                        if (e2 instanceof SecurityException) {
                            C0I9Q.LIZIZ("读取imei没有权限");
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                    try {
                        jSONArray.put(C453410HjU.LIZ(0, C453310HjK.LIZ(String.valueOf(c466050I9g.LIZ)).LIZLLL(0, c466050I9g), "imei"));
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.bdinstall.uti.SensitiveUtils", "getMultiImeiWithCache", "java/lang/Exception", ProfileManager.VERSION);
                        if (e3 instanceof SecurityException) {
                            C0I9Q.LIZIZ("读取imei没有权限");
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        }
                    }
                    try {
                        jSONArray.put(C453410HjU.LIZ(1, C453310HjK.LIZ(String.valueOf(c466050I9g.LIZ)).LIZLLL(1, c466050I9g), "imei"));
                        return jSONArray;
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.bdinstall.uti.SensitiveUtils", "getMultiImeiWithCache", "java/lang/Exception", ProfileManager.VERSION);
                        if (e4 instanceof SecurityException) {
                            C0I9Q.LIZIZ("读取imei没有权限");
                            return jSONArray;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                        return jSONArray;
                    }
                }
                InterfaceC453450HjY interfaceC453450HjYLIZ = C453310HjK.LIZ(String.valueOf(c466050I9g.LIZ));
                jSONArray.put(C453410HjU.LIZ(0, interfaceC453450HjYLIZ.LJ(0, context), "unknown"));
                jSONArray.put(C453410HjU.LIZ(1, interfaceC453450HjYLIZ.LJ(1, context), "unknown"));
                return jSONArray;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdinstall.uti.SensitiveUtils", "getMultiImeiWithCache", "java/lang/Throwable", ProfileManager.VERSION);
                if (th instanceof SecurityException) {
                    C0I9Q.LIZIZ("读取imei没有权限");
                    return jSONArray;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return jSONArray;
            }
        }
    };
    public static final C453390HjS LIZLLL = new AbstractC442510HGs<String>() { // from class: X.0HjS
        @Override // X.AbstractC442510HGs
        public final String LIZ(Object[] objArr) {
            Context context = (Context) objArr[0];
            C466050I9g c466050I9g = (C466050I9g) objArr[1];
            if (context != null) {
                if (Build.VERSION.SDK_INT >= 26 && context.getApplicationInfo().targetSdkVersion >= 26 && c466050I9g == null && !C441900HEj.LIZ(context)) {
                    return null;
                }
                return C453310HjK.LIZ(String.valueOf(c466050I9g.LIZ)).LIZ(context, c466050I9g);
            }
            return null;
        }
    };
    public static final C453430HjW LJ = new AbstractC442510HGs<String>() { // from class: X.0HjW
        @Override // X.AbstractC442510HGs
        public final String LIZ(Object[] objArr) {
            int i = Build.VERSION.SDK_INT;
            if ((i >= 29 || (i == 28 && Build.VERSION.PREVIEW_SDK_INT > 0)) && ((Context) objArr[0]).getApplicationInfo().targetSdkVersion >= 29) {
                return "";
            }
            return C453310HjK.LIZ((String) objArr[1]).LIZIZ((Context) objArr[0], (C466050I9g) objArr[2]);
        }
    };
    public static final C453440HjX LJFF = new AbstractC442510HGs<JSONArray>() { // from class: X.0HjX
        @Override // X.AbstractC442510HGs
        public final JSONArray LIZ(Object[] objArr) {
            return C453310HjK.LIZ((String) objArr[1]).LJII();
        }
    };
    public static final C453240HjD LJI = new AbstractC442510HGs<String>() { // from class: X.0HjD
        @Override // X.AbstractC442510HGs
        public final String LIZ(Object[] objArr) {
            C466050I9g c466050I9g = (C466050I9g) objArr[0];
            if (c466050I9g != null) {
                C466050I9g c466050I9g2 = c466050I9g.LJJIZ.LIZ;
                if (TextUtils.isEmpty(C466460IAv.LIZ(c466050I9g2.LIZJ, c466050I9g2).getString("device_id", ""))) {
                    C0I9Q.LIZ("sdk not start. media id return null. ");
                } else {
                    try {
                        return (String) C442550HGw.LIZJ(C442550HGw.LIZ(C442550HGw.LIZIZ)).submit(new Callable<String>() { // from class: X.0I16
                            /* JADX WARN: Not initialized variable reg: 2, insn: 0x0076: MOVE (r11 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:393334), block:B:36:0x0076 */
                            /* JADX WARN: Removed duplicated region for block: B:39:0x007b  */
                            /* JADX WARN: Removed duplicated region for block: B:42:0x0081  */
                            @Override // java.util.concurrent.Callable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final java.lang.String call() throws java.lang.Throwable {
                                /*
                                    r12 = this;
                                    java.lang.String r7 = "1"
                                    java.lang.String r6 = "java/lang/Exception"
                                    java.lang.String r5 = "cal"
                                    java.lang.String r4 = "c.b.bdinstall.sen6.DefaultSensitiveInterceptor$1"
                                    r8 = 28
                                    r11 = 0
                                    int r10 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
                                    java.util.UUID r9 = new java.util.UUID     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
                                    r2 = -1301668207276963122(0xedef8ba979d64ace, double:-3.563403477674908E221)
                                    r0 = -6645017420763422227(0xa3c827dcd51d21ed, double:-2.5964014370906125E-136)
                                    r9.<init>(r2, r0)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
                                    android.media.MediaDrm r2 = new android.media.MediaDrm     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
                                    r2.<init>(r9)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
                                    java.lang.String r0 = "deviceUniqueId"
                                    byte[] r0 = r2.getPropertyByteArray(r0)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L75
                                    java.lang.String r1 = X.C440250H8a.LIZ(r0)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L75
                                    if (r10 < r8) goto L3a
                                    r2.close()     // Catch: java.lang.Exception -> L31
                                    goto L39
                                L31:
                                    r0 = move-exception
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
                                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
                                    return r1
                                L39:
                                    return r1
                                L3a:
                                    r2.release()     // Catch: java.lang.Exception -> L3e
                                    goto L46
                                L3e:
                                    r0 = move-exception
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
                                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
                                    return r1
                                L46:
                                    return r1
                                L47:
                                    r0 = move-exception
                                    goto L4d
                                L49:
                                    r1 = move-exception
                                    goto L77
                                L4b:
                                    r0 = move-exception
                                    r2 = r11
                                L4d:
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L75
                                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L75
                                    int r0 = android.os.Build.VERSION.SDK_INT
                                    if (r0 < r8) goto L65
                                    if (r2 == 0) goto L72
                                    r2.close()     // Catch: java.lang.Exception -> L5d
                                    goto L72
                                L5d:
                                    r0 = move-exception
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
                                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
                                    goto L72
                                L65:
                                    if (r2 == 0) goto L72
                                    r2.release()     // Catch: java.lang.Exception -> L6b
                                    goto L72
                                L6b:
                                    r0 = move-exception
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
                                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
                                L72:
                                    java.lang.String r1 = ""
                                    return r1
                                L75:
                                    r1 = move-exception
                                    r11 = r2
                                L77:
                                    int r0 = android.os.Build.VERSION.SDK_INT
                                    if (r0 < r8) goto L81
                                    if (r11 == 0) goto L96
                                    r11.close()     // Catch: java.lang.Exception -> L8f
                                    throw r1
                                L81:
                                    if (r11 == 0) goto L96
                                    r11.release()     // Catch: java.lang.Exception -> L87
                                    throw r1
                                L87:
                                    r0 = move-exception
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
                                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
                                    throw r1
                                L8f:
                                    r0 = move-exception
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
                                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
                                L96:
                                    throw r1
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C0I16.call():java.lang.Object");
                            }
                        }).get(100L, TimeUnit.MILLISECONDS);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bdinstall.sen6.DefaultSensitiveInterceptor", "doGetMediaId", "java/lang/Exception", ProfileManager.VERSION);
                        C0I9Q.LIZJ("media id get error", e);
                        return "";
                    }
                }
            }
            return "";
        }
    };

    public static String LIZJ(C466050I9g c466050I9g) {
        TelephonyManager telephonyManager = c466050I9g.LJJIZ.LIZ.LJJJ;
        if (!HeliosOptimize.shouldSkip(102047, telephonyManager)) {
            Object[] objArr = new Object[0];
            if (!HeliosOptimize.shouldSkip(102047, telephonyManager, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                extraInfo.setHashTokenValue(1346653889);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(102047, "android/telephony/TelephonyManager", "getNetworkOperatorName", telephonyManager, objArr, "java.lang.String", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(102047, "android/telephony/TelephonyManager", "getNetworkOperatorName", telephonyManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return (String) resultPreInvoke.getReturnValue();
                }
                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                heliosApiHook.postInvoke(102047, "android/telephony/TelephonyManager", "getNetworkOperatorName", telephonyManager, objArr, networkOperatorName, extraInfo, true);
                return networkOperatorName;
            }
        }
        return telephonyManager.getNetworkOperatorName();
    }

    public static String LJ(C466050I9g c466050I9g) {
        TelephonyManager telephonyManager = c466050I9g.LJJIZ.LIZ.LJJJ;
        if (!HeliosOptimize.shouldSkip(102023, telephonyManager)) {
            Object[] objArr = new Object[0];
            if (!HeliosOptimize.shouldSkip(102023, telephonyManager, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                extraInfo.setHashTokenValue(230064362);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(102023, "android/telephony/TelephonyManager", "getSimCountryIso", telephonyManager, objArr, "java.lang.String", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    return (String) resultPreInvoke.getReturnValue();
                }
            }
        }
        return telephonyManager.getSimCountryIso();
    }

    public static String LIZIZ(Context context, C466050I9g c466050I9g) {
        return LIZ.LIZIZ(context, c466050I9g);
    }

    public static String LIZLLL(Context context, C466050I9g c466050I9g) {
        if (c466050I9g.LJJIJL) {
            return LIZLLL.LIZIZ(context, c466050I9g);
        }
        return null;
    }

    public static String[] LJFF(Context context, C466050I9g c466050I9g) {
        return LIZIZ.LIZIZ(context, c466050I9g);
    }

    public static JSONObject LIZ(int i, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str)) {
            jSONObject.put("id", str);
            jSONObject.put("slot_index", i);
            jSONObject.put("type", str2);
        }
        return jSONObject;
    }
}
