package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.03X1, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03X1 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("btn_not_consumed_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.bytedance.keva.Keva r11, java.lang.String r12, kotlin.jvm.functions.Function1 r13) {
        /*
            java.lang.String r0 = ""
            java.lang.String r10 = r11.getString(r12, r0)
            java.lang.String r6 = ", content="
            java.lang.String r8 = "can not read or parse data to "
            java.lang.String r5 = "KevaStoreGsonObjectError"
            java.lang.String r9 = "1"
            java.lang.String r7 = "java/lang/Exception"
            java.lang.String r4 = "prkeli"
            java.lang.String r1 = "c.s.a.u.aw.f.bot1.fra1.str.fee60"
            if (r10 == 0) goto L4f
            boolean r0 = kotlin.text.StringsKt.isBlank(r10)     // Catch: java.lang.Exception -> L30
            if (r0 != 0) goto L4f
            X.03X2 r0 = new X.03X2     // Catch: java.lang.Exception -> L30
            r0.<init>()     // Catch: java.lang.Exception -> L30
            com.google.gson.Gson r2 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L30
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L30
            java.lang.Object r3 = r2.fromJson(r10, r0)     // Catch: java.lang.Exception -> L30
            if (r3 != 0) goto L56
            goto L4f
        L30:
            r3 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r4, r7, r9)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r8)
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.String r0 = r0.getSimpleName()
            r2.append(r0)
            r2.append(r6)
            r2.append(r10)
            java.lang.String r0 = r2.toString()
            com.ss.android.agilelogger.ALog.w(r5, r0, r3)
        L4f:
            com.ss.android.ugc.aweme.feed.api.recent_gids.MaxSizeList r3 = new com.ss.android.ugc.aweme.feed.api.recent_gids.MaxSizeList
            r0 = 20
            r3.<init>(r0)
        L56:
            r13.invoke(r3)
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r3)     // Catch: java.lang.Exception -> L61
            r11.storeString(r12, r0)     // Catch: java.lang.Exception -> L61
            return
        L61:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r1, r4, r7, r9)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r8)
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            r1.append(r6)
            r1.append(r3)
            java.lang.String r0 = r1.toString()
            com.ss.android.agilelogger.ALog.w(r5, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C03X1.LIZIZ(com.bytedance.keva.Keva, java.lang.String, kotlin.jvm.functions.Function1):void");
    }
}
