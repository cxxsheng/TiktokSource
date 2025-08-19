package X;

import android.content.Context;
import com.ss.android.ugc.aweme.comment.experiment.CommentPublishImageCmtExperiment;
import com.ss.android.ugc.aweme.comment.experiment.CommentPublishImageFlowStyleExperiment;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.PublishGuideType;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d6I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041510d6I {
    public final Context LIZ;
    public Comment LIZIZ;
    public CommentRoot<?> LIZJ;
    public final boolean LIZLLL;
    public PublishGuideType LJ;
    public final Map<Integer, String> LJFF;
    public String LJI;

    public static boolean LIZ() {
        if (CommentPublishImageCmtExperiment.LIZ() == 2 || CommentPublishImageFlowStyleExperiment.LIZ()) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (CommentPublishImageCmtExperiment.LIZ() != 2) {
            if (CommentPublishImageFlowStyleExperiment.LIZ()) {
                Comment comment = this.LIZIZ;
                if (comment != null && Intrinsics.areEqual(comment.getHasCreateItem(), Boolean.TRUE)) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0239  */
    /* JADX WARN: Type inference failed for: r0v50, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v57, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v61, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1041510d6I.LIZIZ(java.lang.String):void");
    }

    public C1041510d6I(Context context, Comment comment, CommentRoot<?> commentRoot, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = comment;
        this.LIZJ = commentRoot;
        this.LIZLLL = z;
        this.LJ = PublishGuideType.NO;
        this.LJFF = new LinkedHashMap();
    }
}
