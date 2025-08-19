package X;

import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B7V, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B7V {
    public final C2Feed LIZ;

    public final void LIZ() {
        C2FeedState c2FeedState;
        C2Feed c2Feed = this.LIZ;
        if (C1B6C.LIZ[c2Feed.p.ordinal()] == 1) {
            c2FeedState = C2FeedState.ERROR;
        } else {
            c2FeedState = this.LIZ.p;
        }
        c2Feed.LJJIII(c2FeedState);
    }

    public final void LIZJ() {
        C2FeedState c2FeedState;
        C2Feed c2Feed = this.LIZ;
        if (C1B6C.LIZ[c2Feed.p.ordinal()] == 2) {
            c2FeedState = C2FeedState.INITIAL;
        } else {
            C2Feed c2Feed2 = this.LIZ;
            if (c2Feed2.p == C2FeedState.EMPTY && c2Feed2.b.getExtraConfig().LIZ) {
                C2Feed c2Feed3 = this.LIZ;
                List<? extends C2Model> listLIZJ = c2Feed3.b.LJIILL;
                if (listLIZJ.isEmpty()) {
                    C1B7U c1b7u = C1B7U.LIZ;
                    C2FeedConfig c2FeedConfig = c2Feed3.b;
                    int i = (c2FeedConfig.LJIILJJIL * c2FeedConfig.LJJIJLIJ) / 2;
                    Function1 function1 = (Function1) c2FeedConfig.LJIILLIIL;
                    c1b7u.getClass();
                    listLIZJ = C1B7U.LIZJ(i, function1);
                }
                c2Feed3.LJI(listLIZJ, true, true);
                c2FeedState = C2FeedState.INITIAL;
            } else {
                c2FeedState = this.LIZ.p;
            }
        }
        c2Feed.LJJIII(c2FeedState);
    }

    public C1B7V(C2Feed c2Feed) {
        Intrinsics.checkNotNullParameter(c2Feed, "c2Feed");
        this.LIZ = c2Feed;
    }

    public final void LIZIZ(List<? extends C2Model> list, boolean z) {
        boolean z2;
        C2FeedState c2FeedState;
        if (list != null && !list.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean z3 = !z2;
        if (!z3 && z) {
            return;
        }
        C2Feed c2Feed = this.LIZ;
        int i = C1B6C.LIZ[c2Feed.p.ordinal()];
        if (i != 1 && i != 2) {
            c2FeedState = this.LIZ.p;
        } else if (z3) {
            c2FeedState = C2FeedState.FILLED;
        } else {
            c2FeedState = C2FeedState.EMPTY;
        }
        c2Feed.LJJIII(c2FeedState);
    }
}
