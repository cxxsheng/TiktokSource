package X;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListDataFetchHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d2T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039140d2T extends C1038620d1d<C1037380czd> {
    public final C1047690dGG g;
    public final CommentListDataFetchHelper h;
    public InterfaceC1039160d2V i;

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final InterfaceC1037470czm hl1() {
        return new InterfaceC1039160d2V() { // from class: X.0d2U
            @Override // X.InterfaceC1039160d2V
            public final RecyclerView getRecyclerView() {
                InterfaceC1039160d2V interfaceC1039160d2V = this.a.i;
                if (interfaceC1039160d2V != null) {
                    return interfaceC1039160d2V.getRecyclerView();
                }
                return null;
            }
        };
    }

    @Override // X.C1038620d1d, com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void cl1(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1047950dGg) {
            kl1(event);
            return;
        }
        if (event instanceof C1047940dGf) {
            kl1(event);
            return;
        }
        if (!(event instanceof C1057430dVy)) {
            return;
        }
        kl1(event);
        CommentListDataFetchHelper commentListDataFetchHelper = this.h;
        if (commentListDataFetchHelper == null) {
            return;
        }
        EventBusWrapper.unregister(commentListDataFetchHelper);
        commentListDataFetchHelper.LJJII();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1039140d2T(C1047690dGG cmtContext, C1037380czd initialState) {
        InterfaceC1046730dEi interfaceC1046730dEiFq0;
        InterfaceC1038710d1m interfaceC1038710d1m;
        super(initialState);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.g = cmtContext;
        CommentListDataFetchHelper commentListDataFetchHelper = new CommentListDataFetchHelper(cmtContext.b, cmtContext.e, this.g);
        this.h = commentListDataFetchHelper;
        Fragment fragment = cmtContext.e;
        if (fragment != null && (interfaceC1038710d1m = (InterfaceC1038710d1m) C1056400dUJ.LIZ(InterfaceC1038710d1m.class, fragment)) != null) {
            interfaceC1046730dEiFq0 = interfaceC1038710d1m.Fq0();
        } else {
            interfaceC1046730dEiFq0 = null;
        }
        commentListDataFetchHelper.r = interfaceC1046730dEiFq0;
    }
}
