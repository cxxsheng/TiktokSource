package X;

import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.interactive.InteractiveViewModel;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0czy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037590czy extends C1038350d1C<C1035300cwH> {
    public final InteractiveViewModel g;
    public InterfaceC1037600czz h;

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final InterfaceC1037470czm hl1() {
        return new InterfaceC1037570czw() { // from class: X.0czx
            @Override // X.InterfaceC1037570czw
            public final InteractiveViewModel Z8() {
                return this.a.g;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
            @Override // X.InterfaceC1037570czw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final androidx.fragment.app.Fragment getFragment() {
                /*
                    r3 = this;
                    X.0czy r0 = r3.a
                    X.0czz r0 = r0.h
                    if (r0 == 0) goto L26
                    android.content.Context r2 = r0.getContext()
                    if (r2 == 0) goto L26
                    X.0czy r0 = r3.a
                    X.0Ees r0 = r0.bl1()
                    X.0cwH r0 = (X.C1035300cwH) r0
                    com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r0.LIZJ
                    if (r0 == 0) goto L24
                    boolean r1 = r0.getShowInDialog()
                    r0 = 1
                    if (r1 != r0) goto L24
                L1f:
                    androidx.fragment.app.Fragment r0 = X.C1038740d1p.LIZIZ(r2, r0)
                    return r0
                L24:
                    r0 = 0
                    goto L1f
                L26:
                    r0 = 0
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1037580czx.getFragment():androidx.fragment.app.Fragment");
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1037590czy(C1035300cwH s) {
        super(s);
        Intrinsics.checkNotNullParameter(s, "s");
        InteractiveViewModel interactiveViewModel = new InteractiveViewModel(1);
        this.g = interactiveViewModel;
        interactiveViewModel.LIZ(new C1040300d4L(((C1035300cwH) bl1()).LIZIZ, ((C1035300cwH) bl1()).LIZJ, null, new CommentItemViewState(((C1035300cwH) bl1()).LIZ), this));
    }
}
