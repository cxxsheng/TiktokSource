package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.experiment.CommentImagePublishAwemeOptExp;
import com.ss.android.ugc.aweme.experiment.CommentTextSupportPublishAwemeExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d6K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041530d6K {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Comment comment) {
        if (comment == null || !((Boolean) CommentImagePublishAwemeOptExp.LIZ.getValue()).booleanValue() || !C1044620dBJ.LJJIJIIJI(comment)) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(Comment comment) {
        if (comment == null || !CommentTextSupportPublishAwemeExp.LIZ() || C1044620dBJ.LJJIJIIJI(comment)) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(CommentRoot commentRoot, boolean z) {
        Aweme awemeLIZIZ;
        if (!C1047100dFJ.LJII(commentRoot)) {
            String str = null;
            if (commentRoot != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
            } else {
                awemeLIZIZ = null;
            }
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (privacyPermissionService.LJFF(awemeLIZIZ) && !privacyPermissionService.LJJJJLI(awemeLIZIZ)) {
                if (commentRoot != null) {
                    str = commentRoot.LIZIZ;
                }
                if (Intrinsics.areEqual(str, "0")) {
                    if (z) {
                        if (C1040040d3v.LIZIZ()) {
                            return true;
                        }
                    } else if (CommentTextSupportPublishAwemeExp.LIZ()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
