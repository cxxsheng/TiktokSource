package X;

import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0cvv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1035080cvv extends AbstractC1035220cw9 {
    public static final List<Integer> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{15, 8, 14});

    public List<Integer> LJ() {
        return null;
    }

    public abstract boolean LJFF(CommentRoot commentRoot);

    @Override // X.AbstractC1035220cw9, X.InterfaceC1035130cw0
    public final boolean LIZ(CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, Map<String, ? extends Object> map) {
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        if (LIZ.contains(Integer.valueOf(getPageType()))) {
            if (super.LIZ(commentRoot, videoCommentPageParam, map) && LJFF(commentRoot)) {
                return true;
            }
            return false;
        }
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        if (awemeLIZIZ == null || (commonAnchorStruct = awemeLIZIZ.commonAnchor) == null || (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) == null) {
            return false;
        }
        int i = commonAnchorBasicInfoStruct.type;
        List<Integer> listLJ = LJ();
        if (listLJ != null && !listLJ.isEmpty() && listLJ.contains(Integer.valueOf(i)) && super.LIZ(commentRoot, videoCommentPageParam, map) && LJFF(commentRoot)) {
            return true;
        }
        return false;
    }
}
