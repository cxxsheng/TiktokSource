package X;

import android.content.Context;
import android.telephony.SubscriptionInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HjK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453310HjK {
    public static final C453290HjI LIZ = new InterfaceC453450HjY() { // from class: X.0HjI
        public static String LJIIIIZZ(InetAddress inetAddress) {
            if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
                return inetAddress.getHostAddress();
            }
            Object[] objArr = new Object[0];
            if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
                return inetAddress.getHostAddress();
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
            extraInfo.setHashTokenValue(715658814);
            extraInfo.psm = 1;
            Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
            if (resultPreInvoke.isIntercept()) {
                heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                return (String) resultPreInvoke.getReturnValue();
            }
            String hostAddress = inetAddress.getHostAddress();
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
            return hostAddress;
        }

        public static Enumeration LJIIIZ(NetworkInterface networkInterface) {
            if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
                return networkInterface.getInetAddresses();
            }
            Object[] objArr = new Object[0];
            if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
                return networkInterface.getInetAddresses();
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
            extraInfo.setHashTokenValue(715658814);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
            return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
        }

        public static Enumeration LJIIJ() {
            if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
                return NetworkInterface.getNetworkInterfaces();
            }
            Object[] objArr = new Object[0];
            if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
                return NetworkInterface.getNetworkInterfaces();
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
            extraInfo.setHashTokenValue(715658814);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
            return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
        }

        public static Class[] LJIIJJI() throws SecurityException {
            Class<?>[] parameterTypes = null;
            try {
                for (Method method : TelephonyManager.class.getDeclaredMethods()) {
                    if ("getDeviceId".equals(method.getName())) {
                        parameterTypes = method.getParameterTypes();
                        if (parameterTypes.length >= 1) {
                            C0I9Q.LIZ("length:" + parameterTypes.length);
                            return parameterTypes;
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdinstall.SstInfoCompat$DefaultProvider", "getMethodParamTypes", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                C0I9Q.LIZJ(e.getMessage(), e);
            }
            return parameterTypes;
        }

        @Override // X.InterfaceC453450HjY
        public final JSONArray LJII() throws JSONException {
            boolean z;
            JSONArray jSONArray = new JSONArray();
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdinstall.SstInfoCompat$DefaultProvider", "getIPV6Address", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (LJIIJ() == null) {
                return new JSONArray();
            }
            Iterator it = Collections.list(LJIIJ()).iterator();
            while (it.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) it.next();
                String name = networkInterface.getName();
                if ("dummy0".equals(name) || "wlan0".equals(name)) {
                    Iterator it2 = Collections.list(LJIIIZ(networkInterface)).iterator();
                    while (it2.hasNext()) {
                        String strLJIIIIZZ = LJIIIIZZ((InetAddress) it2.next());
                        if (!TextUtils.isEmpty(strLJIIIIZZ)) {
                            if (strLJIIIIZZ.indexOf(58) < 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                int iIndexOf = strLJIIIIZZ.indexOf(37);
                                if ("dummy0".equals(name)) {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("type", "client_tun");
                                    if (iIndexOf >= 0) {
                                        strLJIIIIZZ = strLJIIIIZZ.substring(0, iIndexOf);
                                    }
                                    jSONObject.put("value", strLJIIIIZZ.toUpperCase());
                                    jSONArray.put(jSONObject);
                                } else if ("wlan0".equals(name) || "fe80".equalsIgnoreCase(strLJIIIIZZ.split("::")[0])) {
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("type", "client_anpi");
                                    if (iIndexOf >= 0) {
                                        strLJIIIIZZ = strLJIIIIZZ.substring(0, iIndexOf);
                                    }
                                    jSONObject2.put("value", strLJIIIIZZ.toUpperCase());
                                    jSONArray.put(jSONObject2);
                                }
                            }
                        }
                    }
                }
            }
            return jSONArray;
        }

        @Override // X.InterfaceC453450HjY
        public final String[] LIZJ(C466050I9g c466050I9g) {
            List<SubscriptionInfo> listLIZJ;
            int i;
            String[] strArr = null;
            try {
                try {
                    listLIZJ = c466050I9g.LJJIZ.LIZJ();
                } catch (SecurityException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bdinstall.SstInfoCompat$DefaultProvider", "gsim1ser4num2", "java/lang/SecurityException", ProfileManager.VERSION);
                    C0I9Q.LIZ("getSSN , no permission, ignore");
                    return null;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdinstall.SstInfoCompat$DefaultProvider", "gsim1ser4num2", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            if (listLIZJ != null && !listLIZJ.isEmpty()) {
                strArr = new String[listLIZJ.size()];
                for (i = 0; i < listLIZJ.size(); i++) {
                    strArr[i] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getIccId(listLIZJ.get(i));
                }
                return strArr;
            }
            return new String[0];
        }

        @Override // X.InterfaceC453450HjY
        public final String LIZLLL(int i, C466050I9g c466050I9g) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getImei_com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getImei(c466050I9g.LJJIZ.LIZ.LJJJ, i);
        }

        @Override // X.InterfaceC453450HjY
        public final String LJFF(Context context, C466050I9g c466050I9g) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdinstall.SstInfoCompat$DefaultProvider", "getDefaultImeiOrMeid", "java/lang/Exception", ProfileManager.VERSION);
                C0I9Q.LIZLLL("no get_phone_state permission,getDeviceId return null");
            }
            if (C441900HEj.LIZ(context) && C453310HjK.LIZIZ.compareAndSet(false, true)) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDeviceId_com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getDeviceId(c466050I9g.LJJIZ.LIZ.LJJJ);
            }
            if (C453310HjK.LIZIZ.get()) {
                C0I9Q.LIZ("getDefaultImeiOrMeid# get Meid from memory cache： null");
                return null;
            }
            return null;
        }

        @Override // X.InterfaceC453450HjY
        public final String LJ(int i, Context context) throws NoSuchMethodException, SecurityException {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            TelephonyManager telephonyManager;
            Method method;
            try {
                telephonyManager = (TelephonyManager) context.getSystemService("phone");
                method = telephonyManager.getClass().getMethod("getDeviceId", LJIIJJI());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdinstall.SstInfoCompat$DefaultProvider", "gphoi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                C0I9Q.LIZJ(e.getMessage(), e);
            }
            if (i >= 0) {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, telephonyManager, new Object[]{Integer.valueOf(i)});
            } else {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
            }
            String str = (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDeviceId  deviceId=");
            sb.append(str);
            C0I9Q.LIZ(StringBuilderCache.release(sb));
            return str;
        }

        @Override // X.InterfaceC453450HjY
        public final String LJI(int i, C466050I9g c466050I9g) {
            TelephonyManager telephonyManager = c466050I9g.LJJIZ.LIZ.LJJJ;
            if (!HeliosOptimize.shouldSkip(101602, telephonyManager)) {
                Object[] objArr = {Integer.valueOf(i)};
                if (!HeliosOptimize.shouldSkip(101602, telephonyManager, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/lang/String;");
                    extraInfo.setHashTokenValue(-1306958061);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(101602, "android/telephony/TelephonyManager", "getMeid", telephonyManager, objArr, "java.lang.String", extraInfo);
                    if (resultPreInvoke.isIntercept()) {
                        heliosApiHook.postInvoke(101602, "android/telephony/TelephonyManager", "getMeid", telephonyManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                        return (String) resultPreInvoke.getReturnValue();
                    }
                    String meid = telephonyManager.getMeid(i);
                    heliosApiHook.postInvoke(101602, "android/telephony/TelephonyManager", "getMeid", telephonyManager, objArr, meid, extraInfo, true);
                    return meid;
                }
            }
            return telephonyManager.getMeid(i);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x009e  */
        @Override // X.InterfaceC453450HjY
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String LIZ(android.content.Context r13, X.C466050I9g r14) {
            /*
                r12 = this;
                X.0HjJ r2 = r14.LJJIZ
                int r0 = android.os.Build.VERSION.SDK_INT
                r1 = 26
                if (r0 < r1) goto L21
                android.content.pm.ApplicationInfo r0 = r13.getApplicationInfo()
                int r0 = r0.targetSdkVersion
                if (r0 < r1) goto L21
                java.lang.String r9 = r2.LJ()     // Catch: java.lang.Throwable -> L15
                goto L22
            L15:
                r4 = move-exception
                java.lang.String r3 = "c.b.bdinstall.SstInfoCompat$DefaultProvider"
                java.lang.String r2 = "gser4"
                java.lang.String r1 = "java/lang/Throwable"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            L21:
                r9 = 0
            L22:
                boolean r1 = android.text.TextUtils.isEmpty(r9)
                java.lang.String r0 = "unknown"
                if (r1 != 0) goto L31
                boolean r1 = android.text.TextUtils.equals(r9, r0)
                if (r1 == 0) goto L84
            L31:
                java.lang.Class<android.os.Build> r1 = android.os.Build.class
                r3 = 102002(0x18e72, float:1.42935E-40)
                boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r1)
                if (r1 != 0) goto L9e
                r2 = 0
                java.lang.Object[] r8 = new java.lang.Object[r2]
                java.lang.Class<android.os.Build> r1 = android.os.Build.class
                boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r1, r8)
                if (r1 != 0) goto L9e
                com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
                r3.<init>()
                com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
                java.lang.String r1 = "Ljava/lang/String;"
                r10.<init>(r2, r1)
                r1 = 711305405(0x2a65a8bd, float:2.0397829E-13)
                r10.setHashTokenValue(r1)
                r10.psm = r2
                r4 = 102002(0x18e72, float:1.42935E-40)
                java.lang.String r5 = "android/os/Build"
                java.lang.String r6 = "SERIAL"
                java.lang.Class<android.os.Build> r7 = android.os.Build.class
                java.lang.String r9 = "java.lang.String"
                com.bytedance.helios.statichook.api.Result r2 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
                boolean r1 = r2.isIntercept()
                if (r1 == 0) goto L91
                java.lang.String r5 = "android/os/Build"
                java.lang.String r6 = "SERIAL"
                java.lang.Class<android.os.Build> r7 = android.os.Build.class
                java.lang.Object r9 = r2.getReturnValue()
                r11 = 0
                r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
                java.lang.Object r9 = r2.getReturnValue()
                java.lang.String r9 = (java.lang.String) r9
            L84:
                boolean r1 = android.text.TextUtils.isEmpty(r9)
                if (r1 != 0) goto La1
                boolean r0 = android.text.TextUtils.equals(r9, r0)
                if (r0 != 0) goto La1
                return r9
            L91:
                java.lang.String r9 = android.os.Build.SERIAL
                java.lang.String r5 = "android/os/Build"
                java.lang.String r6 = "SERIAL"
                java.lang.Class<android.os.Build> r7 = android.os.Build.class
                r11 = 1
                r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
                goto L84
            L9e:
                java.lang.String r9 = android.os.Build.SERIAL
                goto L84
            La1:
                java.lang.String r0 = ""
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C453290HjI.LIZ(android.content.Context, X.0I9g):java.lang.String");
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x00d7  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x004f  */
        @Override // X.InterfaceC453450HjY
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String LIZIZ(android.content.Context r23, X.C466050I9g r24) {
            /*
                Method dump skipped, instructions count: 369
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C453290HjI.LIZIZ(android.content.Context, X.0I9g):java.lang.String");
        }
    };
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final ConcurrentHashMap<String, InterfaceC453450HjY> LIZJ = new ConcurrentHashMap<>();

    public static InterfaceC453450HjY LIZ(String str) {
        InterfaceC453450HjY interfaceC453450HjY = LIZJ.get(str);
        if (interfaceC453450HjY == null) {
            return LIZ;
        }
        return interfaceC453450HjY;
    }
}
