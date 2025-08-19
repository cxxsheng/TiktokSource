package X;

import com.bytedance.im.core.model.Message;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MXR, reason: invalid class name */
/* loaded from: classes6.dex */
public class C0MXR<T> implements InterfaceC1702790uIs, InterfaceC573180MTh {
    public static final Message LIZJ;
    public final Message LIZ;
    public final T LIZIZ;

    public boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        return false;
    }

    @Override // X.InterfaceC1702790uIs
    public boolean LIZIZ() {
        return this.LIZ.isSelf();
    }

    public T LIZLLL() {
        return LJ();
    }

    public final T LIZJ() {
        T t2 = this.LIZIZ;
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException("content is required");
    }

    static {
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        LIZJ = C20437114rG.LIZIZ.LIZ().build();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public T LJ() {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.split.mv_api.ksp.KspMsgContentResolver r3 = com.ss.android.ugc.aweme.split.mv_api.ksp.KspMsgContentResolver.LIZ
            com.bytedance.im.core.model.Message r2 = r8.LIZ
            java.lang.Class r1 = r8.getClass()
            r3.getClass()
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = r2 instanceof com.bytedance.im.core.model.Message
            r7 = 0
            if (r0 == 0) goto L3b
            r0 = r2
        L1b:
            if (r0 == 0) goto L5d
            java.util.Map<java.lang.Class<?>, java.lang.Class<?>> r0 = com.ss.android.ugc.aweme.split.mv_api.ksp.KspMsgContentResolver.LIZLLL
            java.lang.Object r6 = r0.get(r1)
            boolean r0 = r6 instanceof java.lang.Class
            if (r0 == 0) goto L39
            java.lang.Class r6 = (java.lang.Class) r6
        L29:
            if (r6 == 0) goto L5d
            r3.getClass()
            java.lang.String r5 = "1"
            java.lang.String r4 = "pa"
            java.lang.String r3 = "c.s.a.u.aw.spl15.mv_.ks.ksp"
            java.lang.String r0 = r2.getContent()
            goto L3d
        L39:
            r6 = r7
            goto L29
        L3b:
            r0 = r7
            goto L1b
        L3d:
            java.lang.Object r2 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJ(r6, r0)     // Catch: java.lang.Exception -> L42
            goto L4c
        L42:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            r2 = r7
        L4c:
            if (r2 != 0) goto L68
            java.lang.Object r2 = r6.newInstance()     // Catch: java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L5f
            goto L68
        L53:
            r1 = move-exception
            java.lang.String r0 = "java/lang/InstantiationException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r1)
            goto L68
        L5d:
            r2 = r7
            goto L68
        L5f:
            r1 = move-exception
            java.lang.String r0 = "java/lang/IllegalAccessException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r1)
        L68:
            if (r2 == 0) goto L6b
            return r2
        L6b:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MXR.LJ():java.lang.Object");
    }

    public C0MXR(Message msg, T t2) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = msg;
        if (msg != LIZJ) {
            if (t2 == null) {
                t2 = LIZLLL();
            }
        } else {
            t2 = null;
        }
        this.LIZIZ = t2;
    }
}
