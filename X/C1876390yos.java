package X;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yos, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1876390yos {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String status, String taskStep, String duration, String str) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(taskStep, "taskStep");
        Intrinsics.checkNotNullParameter(duration, "duration");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("status", status);
        linkedHashMap.put("task_step", taskStep);
        linkedHashMap.put("duration", duration);
        if (str != null) {
            linkedHashMap.put("error", str);
        }
        C1876530yp6.LIZIZ("toc_recommendTask_complete", linkedHashMap);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0023, code lost:
    
        if (r12 != null) goto L5;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r7, java.lang.String r8, java.lang.String r9, int r10, com.ss.android.ttve.model.VEMomentsBimResult r11, java.lang.Throwable r12) {
        /*
            java.lang.String r6 = "toc_bim_access"
            java.lang.String r0 = "status"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r5 = "duration"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r5)
            java.lang.String r4 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r4)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r2.put(r0, r7)
            r2.put(r5, r8)
            r2.put(r4, r9)
            java.lang.String r3 = "null"
            if (r11 == 0) goto L7c
            if (r12 == 0) goto L35
        L25:
            com.google.gson.Gson r0 = cn.everphoto.utils.GsonUtil.LIZ()
            java.lang.String r1 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r0, r12)
        L2d:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = "errorcode"
            r2.put(r0, r1)
        L35:
            X.C1876530yp6.LIZIZ(r6, r2)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r2.put(r5, r8)
            r2.put(r4, r9)
            java.lang.String r0 = "video"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            if (r0 == 0) goto L54
            java.lang.String r1 = "video_duration"
            java.lang.String r0 = java.lang.String.valueOf(r10)
            r2.put(r1, r0)
        L54:
            java.lang.String r1 = "error_code"
            java.lang.String r0 = "0"
            r2.put(r1, r0)
            if (r11 == 0) goto L5f
            if (r12 == 0) goto L76
        L5f:
            java.lang.String r0 = "-1"
            r2.put(r1, r0)
            if (r12 == 0) goto L6e
            com.google.gson.Gson r0 = cn.everphoto.utils.GsonUtil.LIZ()
            java.lang.String r3 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r0, r12)
        L6e:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.lang.String r0 = "error_msg"
            r2.put(r0, r3)
        L76:
            java.lang.String r0 = "smart_video_loading_analyse"
            X.C1876530yp6.LIZIZ(r0, r2)
            return
        L7c:
            if (r12 != 0) goto L25
            r1 = r3
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1876390yos.LIZ(java.lang.String, java.lang.String, java.lang.String, int, com.ss.android.ttve.model.VEMomentsBimResult, java.lang.Throwable):void");
    }

    public static void LIZJ(String status, String duration, String str, String imprId, String origin, Throwable th) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(imprId, "imprId");
        Intrinsics.checkNotNullParameter(origin, "origin");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("status", status);
        linkedHashMap.put("duration", duration);
        if (str != null) {
            linkedHashMap.put("template_count", str);
        }
        linkedHashMap.put("impr_id", imprId);
        if (th != null) {
            linkedHashMap.put("error", String.valueOf(th.getMessage()));
        }
        linkedHashMap.put("origin", origin);
        C1876530yp6.LIZIZ("toc_tim_access", linkedHashMap);
    }
}
