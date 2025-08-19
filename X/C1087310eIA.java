package X;

import com.bd.im.model.share.ShareFunctionKey;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eIA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087310eIA extends AbstractC1089880eMJ {
    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return null;
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082dc3);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.IM_SHARE_GROUP_NUMBER.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113da5);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031 A[PHI: r1
      0x0031: PHI (r1v4 java.lang.String) = (r1v2 java.lang.String), (r1v5 java.lang.String) binds: [B:16:0x002f, B:14:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC1089880eMJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJJI() {
        /*
            r8 = this;
            X.0eJR r1 = r8.LIZ
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r7 = r1.LIZ
            X.0eMH r0 = r1.LIZLLL
            if (r0 == 0) goto L40
            java.lang.String r6 = r0.LJIIL
        La:
            android.content.Context r5 = r1.LIZIZ
            r2 = 0
            r4 = 1
            if (r6 == 0) goto L42
            int r0 = r6.length()
            if (r0 == 0) goto L42
            if (r7 == 0) goto L42
            if (r5 == 0) goto L42
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IExternalGroupService r3 = r0.getGroupService()
            X.0eJR r0 = r8.LIZ
            X.0eMH r0 = r0.LIZLLL
            java.lang.String r2 = ""
            if (r0 == 0) goto L2e
            java.lang.String r1 = r0.LJIILL
            if (r1 != 0) goto L31
        L2e:
            r1 = r2
            if (r0 == 0) goto L36
        L31:
            java.lang.String r0 = r0.LJIILL
            if (r0 == 0) goto L36
            r2 = r0
        L36:
            com.ss.android.ugc.aweme.im.share.group.GroupNumAction r0 = r3.LJIJ(r6, r1, r2)
            if (r0 == 0) goto L3f
            r0.execute(r5, r7)
        L3f:
            return r4
        L40:
            r6 = 0
            goto La
        L42:
            java.lang.String r1 = "CopyGroupNumberFunction context or sharePackage or conversationId is null"
            r0 = 14
            X.C559630LqQ.LJFF(r1, r2, r2, r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1087310eIA.LJIIJJI():boolean");
    }
}
