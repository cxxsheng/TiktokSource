package Y;

import com.bytedance.gamecp.cloudgame_impl.view.DownloadProgressDialog;
import com.ss.android.ugc.aweme.profile.ui.widget.StatedButton;
import io.reactivex.functions.Action;

/* loaded from: classes14.dex */
public class AActionS584S0100000_20 implements Action {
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
        }
    }

    public static final void run$1(AActionS584S0100000_20 aActionS584S0100000_20) {
        ((StatedButton) aActionS584S0100000_20.l0).c = false;
    }

    public static final void run$0(AActionS584S0100000_20 aActionS584S0100000_20) {
        ((DownloadProgressDialog) aActionS584S0100000_20.l0).fakeProgressRunning.set(false);
    }

    public AActionS584S0100000_20(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
