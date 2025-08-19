package X;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.sdk.bdticketguard.init.InitTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Voe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813330Voe {
    public final String LIZ;
    public final C813000Vo7 LIZIZ;
    public final boolean LIZJ;
    public final Context LIZLLL;

    public static int LIZJ(Cursor cursor) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex("exception_message");
        }
        Object[] objArr = {"exception_message"};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex("exception_message");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-663775289);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex("exception_message");
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static int LIZLLL(Cursor cursor) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex("exception_message");
        }
        Object[] objArr = {"exception_message"};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex("exception_message");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(1244695612);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex("exception_message");
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public final Cursor LJFF(Uri uri) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.LIZLLL.getContentResolver(), uri, null, null, null, null);
    }

    public final void LJIIIIZZ(Uri uri) {
        GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_update(this.LIZLLL.getContentResolver(), uri, new ContentValues(), null, null);
    }

    public C813330Voe(Context context) {
        this.LIZLLL = context;
        String strLIZ = C0HCC.LIZ(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("content://");
        sb.append(strLIZ);
        String strRelease = StringBuilderCache.release(sb);
        this.LIZ = strRelease;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TicketGuardProviderHelper_<init>");
        C813000Vo7 c813000Vo7 = new C813000Vo7(transmitHandler);
        this.LIZIZ = c813000Vo7;
        this.LIZJ = true;
        try {
            ContentResolver contentResolver = context.getContentResolver();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("/load_result");
            LIZ(contentResolver, Uri.parse(StringBuilderCache.release(sb2)), c813000Vo7);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sd.bdticketguard.TicketGuardProviderHelper", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            this.LIZJ = false;
        }
    }

    public final Uri LIZIZ(String str, Map<String, String> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('/');
        sb.append(str);
        Uri result = Uri.parse(StringBuilderCache.release(sb));
        if (map != null && !map.isEmpty()) {
            Uri.Builder builderBuildUpon = result.buildUpon();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            result = builderBuildUpon.build();
        }
        Intrinsics.checkExpressionValueIsNotNull(result, "result");
        return result;
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0051: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:33882193), block:B:21:0x0051 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c A[PHI: r5 r6
      0x004c: PHI (r5v4 java.lang.String) = (r5v3 java.lang.String), (r5v8 java.lang.String) binds: [B:17:0x004a, B:10:0x001d] A[DONT_GENERATE, DONT_INLINE]
      0x004c: PHI (r6v3 android.database.Cursor) = (r6v2 android.database.Cursor), (r6v4 android.database.Cursor) binds: [B:17:0x004a, B:10:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJII(java.lang.String r8, java.lang.String r9) throws java.lang.Throwable {
        /*
            r7 = this;
            r5 = 0
            android.net.Uri r0 = r7.LIZIZ(r8, r5)     // Catch: java.lang.Throwable -> L20 java.lang.Exception -> L22
            android.database.Cursor r6 = r7.LJFF(r0)     // Catch: java.lang.Throwable -> L20 java.lang.Exception -> L22
            if (r6 == 0) goto L1d
            boolean r1 = r6.moveToFirst()     // Catch: java.lang.Exception -> L1b java.lang.Throwable -> L50
            r0 = 1
            if (r1 != r0) goto L1d
            int r0 = r6.getColumnIndexOrThrow(r9)     // Catch: java.lang.Exception -> L1b java.lang.Throwable -> L50
            java.lang.String r5 = r6.getString(r0)     // Catch: java.lang.Exception -> L1b java.lang.Throwable -> L50
            goto L1d
        L1b:
            r4 = move-exception
            goto L24
        L1d:
            if (r6 == 0) goto L4f
            goto L4c
        L20:
            r0 = move-exception
            goto L52
        L22:
            r4 = move-exception
            r6 = r5
        L24:
            java.lang.String r3 = "c.b.a.sd.bdticketguard.TicketGuardProviderHelper"
            java.lang.String r2 = "queryString"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L50
            java.lang.String r2 = "TicketGuardProvider"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L50
            java.lang.String r0 = "get "
            r1.append(r0)     // Catch: java.lang.Throwable -> L50
            r1.append(r9)     // Catch: java.lang.Throwable -> L50
            java.lang.String r0 = " from provider failed"
            r1.append(r0)     // Catch: java.lang.Throwable -> L50
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L50
            r0 = 6
            X.C812910Vny.LIZJ(r0, r2, r1, r4)     // Catch: java.lang.Throwable -> L50
            if (r6 == 0) goto L4f
        L4c:
            r6.close()
        L4f:
            return r5
        L50:
            r0 = move-exception
            r5 = r6
        L52:
            if (r5 == 0) goto L57
            r5.close()
        L57:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C813330Voe.LJII(java.lang.String, java.lang.String):java.lang.String");
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, C813000Vo7 c813000Vo7) {
        CallbackContextCarrier.captureAndSet(c813000Vo7);
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.FALSE, c813000Vo7};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(1124207227);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, false, c813000Vo7);
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0056: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:50659414), block:B:21:0x0056 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051 A[PHI: r5 r6
      0x0051: PHI (r5v4 java.lang.String) = (r5v3 java.lang.String), (r5v8 java.lang.String) binds: [B:17:0x004f, B:10:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0051: PHI (r6v3 android.database.Cursor) = (r6v2 android.database.Cursor), (r6v4 android.database.Cursor) binds: [B:17:0x004f, B:10:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJ(java.lang.String r8, java.lang.String r9, java.lang.String r10) throws java.lang.Throwable {
        /*
            r7 = this;
            r5 = 0
            java.lang.String r2 = "sign"
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            r1.<init>()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            java.lang.String r0 = "unsigned"
            r1.put(r0, r8)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            java.lang.String r0 = "path"
            r1.put(r0, r9)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            java.lang.String r0 = "sign_type"
            r1.put(r0, r10)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            android.net.Uri r0 = r7.LIZIZ(r2, r1)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            android.database.Cursor r6 = r7.LJFF(r0)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            if (r6 == 0) goto L35
            boolean r1 = r6.moveToFirst()     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L55
            r0 = 1
            if (r1 != r0) goto L35
            java.lang.String r0 = "encoded_signed"
            int r0 = r6.getColumnIndexOrThrow(r0)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L55
            java.lang.String r5 = r6.getString(r0)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L55
            goto L35
        L33:
            r4 = move-exception
            goto L3c
        L35:
            if (r6 == 0) goto L54
            goto L51
        L38:
            r0 = move-exception
            goto L57
        L3a:
            r4 = move-exception
            r6 = r5
        L3c:
            java.lang.String r3 = "c.b.a.sd.bdticketguard.TicketGuardProviderHelper"
            java.lang.String r2 = "getBase64Signed"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L55
            java.lang.String r2 = "TicketGuardProvider"
            java.lang.String r1 = "sign from provider failed"
            r0 = 6
            X.C812910Vny.LIZJ(r0, r2, r1, r4)     // Catch: java.lang.Throwable -> L55
            if (r6 == 0) goto L54
        L51:
            r6.close()
        L54:
            return r5
        L55:
            r0 = move-exception
            r5 = r6
        L57:
            if (r5 == 0) goto L5c
            r5.close()
        L5c:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C813330Voe.LJ(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    public final void LJI(String str, String str2, Function2<? super InitTask, ? super InterfaceC812750Vni, Unit> function2) {
        if (!this.LIZJ) {
            InitTask.Companion.getClass();
            InitTask initTask = InitTask.statusMap.get(str);
            if (initTask == null) {
                Intrinsics.throwNpe();
            }
            function2.invoke(initTask, C812840Vnr.LIZIZ);
            return;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        this.LIZIZ.LIZ.put(string, TuplesKt.to(str, function2));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", str);
        linkedHashMap.put(Scene.SCENE_SERVICE, str2);
        linkedHashMap.put("id", string);
        LJFF(LIZIZ("query_load", linkedHashMap));
    }
}
