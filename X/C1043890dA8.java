package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dA8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043890dA8 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(VideoCommentPageParam param, CommentRoot commentRoot) {
        Aweme awemeLIZIZ;
        int i;
        Intrinsics.checkNotNullParameter(param, "param");
        if (!TextUtils.equals("click_danmu", param.getEnterMethod())) {
            if (commentRoot != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
            } else {
                awemeLIZIZ = null;
            }
            if (C19452010wl.LIZIZ.LIZLLL().LIZLLL(param.getEventType())) {
                i = 2;
            } else {
                i = -1;
            }
            if (!C114G.LIZIZ.LJI(awemeLIZIZ, Integer.valueOf(i), param.getEventType())) {
                return true;
            }
            return false;
        }
        return false;
    }
}
