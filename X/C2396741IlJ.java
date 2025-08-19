package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.ScaleAnimation;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.commerce.base.view.ViewKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IlJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396741IlJ extends AbstractC2396691IlE {
    public final View u;
    public final View v;

    @Override // X.C1IUO
    public final void LIZ() {
    }

    @Override // X.AbstractC2396691IlE, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.AbstractC2396691IlE
    public final void LJIIIIZZ() {
        int i;
        View view = this.p;
        if (view != null && (i = this.o) != Integer.MAX_VALUE) {
            C2387591IRu.LJ(i, view);
            ALog.i("VideoScaling", "resetParamByUnbind");
        }
        super.LJIIIIZZ();
    }

    public C2396741IlJ(View mRootView, View view) {
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        this.u = mRootView;
        this.v = view;
    }

    @Override // X.C1IUO
    public final void LIZIZ(float f, float f2, int i) {
        boolean z = true;
        this.b = true;
        if (f <= f2) {
            z = false;
        }
        this.k = z;
        if (z) {
            this.l = AbstractC2396691IlE.LJFF();
        }
        if (i > 0) {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().getExperimentService().getClass();
            if (!C1058120dX5.LIZIZ()) {
                this.l = AbstractC2396691IlE.LJFF() + i;
            }
        }
    }

    public final ScaleAnimation LJIIJ(float f, float f2, float f3, boolean z) {
        float f4 = f2;
        if (z) {
            if (this.g) {
                f4 = f;
            }
            int i = this.h;
            float f5 = f / f4;
            return new ScaleAnimation(i / f4, f5, i / f4, f5, 1, 0.5f, 1, f3);
        }
        int i2 = this.h;
        float f6 = f4 / f;
        return new ScaleAnimation(i2 / f, f6, i2 / f, f6, 1, 0.5f, 1, f3);
    }

    public static void LJIIIZ(View view, ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2, int i3, double d, double d2) {
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            for (View view2 : ViewKt.getChildren(view)) {
                view2.getLayoutParams().width = marginLayoutParams.width;
                view2.getLayoutParams().height = (int) (view2.getLayoutParams().width * d);
            }
            int i4 = marginLayoutParams.width;
            marginLayoutParams2.width = i4;
            int i5 = (int) (i4 * d2);
            marginLayoutParams2.height = i5;
            marginLayoutParams2.topMargin = (marginLayoutParams.topMargin - i2) + (((i3 - i5) - (i - marginLayoutParams.height)) / 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02f6 A[PHI: r5
      0x02f6: PHI (r5v23 float) = (r5v22 float), (r5v25 float) binds: [B:181:0x02ea, B:183:0x02f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:432:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v189 */
    /* JADX WARN: Type inference failed for: r4v75, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v76 */
    @Override // X.C1IUO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(float r52, float r53, final int r54, final int r55, final int r56, final int r57, final double r58, final double r60, final int r62, int r63, final android.view.View r64, final android.view.View r65, com.ss.android.ugc.aweme.feed.model.Aweme r66, boolean r67, boolean r68, boolean r69, float r70) {
        /*
            Method dump skipped, instructions count: 2031
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2396741IlJ.LIZJ(float, float, int, int, int, int, double, double, int, int, android.view.View, android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme, boolean, boolean, boolean, float):void");
    }
}
