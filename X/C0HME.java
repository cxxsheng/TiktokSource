package X;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.location.LocationManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0HME, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HME {
    public static boolean LIZIZ() {
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter == null) {
                return false;
            }
            return defaultAdapter.isEnabled();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ut.FunctionSwitchUtils", "isBluetoothActive", "java/lang/Throwable", ProfileManager.VERSION);
            th.getLocalizedMessage();
            return false;
        }
    }

    public static boolean LIZJ(Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        if (locationManager == null) {
            return false;
        }
        boolean zIsProviderEnabled = locationManager.isProviderEnabled("gps");
        boolean zIsProviderEnabled2 = locationManager.isProviderEnabled("network");
        if (!zIsProviderEnabled || !zIsProviderEnabled2) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJ(android.content.Context r20) {
        /*
            java.lang.String r0 = "wifi"
            r1 = r20
            java.lang.Object r0 = r1.getSystemService(r0)
            android.net.wifi.WifiManager r0 = (android.net.wifi.WifiManager) r0
            r11 = 0
            if (r0 != 0) goto Lf
            return r11
        Lf:
            android.net.wifi.WifiInfo r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo(r0)
            if (r7 != 0) goto L1f
            r1 = 0
        L16:
            boolean r0 = r0.isWifiEnabled()
            if (r0 != 0) goto L8c
            if (r1 != 0) goto L8c
            return r11
        L1f:
            r2 = 102304(0x18fa0, float:1.43358E-40)
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r7)
            if (r1 != 0) goto L87
            java.lang.Object[] r8 = new java.lang.Object[r11]
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r7, r8)
            if (r1 != 0) goto L87
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r1 = "()I"
            r10.<init>(r11, r1)
            r1 = -318329931(0xffffffffed06abb5, float:-2.6049108E27)
            r10.setHashTokenValue(r1)
            r10.psm = r11
            r4 = 102304(0x18fa0, float:1.43358E-40)
            java.lang.String r5 = "android/net/wifi/WifiInfo"
            java.lang.String r6 = "getIpAddress"
            java.lang.String r9 = "int"
            com.bytedance.helios.statichook.api.Result r2 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r1 = r2.isIntercept()
            if (r1 == 0) goto L6d
            java.lang.String r5 = "android/net/wifi/WifiInfo"
            java.lang.String r6 = "getIpAddress"
            java.lang.Object r9 = r2.getReturnValue()
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r1 = r2.getReturnValue()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            goto L16
        L6d:
            int r1 = r7.getIpAddress()
            java.lang.String r14 = "android/net/wifi/WifiInfo"
            java.lang.String r15 = "getIpAddress"
            java.lang.Integer r18 = java.lang.Integer.valueOf(r1)
            r20 = 1
            r12 = r3
            r13 = r4
            r16 = r7
            r17 = r8
            r19 = r10
            r12.postInvoke(r13, r14, r15, r16, r17, r18, r19, r20)
            goto L16
        L87:
            int r1 = r7.getIpAddress()
            goto L16
        L8c:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HME.LJ(android.content.Context):boolean");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public static List<C0HMF> LIZ(Context context, List<String> list) {
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() <= 0) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            final String str = (String) it.next();
            String lowerCase = str.toLowerCase();
            lowerCase.getClass();
            final int iLIZJ = 0;
            iLIZJ = 0;
            iLIZJ = 0;
            iLIZJ = 0;
            switch (lowerCase.hashCode()) {
                case 102570:
                    if (!lowerCase.equals("gps")) {
                        break;
                    } else {
                        iLIZJ = LIZJ(context);
                        break;
                    }
                case 3649301:
                    if (!lowerCase.equals("wifi")) {
                        break;
                    } else {
                        iLIZJ = LJ(context);
                        break;
                    }
                case 1968882350:
                    if (!lowerCase.equals("bluetooth")) {
                        break;
                    } else {
                        iLIZJ = LIZIZ();
                        break;
                    }
            }
            arrayList2.add(new Object(str, iLIZJ) { // from class: X.0HMF

                @SerializedName("function_name")
                public String LIZ;

                @SerializedName("status")
                public int LIZIZ;

                {
                    this.LIZ = str;
                    this.LIZIZ = iLIZJ;
                }
            });
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(android.content.Context r12, android.content.Intent r13) {
        /*
            r2 = 0
            if (r12 == 0) goto L62
            if (r13 == 0) goto L62
            android.content.pm.PackageManager r9 = r12.getPackageManager()
            r1 = 101311(0x18bbf, float:1.41967E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9)
            r4 = 1
            r3 = 65536(0x10000, float:9.18355E-41)
            if (r0 != 0) goto L5d
            r0 = 2
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r10[r2] = r13
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r10[r4] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9, r10)
            if (r0 != 0) goto L5d
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
            r12.<init>(r2, r0)
            r0 = 2115291152(0x7e14c810, float:4.944113E37)
            r12.setHashTokenValue(r0)
            r12.psm = r2
            r6 = 101311(0x18bbf, float:1.41967E-40)
            java.lang.String r7 = "android/content/pm/PackageManager"
            java.lang.String r8 = "queryIntentActivities"
            java.lang.String r11 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L54:
            if (r0 == 0) goto L62
            int r0 = r0.size()
            if (r0 <= 0) goto L62
            return r4
        L5d:
            java.util.List r0 = r9.queryIntentActivities(r13, r3)
            goto L54
        L62:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HME.LIZLLL(android.content.Context, android.content.Intent):boolean");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJFF(android.content.Context r6, java.lang.String r7) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            r5 = 0
            if (r0 != 0) goto L9f
            if (r6 == 0) goto L9f
            java.lang.String r1 = r7.toLowerCase()
            r1.getClass()
            int r0 = r1.hashCode()
            switch(r0) {
                case 102570: goto L23;
                case 3649301: goto L18;
                case 1968882350: goto L32;
                default: goto L17;
            }
        L17:
            return r5
        L18:
            java.lang.String r0 = "wifi"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L17
            r0 = 1
            goto L2c
        L23:
            java.lang.String r0 = "gps"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L17
            r0 = 0
        L2c:
            r2 = 268435456(0x10000000, float:2.5243549E-29)
            switch(r0) {
                case 0: goto L67;
                case 1: goto L83;
                case 2: goto L3b;
                default: goto L31;
            }
        L31:
            return r5
        L32:
            java.lang.String r0 = "bluetooth"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L3b
            return r5
        L3b:
            boolean r0 = LIZIZ()
            if (r0 != 0) goto L65
            android.bluetooth.BluetoothAdapter r0 = android.bluetooth.BluetoothAdapter.getDefaultAdapter()     // Catch: java.lang.Throwable -> L54
            boolean r0 = r0.isEnabled()     // Catch: java.lang.Throwable -> L54
            if (r0 != 0) goto L65
            android.bluetooth.BluetoothAdapter r0 = android.bluetooth.BluetoothAdapter.getDefaultAdapter()     // Catch: java.lang.Throwable -> L54
            boolean r5 = r0.enable()     // Catch: java.lang.Throwable -> L54
            return r5
        L54:
            r4 = move-exception
            java.lang.String r3 = "c.b.ug.sd.lu.im.ut.FunctionSwitchUtils"
            java.lang.String r2 = "openBluetooth"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r4.getLocalizedMessage()
            return r5
        L65:
            r5 = 1
            return r5
        L67:
            boolean r0 = LIZJ(r6)
            if (r0 != 0) goto L81
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r0 = "android.settings.LOCATION_SOURCE_SETTINGS"
            r1.<init>(r0)
            android.content.Intent r1 = r1.setFlags(r2)
            boolean r0 = LIZLLL(r6, r1)
            if (r0 == 0) goto L9f
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r6, r1)
        L81:
            r5 = 1
            return r5
        L83:
            boolean r0 = LJ(r6)
            if (r0 != 0) goto L9d
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r0 = "android.settings.WIFI_SETTINGS"
            r1.<init>(r0)
            android.content.Intent r1 = r1.setFlags(r2)
            boolean r0 = LIZLLL(r6, r1)
            if (r0 == 0) goto L9e
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r6, r1)
        L9d:
            r5 = 1
        L9e:
            return r5
        L9f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HME.LJFF(android.content.Context, java.lang.String):boolean");
    }
}
