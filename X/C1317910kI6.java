package X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0kI6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317910kI6 {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static C1317980kID LIZIZ;

    public static C1317980kID LIZIZ() {
        if (!LIZ.get()) {
            return null;
        }
        return LIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ() {
        /*
            java.util.concurrent.atomic.AtomicBoolean r1 = X.C1317910kI6.LIZ
            r0 = 1
            boolean r0 = r1.getAndSet(r0)
            if (r0 == 0) goto La
            return
        La:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ValidAweme start init "
            r1.append(r0)
            X.0kID r0 = X.C1317910kI6.LIZIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1316930kGW.LJ(r0)
            X.0kHe r0 = X.C1317600kHb.LJJJJIZL
            r0.getClass()
            com.bytedance.keva.Keva r2 = X.C1317600kHb.LJJJJJ
            java.lang.String r0 = "access$getSRepo$cp(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r1 = "key_server_valid_aweme_cache"
            java.lang.String r0 = ""
            java.lang.String r5 = r2.getString(r1, r0)
            if (r5 == 0) goto L7a
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)     // Catch: java.lang.Exception -> L4d
            if (r0 != 0) goto L7a
            X.0kIU r0 = new X.0kIU     // Catch: java.lang.Exception -> L4d
            r0.<init>()     // Catch: java.lang.Exception -> L4d
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L4d
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L4d
            java.lang.Object r0 = r1.fromJson(r5, r0)     // Catch: java.lang.Exception -> L4d
            goto L7b
        L4d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.com6.pro1.ant.rem1.imp1.per2.dis13"
            java.lang.String r0 = "gser1valaw"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "can not read or parse data to "
            r1.<init>(r0)
            java.lang.Class<X.0kID> r0 = X.C1317980kID.class
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            java.lang.String r0 = ", content="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "DisplayStatePersistence"
            com.ss.android.agilelogger.ALog.w(r0, r1, r4)
        L7a:
            r0 = 0
        L7b:
            X.0kID r0 = (X.C1317980kID) r0
            X.C1317910kI6.LIZIZ = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1317910kI6.LIZ():void");
    }
}
