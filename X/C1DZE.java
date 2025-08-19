package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.metrics.ShowVideoMetricsEvent;

/* renamed from: X.1DZE, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DZE {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, ShowVideoMetricsEvent showVideoMetricsEvent) {
        String strLJ;
        String str;
        VideoControl videoControl;
        AwemeStatus status;
        AwemeStatus.ReviewResult reviewResult;
        String string;
        AwemeStatus status2;
        AwemeStatus.ReviewResult reviewResult2;
        AwemeStatus.ReviewResult.ExtraEntity extraEntity;
        String str2 = "";
        if (aweme == null || (status2 = aweme.getStatus()) == null || (reviewResult2 = status2.getReviewResult()) == null || (extraEntity = reviewResult2.getExtraEntity()) == null || (strLJ = extraEntity.LJ()) == null) {
            strLJ = "";
        }
        showVideoMetricsEvent.LIZLLL("reason_brief", strLJ);
        if (aweme != null && (status = aweme.getStatus()) != null && (reviewResult = status.getReviewResult()) != null && (string = Integer.valueOf(reviewResult.getReviewStatus()).toString()) != null) {
            str2 = string;
        }
        showVideoMetricsEvent.LIZLLL("review_status", str2);
        if (aweme != null && (videoControl = aweme.getVideoControl()) != null && videoControl.timerStatus == 0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        showVideoMetricsEvent.LIZLLL("is_scheduled", str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034 A[PHI: r8
      0x0034: PHI (r8v4 java.lang.String) = (r8v0 java.lang.String), (r8v5 java.lang.String) binds: [B:16:0x0032, B:14:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056 A[PHI: r8
      0x0056: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v4 java.lang.String) binds: [B:16:0x0032, B:18:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(final X.AbstractC1331840keZ r12, X.C1DZD r13, final java.util.Set r14, final androidx.recyclerview.widget.RecyclerView.ViewHolder r15) {
        /*
            java.lang.String r0 = "alreadyReportAid"
            r11 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "holder"
            r4 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = r4 instanceof X.AbstractC874340YBp
            r5 = 0
            if (r0 == 0) goto L5b
            r0 = r4
            X.0kds r0 = (X.AbstractC1331410kds) r0
            T r7 = r0.a
            com.ss.android.ugc.aweme.feed.model.Aweme r7 = (com.ss.android.ugc.aweme.feed.model.Aweme) r7
        L18:
            if (r7 == 0) goto L70
            r3 = 0
            if (r13 == 0) goto L59
            java.lang.Boolean r0 = r13.isMyProfile()
            if (r0 == 0) goto L59
            boolean r2 = r0.booleanValue()
        L27:
            java.lang.String r9 = ""
            if (r13 == 0) goto L31
            java.lang.String r8 = r13.getTabName()
            if (r8 != 0) goto L34
        L31:
            r8 = r9
            if (r13 == 0) goto L56
        L34:
            java.lang.String r0 = r13.getUserId()
            if (r0 == 0) goto L56
            r9 = r0
        L3b:
            int r3 = r13.LJJJ()
        L3f:
            if (r13 == 0) goto L54
            X.0jk8 r5 = r13.Ld()
            X.1Dav r10 = r13.yb()
        L49:
            java.lang.String r0 = r7.getAid()
            boolean r0 = kotlin.collections.CollectionsKt.contains(r11, r0)
            if (r0 == 0) goto L65
            return
        L54:
            r10 = r5
            goto L49
        L56:
            if (r13 == 0) goto L3f
            goto L3b
        L59:
            r2 = 0
            goto L27
        L5b:
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder
            if (r0 == 0) goto L70
            r0 = r4
            com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder r0 = (com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r7 = r0.e
            goto L18
        L65:
            X.1DZb r1 = new X.1DZb
            r6 = r12
            r1.<init>()
            r0 = 300(0x12c, float:4.2E-43)
            com.ss.android.cloudcontrol.library.utils.Worker.postMain(r1, r0)
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1DZE.LIZIZ(X.0keZ, X.1DZD, java.util.Set, androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }
}
