package X;

import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.comment.adapter.component.VHHighLightViewModel;
import com.ss.android.ugc.aweme.comment.experiment.CommentListQualityOptExp;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dAI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043990dAI extends AbstractC1037250czQ {
    public final C1044040dAN LJ;

    @Override // X.AbstractC1037250czQ, X.AbstractC1038750d1q
    public final /* bridge */ /* synthetic */ StateViewModel LJ() {
        return LJ();
    }

    @Override // X.AbstractC1037250czQ
    /* renamed from: LJIIJJI */
    public final C1038850d20 LJ() {
        C1044040dAN c1044040dAN = this.LJ;
        return new C1041690d6a(c1044040dAN.LIZ, c1044040dAN.LIZIZ);
    }

    @Override // X.AbstractC1038750d1q
    public final List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZJ() {
        VideoCommentPageParam videoCommentPageParamLIZ;
        final InterfaceC1041790d6k interfaceC1041790d6k = this.LJ.LIZ;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AbstractC1037250czQ(interfaceC1041790d6k) { // from class: X.0dAR
            public final InterfaceC1041790d6k LJ;

            @Override // X.AbstractC1037250czQ, X.AbstractC1038750d1q
            public final /* bridge */ /* synthetic */ StateViewModel LJ() {
                return LJ();
            }

            @Override // X.AbstractC1037250czQ
            /* renamed from: LJIIJJI */
            public final C1038850d20 LJ() {
                return new VHHighLightViewModel(this.LJ);
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC1041790d6k, "adapterContext");
                this.LJ = interfaceC1041790d6k;
            }
        });
        arrayList.add(new AbstractC1037250czQ(interfaceC1041790d6k) { // from class: X.0dAO
            public final InterfaceC1041790d6k LJ;

            @Override // X.AbstractC1037250czQ, X.AbstractC1038750d1q
            public final /* bridge */ /* synthetic */ StateViewModel LJ() {
                return LJ();
            }

            @Override // X.AbstractC1037250czQ
            /* renamed from: LJIIJJI */
            public final C1038850d20 LJ() {
                return new C1044060dAP(this.LJ);
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC1041790d6k, "adapterContext");
                this.LJ = interfaceC1041790d6k;
            }
        });
        arrayList.add(new AbstractC1037250czQ(interfaceC1041790d6k) { // from class: X.0dAH
            public final InterfaceC1041790d6k LJ;

            @Override // X.AbstractC1037250czQ, X.AbstractC1038750d1q
            public final /* bridge */ /* synthetic */ StateViewModel LJ() {
                return LJ();
            }

            @Override // X.AbstractC1037250czQ
            /* renamed from: LJIIJJI */
            public final C1038850d20 LJ() {
                return new C1043970dAG(this.LJ);
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC1041790d6k, "adapterContext");
                this.LJ = interfaceC1041790d6k;
            }
        });
        arrayList.add(new AbstractC1037250czQ(interfaceC1041790d6k) { // from class: X.0d6o
            public final InterfaceC1041790d6k LJ;

            @Override // X.AbstractC1037250czQ, X.AbstractC1038750d1q
            public final /* bridge */ /* synthetic */ StateViewModel LJ() {
                return LJ();
            }

            @Override // X.AbstractC1037250czQ
            /* renamed from: LJIIJJI */
            public final C1038850d20 LJ() {
                return new C1041820d6n(this.LJ);
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC1041790d6k, "adapterContext");
                this.LJ = interfaceC1041790d6k;
            }
        });
        if (!CommentListQualityOptExp.LIZJ() || ((videoCommentPageParamLIZ = this.LJ.LIZ.LIZ()) != null && videoCommentPageParamLIZ.isSlidesDetail())) {
            arrayList.add(new AbstractC1037250czQ(interfaceC1041790d6k) { // from class: X.0dAS
                public final InterfaceC1041790d6k LJ;

                @Override // X.AbstractC1037250czQ, X.AbstractC1038750d1q
                public final /* bridge */ /* synthetic */ StateViewModel LJ() {
                    return LJ();
                }

                @Override // X.AbstractC1037250czQ
                /* renamed from: LJIIJJI */
                public final C1038850d20 LJ() {
                    return new C1044170dAa(this.LJ);
                }

                {
                    Intrinsics.checkNotNullParameter(interfaceC1041790d6k, "adapterContext");
                    this.LJ = interfaceC1041790d6k;
                }
            });
        }
        final C1044040dAN c1044040dAN = this.LJ;
        arrayList.add(new AbstractC1037250czQ(c1044040dAN) { // from class: X.0dAJ
            public final C1044040dAN LJ;

            @Override // X.AbstractC1037250czQ, X.AbstractC1038750d1q
            public final /* bridge */ /* synthetic */ StateViewModel LJ() {
                return LJ();
            }

            @Override // X.AbstractC1037250czQ
            /* renamed from: LJIIJJI */
            public final C1038850d20 LJ() {
                return new C1044010dAK(this.LJ);
            }

            {
                Intrinsics.checkNotNullParameter(c1044040dAN, "rootParam");
                this.LJ = c1044040dAN;
            }
        });
        return arrayList;
    }

    public C1043990dAI(C1044040dAN rootParam) {
        Intrinsics.checkNotNullParameter(rootParam, "rootParam");
        this.LJ = rootParam;
    }
}
