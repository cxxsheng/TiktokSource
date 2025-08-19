package X;

import java.util.HashMap;

/* renamed from: X.0YjI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886450YjI {
    public static final HashMap<String, Boolean> LIZ = new HashMap<>();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001f A[PHI: r5
      0x001f: PHI (r5v4 java.lang.String) = (r5v0 java.lang.String), (r5v5 java.lang.String) binds: [B:9:0x001d, B:7:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d A[PHI: r5
      0x002d: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v4 java.lang.String), (r5v4 java.lang.String) binds: [B:9:0x001d, B:11:0x0025, B:13:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0030 A[PHI: r5 r8
      0x0030: PHI (r5v3 java.lang.String) = (r5v1 java.lang.String), (r5v4 java.lang.String) binds: [B:15:0x002e, B:13:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x0030: PHI (r8v2 java.lang.String) = (r8v0 java.lang.String), (r8v3 java.lang.String) binds: [B:15:0x002e, B:13:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r10, java.lang.Integer r11, com.google.gson.JsonObject r12, X.C0ZHL r13) {
        /*
            java.lang.String r0 = "btnType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r9 = ""
            r6 = r12
            if (r6 == 0) goto L1c
            java.lang.String r0 = "impr_id"
            com.google.gson.JsonElement r0 = r6.get(r0)
            if (r0 == 0) goto L1c
            java.lang.String r5 = r0.getAsString()
            if (r5 != 0) goto L1f
        L1c:
            r5 = r9
            if (r6 == 0) goto L2d
        L1f:
            java.lang.String r0 = "search_result_id"
            com.google.gson.JsonElement r0 = r6.get(r0)
            if (r0 == 0) goto L2d
            java.lang.String r8 = r0.getAsString()
            if (r8 != 0) goto L30
        L2d:
            r8 = r9
            if (r6 == 0) goto L3f
        L30:
            java.lang.String r0 = "token_type"
            com.google.gson.JsonElement r0 = r6.get(r0)
            if (r0 == 0) goto L3f
            java.lang.String r0 = r0.getAsString()
            if (r0 == 0) goto L3f
            r9 = r0
        L3f:
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
            r3.<init>()
            java.lang.String r0 = "add_more"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r0)
            if (r0 == 0) goto L60
            java.lang.String r0 = "click_view_more"
        L4e:
            r3.element = r0
            Y.ACallableS0S3500000_21 r1 = new Y.ACallableS0S3500000_21
            r10 = 0
            r4 = r13
            r7 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            java.util.concurrent.ExecutorService r0 = com.ss.android.ugc.aweme.thread.ThreadPoolHelper.getBackgroundExecutor()
            bolts.Task.call(r1, r0)
            return
        L60:
            java.lang.String r0 = "click_view_all"
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C886450YjI.LIZ(java.lang.String, java.lang.Integer, com.google.gson.JsonObject, X.0ZHL):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001f A[PHI: r5
      0x001f: PHI (r5v4 java.lang.String) = (r5v0 java.lang.String), (r5v5 java.lang.String) binds: [B:9:0x001d, B:7:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d A[PHI: r5
      0x002d: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v4 java.lang.String), (r5v4 java.lang.String) binds: [B:9:0x001d, B:11:0x0025, B:13:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0030 A[PHI: r5 r8
      0x0030: PHI (r5v3 java.lang.String) = (r5v1 java.lang.String), (r5v4 java.lang.String) binds: [B:15:0x002e, B:13:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x0030: PHI (r8v2 java.lang.String) = (r8v0 java.lang.String), (r8v3 java.lang.String) binds: [B:15:0x002e, B:13:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.String r10, java.lang.Integer r11, com.google.gson.JsonObject r12, X.C0ZHL r13) {
        /*
            java.lang.String r0 = "btnType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r9 = ""
            r6 = r12
            if (r6 == 0) goto L1c
            java.lang.String r0 = "impr_id"
            com.google.gson.JsonElement r0 = r6.get(r0)
            if (r0 == 0) goto L1c
            java.lang.String r5 = r0.getAsString()
            if (r5 != 0) goto L1f
        L1c:
            r5 = r9
            if (r6 == 0) goto L2d
        L1f:
            java.lang.String r0 = "search_result_id"
            com.google.gson.JsonElement r0 = r6.get(r0)
            if (r0 == 0) goto L2d
            java.lang.String r8 = r0.getAsString()
            if (r8 != 0) goto L30
        L2d:
            r8 = r9
            if (r6 == 0) goto L3f
        L30:
            java.lang.String r0 = "token_type"
            com.google.gson.JsonElement r0 = r6.get(r0)
            if (r0 == 0) goto L3f
            java.lang.String r0 = r0.getAsString()
            if (r0 == 0) goto L3f
            r9 = r0
        L3f:
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
            r3.<init>()
            java.lang.String r0 = "add_more"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r0)
            if (r0 == 0) goto L60
            java.lang.String r0 = "click_view_more"
        L4e:
            r3.element = r0
            Y.ACallableS0S3500000_21 r1 = new Y.ACallableS0S3500000_21
            r10 = 1
            r4 = r13
            r7 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            java.util.concurrent.ExecutorService r0 = com.ss.android.ugc.aweme.thread.ThreadPoolHelper.getBackgroundExecutor()
            bolts.Task.call(r1, r0)
            return
        L60:
            java.lang.String r0 = "click_view_all"
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C886450YjI.LIZIZ(java.lang.String, java.lang.Integer, com.google.gson.JsonObject, X.0ZHL):void");
    }
}
