package X;

import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.dito.model.BaseDitoModel;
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

/* renamed from: X.0zqR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915800zqR {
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
        Gson gson = C1912680zlP.LIZJ();
        Intrinsics.checkNotNullParameter(gson, "gson");
        try {
            objCreateFailure = FastJSONObject.anyToJSONObject(gson, obj);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.dit.pe.ExtUtilsKt", "tjsonob", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1916390zrO.LIZ.e("DitoPerformance", "toJSONObject Error." + thM1869exceptionOrNullimpl.getMessage() + ',' + Log.getStackTraceString(thM1869exceptionOrNullimpl));
            objCreateFailure = null;
        }
        return (JSONObject) objCreateFailure;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c7 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:16:0x002d, B:18:0x003f, B:25:0x004e, B:30:0x0059, B:32:0x0061, B:37:0x006c, B:38:0x007e, B:40:0x0085, B:42:0x0098, B:45:0x009e, B:49:0x00dc, B:54:0x00e7, B:55:0x00e9, B:46:0x00c7), top: B:79:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e7 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:16:0x002d, B:18:0x003f, B:25:0x004e, B:30:0x0059, B:32:0x0061, B:37:0x006c, B:38:0x007e, B:40:0x0085, B:42:0x0098, B:45:0x009e, B:49:0x00dc, B:54:0x00e7, B:55:0x00e9, B:46:0x00c7), top: B:79:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJ(X.C1910330zhc r14) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1915800zqR.LJ(X.0zhc):java.lang.String");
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

    /* JADX WARN: Removed duplicated region for block: B:47:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZIZ(androidx.lifecycle.Observer r10, boolean r11) {
        /*
            java.lang.String r1 = "objClazz.declaredFields"
            java.lang.String r0 = "obj"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.Class r9 = r10.getClass()
            boolean r0 = r10 instanceof X.C0PDF
            if (r0 == 0) goto L18
            X.0PDF r10 = (X.C0PDF) r10
            androidx.lifecycle.Observer<T> r0 = r10.a
            java.lang.String r0 = LIZIZ(r0, r11)
            return r0
        L18:
            boolean r0 = r10 instanceof X.InterfaceC1911430zjO
            if (r0 == 0) goto L23
            X.0zjO r10 = (X.InterfaceC1911430zjO) r10
            java.lang.String r0 = r10.getName()
            return r0
        L23:
            boolean r0 = r9.isAnonymousClass()
            java.lang.String r5 = "objClazz.name"
            if (r0 == 0) goto Le0
            if (r11 == 0) goto Le0
            r6 = 0
            java.lang.reflect.Field[] r0 = r9.getDeclaredFields()     // Catch: java.lang.Throwable -> L9a
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)     // Catch: java.lang.Throwable -> L9a
            int r0 = r0.length     // Catch: java.lang.Throwable -> L9a
            r8 = 1
            r7 = 0
            if (r0 != 0) goto L3b
            goto L3d
        L3b:
            r0 = 0
            goto L3e
        L3d:
            r0 = 1
        L3e:
            r0 = r0 ^ 1
            if (r0 == 0) goto L7e
            java.lang.Class r4 = r9.getEnclosingClass()     // Catch: java.lang.Throwable -> L9a
            if (r4 != 0) goto L4c
            java.lang.String r4 = r9.getName()     // Catch: java.lang.Throwable -> L9a
        L4c:
            java.lang.reflect.Field[] r3 = r9.getDeclaredFields()     // Catch: java.lang.Throwable -> L9a
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)     // Catch: java.lang.Throwable -> L9a
            int r2 = r3.length     // Catch: java.lang.Throwable -> L9a
        L54:
            if (r7 >= r2) goto L65
            r1 = r3[r7]     // Catch: java.lang.Throwable -> L9a
            java.lang.Class r0 = r1.getType()     // Catch: java.lang.Throwable -> L9a
            boolean r0 = r0.equals(r4)     // Catch: java.lang.Throwable -> L9a
            if (r0 != 0) goto L66
            int r7 = r7 + 1
            goto L54
        L65:
            r1 = r6
        L66:
            if (r1 == 0) goto L8e
            r1.setAccessible(r8)     // Catch: java.lang.Throwable -> L9a
            java.lang.Object r0 = r1.get(r10)     // Catch: java.lang.Throwable -> L9a
            if (r0 == 0) goto L7a
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Throwable -> L9a
            java.lang.String r1 = r0.getName()     // Catch: java.lang.Throwable -> L9a
            goto L7b
        L7a:
            r1 = r6
        L7b:
            if (r1 != 0) goto L96
            goto L8e
        L7e:
            java.lang.Class r0 = r9.getEnclosingClass()     // Catch: java.lang.Throwable -> L9a
            if (r0 == 0) goto L89
            java.lang.String r1 = r0.getName()     // Catch: java.lang.Throwable -> L9a
            goto L96
        L89:
            java.lang.String r1 = r9.getName()     // Catch: java.lang.Throwable -> L9a
            goto L96
        L8e:
            java.lang.Class r0 = r9.getEnclosingClass()     // Catch: java.lang.Throwable -> L9a
            java.lang.String r1 = r0.getName()     // Catch: java.lang.Throwable -> L9a
        L96:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L9a
            goto Lad
        L9a:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.dit.pe.ExtUtilsKt"
            java.lang.String r2 = "createObserverTargetName"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        Lad:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r1)
            if (r0 != 0) goto Lbb
            java.lang.String r0 = "runCatching {\n          …: objClazz.name\n        }"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r1 = (java.lang.String) r1
            return r1
        Lbb:
            X.0zrO r2 = X.C1916390zrO.LIZ
            java.lang.String r1 = "DitoDataObserver getObserverTargetName  error:"
            java.lang.String r0 = r0.getMessage()
            java.lang.String r1 = O.O.C(r1, r0)
            java.lang.String r0 = "DitoDataObserver"
            r2.e(r0, r1)
            java.lang.Class r0 = r9.getEnclosingClass()
            if (r0 == 0) goto Ld6
            java.lang.String r6 = r0.getName()
        Ld6:
            if (r6 != 0) goto Ldf
            java.lang.String r6 = r9.getName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r5)
        Ldf:
            return r6
        Le0:
            java.lang.String r0 = r9.getName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1915800zqR.LIZIZ(androidx.lifecycle.Observer, boolean):java.lang.String");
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
        InterfaceC1915860zqX interfaceC1915860zqX = (InterfaceC1915860zqX) Dito.LIZ().LIZ(InterfaceC1915860zqX.class);
        if (interfaceC1915860zqX != null) {
            interfaceC1915860zqX.M2(traceDataMap, ditoViewModel);
        }
        Bundle arguments = ditoViewModel.a.getArguments();
        String sessionId = null;
        if (arguments != null && (string = arguments.getString("dito_pref_extra")) != null) {
            Gson gson = C1912680zlP.LIZJ();
            Intrinsics.checkNotNullParameter(gson, "gson");
            try {
                Object objFromJson = gson.fromJson(string, new TypeToken<Map<String, Object>>() { // from class: X.01ln
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "{\n        gson.fromJson(jsonStr, typeToken)\n    }");
                linkedHashMap = (Map) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.pe.ExtUtilsKt", "jsonStrToMap", "java/lang/Exception", ProfileManager.VERSION);
                C1916390zrO.LIZ.e("DitoPerformance", "json string parse error," + string + ',' + e.getMessage());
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
        String strName = ditoViewModel.G.name();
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
