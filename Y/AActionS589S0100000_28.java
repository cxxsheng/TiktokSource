package Y;

import X.C1306190jzC;
import X.C1319160kK7;
import X.C1332640kfr;
import android.view.View;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.teen.albumfeed.presenter.EpisodeChoosePanelViewModel;
import com.ss.android.ugc.aweme.teen.albumfeed.presenter.TeenAlbumPresenter;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumModel;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchAwemeModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.functions.Action;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class AActionS589S0100000_28 implements Action {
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
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
        }
    }

    public static final void run$2(AActionS589S0100000_28 aActionS589S0100000_28) {
        ((EpisodeChoosePanelViewModel) aActionS589S0100000_28.l0).g = null;
    }

    public static final void run$3(AActionS589S0100000_28 aActionS589S0100000_28) {
        ((TeenAlbumPresenter) aActionS589S0100000_28.l0).LIZIZ = null;
    }

    public static final void run$4(AActionS589S0100000_28 aActionS589S0100000_28) {
        ((C1306190jzC) aActionS589S0100000_28.l0).getClass();
    }

    public static final void run$5(AActionS589S0100000_28 aActionS589S0100000_28) {
        ((C1306190jzC) aActionS589S0100000_28.l0).getClass();
    }

    public static final void run$6(AActionS589S0100000_28 aActionS589S0100000_28) {
        ((TeenSearchAlbumModel) aActionS589S0100000_28.l0).a = null;
    }

    public static final void run$7(AActionS589S0100000_28 aActionS589S0100000_28) {
        ((TeenSearchAwemeModel) aActionS589S0100000_28.l0).a = null;
    }

    public static final void run$0(AActionS589S0100000_28 aActionS589S0100000_28) {
        final C1332640kfr c1332640kfr = (C1332640kfr) aActionS589S0100000_28.l0;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0kft
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                C1332640kfr c1332640kfr2 = c1332640kfr;
                Challenge challenge = c1332640kfr2.o;
                if (challenge != null && Intrinsics.areEqual(challenge, c1332640kfr2.a.getValue())) {
                    z = true;
                } else {
                    z = false;
                }
                c1332640kfr2.i2(z);
            }
        });
    }

    public static final void run$1(AActionS589S0100000_28 aActionS589S0100000_28) {
        View view = ((C1319160kK7) aActionS589S0100000_28.l0).LIZLLL;
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
    }

    public AActionS589S0100000_28(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
