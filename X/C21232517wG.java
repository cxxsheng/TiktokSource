package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Pair;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.platform.core.preview.view.UgcGiftSelectView;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17wG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21232517wG {
    public final ViewStub LIZ;
    public boolean LIZIZ;
    public UgcGiftSelectView LIZJ;
    public IImageModel LIZLLL;
    public String LJ = "";
    public String LJFF = "";
    public C1415305Zc LJI;

    public final void LJFF() {
        UgcGiftSelectView ugcGiftSelectView;
        if (this.LIZIZ && (ugcGiftSelectView = this.LIZJ) != null) {
            Animator animator = ugcGiftSelectView.b;
            if (animator != null) {
                animator.end();
            }
            Animator animator2 = ugcGiftSelectView.b;
            if (animator2 != null) {
                C10951049y.LIZ(animator2);
            }
        }
    }

    public final void LIZLLL() {
        UgcGiftSelectView ugcGiftSelectView;
        View view;
        if (this.LIZIZ && (ugcGiftSelectView = this.LIZJ) != null && (view = ugcGiftSelectView.j) != null) {
            view.setVisibility(0);
            HSImageView hSImageView = ugcGiftSelectView.c;
            if (hSImageView != null) {
                hSImageView.setAlpha(0.6f);
            }
            Animator animator = ugcGiftSelectView.b;
            if (animator != null) {
                C10951049y.LIZ(animator);
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotation", 0.0f, 360.0f);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setDuration(1000L);
            C10951049y.LIZIZ(objectAnimatorOfFloat, new ALambdaS886S0100000_2(ugcGiftSelectView, NitaOptAB.OPEN_ALL));
            ugcGiftSelectView.b = objectAnimatorOfFloat;
            objectAnimatorOfFloat.start();
        }
    }

    public final void LJ() {
        UgcGiftSelectView ugcGiftSelectView;
        Animator animator;
        Animator animator2;
        Object obj;
        if (this.LIZIZ && (ugcGiftSelectView = this.LIZJ) != null) {
            Pair<Float, Animator> pair = ugcGiftSelectView.a;
            if (pair == null || pair.second == null || (obj = pair.first) == null || !Intrinsics.areEqual((Float) obj, 1.06f)) {
                Pair<Float, Animator> pair2 = new Pair<>(Float.valueOf(1.06f), ObjectAnimator.ofPropertyValuesHolder(ugcGiftSelectView, PropertyValuesHolder.ofFloat("scaleX", 1.0f, 1.06f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, 1.06f, 1.0f)));
                ugcGiftSelectView.a = pair2;
                Animator animator3 = (Animator) pair2.second;
                if (animator3 != null) {
                    animator3.setDuration(200L);
                }
                Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
                Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
                Pair<Float, Animator> pair3 = ugcGiftSelectView.a;
                if (pair3 != null && (animator = (Animator) pair3.second) != null) {
                    animator.setInterpolator(interpolatorCreate);
                }
            }
            Pair<Float, Animator> pair4 = ugcGiftSelectView.a;
            if (pair4 != null && (animator2 = (Animator) pair4.second) != null) {
                animator2.start();
            }
        }
    }

    public C21232517wG(ViewStub viewStub) {
        this.LIZ = viewStub;
    }

    public final void LIZ(C1415305Zc config) {
        UgcGiftSelectView ugcGiftSelectView;
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.LIZIZ && (ugcGiftSelectView = this.LIZJ) != null) {
            ugcGiftSelectView.LIZ(config);
        }
        this.LJI = config;
    }

    public final void LIZJ(int i) {
        View viewInflate;
        if (this.LIZIZ) {
            UgcGiftSelectView ugcGiftSelectView = this.LIZJ;
            if (ugcGiftSelectView != null) {
                ugcGiftSelectView.setVisibility(i);
                return;
            }
            return;
        }
        if (i != 0) {
            return;
        }
        ViewStub viewStub = this.LIZ;
        if (viewStub != null) {
            viewInflate = viewStub.inflate();
        } else {
            viewInflate = null;
        }
        if (viewInflate instanceof UgcGiftSelectView) {
            this.LIZJ = (UgcGiftSelectView) viewInflate;
        }
        this.LIZIZ = true;
        UgcGiftSelectView ugcGiftSelectView2 = this.LIZJ;
        if (ugcGiftSelectView2 == null) {
            return;
        }
        ugcGiftSelectView2.LIZIZ(this.LIZLLL, this.LJ, this.LJFF, this.LJI);
    }

    public final void LIZIZ(IImageModel iImageModel, String giftName, String diamond, C1415305Zc config) {
        UgcGiftSelectView ugcGiftSelectView;
        Intrinsics.checkNotNullParameter(giftName, "giftName");
        Intrinsics.checkNotNullParameter(diamond, "diamond");
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.LIZIZ && (ugcGiftSelectView = this.LIZJ) != null) {
            ugcGiftSelectView.LIZIZ(iImageModel, giftName, diamond, config);
        }
        this.LIZLLL = iImageModel;
        this.LJFF = diamond;
        this.LJ = giftName;
        this.LJI = config;
    }
}
