package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Koy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC533250Koy implements InterfaceC714720Rtz {
    public final InterfaceC533260Koz LIZ;

    public AbstractC533250Koy(InterfaceC533260Koz genericEffectMessageSender) {
        Intrinsics.checkNotNullParameter(genericEffectMessageSender, "genericEffectMessageSender");
        this.LIZ = genericEffectMessageSender;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL(X.C533270Kp0 r6) {
        /*
            java.lang.String r5 = "onMessageReceived::interfaceName="
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r4 = r6.LIZLLL
            if (r4 == 0) goto L12
            int r0 = r4.length()     // Catch: java.lang.Exception -> L30
            if (r0 == 0) goto L12
            goto L14
        L12:
            r0 = 1
            goto L15
        L14:
            r0 = 0
        L15:
            if (r0 != 0) goto L3c
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L30
            r1.<init>(r4)     // Catch: java.lang.Exception -> L30
            java.lang.String r0 = "interface"
            java.lang.String r3 = r1.optString(r0)     // Catch: java.lang.Exception -> L30
            X.0GMl r2 = X.C418520GMl.LIZIZ     // Catch: java.lang.Exception -> L30
            java.lang.String r1 = "GenericEffectMessageBaseHandler"
            java.lang.String r0 = ", json="
            java.lang.String r0 = O.O.C(r5, r3, r0, r4)     // Catch: java.lang.Exception -> L30
            X.C1G59.LIZLLL(r2, r1, r0)     // Catch: java.lang.Exception -> L30
            return r3
        L30:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.st.mes.gen25"
            java.lang.String r2 = "gint10na"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L3c:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC533250Koy.LIZLLL(X.0Kp0):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LJ(X.C533270Kp0 r4) {
        /*
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = r4.LIZLLL
            if (r0 == 0) goto L11
            int r0 = r0.length()     // Catch: java.lang.Exception -> L1c
            if (r0 == 0) goto L11
            r0 = 0
            goto L12
        L11:
            r0 = 1
        L12:
            if (r0 != 0) goto L28
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L1c
            java.lang.String r0 = r4.LIZLLL     // Catch: java.lang.Exception -> L1c
            r1.<init>(r0)     // Catch: java.lang.Exception -> L1c
            return r1
        L1c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.st.mes.gen25"
            java.lang.String r2 = "gmejsonob"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L28:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC533250Koy.LJ(X.0Kp0):org.json.JSONObject");
    }

    public static void LJFF(AbstractC533250Koy abstractC533250Koy, long j, String arg3, boolean z, int i) {
        boolean z2 = z;
        if ((i & 8) != 0) {
            z2 = false;
        }
        abstractC533250Koy.getClass();
        Intrinsics.checkNotNullParameter(arg3, "arg3");
        C1DWT c1dwt = C1DWT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEffectMsg::msg=");
        sb.append(arg3);
        C1G59.LIZLLL(c1dwt, "GenericEffectMessageBaseHandler", StringBuilderCache.release(sb));
        abstractC533250Koy.LIZ.LIZ(arg3, 0L, j, z2);
    }
}
