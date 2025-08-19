package X;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* renamed from: X.0PCg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645190PCg implements InterfaceC645240PCl {
    public static final C645190PCg LIZ = new C645190PCg();
    public static List<C645230PCk> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public static Map<String, ? extends Object> LIZJ = MapsKt__MapsKt.emptyMap();
    public static JSONObject LIZLLL;
    public static boolean LJ;

    public final JSONObject LIZ() {
        if (LIZIZ.isEmpty()) {
            LIZLLL(false);
        }
        if (LIZJ.isEmpty()) {
            LIZJ(false);
        }
        if (LIZLLL == null) {
            LIZIZ(false);
        }
        LJ = true;
        return LIZLLL;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0037 A[Catch: all -> 0x004b, TryCatch #1 {all -> 0x004b, blocks: (B:9:0x001e, B:10:0x0031, B:12:0x0037, B:14:0x0043, B:15:0x0047), top: B:32:0x001e, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0069 A[Catch: all -> 0x0078, TryCatch #0 {, blocks: (B:4:0x0003, B:8:0x000f, B:18:0x005e, B:21:0x0065, B:23:0x0069, B:24:0x006d, B:17:0x004c, B:9:0x001e, B:10:0x0031, B:12:0x0037, B:14:0x0043, B:15:0x0047), top: B:30:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZJ(boolean r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            if (r6 != 0) goto Lf
            java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = X.C645190PCg.LIZJ     // Catch: java.lang.Throwable -> L78
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L78
            r0 = r0 ^ 1
            if (r0 == 0) goto Lf
            monitor-exit(r5)
            return
        Lf:
            java.lang.String r1 = "LiveEffectAbHelper"
            java.lang.String r0 = "begin build data from config setting"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)     // Catch: java.lang.Throwable -> L78
            X.0PCj r0 = X.C645220PCj.LIZ     // Catch: java.lang.Throwable -> L78
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L78
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L78
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L4b
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L4b
            java.util.HashMap r3 = new java.util.HashMap     // Catch: java.lang.Throwable -> L4b
            r3.<init>()     // Catch: java.lang.Throwable -> L4b
            java.util.Iterator r2 = r4.keys()     // Catch: java.lang.Throwable -> L4b
            java.lang.String r0 = "keys(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.lang.Throwable -> L4b
        L31:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L4b
            if (r0 == 0) goto L47
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L4b
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r0 = r4.opt(r1)     // Catch: java.lang.Throwable -> L4b
            if (r0 == 0) goto L31
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> L4b
            goto L31
        L47:
            kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> L4b
            goto L5e
        L4b:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.bro.ef.ut.liv91"
            java.lang.String r2 = "pre2abstrfconset"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L78
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r4)     // Catch: java.lang.Throwable -> L78
            kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> L78
        L5e:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r3)     // Catch: java.lang.Throwable -> L78
            if (r0 == 0) goto L65
            r3 = 0
        L65:
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch: java.lang.Throwable -> L78
            if (r3 != 0) goto L6d
            java.util.Map r3 = kotlin.collections.MapsKt.emptyMap()     // Catch: java.lang.Throwable -> L78
        L6d:
            X.C645190PCg.LIZJ = r3     // Catch: java.lang.Throwable -> L78
            java.lang.String r1 = "LiveEffectAbHelper"
            java.lang.String r0 = "end build data from config setting"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)     // Catch: java.lang.Throwable -> L78
            monitor-exit(r5)
            return
        L78:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C645190PCg.LIZJ(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017 A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:8:0x0009, B:10:0x0017, B:12:0x0029, B:14:0x0031, B:15:0x0052, B:16:0x0055), top: B:36:0x0009, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0072 A[Catch: all -> 0x00b4, TryCatch #0 {, blocks: (B:4:0x0003, B:19:0x006c, B:21:0x0072, B:22:0x0088, B:25:0x008f, B:27:0x0093, B:28:0x0098, B:18:0x005a, B:8:0x0009, B:10:0x0017, B:12:0x0029, B:14:0x0031, B:15:0x0052, B:16:0x0055), top: B:34:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0093 A[Catch: all -> 0x00b4, TryCatch #0 {, blocks: (B:4:0x0003, B:19:0x006c, B:21:0x0072, B:22:0x0088, B:25:0x008f, B:27:0x0093, B:28:0x0098, B:18:0x005a, B:8:0x0009, B:10:0x0017, B:12:0x0029, B:14:0x0031, B:15:0x0052, B:16:0x0055), top: B:34:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZIZ(boolean r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            if (r9 != 0) goto L9
            org.json.JSONObject r0 = X.C645190PCg.LIZLLL     // Catch: java.lang.Throwable -> Lb4
            if (r0 == 0) goto L9
            monitor-exit(r8)
            return
        L9:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L59
            r4.<init>()     // Catch: java.lang.Throwable -> L59
            java.util.List<X.0PCk> r0 = X.C645190PCg.LIZIZ     // Catch: java.lang.Throwable -> L59
            int r7 = r0.size()     // Catch: java.lang.Throwable -> L59
            r6 = 0
        L15:
            if (r6 >= r7) goto L55
            java.util.List<X.0PCk> r0 = X.C645190PCg.LIZIZ     // Catch: java.lang.Throwable -> L59
            java.lang.Object r0 = r0.get(r6)     // Catch: java.lang.Throwable -> L59
            X.0PCk r0 = (X.C645230PCk) r0     // Catch: java.lang.Throwable -> L59
            java.lang.String r5 = r0.LIZ     // Catch: java.lang.Throwable -> L59
            java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = X.C645190PCg.LIZJ     // Catch: java.lang.Throwable -> L59
            boolean r0 = r0.containsKey(r5)     // Catch: java.lang.Throwable -> L59
            if (r0 == 0) goto L52
            java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = X.C645190PCg.LIZJ     // Catch: java.lang.Throwable -> L59
            java.lang.Object r3 = r0.get(r5)     // Catch: java.lang.Throwable -> L59
            if (r3 == 0) goto L52
            java.lang.String r2 = "LiveEffectAbHelper"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L59
            r1.<init>()     // Catch: java.lang.Throwable -> L59
            java.lang.String r0 = "put via setting, "
            r1.append(r0)     // Catch: java.lang.Throwable -> L59
            r1.append(r5)     // Catch: java.lang.Throwable -> L59
            java.lang.String r0 = ": "
            r1.append(r0)     // Catch: java.lang.Throwable -> L59
            r1.append(r3)     // Catch: java.lang.Throwable -> L59
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L59
            com.bytedance.android.live.core.log.ALogger.i(r2, r0)     // Catch: java.lang.Throwable -> L59
            r4.put(r5, r3)     // Catch: java.lang.Throwable -> L59
        L52:
            int r6 = r6 + 1
            goto L15
        L55:
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L59
            goto L6c
        L59:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.bro.ef.ut.liv91"
            java.lang.String r2 = "loefabset"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lb4
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)     // Catch: java.lang.Throwable -> Lb4
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> Lb4
        L6c:
            java.lang.Throwable r3 = kotlin.Result.m1869exceptionOrNullimpl(r4)     // Catch: java.lang.Throwable -> Lb4
            if (r3 == 0) goto L88
            java.lang.String r2 = "LiveEffectAbHelper"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb4
            r1.<init>()     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = "load effect ab from config failed: "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lb4
            r1.append(r3)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> Lb4
            com.bytedance.android.live.core.log.ALogger.e(r2, r0)     // Catch: java.lang.Throwable -> Lb4
        L88:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)     // Catch: java.lang.Throwable -> Lb4
            if (r0 == 0) goto L8f
            r4 = 0
        L8f:
            org.json.JSONObject r4 = (org.json.JSONObject) r4     // Catch: java.lang.Throwable -> Lb4
            if (r4 != 0) goto L98
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lb4
            r4.<init>()     // Catch: java.lang.Throwable -> Lb4
        L98:
            X.C645190PCg.LIZLLL = r4     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r2 = "LiveEffectAbHelper"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb4
            r1.<init>()     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = "effectAbJson: "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lb4
            org.json.JSONObject r0 = X.C645190PCg.LIZLLL     // Catch: java.lang.Throwable -> Lb4
            r1.append(r0)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> Lb4
            com.bytedance.android.live.core.log.ALogger.i(r2, r0)     // Catch: java.lang.Throwable -> Lb4
            monitor-exit(r8)
            return
        Lb4:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C645190PCg.LIZIZ(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d A[Catch: all -> 0x005b, TryCatch #1 {all -> 0x005b, blocks: (B:9:0x001c, B:11:0x002d, B:13:0x0033, B:15:0x003b, B:16:0x0054, B:17:0x0057), top: B:34:0x001c, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0079 A[Catch: all -> 0x0088, TryCatch #0 {, blocks: (B:4:0x0003, B:8:0x000f, B:20:0x006e, B:23:0x0075, B:25:0x0079, B:26:0x007d, B:19:0x005c, B:9:0x001c, B:11:0x002d, B:13:0x0033, B:15:0x003b, B:16:0x0054, B:17:0x0057), top: B:32:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZLLL(boolean r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            if (r9 != 0) goto Lf
            java.util.List<X.0PCk> r0 = X.C645190PCg.LIZIZ     // Catch: java.lang.Throwable -> L88
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L88
            r0 = r0 ^ 1
            if (r0 == 0) goto Lf
            monitor-exit(r8)
            return
        Lf:
            java.lang.String r1 = "LiveEffectAbHelper"
            java.lang.String r0 = "begin build data from live core"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)     // Catch: java.lang.Throwable -> L88
            java.lang.String r0 = "live"
            java.lang.String r0 = com.bef.effectsdk.EffectABConfig.requestABInfoWithLicense(r0)     // Catch: java.lang.Throwable -> L88
            org.json.JSONArray r7 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L5b
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L5b
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L5b
            r6.<init>()     // Catch: java.lang.Throwable -> L5b
            int r5 = r7.length()     // Catch: java.lang.Throwable -> L5b
            r4 = 0
        L2b:
            if (r4 >= r5) goto L57
            org.json.JSONObject r3 = r7.optJSONObject(r4)     // Catch: java.lang.Throwable -> L5b
            if (r3 == 0) goto L54
            java.lang.String r0 = "key"
            java.lang.String r2 = r3.optString(r0)     // Catch: java.lang.Throwable -> L5b
            if (r2 == 0) goto L54
            java.lang.String r1 = "dataType"
            r0 = -1
            r3.optInt(r1, r0)     // Catch: java.lang.Throwable -> L5b
            java.lang.String r1 = "description"
            java.lang.String r0 = ""
            java.lang.String r1 = r3.optString(r1, r0)     // Catch: java.lang.Throwable -> L5b
            X.0PCk r0 = new X.0PCk     // Catch: java.lang.Throwable -> L5b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L5b
            r0.<init>(r2, r1)     // Catch: java.lang.Throwable -> L5b
            r6.add(r0)     // Catch: java.lang.Throwable -> L5b
        L54:
            int r4 = r4 + 1
            goto L2b
        L57:
            kotlin.Result.m1866constructorimpl(r6)     // Catch: java.lang.Throwable -> L5b
            goto L6e
        L5b:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.bro.ef.ut.liv91"
            java.lang.String r2 = "pre2abstrflivcor"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L88
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r4)     // Catch: java.lang.Throwable -> L88
            kotlin.Result.m1866constructorimpl(r6)     // Catch: java.lang.Throwable -> L88
        L6e:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r6)     // Catch: java.lang.Throwable -> L88
            if (r0 == 0) goto L75
            r6 = 0
        L75:
            java.util.ArrayList r6 = (java.util.ArrayList) r6     // Catch: java.lang.Throwable -> L88
            if (r6 != 0) goto L7d
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Throwable -> L88
        L7d:
            X.C645190PCg.LIZIZ = r6     // Catch: java.lang.Throwable -> L88
            java.lang.String r1 = "LiveEffectAbHelper"
            java.lang.String r0 = "end build data from live core"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)     // Catch: java.lang.Throwable -> L88
            monitor-exit(r8)
            return
        L88:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C645190PCg.LIZLLL(boolean):void");
    }
}
