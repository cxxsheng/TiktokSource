package X;

import Y.ACallableS32S0400000_40;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import com.bytedance.dolphin_core.rerank.RankRealService;
import com.bytedance.dolphin_core.rerank.RankScene;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.13GG, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13GG implements C13GI<Object> {
    public final /* synthetic */ ACallableS32S0400000_40 LIZ;

    public C13GG(ACallableS32S0400000_40 aCallableS32S0400000_40) {
        this.LIZ = aCallableS32S0400000_40;
    }

    @Override // X.C13GI
    public final void LIZ(C13GA<Object> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        ((RankRealService) this.LIZ.l0).mainLooper.post(new Runnable() { // from class: X.13GN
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
        try {
            C13GQ c13gq = (C13GQ) this.LIZ.l3;
            C20022913Fw c20022913Fw = new C20022913Fw();
            List<BaseRankModel<?>> list = result.LJ.LJ;
            if (list != null) {
                List<BaseRankModel<ORIGIN_MODEL>> listAsMutableList = TypeIntrinsics.asMutableList(list);
                Intrinsics.checkNotNullParameter(listAsMutableList, "<set-?>");
                c20022913Fw.LIZ = listAsMutableList;
                c20022913Fw.LIZIZ = result.LJ.LJIIJ;
                c13gq.LIZ(c20022913Fw);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<com.bytedance.dolphin_api.rerank.model.BaseRankModel<ORIGIN_MODEL>>");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.dolphin_core.rer.RankRealService$startRankTask$2$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
            ((C13GQ) this.LIZ.l3).onFailed(e);
            ACallableS32S0400000_40 aCallableS32S0400000_40 = this.LIZ;
            RankRealService rankRealService = (RankRealService) aCallableS32S0400000_40.l0;
            C13GA c13ga = (C13GA) aCallableS32S0400000_40.l1;
            C13GU c13gu = new C13GU();
            c13gu.LIZ = "pipeline_exception";
            c13gu.LIZJ = e.getMessage();
            rankRealService.reportFailEvent(c13ga, c13gu);
        }
    }

    @Override // X.C13GI
    public final void LIZIZ(Throwable e, final C13GA<Object> chain, C13GU c13gu) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(chain, "chain");
        ((RankRealService) this.LIZ.l0).mainLooper.post(new Runnable() { // from class: X.13GP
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
