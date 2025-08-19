package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.experiment.FollowLiveBubbleInsertUnbindExp;
import com.ss.android.ugc.aweme.feed.model.FollowSkylightRefreshStatusAndAction;
import com.ss.android.ugc.aweme.follow.monitor.FollowSkyLightLogger;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13xt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20223413xt {
    public final String LIZ = "Component";
    public C202386140v LIZIZ;
    public C202385140u LIZJ;
    public AnonymousClass1417 LIZLLL;

    public final boolean LIZLLL() {
        boolean z;
        AnonymousClass1417 anonymousClass1417 = this.LIZLLL;
        if (anonymousClass1417 != null) {
            z = anonymousClass1417.LJIL;
        } else {
            z = false;
        }
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invoke is showing: ");
        sb.append(z);
        LIZJ(str, StringBuilderCache.release(sb));
        return z;
    }

    public final void LIZIZ(boolean z) {
        if (LIZLLL()) {
            AnonymousClass1417 anonymousClass1417 = this.LIZLLL;
            if (anonymousClass1417 == null) {
                String str = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("toggleLiveSkyLightTopContainer return, mSkyLightHelper=");
                sb.append(this.LIZLLL);
                LIZJ(str, StringBuilderCache.release(sb));
            } else {
                anonymousClass1417.LJIJI(false, false, false, false, false);
            }
            LIZJ(this.LIZ, "hide showing container.");
        }
        AnonymousClass1417 anonymousClass14172 = this.LIZLLL;
        if (anonymousClass14172 != null && z) {
            anonymousClass14172.LJIJ(true, true);
        } else {
            String str2 = this.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("toggleLiveSkyLightBtn return, mSkyLightHelper=");
            sb2.append(this.LIZLLL);
            sb2.append(",isViewValid= ");
            sb2.append(z);
            LIZJ(str2, StringBuilderCache.release(sb2));
        }
        LIZJ(this.LIZ, "hideSkyLightAndShowSkyLightButton done.");
    }

    public static void LIZJ(String str, String str2) {
        FollowSkyLightLogger followSkyLightLogger = FollowSkyLightLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("From[");
        sb.append(str);
        sb.append("] - ");
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        followSkyLightLogger.getClass();
        FollowSkyLightLogger.LIZ(strRelease);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(androidx.fragment.app.FragmentActivity r4, com.ss.android.ugc.aweme.feed.model.FollowSkylightRefreshStatusAndAction r5) {
        /*
            boolean r0 = X.AnonymousClass1417.LJJIIJZLJL
            r3 = 1
            if (r0 == 0) goto Lf
            java.lang.String r0 = X.C20234513zg.f4125O
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lf
            r5.isRefreshWithOuterPush = r3
        Lf:
            boolean r0 = X.AnonymousClass1417.LJJIIJZLJL
            if (r0 == 0) goto L15
            r5.isRefreshWithColdStart = r3
        L15:
            if (r4 == 0) goto L6c
            X.13sv r0 = X.C782140UfR.LIZ(r4)
            X.13xu r2 = r0.c
            java.lang.String r1 = r2.LIZ
            r0 = 0
            r2.LIZ = r0
            if (r1 != 0) goto L26
            java.lang.String r1 = ""
        L26:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L2e
            r5.isRefreshFromOftenWatchPush = r3
        L2e:
            boolean r0 = r5.forceForbiddenShowSkylight
            r1 = 0
            if (r0 != 0) goto L74
            boolean r0 = r2.LIZLLL
            r2.LIZLLL = r1
            if (r0 != 0) goto L74
            r0 = 0
        L3a:
            r5.forceForbiddenShowSkylight = r0
            boolean r0 = X.AnonymousClass1417.LJJIIJZLJL
            if (r0 == 0) goto L6c
            boolean r0 = com.ss.android.ugc.aweme.follow.preload.FollowFeedRequestViewModel.g
            com.ss.android.ugc.aweme.follow.preload.FollowFeedRequestViewModel r0 = X.C782100UfN.LIZ(r4)
            boolean r0 = r0.d
            if (r0 == 0) goto L6d
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.SpecialFollowInsertExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r3) goto L64
            com.ss.android.ugc.aweme.follow.preload.FollowFeedRequestViewModel r0 = X.C782100UfN.LIZ(r4)
            java.lang.String r0 = r0.e
            int r0 = r0.length()
            if (r0 != 0) goto L6d
        L64:
            r5.forbidShowSkylightWithPush = r3
            com.ss.android.ugc.aweme.follow.preload.FollowFeedRequestViewModel r0 = X.C782100UfN.LIZ(r4)
            r0.d = r1
        L6c:
            return
        L6d:
            boolean r0 = r2.LJI
            r2.LJI = r1
            if (r0 == 0) goto L6c
            goto L64
        L74:
            r0 = 1
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20223413xt.LIZ(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.feed.model.FollowSkylightRefreshStatusAndAction):void");
    }

    public final void LJ(FragmentActivity fragmentActivity, FollowSkylightRefreshStatusAndAction refreshType, boolean z) {
        AnonymousClass1417 anonymousClass1417;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        if (this.LIZLLL != null) {
            if (refreshType.LIZ() == 2 && (((anonymousClass1417 = this.LIZLLL) != null && (anonymousClass1417.LJIL || anonymousClass1417.LJIIL())) || z)) {
                String str = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("refresh was been disallow by isLiveSkyLightShowing ");
                AnonymousClass1417 anonymousClass14172 = this.LIZLLL;
                Boolean boolValueOf2 = null;
                if (anonymousClass14172 != null) {
                    boolValueOf = Boolean.valueOf(anonymousClass14172.LJIL);
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                sb.append("; isRequesting ");
                AnonymousClass1417 anonymousClass14173 = this.LIZLLL;
                if (anonymousClass14173 != null) {
                    boolValueOf2 = Boolean.valueOf(anonymousClass14173.LJIIL());
                }
                sb.append(boolValueOf2);
                sb.append("; disallowRefresh ");
                sb.append(z);
                LIZJ(str, StringBuilderCache.release(sb));
                return;
            }
            LIZ(fragmentActivity, refreshType);
            C202386140v c202386140v = this.LIZIZ;
            if (c202386140v != null) {
                c202386140v.e = refreshType;
            }
            LIZJ(this.LIZ, "send skylight refresh request.");
            C20222713xm c20222713xm = (C20222713xm) FollowLiveBubbleInsertUnbindExp.LIZIZ.getValue();
            if (c20222713xm == null) {
                c20222713xm = FollowLiveBubbleInsertUnbindExp.LIZ;
            }
            if (c20222713xm.LIZIZ()) {
                AnonymousClass1417 anonymousClass14174 = this.LIZLLL;
                if (anonymousClass14174 != null) {
                    anonymousClass14174.LJIILJJIL(refreshType, C142P.LIZ.LJIILL());
                }
            } else {
                AnonymousClass1417 anonymousClass14175 = this.LIZLLL;
                if (anonymousClass14175 != null) {
                    anonymousClass14175.LJIILJJIL(refreshType, CollectionsKt__CollectionsKt.emptyList());
                }
            }
            C202385140u c202385140u = this.LIZJ;
            if (c202385140u != null) {
                c202385140u.LIZIZ();
            }
        }
    }
}
