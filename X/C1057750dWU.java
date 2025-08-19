package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import com.ss.ugc.aweme.CommonAnchorStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dWU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1057750dWU implements InterfaceC1057910dWk {
    public C1060710dbG a;
    public InterfaceC1060840dbT b;
    public View c;

    @Override // X.InterfaceC1057910dWk
    public final int LJIILIIL(FragmentActivity fragmentActivity, C1032050cr2 c1032050cr2) {
        Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        InterfaceC1057980dWr interfaceC1057980dWr = (InterfaceC1057980dWr) C1056400dUJ.LIZ(InterfaceC1057980dWr.class, fragmentActivity);
        if (interfaceC1057980dWr != null) {
            return interfaceC1057980dWr.getHeight();
        }
        return 0;
    }

    @Override // X.InterfaceC1057910dWk
    public final void LJI(C1032050cr2 c1032050cr2, boolean z) {
        Aweme awemeLIZIZ;
        CommentRoot<?> commentRoot = c1032050cr2.LIZ;
        CommonAnchorStruct commonAnchorStruct = null;
        if (commentRoot != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null) {
            commonAnchorStruct = awemeLIZIZ.commonAnchor;
        }
        CommentRoot<?> commentRoot2 = c1032050cr2.LIZ;
        VideoCommentPageParam videoCommentPageParam = c1032050cr2.LIZIZ;
        if (videoCommentPageParam == null || (!videoCommentPageParam.getHideHeaderLayout() && videoCommentPageParam.getWithStingType() == null)) {
            CommentDependService.Companion.getClass();
            if (!CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).isShowBarrage(videoCommentPageParam, C1052020dNF.LIZIZ(commentRoot2))) {
                View view = this.c;
                if (view != null) {
                    view.setVisibility(0);
                }
                C1060710dbG c1060710dbG = this.a;
                if (c1060710dbG != null) {
                    c1060710dbG.LJFF(new C1060740dbJ(c1032050cr2.LIZ, commonAnchorStruct, c1032050cr2.LIZIZ, z));
                    return;
                }
                return;
            }
        }
        C1060710dbG c1060710dbG2 = this.a;
        if (c1060710dbG2 == null) {
            return;
        }
        c1060710dbG2.LJFF(C1060830dbS.LIZ);
    }
}
