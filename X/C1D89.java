package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1D89, reason: invalid class name */
/* loaded from: classes44.dex */
public class C1D89 implements C1D8D {
    public final /* synthetic */ HeaderDetailActivity LIZ;

    public final void LIZ() {
        if (this.LIZ.isDestroyed()) {
            return;
        }
        this.LIZ.onBackPressed();
    }

    public C1D89(HeaderDetailActivity headerDetailActivity) {
        this.LIZ = headerDetailActivity;
    }

    public final void LIZJ(boolean z) {
        int i;
        float f;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.LIZ.T);
        arrayList.add(this.LIZ.S);
        arrayList.add(this.LIZ.W);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            final View view = (View) it.next();
            if (view != null && view.getVisibility() != 8) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                view.setVisibility(i);
                float alpha = view.getAlpha();
                if (z) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                AlphaAnimation alphaAnimation = new AlphaAnimation(alpha, f);
                alphaAnimation.setDuration(200L);
                alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.1D8A
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        view.clearAnimation();
                    }
                });
                view.setAnimation(alphaAnimation);
                alphaAnimation.start();
            }
        }
    }

    public final void LIZIZ(float f, float f2, boolean z) {
        ArrayList arrayList = new ArrayList();
        ViewGroup viewGroup = this.LIZ.g;
        if (viewGroup != null && viewGroup.getBackground() != null) {
            this.LIZ.g.getBackground().setAlpha((int) (f * 255.0f));
        }
        arrayList.add(this.LIZ.T);
        arrayList.add(this.LIZ.S);
        arrayList.add(this.LIZ.W);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (view != null) {
                view.setAlpha(f2);
            }
        }
        if (SettingsManager.getInstance().getBooleanValue("profile_header_avatar_detail_optimize", true)) {
            if (!this.LIZ.f11893X) {
                C2232108i4.LIZ(arrayList, false);
                this.LIZ.f11893X = true;
            }
            if (z) {
                C2232108i4.LIZ(arrayList, true);
                this.LIZ.f11893X = false;
            }
        }
    }
}
