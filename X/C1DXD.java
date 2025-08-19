package X;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.profile.model.ProfileAwemeExtKt;
import com.ss.android.ugc.aweme.profile.tab.util.ProfileWeakPostManager;
import com.ss.ugc.aweme.CreatorDiagnoseSturct;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DXD, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DXD {
    public static final List<AbstractC1040350d4Q<? extends InterfaceC961310b0w>> LIZIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1040350d4Q[]{new C1DXR(), new C2261481DWt(), new C1DXF(), new C1DXI(), new C1DXJ(), new C1DX6(), new C1DX5(), new C2261451DWq(), new C1DYI(), new C2261501DWv(), new C1DYL(), new C1DXX(), new C1DXB(), new C2261771DXw()});
    }

    public static final C1DXT LIZ(AbstractC1040350d4Q<? extends InterfaceC961310b0w> abstractC1040350d4Q) {
        Intrinsics.checkNotNullParameter(abstractC1040350d4Q, "<this>");
        return (C1DXT) abstractC1040350d4Q.LJIIIIZZ(C1DXT.class);
    }

    public static final String LIZLLL(Aweme aweme) {
        AwemeStatus.ReviewResult reviewResult;
        AwemeStatus.ReviewResult.ExtraEntity extraEntity;
        String strLJ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeStatus status = aweme.getStatus();
        if (status != null && (reviewResult = status.getReviewResult()) != null && (extraEntity = reviewResult.getExtraEntity()) != null && (strLJ = extraEntity.LJ()) != null) {
            return strLJ;
        }
        return "";
    }

    public static final int LJ(int i, Aweme aweme) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        FamiliarFeedService familiarFeedService = FamiliarFeedService.INSTANCE;
        if (familiarFeedService.getFamiliar24StoryService().LJI(aweme) && i == 0 && aweme.isStory()) {
            z = true;
        } else {
            z = false;
        }
        if (C21629519e6.LJIL(aweme) && !familiarFeedService.getFamiliar24StoryService().LIZJ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2) {
            return 1;
        }
        return 0;
    }

    public static final boolean LJFF(int i, Aweme data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (ProfileWeakPostManager.LIZ.LIZLLL()) {
            VideoControl videoControl = data.getVideoControl();
            if (videoControl != null && videoControl.timerStatus == 0 && ProfileAwemeExtKt.LIZJ(data, 5L, i)) {
                return true;
            }
            return false;
        }
        CreatorDiagnoseSturct creatorDiagnoseSturct = data.creatorDiagnose;
        if (creatorDiagnoseSturct != null && creatorDiagnoseSturct.getDiagnoseType() == 5) {
            return true;
        }
        return false;
    }

    public static final boolean LJI(int i, Context context, Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        VideoControl videoControl = aweme.getVideoControl();
        if ((!TextUtils.isEmpty(LIZJ(i, context, aweme, z)) || (videoControl != null && videoControl.timerStatus == 0)) && !LJFF(i, aweme)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZJ(int r9, android.content.Context r10, com.ss.android.ugc.aweme.feed.model.Aweme r11, boolean r12) {
        /*
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r5 = r11.getStatus()
            r8 = 0
            if (r5 == 0) goto Ld0
            if (r12 != 0) goto L1b
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r0 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r0.LIZ(r11)
            if (r0 != 0) goto Ld0
        L1b:
            com.ss.android.ugc.aweme.profile.tab.util.ProfileWeakPostManager r7 = com.ss.android.ugc.aweme.profile.tab.util.ProfileWeakPostManager.LIZ
            boolean r0 = r7.LIZLLL()
            r6 = 1
            r1 = 6
            if (r0 == 0) goto Lb5
            boolean r0 = com.ss.android.ugc.aweme.profile.model.ProfileAwemeExtKt.LIZJ(r11, r1, r9)
        L2a:
            java.lang.String r3 = "getString(...)"
            java.lang.String r2 = ""
            if (r0 != 0) goto Lb3
            com.ss.android.ugc.aweme.feed.model.AwemeStatus$ReviewResult r4 = r5.getReviewResult()
            if (r4 == 0) goto Lb3
            int r0 = r4.getReviewStatus()
            if (r0 <= 0) goto Lb3
            com.ss.android.ugc.aweme.feed.model.AwemeStatus$ReviewResult$ExtraEntity r0 = r4.getExtraEntity()
            if (r0 == 0) goto L48
            java.lang.String r0 = r0.LJFF()
            if (r0 != 0) goto L49
        L48:
            r0 = r2
        L49:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L68
            int r1 = r4.getReviewStatus()
            if (r1 == r6) goto La8
            r0 = 2
            if (r1 == r0) goto L9d
            r0 = 4
            if (r1 == r0) goto L92
            r0 = 6
            if (r1 != r0) goto Lb3
            r0 = 2131849056(0x7f116f60, float:1.9331635E38)
            java.lang.String r0 = r10.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
        L68:
            int r1 = r0.length()
            if (r1 > 0) goto L6f
            r0 = r8
        L6f:
            boolean r1 = r7.LIZLLL()
            if (r1 != 0) goto L8b
            com.ss.ugc.aweme.EditAwemeBarInfo r4 = r5.awemeEditInfo
            if (r4 == 0) goto L8b
            boolean r1 = r4.hasModifiedAll
            if (r1 != r6) goto L8b
            int r1 = r4.editStatus
            if (r1 != r6) goto L8b
            r1 = 2131850490(0x7f1174fa, float:1.9334544E38)
            java.lang.String r2 = r10.getString(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
        L8b:
            int r1 = r2.length()
            if (r1 <= 0) goto Lcf
            return r2
        L92:
            r0 = 2131823303(0x7f110ac7, float:1.9279402E38)
            java.lang.String r0 = r10.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            goto L68
        L9d:
            r0 = 2131851951(0x7f117aaf, float:1.9337507E38)
            java.lang.String r0 = r10.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            goto L68
        La8:
            r0 = 2131849528(0x7f117138, float:1.9332592E38)
            java.lang.String r0 = r10.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            goto L68
        Lb3:
            r0 = r2
            goto L68
        Lb5:
            com.ss.ugc.aweme.CoverTopLeftCorner r0 = com.ss.android.ugc.aweme.profile.model.ProfileAwemeExtKt.LIZIZ(r11, r6)
            if (r0 == 0) goto Lcc
            java.lang.Long r0 = r0.getId()
            if (r0 == 0) goto Lcc
            long r3 = r0.longValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto Lcc
            r0 = 1
            goto L2a
        Lcc:
            r0 = 0
            goto L2a
        Lcf:
            return r0
        Ld0:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1DXD.LIZJ(int, android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, boolean):java.lang.String");
    }
}
