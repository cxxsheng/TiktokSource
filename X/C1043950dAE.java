package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.settings.CommentFetchLevel3CommentSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dAE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043950dAE {
    @JvmStatic
    public static C1047760dGN LIZIZ(Context context) {
        FragmentActivity fragmentActivity;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("reply_tree_fragment_tag");
        if (!(fragmentFindFragmentByTag instanceof C1047760dGN)) {
            return null;
        }
        return (C1047760dGN) fragmentFindFragmentByTag;
    }

    @JvmStatic
    public static boolean LIZ(FragmentActivity activity, Aweme aweme, VideoCommentPageParam videoCommentPageParam) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C1045880dDL.LIZ() && aweme != null && aweme.getCreateTime() * 1000 > Long.parseLong((String) CommentFetchLevel3CommentSetting.LIZ.getValue()) && !PhotosService.LIZIZ.LJIIL(aweme) && !C1041300d5x.LIZ(activity).dl1() && !C1068710doA.LIZIZ()) {
            C1045850dDI c1045850dDILIZIZ = C1042830d8Q.LIZIZ(activity);
            if (c1045850dDILIZIZ != null && c1045850dDILIZIZ.f) {
                return false;
            }
            C1045850dDI c1045850dDILIZIZ2 = C1042830d8Q.LIZIZ(activity);
            if ((c1045850dDILIZIZ2 == null || !c1045850dDILIZIZ2.l) && aweme != null && !aweme.isAwemeFromXiGua() && !C1059240dYt.LIZ() && videoCommentPageParam != null && videoCommentPageParam.getContainerType() == 1) {
                return true;
            }
            return false;
        }
        return false;
    }
}
