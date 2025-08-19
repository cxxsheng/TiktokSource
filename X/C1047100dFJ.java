package X;

import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0dFJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047100dFJ {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(CommentRoot<?> commentRoot) {
        Aweme awemeLIZIZ;
        if (commentRoot == null || !C1052020dNF.LJIILJJIL(commentRoot) || (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) == null) {
            return false;
        }
        return awemeLIZIZ.isAd();
    }

    @JvmStatic
    public static final boolean LIZIZ(CommentRoot<?> commentRoot) {
        Aweme awemeLIZIZ;
        if (commentRoot != null) {
            if (!C1052020dNF.LJIILJJIL(commentRoot)) {
                return false;
            }
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        return CommonAdDataBaseUtils.LJJIL(awemeLIZIZ);
    }

    @JvmStatic
    public static final boolean LIZJ(CommentRoot<?> commentRoot) {
        Aweme awemeLIZIZ;
        if (commentRoot != null && C1052020dNF.LJIILJJIL(commentRoot) && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null && awemeLIZIZ.isAwemeFromDongCheDi()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZLLL(CommentRoot<?> commentRoot) {
        Aweme awemeLIZIZ;
        if (commentRoot != null && C1052020dNF.LJIILJJIL(commentRoot) && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null && awemeLIZIZ.isFamiliar()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJ(CommentRoot<?> commentRoot) {
        if (commentRoot != null && C1052020dNF.LJIILJJIL(commentRoot) && PrivacyPermissionService.LIZIZ.LIZ(C1052020dNF.LIZIZ(commentRoot))) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJI(CommentRoot<?> commentRoot) {
        if (commentRoot != null && C1052020dNF.LJIILJJIL(commentRoot) && PhotosService.LIZIZ.LJIIL(C1052020dNF.LIZIZ(commentRoot))) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJII(CommentRoot<?> commentRoot) {
        Aweme awemeLIZIZ;
        if (commentRoot != null && C1052020dNF.LJIILJJIL(commentRoot) && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null && awemeLIZIZ.isAwemeFromXiGua()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJFF(VideoCommentPageParam videoCommentPageParam, CommentRoot commentRoot) {
        Aweme awemeLIZIZ;
        if (videoCommentPageParam == null || videoCommentPageParam.getOpenFromType() != 4) {
            return false;
        }
        PhotosService photosService = PhotosService.LIZIZ;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        if (!photosService.LJIIL(awemeLIZIZ)) {
            return false;
        }
        return true;
    }
}
