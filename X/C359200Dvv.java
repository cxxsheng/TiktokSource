package X;

import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dvv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359200Dvv {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(CommentNodeVO commentNodeVo) {
        Intrinsics.checkNotNullParameter(commentNodeVo, "commentNodeVo");
        if (commentNodeVo.isAnonymous()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static String LIZIZ(CommentNodeVO commentNodeVo) {
        Intrinsics.checkNotNullParameter(commentNodeVo, "commentNodeVo");
        List<C359090Dvk> tagsInfo = commentNodeVo.getTagsInfo();
        if (tagsInfo != null) {
            Iterator<T> it = tagsInfo.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((C359090Dvk) it.next()).LIZ, "3")) {
                    return ProfileManager.VERSION;
                }
            }
            return "0";
        }
        return "0";
    }

    public static String LIZJ(CommentNodeVO commentNodeVo) {
        Intrinsics.checkNotNullParameter(commentNodeVo, "commentNodeVo");
        List<C359090Dvk> tagsInfo = commentNodeVo.getTagsInfo();
        if (tagsInfo != null) {
            Iterator<T> it = tagsInfo.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((C359090Dvk) it.next()).LIZ, ProfileManager.VERSION)) {
                    return ProfileManager.VERSION;
                }
            }
            return "0";
        }
        return "0";
    }
}
