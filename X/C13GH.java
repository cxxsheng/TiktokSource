package X;

import Y.ACallableS32S0400000_40;
import com.bytedance.dolphin_core.rerank.RankRealService;
import com.bytedance.dolphin_core.rerank.RankScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13GH, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13GH implements C13GI<Object> {
    public final /* synthetic */ ACallableS32S0400000_40 LIZ;

    public C13GH(ACallableS32S0400000_40 aCallableS32S0400000_40) {
        this.LIZ = aCallableS32S0400000_40;
    }

    @Override // X.C13GI
    public final void LIZ(C13GA<Object> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        ((RankRealService) this.LIZ.l0).mainLooper.post(new Runnable() { // from class: X.13GM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ACallableS32S0400000_40 aCallableS32S0400000_40 = this.a.LIZ;
                RankScene rankScene = (RankScene) aCallableS32S0400000_40.l2;
                String token = ((C13GA) aCallableS32S0400000_40.l1).LJI;
                rankScene.getClass();
                Intrinsics.checkNotNullParameter(token, "token");
                rankScene.LIZLLL.remove(token);
            }
        });
        C13GQ c13gq = (C13GQ) this.LIZ.l3;
        C20022913Fw c20022913Fw = new C20022913Fw();
        c20022913Fw.LIZIZ = result.LJ.LJIIJ;
        c13gq.LIZ(c20022913Fw);
    }

    @Override // X.C13GI
    public final void LIZIZ(Throwable e, final C13GA<Object> chain, C13GU c13gu) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(chain, "chain");
        ((RankRealService) this.LIZ.l0).mainLooper.post(new Runnable() { // from class: X.13GO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RankScene rankScene = (RankScene) this.a.LIZ.l2;
                String token = chain.LJI;
                rankScene.getClass();
                Intrinsics.checkNotNullParameter(token, "token");
                rankScene.LIZLLL.remove(token);
            }
        });
        ((C13GQ) this.LIZ.l3).onFailed(e);
        ((RankRealService) this.LIZ.l0).reportFailEvent(chain, c13gu);
        e.getMessage();
    }
}
