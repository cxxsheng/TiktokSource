package X;

import Y.ASListenerS14S0100000_23;
import com.bytedance.common.jato.Jato;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0baN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983280baN extends AbstractC977140bQT {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C0USE LIZIZ;
    public final ASListenerS14S0100000_23 LIZJ;

    @Override // X.AbstractC977140bQT
    public final void LJII() {
        if (this.LIZIZ.LIZIZ() == 1) {
            C1917040zsR.LIZ();
            C1916840zs7.LIZIZ();
        }
    }

    @Override // X.AbstractC977140bQT
    public final void LJIIIIZZ() {
        GuessLikeRecyclerView guessLikeRecyclerView;
        ASListenerS14S0100000_23 aSListenerS14S0100000_23 = this.LIZJ;
        if (aSListenerS14S0100000_23 != null && (guessLikeRecyclerView = this.LIZ.LIZLLL) != null) {
            guessLikeRecyclerView.removeOnScrollListener(aSListenerS14S0100000_23);
        }
    }

    @Override // X.AbstractC977140bQT
    public final void LJ(C991430bnW guessLikeContext, GuessLikeRecyclerView guessLikeRecyclerView) {
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
        ASListenerS14S0100000_23 aSListenerS14S0100000_23 = this.LIZJ;
        if (aSListenerS14S0100000_23 != null && guessLikeRecyclerView != null) {
            guessLikeRecyclerView.addOnScrollListener(aSListenerS14S0100000_23);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C983280baN(C977370bQq containerPerfContext, C0USE config) {
        super(containerPerfContext);
        Intrinsics.checkNotNullParameter(containerPerfContext, "containerPerfContext");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ = config;
        this.LIZJ = new ASListenerS14S0100000_23(this, 24);
        if (config.LIZIZ() == 1) {
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0zs6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1917110zsY.LIZ();
                    Jato.requestBlockGc(5000L);
                    C1917040zsR.LIZIZ(5000L);
                    C1916840zs7.LIZ();
                }
            });
        }
    }
}
