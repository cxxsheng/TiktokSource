package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.helper.FeedScreenAdaptVn;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.juggle.ability.pile.PileActionType;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FMg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2309711FMg extends AbstractC2309771FMm {
    @Override // X.C1FN8
    public final C1FNF LIZ() {
        return new AbstractC2309671FMc() { // from class: X.1FMb
            @Override // X.AbstractC2309671FMc
            public final PileActionType LIZIZ() {
                return PileActionType.CONFLICT_TYPE_VIDEO_SCALE;
            }

            @Override // X.C1FNF
            public final void LIZ() {
                C2309651FMa c2309651FMa;
                VideoItemParams videoItemParams;
                String eventType;
                VideoItemParams videoItemParams2;
                Aweme aweme;
                Function0<? extends View> function0;
                View viewInvoke;
                FeedItemFragmentVM feedItemFragmentVM;
                VideoItemParams videoItemParams3;
                InterfaceC1659530tB6 interfaceC1659530tB6;
                FeedPlayerContext feedPlayerContext;
                WeakReference<C2309651FMa> weakReference = this.LIZ;
                if (weakReference != null && (c2309651FMa = weakReference.get()) != null && (videoItemParams = c2309651FMa.LIZJ) != null && (eventType = videoItemParams.getEventType()) != null && (videoItemParams2 = c2309651FMa.LIZJ) != null && (aweme = videoItemParams2.getAweme()) != null && (function0 = c2309651FMa.LIZIZ) != null && (viewInvoke = function0.invoke()) != null && (feedItemFragmentVM = c2309651FMa.LIZ) != null && (videoItemParams3 = c2309651FMa.LIZJ) != null && (interfaceC1659530tB6 = videoItemParams3.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                    FeedScreenAdaptVn feedScreenAdaptVn = FeedScreenAdaptVn.LJII;
                    FeedScreenAdaptVn.LJII.LJIIIZ(eventType, aweme, 0.5f, viewInvoke, feedPlayerContext, feedItemFragmentVM);
                }
            }
        };
    }

    @Override // X.C1FN8
    public final boolean LIZIZ(C2309681FMd context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C2309741FMj c2309741FMj = context.LIZIZ;
        double d = c2309741FMj.LIZJ;
        C2309741FMj c2309741FMj2 = context.LIZJ;
        if (d != c2309741FMj2.LIZJ || c2309741FMj.LIZ != c2309741FMj2.LIZ) {
            return true;
        }
        return false;
    }

    @Override // X.C1FN8
    public final void LIZJ(C2309681FMd context) {
        C2301021EvJ c2301021EvJ;
        Intrinsics.checkNotNullParameter(context, "context");
        C2301021EvJ c2301021EvJ2 = context.LJFF;
        if (c2301021EvJ2 == null || (c2301021EvJ = context.LJ) == null) {
            return;
        }
        C2309741FMj c2309741FMj = context.LIZJ;
        Intrinsics.checkNotNullParameter(c2309741FMj, "<set-?>");
        context.LIZIZ = c2309741FMj;
        c2301021EvJ2.LIZLLL = Math.min(c2301021EvJ.LIZLLL, c2309741FMj.LIZLLL);
        c2301021EvJ2.LIZJ = Math.max(c2301021EvJ.LIZJ, context.LIZIZ.LIZJ);
    }
}
