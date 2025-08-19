package X;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.component.ui.input.keyboard.AiInputKeyboardShowNewPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.SoftInputResizeFuncLayoutView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0hJi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203590hJi implements InterfaceC1204820hLh {
    public final MutableLiveData<Integer> LIZ = new MutableLiveData<>();
    public int LIZIZ = -1;
    public final List<InterfaceC1204310hKs> LIZJ = new ArrayList();
    public final /* synthetic */ AiInputKeyboardShowNewPresenter LIZLLL;

    @Override // X.InterfaceC1204820hLh
    public final void interceptKeyboardListener() {
    }

    @Override // X.InterfaceC1204850hLk
    public final int getPanelType() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1204820hLh
    public final void switchPanelNoneDependOnCurrentPanel() {
        if (this.LIZIZ == -2) {
            switchPanel(-1, "switchPanelNoneDependOnCurrentPanel", true);
        }
    }

    @Override // X.InterfaceC1204820hLh
    public final C1204750hLa onKeyBoardAnimator() {
        C1204760hLb animatorHelper;
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = this.LIZLLL.j;
        if (softInputResizeFuncLayoutView != null && (animatorHelper = softInputResizeFuncLayoutView.getAnimatorHelper()) != null) {
            return animatorHelper.LJIILLIIL;
        }
        return null;
    }

    public C1203590hJi(AiInputKeyboardShowNewPresenter aiInputKeyboardShowNewPresenter) {
        this.LIZLLL = aiInputKeyboardShowNewPresenter;
    }

    @Override // X.InterfaceC1204820hLh
    public final void LIZ(int i) {
        if (this.LIZIZ != -2) {
            switchPanel(-2, "changeKeyboardHeight", false);
            return;
        }
        this.LIZ.setValue(-2);
        this.LIZIZ = -2;
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = this.LIZLLL.j;
        if (softInputResizeFuncLayoutView == null) {
            return;
        }
        C1204760hLb c1204760hLb = softInputResizeFuncLayoutView.a;
        c1204760hLb.LIZJ(-2, c1204760hLb.LJIIJ, null, i);
    }

    @Override // X.InterfaceC1204850hLk
    public final void switchPanel(int i, String str, boolean z) {
        View viewFindFocus;
        if (i != -2) {
            if (i != -1) {
                if (i == 2) {
                    this.LIZLLL.b0();
                    return;
                }
                return;
            }
            AiInputKeyboardShowNewPresenter aiInputKeyboardShowNewPresenter = this.LIZLLL;
            SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = aiInputKeyboardShowNewPresenter.j;
            if (softInputResizeFuncLayoutView == null) {
                return;
            }
            C1203650hJo c1203650hJo = aiInputKeyboardShowNewPresenter.o;
            boolean z2 = false;
            if (c1203650hJo != null) {
                if (c1203650hJo.LIZIZ == null) {
                    c1203650hJo.LIZIZ = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(c1203650hJo.LIZ.getWindow(), R.id.cj);
                }
                RecyclerView recyclerView = c1203650hJo.LIZIZ;
                if (recyclerView != null && (viewFindFocus = recyclerView.findFocus()) != null && viewFindFocus.getId() != R.id.lwm) {
                    z2 = true;
                }
            }
            softInputResizeFuncLayoutView.LIZLLL(str, z2, z);
            return;
        }
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView2 = this.LIZLLL.j;
        if (softInputResizeFuncLayoutView2 == null) {
            return;
        }
        softInputResizeFuncLayoutView2.LJ(-2, str, z);
    }
}
