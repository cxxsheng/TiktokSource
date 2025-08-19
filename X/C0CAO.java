package X;

import com.bytedance.android.livesdk.message.model.IGiftIconFlashMessage;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CAO, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CAO extends C0CHR {
    public IGiftIconFlashMessage b;

    @Override // X.C0CHV
    public final void detach() {
    }

    @Override // X.C0CHV
    public final void LIZIZ() {
        C307980BvV c307980BvV = C311230C1u.LIZ;
        if (c307980BvV != null) {
            c307980BvV.LJLLLL(C0CAS.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0CAP
                @Override // X.InterfaceC308020BvZ
                public final void LIZ(AbstractC307990BvW store, Object obj) {
                    C0CAQ c0caq;
                    Intrinsics.checkNotNullParameter(store, "store");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("OnGiftIconFlash ");
                    sb.append(obj);
                    C307660Buz.LIZ("GiftIconFlashHandler", StringBuilderCache.release(sb), false);
                    C0CAO c0cao = this.LIZ;
                    IGiftIconFlashMessage iGiftIconFlashMessage = null;
                    if ((obj instanceof C0CAQ) && (c0caq = (C0CAQ) obj) != null) {
                        iGiftIconFlashMessage = c0caq.LIZ;
                    }
                    c0cao.b = iGiftIconFlashMessage;
                    c0cao.LJ();
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    @Override // X.C0CHR, X.C0CHV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C315210CHc LIZJ(java.util.List<X.C0CI6> r14) {
        /*
            r13 = this;
            java.lang.String r0 = "oldMergeDataList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r14, r0)
            r3.<init>(r0)
            java.util.Iterator r6 = r14.iterator()
            r8 = 0
            r2 = 0
            r4 = r8
        L17:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L7a
            java.lang.Object r7 = r6.next()
            X.0CI6 r7 = (X.C0CI6) r7
            com.bytedance.android.livesdk.message.model.IGiftIconFlashMessage r0 = r13.b
            r5 = 1
            if (r0 == 0) goto L77
            java.util.List r1 = r0.getUserIdStrings()
            if (r1 == 0) goto L77
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r7.LIZ
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L75
            java.lang.String r0 = r0.getIdString()
        L3a:
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            if (r0 != r5) goto L77
            java.util.HashMap r11 = new java.util.HashMap
            java.util.Map<java.lang.String, java.lang.Object> r0 = r7.LIZLLL
            r11.<init>(r0)
            java.lang.String r1 = "EXT_KEY_GIFT_ICON_FLASH"
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r11.put(r1, r0)
            r12 = 7
            r9 = r8
            r10 = r8
            X.0CI6 r2 = X.C0CI6.LIZ(r7, r8, r9, r10, r11, r12)
        L55:
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r2.LIZ
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L73
            java.lang.String r1 = r0.getIdString()
        L61:
            java.lang.String r0 = X.C307660Buz.LIZJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6e
            if (r2 == r7) goto L6e
            r4 = r2
        L6e:
            r3.add(r2)
            r2 = r5
            goto L17
        L73:
            r1 = r8
            goto L61
        L75:
            r0 = r8
            goto L3a
        L77:
            r5 = r2
            r2 = r7
            goto L55
        L7a:
            X.0CHc r0 = new X.0CHc
            r0.<init>(r2, r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CAO.LIZJ(java.util.List):X.0CHc");
    }
}
