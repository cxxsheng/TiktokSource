package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* renamed from: X.0en4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1106470en4 {
    public final MutableSharedFlow<C1101460eez> LIZ;
    public QContext LIZIZ;
    public Aweme LIZJ;
    public VideoItemParams LIZLLL;
    public final MutableSharedFlow LJ;

    public abstract void LIZ();

    public abstract void LIZJ();

    public abstract void LIZLLL(FeedPlayProgressParam feedPlayProgressParam);

    public AbstractC1106470en4() {
        MutableSharedFlow<C1101460eez> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.LIZ = mutableSharedFlowMutableSharedFlow$default;
        this.LJ = mutableSharedFlowMutableSharedFlow$default;
    }

    public void LIZIZ(QContext qContext, VideoItemParams videoItemParams, Aweme aweme) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.LIZIZ = qContext;
        this.LIZLLL = videoItemParams;
        this.LIZJ = aweme;
    }
}
