package X;

import com.ss.android.ugc.aweme.bigcard.RecUserBigCardData;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.10eO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19338110eO extends AbstractC19338410eR {
    public static final Set<String> LJ = new LinkedHashSet();

    @Override // X.InterfaceC19365210il
    public final User LIZ(boolean z) {
        C19336510e8 c19336510e8 = C19336510e8.LIZ;
        RecUserBigCardData recUserBigCardData = C19336510e8.LIZIZ.get(C19337710eK.LIZJ(this.LIZIZ));
        if (recUserBigCardData != null) {
            return recUserBigCardData.LIZIZ(z);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038 A[PHI: r1
      0x0038: PHI (r1v4 java.lang.String) = (r1v2 java.lang.String), (r1v5 java.lang.String) binds: [B:16:0x0036, B:14:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC19365210il
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewHolderSelected(int r6) {
        /*
            r5 = this;
            r5.LIZ = r6
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LIZIZ
            java.lang.String r2 = X.C19337710eK.LIZJ(r0)
            X.10eN r0 = X.C19338010eN.LIZ
            r0.LIZJ(r2)
            java.lang.String r1 = r5.LIZLLL
            java.lang.String r0 = "homepage_hot"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r1 = 1
            if (r0 == 0) goto L43
            r4 = 1
        L19:
            java.util.Set<java.lang.String> r0 = X.C19338110eO.LJ
            boolean r0 = r0.add(r2)
            if (r0 == 0) goto L42
            boolean r0 = X.C786302vS.LIZ()
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r5.LIZIZ
            java.lang.String r2 = ""
            if (r3 == 0) goto L35
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r3.feedEventCardInfo
            if (r0 == 0) goto L35
            java.lang.String r1 = r0.businessId
            if (r1 != 0) goto L38
        L35:
            r1 = r2
            if (r3 == 0) goto L3f
        L38:
            java.lang.String r0 = r3.getAid()
            if (r0 == 0) goto L3f
            r2 = r0
        L3f:
            com.ss.android.ugc.aweme.bigcard.api.RecUserBigCardApiKt.LIZ(r4, r1, r2)
        L42:
            return
        L43:
            r4 = 2
            goto L19
        L45:
            com.ss.android.ugc.aweme.bigcard.api.RecUserBigCardApiKt.LIZIZ(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19338110eO.onViewHolderSelected(int):void");
    }
}
