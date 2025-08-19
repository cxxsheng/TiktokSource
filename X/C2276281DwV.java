package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.scene.navigation.NavigationScene;

/* renamed from: X.1DwV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2276281DwV {
    public static void LIZJ(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        int childCount = viewGroup.getChildCount();
        int iIndexOfChild = viewGroup.indexOfChild(view);
        if (iIndexOfChild >= 0 && iIndexOfChild != childCount - 1) {
            view.bringToFront();
        }
    }

    public static void LJ(View view) {
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setRotation(0.0f);
        view.setRotationX(0.0f);
        view.setRotationY(0.0f);
        view.setAlpha(1.0f);
        view.clearAnimation();
    }

    public static void LIZ(NavigationScene navigationScene) {
        if (navigationScene.LLLFF().LJIILIIL) {
            LIZJ(navigationScene.LLJLLL());
        } else if (navigationScene.LLLFF().LJIIJ) {
            ((C287810B9s) navigationScene.getView()).setDrawAnimationViewToFront(true);
        } else {
            LIZJ(navigationScene.LLJLLL());
        }
    }

    public static C2276291DwW LIZLLL(View view) {
        return new C2276291DwW(view.getTranslationX(), view.getTranslationY(), view.getScaleX(), view.getScaleY(), view.getRotation(), view.getRotationX(), view.getRotationY(), view.getAlpha());
    }

    public static void LIZIZ(NavigationScene navigationScene) {
        if (navigationScene.LLLFF().LJIILIIL) {
            ViewGroup viewGroupLLJLLL = navigationScene.LLJLLL();
            ViewGroup viewGroup = (ViewGroup) viewGroupLLJLLL.getParent();
            int childCount = viewGroup.getChildCount();
            int iIndexOfChild = viewGroup.indexOfChild(viewGroupLLJLLL);
            if (childCount > 1 && iIndexOfChild > 0 && iIndexOfChild != childCount - 1) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewGroupLLJLLL);
                viewGroup.addView(viewGroupLLJLLL, 0);
                return;
            }
            return;
        }
        if (navigationScene.LLLFF().LJIIJ) {
            ((C287810B9s) navigationScene.getView()).setDrawAnimationViewToFront(false);
        } else {
            LIZJ(navigationScene.e);
        }
    }

    public static void LJFF(View view, C2276291DwW c2276291DwW) {
        view.setTranslationX(c2276291DwW.LIZ);
        view.setTranslationY(c2276291DwW.LIZIZ);
        view.setScaleX(c2276291DwW.LIZJ);
        view.setScaleY(c2276291DwW.LIZLLL);
        view.setRotation(c2276291DwW.LJ);
        view.setRotationX(c2276291DwW.LJFF);
        view.setRotationY(c2276291DwW.LJI);
        view.setAlpha(c2276291DwW.LJII);
    }
}
