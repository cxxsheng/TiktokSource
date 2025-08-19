package X;

import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import com.ss.android.ugc.aweme.rank.impl.common.RankSimpleModel;
import com.ss.android.ugc.aweme.rank.impl.recommend.RFRDataProvider;
import com.ss.android.ugc.aweme.rank.impl.recommend.RFRScene$callback$1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13FG, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C13FG<BUSINESS_MODEL, SIMPLE_MODEL extends RankSimpleModel<BUSINESS_MODEL>> {
    public final C13FJ<BUSINESS_MODEL, SIMPLE_MODEL> LIZ;

    public abstract RFRScene$callback$1 LIZ();

    public abstract C20022813Fv<SIMPLE_MODEL> LIZIZ();

    public abstract void LIZJ();

    public C13FG(RFRDataProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
    }

    public final void LIZLLL(final C13GR sessionConfig) {
        Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
        C13FH.LIZ(this);
        C13FJ<BUSINESS_MODEL, SIMPLE_MODEL> c13fj = this.LIZ;
        final C13F6 c13f6LJIIL = c13fj.LJIIL();
        List<BaseRankModel<SIMPLE_MODEL>> listLJIIIZ = c13fj.LJIIIZ(sessionConfig.LIZJ);
        if (!listLJIIIZ.isEmpty()) {
            C13G9 c13g9 = C13G9.LIZIZ;
            LIZJ();
            c13g9.startRankTask("feed", sessionConfig, listLJIIIZ, new C13GQ<SIMPLE_MODEL>(this) { // from class: X.13FF
                public final /* synthetic */ C13FG<BUSINESS_MODEL, SIMPLE_MODEL> LIZ;

                @Override // X.C13GQ
                public final void LIZ(C20022913Fw<SIMPLE_MODEL> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    this.LIZ.LIZ().LIZIZ(result, c13f6LJIIL, sessionConfig);
                }

                @Override // X.C13GQ
                public final void onFailed(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    this.LIZ.LIZ().LIZ(throwable, c13f6LJIIL);
                }

                {
                    this.LIZ = this;
                }
            });
        }
    }
}
