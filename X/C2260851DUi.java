package X;

import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;

/* renamed from: X.1DUi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2260851DUi implements InterfaceC624950OWk {
    public final boolean LIZ;
    public final String LIZIZ;

    public final void LIZ(String str) {
        if (this.LIZ) {
            ECLogService.INSTANCE.tag(this.LIZIZ).v(str);
        }
    }

    @Override // X.InterfaceC624950OWk
    public final void logE(String str) {
        ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag(this.LIZIZ), str, null, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2260851DUi(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = "innerTag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r3.<init>()
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.service.IECHostService> r0 = com.bytedance.android.ec.host.api.service.IECHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.service.IECHostService r0 = (com.bytedance.android.ec.host.api.service.IECHostService) r0
            if (r0 == 0) goto L3c
            com.bytedance.android.ec.host.api.info.IECHostAppInfo r2 = r0.getIECHostAppInfo()
            r1 = 1
            if (r2 == 0) goto L3c
            boolean r0 = r2.isDebug()
            if (r0 == r1) goto L27
            boolean r0 = r2.isLocalTest()
            if (r0 != r1) goto L3c
        L27:
            r3.LIZ = r1
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Atomic_"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.LIZIZ = r0
            return
        L3c:
            r1 = 0
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2260851DUi.<init>(java.lang.String):void");
    }
}
