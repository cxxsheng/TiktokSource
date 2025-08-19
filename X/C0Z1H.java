package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.search.cachalot.CachalotDowngradeImpl;
import com.ss.ugc.android.cachalot.core.monitor.ICachalotDowngrade;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z1H, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z1H {
    public static final ICachalotDowngrade LIZ;
    public static final int LIZIZ;

    static {
        ICachalotDowngrade iCachalotDowngradeLIZLLL;
        int iLIZJ = 0;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICachalotDowngrade.class, false);
        if (serviceFromMap != null) {
            iCachalotDowngradeLIZLLL = (ICachalotDowngrade) serviceFromMap;
        } else {
            iCachalotDowngradeLIZLLL = CachalotDowngradeImpl.LIZLLL();
        }
        LIZ = iCachalotDowngradeLIZLLL;
        if (iCachalotDowngradeLIZLLL != null) {
            iLIZJ = iCachalotDowngradeLIZLLL.LIZJ();
        }
        LIZIZ = iLIZJ;
    }

    public static void LIZIZ(C0ZER cardInfo, int i, int i2, Throwable exception) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        Intrinsics.checkNotNullParameter(exception, "exception");
        CachalotALog.LIZJ("CachalotDowngrade", "mobError: ", exception);
        ICachalotDowngrade iCachalotDowngrade = LIZ;
        if (iCachalotDowngrade != null) {
            iCachalotDowngrade.LIZ(cardInfo, i, i2, exception);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004e A[PHI: r5
      0x004e: PHI (r5v5 com.ss.ugc.android.cachalot.core.model.FeedStructModel) = 
      (r5v1 com.ss.ugc.android.cachalot.core.model.FeedStructModel)
      (r5v9 com.ss.ugc.android.cachalot.core.model.FeedStructModel)
     binds: [B:50:0x00a5, B:21:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0ZER LIZ(com.ss.ugc.android.cachalot.core.model.FeedModel r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.Integer r13, com.ss.ugc.android.cachalot.core.model.FeedStructModel r14) {
        /*
            r5 = r14
            r8 = 0
            if (r9 == 0) goto Lad
            java.util.concurrent.CopyOnWriteArrayList r0 = r9.getBusinessData()
            if (r0 == 0) goto Lad
            java.util.Iterator r1 = r0.iterator()
        Le:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Laa
            java.lang.Object r4 = r1.next()
            r0 = r4
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = (com.ss.ugc.android.cachalot.core.model.BusinessDataItem) r0
            java.lang.String r0 = r0.getDataId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r10)
            if (r0 == 0) goto Le
        L25:
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r4 = (com.ss.ugc.android.cachalot.core.model.BusinessDataItem) r4
        L27:
            if (r5 != 0) goto La5
            if (r9 == 0) goto La8
            java.util.List r0 = r9.getFlatList()
            if (r0 == 0) goto La4
            java.util.Iterator r1 = r0.iterator()
        L35:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto La2
            java.lang.Object r5 = r1.next()
            r0 = r5
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r0
            java.lang.String r0 = r0.getDataId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r10)
            if (r0 == 0) goto L35
        L4c:
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r5 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r5
        L4e:
            java.util.concurrent.CopyOnWriteArrayList r0 = r9.getRenderInfo()
            if (r0 == 0) goto La8
            java.util.Iterator r3 = r0.iterator()
        L58:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto La0
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.ugc.android.cachalot.core.model.RenderInfoItem r0 = (com.ss.ugc.android.cachalot.core.model.RenderInfoItem) r0
            java.lang.String r1 = r0.LIZIZ()
            if (r5 == 0) goto L9e
            java.lang.String r0 = r5.getRenderId()
        L6f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L58
        L75:
            com.ss.ugc.android.cachalot.core.model.RenderInfoItem r2 = (com.ss.ugc.android.cachalot.core.model.RenderInfoItem) r2
        L77:
            if (r4 == 0) goto L9c
            java.lang.Integer r5 = r4.getType()
        L7d:
            if (r2 == 0) goto L9a
            java.lang.String r6 = r2.LIZJ()
        L83:
            if (r4 == 0) goto L98
            java.lang.String r7 = r4.getDataId()
        L89:
            if (r2 == 0) goto L8f
            java.lang.String r8 = r2.LIZIZ()
        L8f:
            X.0ZER r4 = new X.0ZER
            r9 = r12
            r10 = r11
            r11 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            return r4
        L98:
            r7 = r8
            goto L89
        L9a:
            r6 = r8
            goto L83
        L9c:
            r5 = r8
            goto L7d
        L9e:
            r0 = r8
            goto L6f
        La0:
            r2 = r8
            goto L75
        La2:
            r5 = r8
            goto L4c
        La4:
            r5 = r8
        La5:
            if (r9 == 0) goto La8
            goto L4e
        La8:
            r2 = r8
            goto L77
        Laa:
            r4 = r8
            goto L25
        Lad:
            r4 = r8
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Z1H.LIZ(com.ss.ugc.android.cachalot.core.model.FeedModel, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.ss.ugc.android.cachalot.core.model.FeedStructModel):X.0ZER");
    }
}
