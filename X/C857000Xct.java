package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.0Xct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857000Xct implements InterfaceC857020Xcv {
    public final InterfaceC857020Xcv LIZ;

    @Override // X.InterfaceC857020Xcv
    public final void LIZ() {
        try {
            this.LIZ.LIZ();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.os.com.ne.ConnectivityCompat", "registerForNetworkChanges", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C857000Xct(X.C856960Xcp r6) {
        /*
            r5 = this;
            r5.<init>()
            android.content.Context r2 = X.C0WE2.LIZIZ
            r1 = 0
            if (r2 == 0) goto L24
            java.lang.String r0 = "connectivity"
            java.lang.Object r2 = r2.getSystemService(r0)     // Catch: java.lang.RuntimeException -> L18
            boolean r0 = r2 instanceof android.net.ConnectivityManager     // Catch: java.lang.RuntimeException -> L18
            if (r0 != 0) goto L13
            r2 = r1
        L13:
            android.net.ConnectivityManager r2 = (android.net.ConnectivityManager) r2     // Catch: java.lang.RuntimeException -> L18
            if (r2 == 0) goto L24
            goto L27
        L18:
            r4 = move-exception
            java.lang.String r3 = "java/lang/RuntimeException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.os.com.ut.ap.ContextExtensionsKt"
            java.lang.String r0 = "getConnectivityManagerFrom"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L24:
            X.0Xcu r0 = new X.InterfaceC857020Xcv() { // from class: X.0Xcu
                @Override // X.InterfaceC857020Xcv
                public final void LIZ() {
                    /*
                        r0 = this;
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C857010Xcu.LIZ():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C857010Xcu.<init>():void");
                }

                static {
                    /*
                        X.0Xcu r0 = new X.0Xcu
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0Xcu) X.0Xcu.LIZ X.0Xcu
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C857010Xcu.<clinit>():void");
                }
            }
            goto L32
        L27:
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 24
            if (r1 < r0) goto L35
            X.0Xd5 r0 = new X.0Xd5
            r0.<init>(r2, r6)
        L32:
            r5.LIZ = r0
            return
        L35:
            X.0Xd4 r0 = new X.0Xd4
            r0.<init>(r2, r6)
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C857000Xct.<init>(X.0Xcp):void");
    }
}
