package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0RVA, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RVA implements C0RVL {
    public C0RVN LIZ;
    public final List<C0RVL> LIZIZ = new ArrayList();

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, r3.getParentId()) != false) goto L15;
     */
    @Override // X.C0RVL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.sticker.dispatcher.ValidateResult LIZ(X.InterfaceC700130RRo r5, com.ss.android.ugc.effectmanager.effect.model.Effect r6) {
        /*
            r4 = this;
            java.lang.String r0 = "stickerDataManager"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            X.0RVN r0 = r4.LIZ
            if (r0 == 0) goto L43
            com.ss.android.ugc.effectmanager.effect.model.Effect r3 = r0.LIZ()
            if (r3 == 0) goto L43
            r2 = 0
            if (r6 == 0) goto L41
            java.lang.String r1 = r6.getEffectId()
        L16:
            java.lang.String r0 = r3.getEffectId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L30
            if (r6 == 0) goto L3f
            java.lang.String r1 = r6.getEffectId()
        L26:
            java.lang.String r0 = r3.getParentId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L43
        L30:
            X.0RVN r0 = r4.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.LIZIZ()
            com.ss.android.ugc.aweme.sticker.dispatcher.ValidateResult r1 = new com.ss.android.ugc.aweme.sticker.dispatcher.ValidateResult
            r0 = 0
            r1.<init>(r0, r2)
            return r1
        L3f:
            r1 = r2
            goto L26
        L41:
            r1 = r2
            goto L16
        L43:
            java.util.List<X.0RVL> r0 = r4.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r2 = r0.iterator()
        L4b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L60
            java.lang.Object r0 = r2.next()
            X.0RVL r0 = (X.C0RVL) r0
            com.ss.android.ugc.aweme.sticker.dispatcher.ValidateResult r1 = r0.LIZ(r5, r6)
            boolean r0 = r1.LIZ
            if (r0 != 0) goto L4b
            return r1
        L60:
            X.0RVC r0 = X.C0RVC.LIZ
            com.ss.android.ugc.aweme.sticker.dispatcher.ValidateResult r0 = r0.LIZ(r5, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0RVA.LIZ(X.0RRo, com.ss.android.ugc.effectmanager.effect.model.Effect):com.ss.android.ugc.aweme.sticker.dispatcher.ValidateResult");
    }
}
