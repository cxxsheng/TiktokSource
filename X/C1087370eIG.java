package X;

import com.bd.im.model.share.ShareFunctionKey;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eIG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087370eIG extends AbstractC1089880eMJ {
    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return null;
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.im_share_panel_group_qr);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.GROUP_QR_CODE.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1141c8);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035 A[PHI: r7 r8 r9
      0x0035: PHI (r7v1 java.lang.String) = (r7v3 java.lang.String), (r7v4 java.lang.String) binds: [B:17:0x0033, B:15:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r8v1 java.lang.String) = (r8v3 java.lang.String), (r8v4 java.lang.String) binds: [B:17:0x0033, B:15:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r9v0 java.lang.String) = (r9v2 java.lang.String), (r9v3 java.lang.String) binds: [B:17:0x0033, B:15:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
    @Override // X.AbstractC1089880eMJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJJI() {
        /*
            r11 = this;
            X.0eJR r0 = r11.LIZ
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r4 = r0.LIZ
            android.content.Context r3 = r0.LIZIZ
            X.0eMH r0 = r0.LIZLLL
            r10 = 0
            if (r0 == 0) goto L44
            java.lang.String r6 = r0.LJIIL
        Ld:
            r2 = 0
            if (r4 == 0) goto L46
            if (r3 == 0) goto L46
            r1 = 1
            if (r6 == 0) goto L46
            int r0 = r6.length()
            if (r0 == 0) goto L46
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IExternalGroupService r5 = r0.getGroupService()
            X.0eJR r0 = r11.LIZ
            X.0eMH r0 = r0.LIZLLL
            if (r0 == 0) goto L41
            java.lang.String r7 = r0.LJIILIIL
            java.lang.String r8 = r0.LJIILJJIL
            java.lang.String r9 = r0.LJIILL
            if (r9 != 0) goto L35
        L31:
            java.lang.String r9 = ""
            if (r0 == 0) goto L37
        L35:
            com.bd.im.model.share.MobParams r10 = r0.LJIILLIIL
        L37:
            X.0eIR r0 = r5.LJJIL(r6, r7, r8, r9, r10)
            if (r0 == 0) goto L40
            r0.execute(r3, r4)
        L40:
            return r1
        L41:
            r7 = r10
            r8 = r10
            goto L31
        L44:
            r6 = r10
            goto Ld
        L46:
            java.lang.String r1 = "GenerateQrCodeFunction context or sharePackage or conversationId is null"
            r0 = 14
            X.C559630LqQ.LJFF(r1, r2, r2, r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1087370eIG.LJIIJJI():boolean");
    }
}
