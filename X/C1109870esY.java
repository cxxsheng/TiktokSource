package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0esY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109870esY {
    public static final C1109870esY LIZ = new C1109870esY();
    public static final ConcurrentHashMap<String, CopyOnWriteArrayList<InterfaceC1110430etS>> LIZIZ = new ConcurrentHashMap<>();
    public static final String LIZJ = String.valueOf(AppContextManager.INSTANCE.getAppId());
    public static volatile boolean LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:35:0x0062 A[Catch: Exception -> 0x008b, PHI: r6
      0x0062: PHI (r6v4 java.lang.String) = (r6v1 java.lang.String), (r6v5 java.lang.String) binds: [B:34:0x0060, B:32:0x005d] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x008b, blocks: (B:3:0x000a, B:7:0x0019, B:9:0x001f, B:22:0x003e, B:24:0x0044, B:31:0x0057, B:35:0x0062, B:38:0x006c, B:41:0x0073, B:44:0x0079, B:47:0x0082, B:27:0x004c, B:17:0x002f, B:19:0x0037), top: B:55:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a A[PHI: r6
      0x006a: PHI (r6v3 java.lang.String) = (r6v1 java.lang.String), (r6v4 java.lang.String) binds: [B:34:0x0060, B:36:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData LIZ(org.json.JSONObject r9, X.C1109880esZ r10) {
        /*
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "pitayaData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "origin_event_params"
            org.json.JSONObject r2 = r9.optJSONObject(r0)     // Catch: java.lang.Exception -> L8b
            java.lang.String r3 = r10.LJFF()     // Catch: java.lang.Exception -> L8b
            java.lang.String r8 = ""
            if (r3 != 0) goto L19
            r3 = r8
        L19:
            java.lang.String r4 = r10.LIZIZ()     // Catch: java.lang.Exception -> L8b
            if (r4 == 0) goto L26
            boolean r0 = kotlin.text.StringsKt.isBlank(r4)     // Catch: java.lang.Exception -> L8b
            if (r0 != 0) goto L26
            goto L28
        L26:
            r0 = 1
            goto L29
        L28:
            r0 = 0
        L29:
            if (r0 != 0) goto L2d
            if (r4 != 0) goto L3e
        L2d:
            if (r2 == 0) goto L37
            java.lang.String r0 = "enter_from"
            java.lang.String r4 = r2.optString(r0)     // Catch: java.lang.Exception -> L8b
            if (r4 != 0) goto L3e
        L37:
            java.lang.String r4 = r10.LJFF()     // Catch: java.lang.Exception -> L8b
            if (r4 != 0) goto L3e
            r4 = r8
        L3e:
            java.lang.String r5 = r10.LIZJ()     // Catch: java.lang.Exception -> L8b
            if (r5 == 0) goto L4a
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)     // Catch: java.lang.Exception -> L8b
            if (r0 == 0) goto L55
        L4a:
            if (r2 == 0) goto L54
            java.lang.String r0 = "guide_style_type"
            java.lang.String r5 = r2.optString(r0)     // Catch: java.lang.Exception -> L8b
            if (r5 != 0) goto L55
        L54:
            r5 = r8
        L55:
            if (r2 == 0) goto L5f
            java.lang.String r0 = "pass_control_level"
            java.lang.String r6 = r2.optString(r0, r8)     // Catch: java.lang.Exception -> L8b
            if (r6 != 0) goto L62
        L5f:
            r6 = r8
            if (r2 == 0) goto L6a
        L62:
            java.lang.String r0 = "need_loading"
            java.lang.String r7 = r2.optString(r0)     // Catch: java.lang.Exception -> L8b
            if (r7 != 0) goto L6c
        L6a:
            java.lang.String r7 = "0"
        L6c:
            java.lang.String r0 = r10.LIZLLL()     // Catch: java.lang.Exception -> L8b
            if (r0 == 0) goto L73
            r8 = r0
        L73:
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch: java.lang.Exception -> L8b
            java.lang.String r1 = "{}"
            if (r2 == 0) goto L82
            java.lang.String r0 = "extra_params"
            java.lang.String r0 = r2.optString(r0, r1)     // Catch: java.lang.Exception -> L8b
            if (r0 == 0) goto L82
            r1 = r0
        L82:
            r9.<init>(r1)     // Catch: java.lang.Exception -> L8b
            com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData r2 = new com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData     // Catch: java.lang.Exception -> L8b
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L8b
            return r2
        L8b:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.ug.leg.pit.des12"
            java.lang.String r2 = "pametred"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "parseMessageToRequestData has exception is "
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "DesktopAppInitHelper"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData r3 = new com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData
            java.lang.String r4 = ""
            java.lang.String r5 = ""
            r10 = 0
            java.lang.String r6 = "none_guide"
            java.lang.String r7 = ""
            java.lang.String r8 = "0"
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Default_"
            r2.append(r0)
            com.bytedance.ies.ugc.statisticlogger.DeviceidManager r0 = com.bytedance.ies.ugc.statisticlogger.DeviceidManager.INSTANCE
            java.lang.String r0 = r0.tryGetDeviceId()
            if (r0 != 0) goto Ld0
            java.lang.String r0 = "empty"
        Ld0:
            r2.append(r0)
            r0 = 95
            r2.append(r0)
            long r0 = java.lang.System.currentTimeMillis()
            r2.append(r0)
            java.lang.String r9 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1109870esY.LIZ(org.json.JSONObject, X.0esZ):com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData");
    }
}
