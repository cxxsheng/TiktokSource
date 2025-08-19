package X;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.SoftInputResizeFuncLayoutView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0hJh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203580hJh implements InterfaceC1204820hLh {
    public final MutableLiveData<Integer> LIZ = new MutableLiveData<>();
    public int LIZIZ = -1;
    public final List<InterfaceC1204310hKs> LIZJ = new ArrayList();
    public final /* synthetic */ C1203550hJe LIZLLL;

    @Override // X.InterfaceC1204820hLh
    public final void interceptKeyboardListener() {
    }

    @Override // X.InterfaceC1204850hLk
    public final int getPanelType() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1204820hLh
    public final C1204750hLa onKeyBoardAnimator() {
        return this.LIZLLL.LIZ.getAnimatorHelper().LJIILLIIL;
    }

    @Override // X.InterfaceC1204820hLh
    public final void switchPanelNoneDependOnCurrentPanel() {
        if (this.LIZIZ == -2) {
            switchPanel(-1, "switchPanelNoneDependOnCurrentPanel", true);
        }
    }

    public C1203580hJh(C1203550hJe c1203550hJe) {
        this.LIZLLL = c1203550hJe;
    }

    @Override // X.InterfaceC1204820hLh
    public final void LIZ(int i) {
        if (this.LIZIZ != -2) {
            switchPanel(-2, "changeKeyboardHeight", false);
            return;
        }
        this.LIZ.setValue(-2);
        this.LIZIZ = -2;
        C1204760hLb c1204760hLb = this.LIZLLL.LIZ.a;
        c1204760hLb.LIZJ(-2, c1204760hLb.LJIIJ, null, i);
    }

    @Override // X.InterfaceC1204850hLk
    public final void switchPanel(int i, String str, boolean z) {
        View viewFindFocus;
        if (i != -2) {
            if (i != -1) {
                if (i == 2) {
                    this.LIZLLL.LIZLLL();
                    return;
                }
                return;
            }
            C1203550hJe c1203550hJe = this.LIZLLL;
            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = c1203550hJe.LIZ;
            C1203650hJo c1203650hJo = c1203550hJe.LJ;
            if (c1203650hJo.LIZIZ == null) {
                c1203650hJo.LIZIZ = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(c1203650hJo.LIZ.getWindow(), R.id.cj);
            }
            RecyclerView recyclerView = c1203650hJo.LIZIZ;
            if (recyclerView != null) {
                viewFindFocus = recyclerView.findFocus();
            } else {
                viewFindFocus = null;
            }
            boolean z2 = false;
            if (viewFindFocus != null && viewFindFocus.getId() != R.id.lwm) {
                z2 = true;
            }
            softInputResizeFuncLayoutView.LIZLLL(str, z2, z);
            return;
        }
        this.LIZLLL.LIZ.LJ(-2, str, z);
    }
}
