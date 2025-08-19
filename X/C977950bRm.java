package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.AtomicTaskPriority;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.AtomicTaskProvider;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.CardFrameAttr;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.FeedCardHighlightStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bRm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C977950bRm extends AbstractC978990bTS<C977940bRl> {
    public float LJIIJJI = AtomicTaskPriority.FeedCardHighLightPriority.getPriority();
    public int LJIIL = -1;
    public CardFrameAttr LJIILIIL;

    @Override // X.AbstractC978990bTS
    public final float LIZIZ() {
        return this.LJIIJJI;
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978980bTR LIZ() {
        return new AbstractC978980bTR<Object>(this) { // from class: X.0bRl
            public final int LIZLLL;
            public final CardFrameAttr LJ;

            @Override // X.InterfaceC979120bTf
            public final String getId() {
                return AtomicTaskProvider.feedCardHighlightTask.getTaskId();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "builder");
                this.LIZLLL = this.LJIIL;
                this.LJ = this.LJIILIIL;
            }

            @Override // X.AbstractC978980bTR, X.InterfaceC979120bTf
            public final void LJIIJ(C979040bTX context) {
                C977960bRn c977960bRnLIZ;
                MutableLiveData<Pair<Integer, CardFrameAttr>> mutableLiveData;
                Intrinsics.checkNotNullParameter(context, "context");
                Fragment fragment = context.LIZIZ;
                if (fragment != null && (c977960bRnLIZ = C976230bP0.LIZ(fragment)) != null && (mutableLiveData = c977960bRnLIZ.c) != null) {
                    mutableLiveData.setValue(TuplesKt.to(Integer.valueOf(this.LIZLLL), this.LJ));
                }
            }
        };
    }

    @Override // X.AbstractC978990bTS
    public final void LJ(float f) {
        this.LJIIJJI = f;
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978990bTS<?> LIZLLL(AtomicTaskStruct struct) {
        int index;
        Intrinsics.checkNotNullParameter(struct, "struct");
        try {
            Unit unit = null;
            CardFrameAttr frameAttr = null;
            if (struct.getData() != null) {
                FeedCardHighlightStruct feedCardHighlightStruct = (FeedCardHighlightStruct) C021T.LIZ(struct.getData(), FeedCardHighlightStruct.class);
                if (feedCardHighlightStruct != null) {
                    index = feedCardHighlightStruct.getIndex();
                } else {
                    index = -1;
                }
                this.LJIIL = index;
                if (feedCardHighlightStruct != null) {
                    frameAttr = feedCardHighlightStruct.getFrameAttr();
                }
                this.LJIILIIL = frameAttr;
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
            return this;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.ta.fee204", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return this;
        }
    }
}
