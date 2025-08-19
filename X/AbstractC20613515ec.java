package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.15ec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20613515ec extends Fragment implements SceneInterface {
    public View c;
    public AbstractInteractBehavior<View> d;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/dito/interact/BottomSheetFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BottomSheetFragment";
    }

    public abstract void uV(CoordinatorLayout coordinatorLayout, LayoutInflater layoutInflater, ViewGroup viewGroup);

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        View childAt;
        CoordinatorLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ts8);
        if (viewGroup != null && viewGroup.getChildCount() > 0 && viewGroup != null && (childAt = viewGroup.getChildAt(0)) != null) {
            ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
            if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.setBehavior(this.d);
            }
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.15ed
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AbstractInteractBehavior<View> abstractInteractBehavior = this.a.d;
                    if (abstractInteractBehavior != null) {
                        abstractInteractBehavior.setState(4);
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2875, viewGroup, false);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ts8);
        Intrinsics.checkNotNull(coordinatorLayout);
        uV(coordinatorLayout, inflater, viewGroup);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
