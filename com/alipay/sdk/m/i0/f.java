package com.alipay.sdk.m.i0;

import O.O;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* loaded from: classes41.dex */
public class f {
    public static volatile f g;
    public static boolean h;
    public BroadcastReceiver f;
    public a a = new a("udid");
    public a b = new a("oaid");
    public a d = new a("vaid");
    public a c = new a("aaid");
    public c e = new c();

    public static d a(Cursor cursor) {
        String str;
        d dVar = new d(null, 0);
        if (cursor == null) {
            str = "parseValue fail, cursor is null.";
        } else {
            if (!cursor.isClosed()) {
                cursor.moveToFirst();
                int iCom_alipay_sdk_m_i0_f_625816470_android_database_Cursor_getColumnIndex = com_alipay_sdk_m_i0_f_625816470_android_database_Cursor_getColumnIndex(cursor, "value");
                if (iCom_alipay_sdk_m_i0_f_625816470_android_database_Cursor_getColumnIndex >= 0) {
                    dVar.a = cursor.getString(iCom_alipay_sdk_m_i0_f_625816470_android_database_Cursor_getColumnIndex);
                } else {
                    a("parseValue fail, index < 0.");
                }
                int iCom_alipay_sdk_m_i0_f_625816470_android_database_Cursor_getColumnIndex2 = com_alipay_sdk_m_i0_f_625816470_android_database_Cursor_getColumnIndex(cursor, "code");
                if (iCom_alipay_sdk_m_i0_f_625816470_android_database_Cursor_getColumnIndex2 >= 0) {
                    dVar.b = cursor.getInt(iCom_alipay_sdk_m_i0_f_625816470_android_database_Cursor_getColumnIndex2);
                } else {
                    a("parseCode fail, index < 0.");
                }
                int iCom_alipay_sdk_m_i0_f_625816470_android_database_Cursor_getColumnIndex3 = com_alipay_sdk_m_i0_f_625816470_android_database_Cursor_getColumnIndex(cursor, "expired");
                if (iCom_alipay_sdk_m_i0_f_625816470_android_database_Cursor_getColumnIndex3 >= 0) {
                    dVar.c = cursor.getLong(iCom_alipay_sdk_m_i0_f_625816470_android_database_Cursor_getColumnIndex3);
                    return dVar;
                }
                a("parseExpired fail, index < 0.");
                return dVar;
            }
            str = "parseValue fail, cursor is closed.";
        }
        a(str);
        return dVar;
    }

    public static final f a() {
        if (g == null) {
            synchronized (f.class) {
                if (g == null) {
                    g = new f();
                }
            }
        }
        return g;
    }

    public static String a(PackageManager packageManager, String str) {
        ProviderInfo providerInfoResolveContentProvider;
        if (packageManager == null || (providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0)) == null || (providerInfoResolveContentProvider.applicationInfo.flags & 1) == 0) {
            return null;
        }
        return providerInfoResolveContentProvider.packageName;
    }

    public static void a(String str) {
    }

    public static void a(boolean z) {
        h = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(android.content.Context r9) {
        /*
            java.lang.String r0 = "querySupport version : 1.0.8"
            a(r0)
            java.lang.String r0 = "content://com.meizu.flyme.openidsdk/"
            android.net.Uri r5 = android.net.Uri.parse(r0)
            r3 = 0
            r6 = 0
            android.content.ContentResolver r4 = r9.getContentResolver()     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L4c
            java.lang.String r0 = "supported"
            java.lang.String[] r8 = new java.lang.String[]{r0}     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L4c
            r7 = r6
            r9 = r6
            android.database.Cursor r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L4c
            if (r6 == 0) goto L4b
            com.alipay.sdk.m.i0.d r2 = a(r6)     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L4c
            int r1 = r2.b     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L4c
            r0 = 1000(0x3e8, float:1.401E-42)
            if (r0 != r1) goto L33
            java.lang.String r1 = "0"
            java.lang.String r0 = r2.a     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L4c
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L4c
            if (r0 == 0) goto L34
        L33:
            r3 = 1
        L34:
            r6.close()
            return r3
        L38:
            r0 = move-exception
            java.lang.String r1 = "querySupport, Exception : "
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L4c
            java.lang.String r0 = O.O.C(r1, r0)     // Catch: java.lang.Throwable -> L4c
            a(r0)     // Catch: java.lang.Throwable -> L4c
            if (r6 == 0) goto L4b
            r6.close()
        L4b:
            return r3
        L4c:
            r0 = move-exception
            if (r6 == 0) goto L52
            r6.close()
        L52:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.m.i0.f.a(android.content.Context):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008f  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String b(android.content.Context r11, com.alipay.sdk.m.i0.a r12) throws java.lang.Throwable {
        /*
            r10 = this;
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "queryId : "
            r1.<init>(r0)
            java.lang.String r0 = r12.c
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            a(r0)
            java.lang.String r0 = "content://com.meizu.flyme.openidsdk/"
            android.net.Uri r5 = android.net.Uri.parse(r0)
            r6 = 0
            android.content.ContentResolver r4 = r11.getContentResolver()     // Catch: java.lang.Exception -> L97 java.lang.Throwable -> Lb7
            r2 = 1
            java.lang.String[] r8 = new java.lang.String[r2]     // Catch: java.lang.Exception -> L97 java.lang.Throwable -> Lb7
            java.lang.String r0 = r12.c     // Catch: java.lang.Exception -> L97 java.lang.Throwable -> Lb7
            r3 = 0
            r8[r3] = r0     // Catch: java.lang.Exception -> L97 java.lang.Throwable -> Lb7
            r7 = r6
            r9 = r6
            android.database.Cursor r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L97 java.lang.Throwable -> Lb7
            if (r5 == 0) goto L76
            com.alipay.sdk.m.i0.d r4 = a(r5)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            java.lang.String r6 = r4.a     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            r12.a(r6)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            long r0 = r4.c     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            r12.a(r0)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            int r0 = r4.b     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            r12.a(r0)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            r1.<init>()     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            java.lang.String r0 = r12.c     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            r1.append(r0)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            java.lang.String r0 = " errorCode : "
            r1.append(r0)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            int r0 = r12.d     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            r1.append(r0)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            a(r0)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            int r1 = r4.b     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            r0 = 1000(0x3e8, float:1.401E-42)
            if (r1 == r0) goto L8d
            r10.b(r11)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            boolean r0 = r10.a(r11, r3)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            if (r0 != 0) goto L8d
            boolean r0 = r10.a(r11, r2)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            java.lang.String r1 = "not support, forceQuery isSupported: "
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            goto L86
        L76:
            boolean r0 = r10.a(r11, r3)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            if (r0 == 0) goto L8d
            boolean r0 = r10.a(r11, r2)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            java.lang.String r1 = "forceQuery isSupported : "
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
        L86:
            java.lang.String r0 = r1.concat(r0)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
            a(r0)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L93
        L8d:
            if (r5 == 0) goto Lb5
            goto Lb2
        L90:
            r0 = move-exception
            r6 = r5
            goto Lb8
        L93:
            r2 = move-exception
            r3 = r6
            r6 = r5
            goto L99
        L97:
            r2 = move-exception
            r3 = r6
        L99:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r0 = "queryId, Exception : "
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r0 = r2.getMessage()     // Catch: java.lang.Throwable -> Lb7
            r1.append(r0)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> Lb7
            a(r0)     // Catch: java.lang.Throwable -> Lb7
            if (r6 == 0) goto Lb6
            r5 = r6
            r6 = r3
        Lb2:
            r5.close()
        Lb5:
            return r6
        Lb6:
            return r3
        Lb7:
            r0 = move-exception
        Lb8:
            if (r6 == 0) goto Lbd
            r6.close()
        Lbd:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.m.i0.f.b(android.content.Context, com.alipay.sdk.m.i0.a):java.lang.String");
    }

    public static String b(PackageManager packageManager, String str) {
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, str, 0);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName;
            }
            return null;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            a(O.C("getAppVersion, Exception : ", e.getMessage()));
            return null;
        }
    }

    private synchronized void b(Context context) {
        if (this.f != null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.meizu.flyme.openid.ACTION_OPEN_ID_CHANGE");
        e eVar = new e();
        this.f = eVar;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, eVar, intentFilter, "com.meizu.flyme.openid.permission.OPEN_ID_CHANGE", null);
    }

    public static int com_alipay_sdk_m_i0_f_625816470_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(625816470);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public final String a(Context context, a aVar) {
        String str;
        if (aVar == null) {
            str = "getId, openId = null.";
        } else {
            if (aVar.a()) {
                return aVar.b;
            }
            if (a(context, true)) {
                return b(context, aVar);
            }
            str = "getId, isSupported = false.";
        }
        a(str);
        return null;
    }

    public final boolean a(Context context, boolean z) {
        if (this.e.a() && !z) {
            return this.e.b();
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return false;
        }
        String strA = a(packageManager, "com.meizu.flyme.openidsdk");
        if (TextUtils.isEmpty(strA)) {
            return false;
        }
        String strB = b(packageManager, strA);
        if (this.e.a() && this.e.a(strB)) {
            a("use same version cache, safeVersion : ".concat(String.valueOf(strB)));
            return this.e.b();
        }
        this.e.b(strB);
        boolean zA = a(context);
        a("query support, result : ".concat(String.valueOf(zA)));
        this.e.a(zA);
        return zA;
    }
}
