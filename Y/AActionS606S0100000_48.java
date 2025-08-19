package Y;

import X.C1D4H;
import X.C1DWA;
import android.animation.ObjectAnimator;
import com.bytedance.android.livesdk.chatroom.replay.paid.privilegeClarity.CountDownTimer;
import com.ss.android.ugc.aweme.familiar.dot.processor.FTDHandlerManager;
import com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity;
import io.reactivex.functions.Action;

/* loaded from: classes44.dex */
public class AActionS606S0100000_48 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
        }
    }

    public static final void run$0(AActionS606S0100000_48 aActionS606S0100000_48) {
        ((CountDownTimer) aActionS606S0100000_48.l0).LIZ();
    }

    public static final void run$3(AActionS606S0100000_48 aActionS606S0100000_48) {
        ((C1DWA) aActionS606S0100000_48.l0).LIZIZ = false;
    }

    public static final void run$1(AActionS606S0100000_48 aActionS606S0100000_48) {
        FTDHandlerManager fTDHandlerManager = (FTDHandlerManager) aActionS606S0100000_48.l0;
        fTDHandlerManager.getClass();
        C1D4H.LIZLLL(fTDHandlerManager, "rx complete");
    }

    public static final void run$2(AActionS606S0100000_48 aActionS606S0100000_48) {
        HeaderDetailActivity headerDetailActivity = (HeaderDetailActivity) aActionS606S0100000_48.l0;
        if (headerDetailActivity.P != null && headerDetailActivity.Q != null) {
            ObjectAnimator objectAnimator = headerDetailActivity.G;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            headerDetailActivity.P.clearAnimation();
            headerDetailActivity.P.setVisibility(8);
            headerDetailActivity.Q.setVisibility(0);
            return;
        }
        headerDetailActivity.i.clearAnimation();
        headerDetailActivity.i.setVisibility(8);
        headerDetailActivity.j.setVisibility(8);
        headerDetailActivity.h.setVisibility(0);
    }

    public AActionS606S0100000_48(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
