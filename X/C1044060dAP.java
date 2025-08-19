package X;

import X.AbstractC1044100dAT;
import X.C1043750d9u;
import X.C1044110dAU;
import X.C1044120dAV;
import X.C1056400dUJ;
import androidx.core.util.Consumer;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.experiment.CommentJustSawSettings;
import com.ss.android.ugc.aweme.feed.api.GlobalApiKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dAP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044060dAP extends C1038850d20 {
    public final InterfaceC1041790d6k g;

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void Yk1() {
        C1059710dZe.LIZ(this.g.getAdapter(), C1040850d5E.class, new Consumer() { // from class: X.0dAQ
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                RecyclerView.ViewHolder viewHolder = ((C1040850d5E) obj).LIZIZ;
                if (viewHolder instanceof AbstractC1040100d41) {
                    C1044060dAP c1044060dAP = this.LIZ;
                    final int adapterPosition = viewHolder.getAdapterPosition();
                    GlobalApiKt.ifNotNull(c1044060dAP.g.LJFF(), c1044060dAP.g.getFragment(), new Function2<C1043750d9u, Fragment, Unit>() { // from class: com.ss.android.ugc.aweme.comment.adapter.component.JustSawViewModel$tryDismissJustSaw$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(C1043750d9u c1043750d9u, Fragment fragment) {
                            Integer num;
                            Triple triple;
                            C1043750d9u commentListVM = c1043750d9u;
                            Fragment fragment2 = fragment;
                            Intrinsics.checkNotNullParameter(commentListVM, "commentListVM");
                            Intrinsics.checkNotNullParameter(fragment2, "fragment");
                            if (commentListVM.P) {
                                AbstractC1044100dAT abstractC1044100dAT = (AbstractC1044100dAT) C1056400dUJ.LIZIZ(C1044120dAV.class, fragment2);
                                if (abstractC1044100dAT != null && (triple = (Triple) abstractC1044100dAT.a.getValue()) != null) {
                                    num = (Integer) triple.getFirst();
                                } else {
                                    num = null;
                                }
                                AbstractC1044100dAT abstractC1044100dAT2 = (AbstractC1044100dAT) C1056400dUJ.LIZIZ(C1044110dAU.class, fragment2);
                                if (num != null && abstractC1044100dAT2 != null) {
                                    if (adapterPosition == num.intValue() - 1) {
                                        abstractC1044100dAT2.LIZ(Boolean.TRUE);
                                    }
                                    if (commentListVM.f2842O < ((Number) CommentJustSawSettings.LIZ.getValue()).intValue()) {
                                        commentListVM.f2842O++;
                                    } else {
                                        abstractC1044100dAT2.LIZ(Boolean.TRUE);
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        });
    }

    public C1044060dAP(InterfaceC1041790d6k adapterContext) {
        Intrinsics.checkNotNullParameter(adapterContext, "adapterContext");
        this.g = adapterContext;
    }
}
