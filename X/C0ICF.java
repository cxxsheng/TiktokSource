package X;

import android.content.Context;
import android.database.Cursor;
import android.os.SystemProperties;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ICF, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0ICF implements C0IDQ {
    public static final C466990ICw LIZ = new AbstractC442510HGs<Boolean>() { // from class: X.0ICw
        @Override // X.AbstractC442510HGs
        public final Boolean LIZ(Object[] objArr) {
            return Boolean.valueOf(ProfileManager.VERSION.equals(C0ICF.LIZLLL()));
        }
    };

    public static int LIZJ(Cursor cursor) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex("value");
        }
        Object[] objArr = {"value"};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex("value");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(1410596481);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex("value");
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    @Override // X.C0IDQ
    public final String getName() {
        return "Vivo";
    }

    public static String LIZLLL() {
        String str = "0";
        try {
            str = SystemProperties.get("persist.sys.identifierid.supported", "0");
            return str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdinstall.oaid.OaidVivoImpl", "getSystemProperties", "java/lang/Throwable", ProfileManager.VERSION);
            return str;
        }
    }

    @Override // X.C0IDQ
    public final boolean LIZIZ(Context context) {
        return LIZ.LIZIZ(new Object[0]).booleanValue();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(3:37|12|(1:14))|35|21) */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bd, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00be, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.b.bdinstall.oaid.OaidVivoImpl", "q", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1);
        r0 = com.bytedance.memoryx.StringBuilderCache.get();
        r0.append("OaidVivo#query close cursor exception.");
        r0.append(r1);
        X.C0I9Q.LIZ(com.bytedance.memoryx.StringBuilderCache.release(r0));
     */
    @Override // X.C0IDQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C467070IDe LIZ(android.content.Context r15) {
        /*
            r14 = this;
            r3 = 9000002(0x895442, float:1.2611689E-38)
            r6 = r14
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r6)
            r0 = 1
            java.lang.Object[] r7 = new java.lang.Object[r0]
            r1 = 0
            r7[r1] = r15
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r6, r7)
            r0 = r0 | r2
            if (r0 != 0) goto L43
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Context;)Lcom/bytedance/bdinstall/oaid/OaidApi$Result;"
            r9.<init>(r1, r0)
            r0 = 1454138860(0x56ac65ec, float:9.4776876E13)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 9000002(0x895442, float:1.2611689E-38)
            java.lang.String r4 = "com/bytedance/bdinstall/oaid/OaidVivoImpl"
            java.lang.String r5 = "getOaid"
            java.lang.String r8 = "com.bytedance.bdinstall.oaid.OaidApi$Result"
            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L43
            java.lang.Object r0 = r1.getReturnValue()
            X.0IDe r0 = (X.C467070IDe) r0
            return r0
        L43:
            X.0IDe r2 = new X.0IDe
            r2.<init>()
            java.lang.String r6 = "OaidVivo#query close cursor exception."
            java.lang.String r7 = "1"
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r4 = "q"
            java.lang.String r3 = "c.b.bdinstall.oaid.OaidVivoImpl"
            java.lang.String r0 = "content://com.vivo.vms.IdProvider/IdentifierId/OAID"
            android.net.Uri r9 = android.net.Uri.parse(r0)
            r10 = 0
            if (r9 == 0) goto Ld5
            android.content.ContentResolver r8 = r15.getContentResolver()     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> Lbb
            r11 = r10
            r12 = r10
            r13 = r10
            android.database.Cursor r9 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> Lbb
            if (r9 == 0) goto Ld5
            boolean r0 = r9.moveToNext()     // Catch: java.lang.Exception -> L78 java.lang.Throwable -> L9b
            if (r0 == 0) goto L97
            int r0 = LIZJ(r9)     // Catch: java.lang.Exception -> L78 java.lang.Throwable -> L9b
            java.lang.String r10 = r9.getString(r0)     // Catch: java.lang.Exception -> L78 java.lang.Throwable -> L9b
            goto L97
        L78:
            r8 = move-exception
            goto L7c
        L7a:
            r8 = move-exception
            r9 = r10
        L7c:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r3, r4, r5, r7)     // Catch: java.lang.Throwable -> L9b
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r8)     // Catch: java.lang.Throwable -> L9b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L9b
            java.lang.String r0 = "OaidVivo#query"
            r1.append(r0)     // Catch: java.lang.Throwable -> L9b
            r1.append(r8)     // Catch: java.lang.Throwable -> L9b
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L9b
            X.C0I9Q.LIZ(r0)     // Catch: java.lang.Throwable -> L9b
            if (r9 == 0) goto Ld5
        L97:
            r9.close()     // Catch: java.lang.Exception -> Lbd
            goto Ld5
        L9b:
            r2 = move-exception
            if (r9 == 0) goto Lbc
            r9.close()     // Catch: java.lang.Exception -> La2
            throw r2
        La2:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r5, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r6)
            r0.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            X.C0I9Q.LIZ(r0)
            throw r2
        Lbb:
            r2 = move-exception
        Lbc:
            throw r2
        Lbd:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r5, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r6)
            r0.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            X.C0I9Q.LIZ(r0)
        Ld5:
            r2.LIZ = r10
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ICF.LIZ(android.content.Context):X.0IDe");
    }
}
