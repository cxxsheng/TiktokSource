package X;

import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.CommentSharePackage;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dhE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064410dhE {
    public static final CommentActionParams LIZ(C1069070dok c1069070dok) {
        Intrinsics.checkNotNullParameter(c1069070dok, "<this>");
        AbstractC1069060doj abstractC1069060doj = c1069070dok.l;
        Intrinsics.checkNotNull(abstractC1069060doj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.CommentActionParams");
        return (CommentActionParams) abstractC1069060doj;
    }

    public static final Aweme LIZIZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        return C1052020dNF.LIZIZ(((CommentSharePackage) sharePackage).b);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001e A[PHI: r0
      0x001e: PHI (r0v1 java.lang.String) = (r0v0 java.lang.String), (r0v4 java.lang.String) binds: [B:13:0x001b, B:8:0x0010] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZJ(com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r2, boolean r3, com.ss.android.ugc.aweme.comment.model.Comment r4) {
        /*
            java.lang.String r1 = ""
            if (r3 == 0) goto L15
            if (r2 == 0) goto L12
            if (r4 == 0) goto L13
            java.lang.String r0 = r4.getCid()
        Lc:
            java.lang.String r0 = r2.getShareSchema(r0)
            if (r0 != 0) goto L1e
        L12:
            return r1
        L13:
            r0 = 0
            goto Lc
        L15:
            if (r2 == 0) goto L12
            java.lang.String r0 = r2.getShareImSchema()
            if (r0 != 0) goto L1e
            return r1
        L1e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1064410dhE.LIZJ(com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam, boolean, com.ss.android.ugc.aweme.comment.model.Comment):java.lang.String");
    }
}
