package X;

import android.animation.Animator;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;

/* renamed from: X.0Vid, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C809600Vid {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Animator.AnimatorListener animatorListener, View view) {
        if (view == null) {
            return;
        }
        view.animate().cancel();
        view.animate().translationX(view.getMeasuredWidth()).setDuration(160L).setListener(animatorListener).start();
    }

    public static void LIZIZ(View view, DetailPagePanelParams detailPagePanelParams, Animator.AnimatorListener animatorListener) {
        int screenWidth2;
        Fragment fragment;
        View view2;
        if (view == null) {
            return;
        }
        if (detailPagePanelParams != null && (fragment = detailPagePanelParams.fragment) != null && (view2 = fragment.getView()) != null) {
            screenWidth2 = view2.getWidth();
        } else {
            screenWidth2 = ScreenUtils.getScreenWidth2(view.getContext());
        }
        view.animate().cancel();
        view.setTranslationX(screenWidth2);
        view.animate().translationX(0.0f).setDuration(200L).setListener(animatorListener).start();
    }
}
