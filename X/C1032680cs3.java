package X;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment.longpresspanel.SocialStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cs3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032680cs3 extends AbstractC1032670cs2 {
    public final int LJFF;
    public View LJI;
    public View LJII;
    public View LJIIIIZZ;
    public View LJIIIZ;
    public boolean LJIIJ;

    public final void LIZIZ(SocialStatus toStatus) {
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        int i = C774250UIq.LIZ[toStatus.ordinal()];
        int i2 = 0;
        if (i != 1) {
            if (i == 2) {
                View view = this.LJIIIIZZ;
                if (view != null) {
                    view.setClickable(false);
                    ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f).setDuration(250L).start();
                }
                View view2 = this.LJIIIZ;
                if (view2 != null) {
                    view2.setVisibility(0);
                    ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f).setDuration(250L).start();
                }
            }
        } else {
            View view3 = this.LJII;
            if (view3 != null) {
                if (!this.LJIIJ) {
                    i2 = 8;
                }
                view3.setVisibility(i2);
            }
            View view4 = this.LJIIIZ;
            if (view4 != null) {
                view4.setVisibility(8);
            }
        }
        this.LJ = toStatus;
    }

    public static void LIZ(C1032680cs3 c1032680cs3, final View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        final float f = 0.75f;
        final long j = 150;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new View.OnTouchListener() { // from class: X.05b8
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 1 || action == 3) {
                        view.animate().alpha(1.0f).setDuration(j).start();
                    }
                } else {
                    view.animate().alpha(f).setDuration(j).start();
                }
                return view.onTouchEvent(motionEvent);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1032680cs3(Context context, Fragment fragment, C1064800dhr uiModel, C1064940di5 callBack) {
        super(context, fragment, uiModel, callBack);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uiModel, "uiModel");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.LJFF = R.layout.__res_0x7f0d33b6;
    }
}
