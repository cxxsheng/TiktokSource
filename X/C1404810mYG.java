package X;

import Y.ACallableS14S0210000_29;
import android.content.Context;
import bolts.Task;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.closefriends.experiment.CloseFriendsFeatureExperiment;
import com.ss.android.ugc.aweme.closefriends.feed.entity.CloseGroupStruct;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mYG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1404810mYG implements InterfaceC1658650t9g {
    public static final C1404810mYG LIZ = new C1404810mYG();
    public static final C1404800mYF LIZIZ;

    @Override // X.InterfaceC1658650t9g
    public final long getOnboardingTimeStamp() {
        return CloseFriendsRelationService.LIZIZ.getOnboardingTimeStamp();
    }

    static {
        new ArrayList();
        LIZIZ = new C1404800mYF();
    }

    @Override // X.InterfaceC1658650t9g
    public final String LIZJ(String str) {
        return C1404970mYW.LIZ(str);
    }

    @Override // X.InterfaceC1658650t9g
    public final boolean LJ(Aweme aweme) {
        return C21629519e6.LJIL(aweme);
    }

    @Override // X.InterfaceC1658650t9g
    public final boolean LJI(Aweme aweme) {
        return C21629519e6.LJJ(aweme);
    }

    @Override // X.InterfaceC1658650t9g
    public final boolean LJIIIIZZ(Aweme aweme) {
        return PrivacyPermissionService.LIZIZ.LJJIJIL(aweme);
    }

    @Override // X.InterfaceC1658650t9g
    public final int LJII(Aweme aweme) {
        Video video;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            return video.getDuration();
        }
        return 5400;
    }

    public final boolean LIZ(Aweme aweme) {
        AwemeStatus status;
        boolean z = false;
        if (aweme != null && (status = aweme.getStatus()) != null && status.getOriginalPrivateStatus() == 1) {
            z = true;
        }
        return !z;
    }

    @Override // X.InterfaceC1658650t9g
    public final boolean LJIIL(Aweme aweme) {
        if (C21629519e6.LJIJI(aweme) && !FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZJ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1658650t9g
    public final boolean LJFF(Aweme aweme) {
        StoryGroupStruct storyGroup;
        if (!C21629519e6.LJIJI(aweme) || !C21629519e6.LJJLIIIJLJLI(aweme)) {
            return false;
        }
        if (!CloseFriendsFeatureExperiment.LIZ()) {
            if (aweme != null) {
                storyGroup = aweme.getStoryGroup();
            } else {
                storyGroup = null;
            }
            return storyGroup instanceof CloseGroupStruct;
        }
        return true;
    }

    @Override // X.InterfaceC1658650t9g
    public final boolean LJIIJJI(Aweme aweme) {
        if (aweme != null && C21629519e6.LJIJI(aweme)) {
            if (aweme != null) {
                IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                if (!Intrinsics.areEqual(iAccountUserServiceUserService.getCurUserId(), aweme.getAuthorUid()) || !Intrinsics.areEqual(iAccountUserServiceUserService.getCurSecUserId(), aweme.getSecAuthorUid())) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1658650t9g
    public final void LJIIJ(Context context, Aweme aweme) {
        C1402430mUQ c1402430mUQ = new C1402430mUQ();
        c1402430mUQ.LIZ = aweme;
        LinkedHashSet<String> linkedHashSet = C1668330tPI.LIZ;
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(c1402430mUQ);
        if (context != null && listListOf != null && !listListOf.isEmpty() && C8284035j.LIZ()) {
            Task.callInBackground(new ACallableS14S0210000_29(context, listListOf, 0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x006f A[PHI: r9
      0x006f: PHI (r9v5 java.lang.String) = (r9v2 java.lang.String), (r9v7 java.lang.String) binds: [B:42:0x0064, B:11:0x001c] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // X.InterfaceC1658650t9g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme r8, java.lang.String r9) throws android.content.res.Resources.NotFoundException {
        /*
            r7 = this;
            r5 = 2131825855(0x7f1114bf, float:1.9284578E38)
            java.lang.String r6 = ""
            if (r9 != 0) goto L1f
            android.content.res.Resources r0 = X.C817760Vvn.LJ()
            if (r0 == 0) goto L13
            java.lang.String r9 = r0.getString(r5)
            if (r9 != 0) goto L14
        L13:
            r9 = r6
        L14:
            if (r8 == 0) goto La6
            X.0W61 r0 = X.C0W61.LIZIZ
            boolean r0 = r0.LIZIZ(r8)
            if (r0 == 0) goto L6f
            return r6
        L1f:
            r3 = 1
            r4 = 0
            if (r8 == 0) goto L6d
            boolean r0 = r8.isOriginText
            if (r0 != r3) goto L6d
            r0 = 1
        L28:
            r2 = 0
            if (r0 != 0) goto L70
            boolean r0 = X.C21629519e6.LJJJIL(r8)
            if (r0 != 0) goto L70
            if (r8 == 0) goto L6b
            int r1 = r8.getAwemeType()
            r0 = 122(0x7a, float:1.71E-43)
            if (r1 != r0) goto L6b
            r0 = 1
        L3c:
            if (r0 != 0) goto L70
            if (r8 == 0) goto L69
            boolean r0 = r8.isStory()
            if (r0 != r3) goto L69
            r0 = 1
        L47:
            if (r0 != 0) goto L70
            if (r8 == 0) goto L67
            com.ss.ugc.aweme.AnimatedImageStruct r0 = r8.animatedImageInfo
        L4d:
            if (r0 != 0) goto L70
            android.content.res.Resources r0 = X.C817760Vvn.LJ()
            if (r0 == 0) goto L5b
            java.lang.String r9 = r0.getString(r5)
            if (r9 != 0) goto L5c
        L5b:
            r9 = r6
        L5c:
            if (r8 == 0) goto La6
            X.0W61 r0 = X.C0W61.LIZIZ
            boolean r0 = r0.LIZIZ(r8)
            if (r0 == 0) goto L6f
            return r6
        L67:
            r0 = r2
            goto L4d
        L69:
            r0 = 0
            goto L47
        L6b:
            r0 = 0
            goto L3c
        L6d:
            r0 = 0
            goto L28
        L6f:
            return r9
        L70:
            android.content.res.Resources r1 = X.C817760Vvn.LJ()     // Catch: android.content.res.Resources.NotFoundException -> La7
            if (r1 == 0) goto L7e
            r0 = 2131825850(0x7f1114ba, float:1.9284568E38)
            java.lang.String r1 = r1.getString(r0)     // Catch: android.content.res.Resources.NotFoundException -> La7
            goto L7f
        L7e:
            r1 = r2
        L7f:
            if (r1 == 0) goto La3
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r9, r1, r4, r0, r2)
            if (r0 != r3) goto La3
        L88:
            if (r3 != 0) goto La6
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r1)
            r0.append(r9)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            if (r8 == 0) goto La5
            X.0W61 r0 = X.C0W61.LIZIZ
            boolean r0 = r0.LIZIZ(r8)
            if (r0 == 0) goto La5
            return r9
        La3:
            r3 = 0
            goto L88
        La5:
            return r1
        La6:
            return r9
        La7:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.clo.f.ut.fee351"
            java.lang.String r2 = "gtagtebsco1"
            java.lang.String r1 = "android/content/res/Resources$NotFoundException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = "密友"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1404810mYG.LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):java.lang.String");
    }
}
