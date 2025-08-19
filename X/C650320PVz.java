package X;

import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PVz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C650320PVz implements C0PXP {
    public final KtvContext a;

    public C650320PVz(KtvContext ktvContext) {
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        this.a = ktvContext;
    }

    @Override // X.C0PXP
    public final void ad(C650240PVr result) {
        Intrinsics.checkNotNullParameter(result, "result");
        AbstractC650230PVq abstractC650230PVq = result.LIZIZ;
        if ((abstractC650230PVq instanceof C297100Bdx) || (abstractC650230PVq instanceof C0PW4)) {
            this.a.Ol1(abstractC650230PVq);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0052  */
    @Override // X.C0PXP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean je1(X.C650240PVr r4) {
        /*
            r3 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.0PVq r1 = r4.LIZIZ
            boolean r0 = r1 instanceof X.C297100Bdx
            r2 = 1
            if (r0 != 0) goto L66
            boolean r0 = r1 instanceof X.C0PW4
            if (r0 == 0) goto L69
            java.lang.String r1 = r1.LIZ()
            java.lang.Class<com.bytedance.android.live.user.IMiddlewareUserService> r0 = com.bytedance.android.live.user.IMiddlewareUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.user.IMiddlewareUserService r0 = (com.bytedance.android.live.user.IMiddlewareUserService) r0
            com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = r0.user()
            java.lang.String r0 = r0.getCurrentUserIdStr()
            r0.toString()
            r0.toString()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L52
            X.0PVq r1 = r4.LIZIZ
            X.0PW4 r1 = (X.C0PW4) r1
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = r3.a
            X.06ep r0 = r0.fl1()
            java.lang.Object r0 = r0.getValue()
            X.0PV5 r0 = (X.C0PV5) r0
            if (r0 == 0) goto L67
            X.0PUu r0 = r0.getRoomEntity()
            if (r0 == 0) goto L67
            java.lang.String r0 = r0.LIZ()
        L4c:
            boolean r0 = r1.LJIIJJI(r0)
            if (r0 != 0) goto L66
        L52:
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = r3.a
            X.04Zt r0 = r0.il1()
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 8
            if (r1 != r0) goto L69
        L66:
            return r2
        L67:
            r0 = 0
            goto L4c
        L69:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C650320PVz.je1(X.0PVr):boolean");
    }
}
