package X;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0db9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1060640db9 extends AbsFragment implements InterfaceC1057810dWa {
    public Aweme c;
    public VideoCommentPageParam d;
    public boolean e;
    public boolean f;
    public ICommentListPageContainer g;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/page/AbsCommentPageItemFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AbsCommentPageItemFragment";
    }

    @Override // X.InterfaceC1057810dWa
    public void onCommentPageDismiss(Activity activity, String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
    }

    @Override // X.InterfaceC1057810dWa
    public void onCommentPageScreenStateChange(boolean z) {
    }

    @Override // X.InterfaceC1057810dWa
    public void onCommentPageShow(Activity activity, Integer num) {
    }

    @Override // X.InterfaceC1057810dWa
    public void onTabSelected(String str) {
    }

    public void onTabUnSelected() {
    }

    public abstract void refresh();

    public abstract int uV();

    public View wV() {
        return null;
    }

    @Override // X.InterfaceC1057810dWa
    public void setCommentListPageContainer(ICommentListPageContainer commentListPageContainer) {
        Intrinsics.checkNotNullParameter(commentListPageContainer, "commentListPageContainer");
        this.g = commentListPageContainer;
    }

    public void onCommentRootChange(CommentRoot<?> commentRoot) {
        Aweme awemeLIZIZ;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        this.c = awemeLIZIZ;
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            vV("setUserVisibleHint");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        onPageParamChange(this.d, true);
        this.e = true;
        vV("onActivityCreated");
    }

    public final void vV(String trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        if ((!((ArrayList) C1035330cwK.LIZIZ).contains(Integer.valueOf(uV()))) && this.e && !this.f && getUserVisibleHint()) {
            refresh();
            this.f = true;
        }
    }

    @Override // X.InterfaceC1057810dWa
    public void onPageParamChange(VideoCommentPageParam videoCommentPageParam, boolean z) {
        if (videoCommentPageParam == null) {
            return;
        }
        this.d = videoCommentPageParam;
        if (z) {
            this.f = false;
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
    }
}
