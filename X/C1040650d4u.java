package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.IHeaderViewDependency;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d4u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040650d4u extends AbstractC1040700d4z {
    @Override // X.AbstractC1040700d4z
    public final int LJI() {
        return 308;
    }

    @Override // X.InterfaceC1042970d8e
    public final void LIZ(RecyclerView.ViewHolder holder, int i) {
        IHeaderViewDependency headerDependency;
        Intrinsics.checkNotNullParameter(holder, "holder");
        VideoCommentPageParam videoCommentPageParamLIZ = LJFF().LIZ();
        Fragment fragment = LJFF().getFragment();
        C1040600d4p c1040600d4p = (C1040600d4p) holder;
        View cmtHeaderView = null;
        if (videoCommentPageParamLIZ != null && (headerDependency = videoCommentPageParamLIZ.getHeaderDependency()) != null) {
            if (!(fragment instanceof LifecycleOwner)) {
                fragment = null;
            }
            cmtHeaderView = headerDependency.getCmtHeaderView(fragment);
        }
        c1040600d4p.h2(cmtHeaderView);
    }

    @Override // X.InterfaceC1042970d8e
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C1040600d4p.b;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.setId(R.id.bhl);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.comment.adapter.CommentGroupHeaderHolder$Companion.getCommentGroupHeaderHolder()");
        return new C1040600d4p(frameLayout);
    }
}
