package X;

import com.ss.android.ugc.aweme.pile.clientcount.VideoAreaAdjustAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FMw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2309871FMw implements InterfaceC1096980eXl {
    public abstract boolean LIZIZ(C2309861FMv c2309861FMv, C1FN2 c1fn2);

    @Override // X.InterfaceC1096980eXl
    public final boolean LIZ(C2309861FMv context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1FN2 c1fn2LIZIZ = context.LJIILIIL;
        if (c1fn2LIZIZ == null) {
            int i = C20279914Gs.LIZLLL;
            double height = ((context.LIZIZ.getHeight() * 1.0d) / context.LIZIZ.getWidth()) * i;
            c1fn2LIZIZ = C2309821FMr.LIZIZ(context.LIZJ, context.LIZIZ, context.LJ, i, height);
            context.LJIIJJI = height;
            context.LJIILIIL = c1fn2LIZIZ;
        }
        VideoAreaAdjustAction videoAreaAdjustAction = new VideoAreaAdjustAction(VideoAreaAdjustAction.AdjustType.MID);
        context.LIZ.LIZJ(videoAreaAdjustAction);
        context.LJIIL = videoAreaAdjustAction;
        return LIZIZ(context, c1fn2LIZIZ);
    }
}
