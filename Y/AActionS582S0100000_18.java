package Y;

import X.C758340Ti9;
import X.InterfaceC679930Qey;
import com.ss.android.ugc.aweme.shortvideo.experiment.FixVideoPublishANR;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.cover.InfiniCoverCompiler;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import io.reactivex.functions.Action;

/* loaded from: classes11.dex */
public class AActionS582S0100000_18 implements Action {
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
            case 5:
                run$5(this);
                break;
        }
    }

    public static final void run$1(AActionS582S0100000_18 aActionS582S0100000_18) {
        ((InterfaceC679930Qey) aActionS582S0100000_18.l0).dismiss();
    }

    public static final void run$2(AActionS582S0100000_18 aActionS582S0100000_18) {
        ((InterfaceC679930Qey) aActionS582S0100000_18.l0).dismiss();
    }

    public static final void run$3(AActionS582S0100000_18 aActionS582S0100000_18) {
        ((InterfaceC679930Qey) aActionS582S0100000_18.l0).dismiss();
    }

    public static final void run$4(AActionS582S0100000_18 aActionS582S0100000_18) {
        ((InterfaceC679930Qey) aActionS582S0100000_18.l0).dismiss();
    }

    public static final void run$5(AActionS582S0100000_18 aActionS582S0100000_18) {
        ((INLEMainTrackEditorRuntime) aActionS582S0100000_18.l0).LLD();
    }

    public static final void run$0(AActionS582S0100000_18 aActionS582S0100000_18) {
        InfiniCoverCompiler infiniCoverCompiler = ((C758340Ti9) aActionS582S0100000_18.l0).LJIIIIZZ;
        if (infiniCoverCompiler != null) {
            infiniCoverCompiler.destroy();
        }
        if (((Boolean) FixVideoPublishANR.LIZ.getValue()).booleanValue()) {
            ((C758340Ti9) aActionS582S0100000_18.l0).LJIIIIZZ = null;
        }
    }

    public AActionS582S0100000_18(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
