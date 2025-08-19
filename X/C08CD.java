package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08CD, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08CD {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZ() {
        Keva repo = Keva.getRepo("keva_recommend_to_friends_repo");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(long r6, java.lang.String r8) {
        /*
            com.bytedance.keva.Keva r1 = LIZ()
            java.lang.String r0 = ""
            java.lang.String r5 = r1.getString(r8, r0)
            if (r5 == 0) goto L43
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)     // Catch: java.lang.Exception -> L24
            if (r0 != 0) goto L43
            X.08AJ r0 = new X.08AJ     // Catch: java.lang.Exception -> L24
            r0.<init>()     // Catch: java.lang.Exception -> L24
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L24
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L24
            java.lang.Object r1 = r1.fromJson(r5, r0)     // Catch: java.lang.Exception -> L24
            goto L44
        L24:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.ui.mas1.ut.rec17"
            java.lang.String r2 = "isrec36"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r2 = "can not read or parse data to "
            java.lang.Class<java.util.ArrayList> r0 = java.util.ArrayList.class
            java.lang.String r1 = r0.getSimpleName()
            java.lang.String r0 = ", content="
            java.lang.String r1 = O.O.C(r2, r1, r0, r5)
            java.lang.String r0 = "KevaStoreGsonObjectError"
            com.ss.android.agilelogger.ALog.w(r0, r1, r4)
        L43:
            r1 = 0
        L44:
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            if (r1 != 0) goto L4d
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L4d:
            java.lang.Long r0 = java.lang.Long.valueOf(r6)
            boolean r0 = r1.contains(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C08CD.LIZIZ(long, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(long r12, java.lang.String r14) {
        /*
            com.bytedance.keva.Keva r1 = LIZ()
            java.lang.String r0 = ""
            java.lang.String r11 = r1.getString(r14, r0)
            r2 = 0
            java.lang.String r7 = ", content="
            java.lang.String r9 = "can not read or parse data to "
            java.lang.String r6 = "KevaStoreGsonObjectError"
            java.lang.String r10 = "1"
            java.lang.String r8 = "java/lang/Exception"
            java.lang.String r5 = "recrec2"
            java.lang.String r4 = "c.s.a.u.aw.f.ui.mas1.ut.rec17"
            if (r11 == 0) goto L52
            boolean r0 = kotlin.text.StringsKt.isBlank(r11)     // Catch: java.lang.Exception -> L33
            if (r0 != 0) goto L52
            X.08AK r0 = new X.08AK     // Catch: java.lang.Exception -> L33
            r0.<init>()     // Catch: java.lang.Exception -> L33
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L33
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L33
            java.lang.Object r3 = r1.fromJson(r11, r0)     // Catch: java.lang.Exception -> L33
            goto L53
        L33:
            r3 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r4, r5, r8, r10)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r9)
            java.lang.Class<java.util.ArrayList> r0 = java.util.ArrayList.class
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            r1.append(r7)
            r1.append(r11)
            java.lang.String r0 = r1.toString()
            com.ss.android.agilelogger.ALog.w(r6, r0, r3)
        L52:
            r3 = 0
        L53:
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            if (r3 != 0) goto L5c
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L5c:
            java.lang.Long r0 = java.lang.Long.valueOf(r12)
            boolean r0 = r3.contains(r0)
            if (r0 == 0) goto L67
            return
        L67:
            java.lang.Long r0 = java.lang.Long.valueOf(r12)
            r3.add(r0)
            int r1 = r3.size()
            r0 = 20
            if (r1 <= r0) goto L79
            r3.remove(r2)
        L79:
            com.bytedance.keva.Keva r1 = LIZ()
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r3)     // Catch: java.lang.Exception -> L85
            r1.storeString(r14, r0)     // Catch: java.lang.Exception -> L85
            return
        L85:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r8, r10)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r9)
            java.lang.Class<java.util.ArrayList> r0 = java.util.ArrayList.class
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            r1.append(r7)
            r1.append(r3)
            java.lang.String r0 = r1.toString()
            com.ss.android.agilelogger.ALog.w(r6, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C08CD.LIZJ(long, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0051  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(long r11, java.lang.String r13) {
        /*
            com.bytedance.keva.Keva r1 = LIZ()
            java.lang.String r0 = ""
            java.lang.String r3 = r1.getString(r13, r0)
            java.lang.String r7 = ", content="
            java.lang.String r9 = "can not read or parse data to "
            java.lang.String r6 = "KevaStoreGsonObjectError"
            java.lang.String r10 = "1"
            java.lang.String r8 = "java/lang/Exception"
            java.lang.String r5 = "remrec2"
            java.lang.String r4 = "c.s.a.u.aw.f.ui.mas1.ut.rec17"
            if (r3 == 0) goto L51
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)     // Catch: java.lang.Exception -> L32
            if (r0 != 0) goto L51
            X.08AL r0 = new X.08AL     // Catch: java.lang.Exception -> L32
            r0.<init>()     // Catch: java.lang.Exception -> L32
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L32
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L32
            java.lang.Object r3 = r1.fromJson(r3, r0)     // Catch: java.lang.Exception -> L32
            goto L52
        L32:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r8, r10)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r9)
            java.lang.Class<java.util.ArrayList> r0 = java.util.ArrayList.class
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            r1.append(r7)
            r1.append(r3)
            java.lang.String r0 = r1.toString()
            com.ss.android.agilelogger.ALog.w(r6, r0, r2)
        L51:
            r3 = 0
        L52:
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            if (r3 != 0) goto L5b
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L5b:
            java.lang.Long r0 = java.lang.Long.valueOf(r11)
            boolean r0 = r3.contains(r0)
            if (r0 != 0) goto L66
            return
        L66:
            java.lang.Long r0 = java.lang.Long.valueOf(r11)
            r3.remove(r0)
            com.bytedance.keva.Keva r1 = LIZ()
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r3)     // Catch: java.lang.Exception -> L79
            r1.storeString(r13, r0)     // Catch: java.lang.Exception -> L79
            return
        L79:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r8, r10)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r9)
            java.lang.Class<java.util.ArrayList> r0 = java.util.ArrayList.class
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            r1.append(r7)
            r1.append(r3)
            java.lang.String r0 = r1.toString()
            com.ss.android.agilelogger.ALog.w(r6, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C08CD.LIZLLL(long, java.lang.String):void");
    }
}
