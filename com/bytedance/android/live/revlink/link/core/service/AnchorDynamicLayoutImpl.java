package com.bytedance.android.live.revlink.link.core.service;

import X.C1639270seQ;
import X.C17F4;
import X.C20974716vm;
import X.C20977116wA;
import X.C20977316wC;
import X.C20978216wL;
import X.InterfaceC20873116fO;
import X.InterfaceC20900416jn;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnchorDynamicLayoutImpl {
    public final InterfaceC20873116fO LIZ;
    public final AnchorLinkUserCenterV2 LIZIZ;
    public final C20977116wA LIZJ;
    public final C20974716vm LIZLLL;
    public final C20978216wL LJ;
    public final C20977316wC LJFF;

    public final String LIZ(String str) {
        IBaseUser user;
        String strLIZ;
        IAnchorLinkUser guestInfo = this.LIZIZ.getGuestInfo(null, str);
        if (guestInfo != null && (user = guestInfo.getUser()) != null && (strLIZ = C1639270seQ.LIZ(user)) != null) {
            return strLIZ;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:216:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x06b9  */
    /* JADX WARN: Type inference failed for: r3v29, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v31, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C20977416wD r38) {
        /*
            Method dump skipped, instructions count: 1724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.core.service.AnchorDynamicLayoutImpl.LIZJ(X.16wD):void");
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.16wL] */
    public AnchorDynamicLayoutImpl(C17F4 dynamicLayoutClient, InterfaceC20873116fO rtcDataContext, AnchorLinkUserCenterV2 anchorLinkUserCenter, C20977116wA anchorLayoutDataContext, final C20974716vm context) {
        Intrinsics.checkNotNullParameter(dynamicLayoutClient, "dynamicLayoutClient");
        Intrinsics.checkNotNullParameter(rtcDataContext, "rtcDataContext");
        Intrinsics.checkNotNullParameter(anchorLinkUserCenter, "anchorLinkUserCenter");
        Intrinsics.checkNotNullParameter(anchorLayoutDataContext, "anchorLayoutDataContext");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = rtcDataContext;
        this.LIZIZ = anchorLinkUserCenter;
        this.LIZJ = anchorLayoutDataContext;
        this.LIZLLL = context;
        this.LJ = new InterfaceC20900416jn(context) { // from class: X.16wL
            public final InterfaceC20900716jq a;

            @Override // X.InterfaceC20900416jn, X.InterfaceC20889516i2, X.InterfaceC20885716hQ
            public final InterfaceC20900716jq getContext() {
                return this.a;
            }

            @Override // X.InterfaceC20873516fS
            public final InterfaceC20901816k1 getLinkInstanceService() {
                return this.a;
            }

            @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
            public final InterfaceC20901616jz getContext() {
                return this.a;
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = context;
            }
        };
        this.LJFF = new C20977316wC(dynamicLayoutClient, rtcDataContext, anchorLinkUserCenter, context, new AnchorDynamicLayoutImpl$layoutSnapShotCollect$1(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C20977916wI LIZIZ(java.lang.String r17, X.C170L r18, int r19, int r20, java.lang.Integer r21, int r22, java.util.List r23, java.util.List r24, int r25, boolean r26) {
        /*
            X.16sZ r7 = new X.16sZ
            r1 = r18
            float r0 = r1.LJFF()
            r2 = r19
            float r3 = (float) r2
            float r0 = r0 * r3
            int r9 = (int) r0
            float r0 = r1.LJI()
            r2 = r20
            float r2 = (float) r2
            float r0 = r0 * r2
            int r10 = (int) r0
            int r10 = r10 + r25
            float r0 = r1.LJ()
            float r0 = r0 * r3
            int r11 = (int) r0
            float r0 = r1.LIZ()
            float r0 = r0 * r2
            int r12 = (int) r0
            if (r21 == 0) goto L8f
            int r13 = r21.intValue()
        L2a:
            int r13 = r13 - r22
            int r14 = r1.LJII()
            int r16 = r1.LIZJ()
            boolean r8 = r1.LIZLLL()
            r15 = r26
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r5 = 0
            if (r23 == 0) goto L61
            java.util.Iterator r3 = r23.iterator()
        L44:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L8d
            java.lang.Object r6 = r3.next()
            r0 = r6
            X.170M r0 = (X.C170M) r0
            int r2 = r0.LIZIZ()
            if (r21 == 0) goto L44
            int r0 = r21.intValue()
            if (r2 != r0) goto L44
        L5d:
            X.170M r6 = (X.C170M) r6
            if (r6 != 0) goto L62
        L61:
            r6 = r1
        L62:
            if (r24 == 0) goto L86
            java.util.Iterator r4 = r24.iterator()
        L68:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L82
            java.lang.Object r3 = r4.next()
            r0 = r3
            X.170M r0 = (X.C170M) r0
            int r2 = r0.LIZIZ()
            if (r21 == 0) goto L68
            int r0 = r21.intValue()
            if (r2 != r0) goto L68
            r5 = r3
        L82:
            X.170M r5 = (X.C170M) r5
            if (r5 != 0) goto L87
        L86:
            r5 = r1
        L87:
            X.16wI r0 = new X.16wI
            r0.<init>(r7, r1, r6, r5)
            return r0
        L8d:
            r6 = r5
            goto L5d
        L8f:
            r13 = 0
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.core.service.AnchorDynamicLayoutImpl.LIZIZ(java.lang.String, X.170L, int, int, java.lang.Integer, int, java.util.List, java.util.List, int, boolean):X.16wI");
    }
}
