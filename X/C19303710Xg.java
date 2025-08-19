package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.10Xg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19303710Xg implements InterfaceC19303210Xb {
    public static final C19303710Xg LIZ = new C19303710Xg();
    public static final List<Integer> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{16, 18, 33, 29, 28, 25, 37, 0});

    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    @Override // X.InterfaceC19303210Xb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(X.C19303610Xf r10) {
        /*
            r9 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.android.ugc.aweme.profile.model.User r5 = r10.LIZ
            r8 = 0
            if (r5 == 0) goto L5e
            com.ss.android.ugc.aweme.profile.model.FollowStatus r6 = r10.LIZIZ
            java.lang.String r3 = "unknown"
            if (r6 == 0) goto L5e
            com.ss.android.ugc.aweme.service.RelationService r0 = com.ss.android.ugc.aweme.service.RelationService.INSTANCE
            X.10Xu r0 = r0.remarkNameService()
            boolean r0 = r0.LIZ(r5)
            if (r0 == 0) goto L5e
            java.lang.String r0 = com.ss.android.ugc.aweme.userservice.api.UserNameUtils.LIZLLL(r5)
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            r0 = r0 ^ 1
            if (r0 != 0) goto L5e
            java.lang.String r1 = r10.LJ
            java.lang.String r0 = "dialog"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.promotion.api.campaign.service.SocialCampaignServiceObj r7 = com.ss.android.ugc.aweme.promotion.api.campaign.service.SocialCampaignServiceObj.INSTANCE
            com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignManager r2 = r7.getSocialCampaignManager()
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r4 = "topic"
            java.lang.String r0 = "scan_follow"
            r1.putString(r4, r0)
            boolean r0 = r2.isTaskActive(r1)
            if (r0 != 0) goto L5e
            com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignManager r2 = r7.getSocialCampaignManager()
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r0 = "follow"
            r1.putString(r4, r0)
            boolean r0 = r2.isTaskActive(r1)
            if (r0 == 0) goto L5f
        L5e:
            return r8
        L5f:
            X.10fH r4 = X.C19343610fH.LIZIZ
            X.0W3K r0 = r4.LIZIZ()
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L5e
            java.lang.String r1 = r10.LIZLLL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r0 != 0) goto Lc7
            java.lang.String r0 = "contact"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lc7
            java.lang.String r2 = r6.getMobileKey()
        L7f:
            if (r2 == 0) goto L5e
            boolean r0 = kotlin.text.StringsKt.isBlank(r2)
            if (r0 != 0) goto L5e
            java.lang.String r1 = r6.getUserId()
            java.lang.String r0 = r5.getUid()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L5e
            boolean r0 = r6.isFollowSuccess()
            if (r0 == 0) goto L5e
            int r1 = r5.getFollowStatus()
            if (r1 == 0) goto L5e
            r0 = 3
            if (r1 == r0) goto L5e
            r0 = 4
            if (r1 == r0) goto L5e
            X.0gED r0 = r4.LJIILJJIL()
            java.lang.String r0 = r0.LIZIZ(r2)
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != 0) goto L5e
            java.lang.String r1 = r10.LIZLLL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r0 != 0) goto L5e
            java.lang.String r0 = "recommend_card"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5e
            r8 = 1
            return r8
        Lc7:
            java.lang.String r2 = r5.mkey
            goto L7f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19303710Xg.LIZ(X.10Xf):boolean");
    }
}
