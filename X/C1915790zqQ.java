package X;

import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0zqQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915790zqQ {
    public static final String LJFF(BaseDitoModel<?> baseDitoModel) {
        String str;
        Intrinsics.checkNotNullParameter(baseDitoModel, "<this>");
        Object objLJ = baseDitoModel.LJ("dito_custom_tag");
        if (!(objLJ instanceof String) || (str = (String) objLJ) == null) {
            String strLJ = LJ(baseDitoModel.LIZIZ);
            baseDitoModel.LJIIIZ(strLJ, "dito_custom_tag");
            return strLJ;
        }
        return str;
    }

    public static JSONObject LJI(Object obj) {
        Object objCreateFailure;
        Dito dito = Dito.LIZ;
        Gson gson = (Gson) Dito.LIZ().LIZ(Gson.class);
        if (gson == null) {
            gson = new Gson();
        }
        try {
            objCreateFailure = FastJSONObject.anyToJSONObject(gson, obj);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dit.pe.ExtUtilsKt", "tjsonob", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1916670zrq.LIZ.e("Dito", "toJSONObject Error." + thM1869exceptionOrNullimpl.getMessage() + ',' + Log.getStackTraceString(thM1869exceptionOrNullimpl));
            objCreateFailure = null;
        }
        return (JSONObject) objCreateFailure;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5 A[Catch: all -> 0x00f5, TryCatch #0 {all -> 0x00f5, blocks: (B:16:0x002d, B:18:0x003f, B:25:0x004e, B:30:0x0059, B:32:0x0061, B:37:0x006c, B:38:0x007e, B:40:0x0085, B:42:0x0096, B:45:0x009c, B:49:0x00da, B:54:0x00e5, B:55:0x00e7, B:46:0x00c5), top: B:79:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5 A[Catch: all -> 0x00f5, TryCatch #0 {all -> 0x00f5, blocks: (B:16:0x002d, B:18:0x003f, B:25:0x004e, B:30:0x0059, B:32:0x0061, B:37:0x006c, B:38:0x007e, B:40:0x0085, B:42:0x0096, B:45:0x009c, B:49:0x00da, B:54:0x00e5, B:55:0x00e7, B:46:0x00c5), top: B:79:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJ(X.C1910320zhb r14) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1915790zqQ.LJ(X.0zhb):java.lang.String");
    }

    public static final Long LIZ(Long l, Long l2) {
        if (l2 == null) {
            return null;
        }
        l2.longValue();
        if (l == null) {
            return null;
        }
        long jLongValue = l2.longValue();
        Intrinsics.checkNotNull(l);
        return Long.valueOf(jLongValue - l.longValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZIZ(androidx.lifecycle.Observer r10, boolean r11) {
        /*
            java.lang.String r1 = "getDeclaredFields(...)"
            java.lang.String r0 = "obj"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.Class r9 = r10.getClass()
            boolean r0 = r10 instanceof X.C0PDE
            if (r0 == 0) goto L18
            X.0PDE r10 = (X.C0PDE) r10
            androidx.lifecycle.Observer<T> r0 = r10.a
            java.lang.String r0 = LIZIZ(r0, r11)
            return r0
        L18:
            boolean r0 = r10 instanceof X.InterfaceC1911420zjN
            if (r0 == 0) goto L23
            X.0zjN r10 = (X.InterfaceC1911420zjN) r10
            java.lang.String r0 = r10.getName()
            return r0
        L23:
            boolean r0 = r9.isAnonymousClass()
            java.lang.String r4 = "getName(...)"
            if (r0 == 0) goto Ldd
            if (r11 == 0) goto Ldd
            java.lang.reflect.Field[] r0 = r9.getDeclaredFields()     // Catch: java.lang.Throwable -> L98
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)     // Catch: java.lang.Throwable -> L98
            int r0 = r0.length     // Catch: java.lang.Throwable -> L98
            r8 = 1
            r7 = 0
            if (r0 != 0) goto L3a
            goto L3c
        L3a:
            r0 = 0
            goto L3d
        L3c:
            r0 = 1
        L3d:
            r0 = r0 ^ 1
            if (r0 == 0) goto L7c
            java.lang.Class r6 = r9.getEnclosingClass()     // Catch: java.lang.Throwable -> L98
            if (r6 != 0) goto L4b
            java.lang.String r6 = r9.getName()     // Catch: java.lang.Throwable -> L98
        L4b:
            java.lang.reflect.Field[] r5 = r9.getDeclaredFields()     // Catch: java.lang.Throwable -> L98
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r1)     // Catch: java.lang.Throwable -> L98
            int r3 = r5.length     // Catch: java.lang.Throwable -> L98
        L53:
            r2 = 0
            if (r7 >= r3) goto L65
            r1 = r5[r7]     // Catch: java.lang.Throwable -> L98
            java.lang.Class r0 = r1.getType()     // Catch: java.lang.Throwable -> L98
            boolean r0 = r0.equals(r6)     // Catch: java.lang.Throwable -> L98
            if (r0 != 0) goto L66
            int r7 = r7 + 1
            goto L53
        L65:
            r1 = r2
        L66:
            if (r1 == 0) goto L8c
            r1.setAccessible(r8)     // Catch: java.lang.Throwable -> L98
            java.lang.Object r0 = r1.get(r10)     // Catch: java.lang.Throwable -> L98
            if (r0 == 0) goto L79
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Throwable -> L98
            java.lang.String r2 = r0.getName()     // Catch: java.lang.Throwable -> L98
        L79:
            if (r2 != 0) goto L94
            goto L8c
        L7c:
            java.lang.Class r0 = r9.getEnclosingClass()     // Catch: java.lang.Throwable -> L98
            if (r0 == 0) goto L87
            java.lang.String r2 = r0.getName()     // Catch: java.lang.Throwable -> L98
            goto L94
        L87:
            java.lang.String r2 = r9.getName()     // Catch: java.lang.Throwable -> L98
            goto L94
        L8c:
            java.lang.Class r0 = r9.getEnclosingClass()     // Catch: java.lang.Throwable -> L98
            java.lang.String r2 = r0.getName()     // Catch: java.lang.Throwable -> L98
        L94:
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L98
            goto Lab
        L98:
            r5 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.dit.pe.ExtUtilsKt"
            java.lang.String r2 = "createObserverTargetName"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r5)
            kotlin.Result.m1866constructorimpl(r2)
        Lab:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r2)
            if (r0 != 0) goto Lb9
            java.lang.String r0 = "getOrElse(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r2 = (java.lang.String) r2
            return r2
        Lb9:
            X.0zrq r2 = X.C1916670zrq.LIZ
            java.lang.String r1 = "DitoDataObserver getObserverTargetName  error:"
            java.lang.String r0 = r0.getMessage()
            java.lang.String r1 = O.O.C(r1, r0)
            java.lang.String r0 = "DitoDataObserver"
            r2.e(r0, r1)
            java.lang.Class r0 = r9.getEnclosingClass()
            if (r0 == 0) goto Ld5
            java.lang.String r0 = r0.getName()
            return r0
        Ld5:
            java.lang.String r0 = r9.getName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            return r0
        Ldd:
            java.lang.String r0 = r9.getName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1915790zqQ.LIZIZ(androidx.lifecycle.Observer, boolean):java.lang.String");
    }

    public static final void LIZLLL(Map traceDataMap, DitoViewModel ditoViewModel) {
        String bizCode;
        String pageKey;
        String id;
        String string;
        Map linkedHashMap;
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        Intrinsics.checkNotNullParameter(traceDataMap, "traceDataMap");
        Dito dito = Dito.LIZ;
        InterfaceC1915970zqi interfaceC1915970zqi = (InterfaceC1915970zqi) Dito.LIZ().LIZ(InterfaceC1915970zqi.class);
        if (interfaceC1915970zqi != null) {
            interfaceC1915970zqi.LLLLZ(traceDataMap, ditoViewModel);
        }
        Bundle arguments = ditoViewModel.a.getArguments();
        String sessionId = null;
        if (arguments != null && (string = arguments.getString("dito_pref_extra")) != null) {
            Gson gson = (Gson) Dito.LIZ().LIZ(Gson.class);
            if (gson == null) {
                gson = new Gson();
            }
            try {
                Object objFromJson = gson.fromJson(string, new TypeToken<Map<String, Object>>() { // from class: X.01ms
                }.getType());
                Intrinsics.checkNotNull(objFromJson);
                linkedHashMap = (Map) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dit.pe.ExtUtilsKt", "jsonStrToMap", "java/lang/Exception", ProfileManager.VERSION);
                C1916670zrq.LIZ.e("Dito", "json string parse error," + string + ',' + e.getMessage());
                linkedHashMap = new LinkedHashMap();
            }
            if (linkedHashMap != null) {
                traceDataMap.put("dito_extra_params", linkedHashMap);
            }
        }
        traceDataMap.put("dito_scene", ditoViewModel.d);
        DitoPageInfo ditoPageInfo = ditoViewModel.f;
        if (ditoPageInfo != null) {
            bizCode = ditoPageInfo.getBizCode();
        } else {
            bizCode = null;
        }
        traceDataMap.put("dito_biz_code", bizCode);
        DitoPageInfo ditoPageInfo2 = ditoViewModel.f;
        if (ditoPageInfo2 != null) {
            pageKey = ditoPageInfo2.getPageKey();
        } else {
            pageKey = null;
        }
        traceDataMap.put("dito_page_key", pageKey);
        DitoPageInfo ditoPageInfo3 = ditoViewModel.f;
        if (ditoPageInfo3 != null) {
            id = ditoPageInfo3.getId();
        } else {
            id = null;
        }
        traceDataMap.put("dito_page_entity_id", id);
        String strName = ditoViewModel.E.name();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = strName.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        traceDataMap.put("page_stage", lowerCase);
        DitoPageInfo ditoPageInfo4 = ditoViewModel.f;
        if (ditoPageInfo4 != null) {
            sessionId = ditoPageInfo4.getSessionId();
        }
        traceDataMap.put("dito_session_id", sessionId);
    }

    public static long LIZJ(long j, long j2, int i) {
        long jElapsedRealtime;
        if ((i & 1) != 0) {
            j2 = System.currentTimeMillis();
        }
        if ((i & 2) != 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            jElapsedRealtime = 0;
        }
        return j2 - (jElapsedRealtime - j);
    }
}
