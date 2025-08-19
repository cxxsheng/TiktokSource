package X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.live.photoviewer.transition.TransitionLayout;
import com.bytedance.live.photoviewer.transition.TransitionPhotoDraweeView;
import com.bytedance.live.photoviewer.ui.LoadingLayout;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wgw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834030Wgw extends RecyclerView.ViewHolder {
    public final TransitionPhotoDraweeView a;
    public final LoadingLayout b;

    public C834030Wgw(TransitionLayout transitionLayout) {
        super(transitionLayout);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(transitionLayout, R.id.o_j_res_0x7f0a65fd);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "itemView.findViewById(R.id.photo_view)");
        TransitionPhotoDraweeView transitionPhotoDraweeView = (TransitionPhotoDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = transitionPhotoDraweeView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(transitionLayout, R.id.loading_view);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "itemView.findViewById(R.id.loading_view)");
        this.b = (LoadingLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        transitionPhotoDraweeView.setHorizontalNestedScrollEnabled(true);
        transitionLayout.setDelegateDragTransitionView(transitionPhotoDraweeView);
        transitionPhotoDraweeView.setTapListener(new GestureDetector.SimpleOnGestureListener() { // from class: X.0Wgv
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                C834010Wgu c834010Wgu = this.a.a.h;
                if (c834010Wgu == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("controllerImp");
                }
                c834010Wgu.G.set(c834010Wgu.k);
                c834010Wgu.LJIILLIIL(true);
                return super.onSingleTapConfirmed(motionEvent);
            }
        });
    }
}
