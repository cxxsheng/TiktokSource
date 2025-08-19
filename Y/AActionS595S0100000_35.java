package Y;

import X.C1772870w7u;
import android.view.View;
import android.widget.TextView;
import com.bytedance.alligator.tools.now.camera.shoot.NowCameraController;
import com.bytedance.alligator.tools.now.camera.shoot.filter.NowCameraFilterComponent;
import com.ss.android.ugc.closefriends.camera.shoot.CloseFriendsCameraLifeManager;
import com.ss.android.ugc.closefriends.camera.shoot.effect.MomentFilterWidget;
import io.reactivex.functions.Action;

/* loaded from: classes30.dex */
public class AActionS595S0100000_35 implements Action {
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
            case 4:
                run$4(this);
                break;
        }
    }

    public static final void run$1(AActionS595S0100000_35 aActionS595S0100000_35) {
        TextView textView = ((NowCameraFilterComponent) aActionS595S0100000_35.l0).f;
        if (textView != null) {
            C1772870w7u.LIZJ(textView);
        }
    }

    public static final void run$2(AActionS595S0100000_35 aActionS595S0100000_35) {
        ((CloseFriendsCameraLifeManager) aActionS595S0100000_35.l0).c.LJI(null);
    }

    public static final void run$3(AActionS595S0100000_35 aActionS595S0100000_35) {
        TextView textView = ((MomentFilterWidget) aActionS595S0100000_35.l0).f;
        if (textView != null) {
            C1772870w7u.LIZJ(textView);
        }
    }

    public static final void run$4(AActionS595S0100000_35 aActionS595S0100000_35) {
        View view = ((MomentFilterWidget) aActionS595S0100000_35.l0).h;
        if (view != null) {
            C1772870w7u.LIZJ(view);
        }
    }

    public static final void run$0(AActionS595S0100000_35 aActionS595S0100000_35) {
        ((NowCameraController) aActionS595S0100000_35.l0).LIZIZ();
        ((NowCameraController) aActionS595S0100000_35.l0).a.LIZJ(null);
        ((NowCameraController) aActionS595S0100000_35.l0).a.LIZLLL();
    }

    public AActionS595S0100000_35(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
