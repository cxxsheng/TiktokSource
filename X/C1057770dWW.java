package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.widgets.headerrefactor.AbsCommentHeaderViewExt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0dWW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1057770dWW implements InterfaceC1057910dWk {
    public final List<AbsCommentHeaderViewExt> a = new C1057840dWd().LIZ;
    public InterfaceC1057990dWs b;
    public InterfaceC1058060dWz c;
    public View d;

    public final void LIZIZ() {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            AbsCommentHeaderViewExt absCommentHeaderViewExt = (AbsCommentHeaderViewExt) it.next();
            Integer num = 8;
            if (num != null) {
                View view = absCommentHeaderViewExt.a;
                if (view != null) {
                    view.setVisibility(num.intValue());
                }
            } else {
                absCommentHeaderViewExt.getClass();
            }
        }
    }

    public final AbsCommentHeaderViewExt LIZ(C1032050cr2 c1032050cr2) {
        Object next;
        Iterator it = ((ArrayList) this.a).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((AbsCommentHeaderViewExt) next).LJII(c1032050cr2)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (AbsCommentHeaderViewExt) next;
    }

    @Override // X.InterfaceC1057910dWk
    public final void LJI(C1032050cr2 c1032050cr2, boolean z) throws Throwable {
        LIZIZ();
        AbsCommentHeaderViewExt absCommentHeaderViewExtLIZ = LIZ(c1032050cr2);
        if (absCommentHeaderViewExtLIZ != null) {
            absCommentHeaderViewExtLIZ.LIZ(c1032050cr2, z);
        }
        View view = this.d;
        if (view != null) {
            view.setPadding(0, 0, 0, 0);
        }
    }

    @Override // X.InterfaceC1057910dWk
    public final int LJIILIIL(FragmentActivity fragmentActivity, C1032050cr2 c1032050cr2) {
        Integer numValueOf;
        AbsCommentHeaderViewExt absCommentHeaderViewExtLIZ = LIZ(c1032050cr2);
        if (absCommentHeaderViewExtLIZ != null && (numValueOf = Integer.valueOf(absCommentHeaderViewExtLIZ.LIZJ())) != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
