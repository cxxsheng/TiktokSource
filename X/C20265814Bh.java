package X;

import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggViewModel;
import com.ss.android.ugc.aweme.feed.quick.component.digg.util.DiggGroupEventListeners;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Bh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20265814Bh extends QPresenter {
    public ViewModelStoreOwner a = new C14BZ();
    public QModel b;
    public InterfaceC1666690tMe c;

    public InterfaceC20267514By T() {
        return null;
    }

    public void W(QModel model, InterfaceC1666690tMe diggParams) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(diggParams, "diggParams");
    }

    public void X(QModel model, InterfaceC1666690tMe diggParams) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(diggParams, "diggParams");
    }

    public final C1341530kuC V() {
        return U().e;
    }

    public final DiggViewModel U() {
        return (DiggViewModel) new ViewModelProvider(this.a).get(DiggViewModel.class);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        DiggViewModel diggViewModelU = U();
        InterfaceC20267514By interfaceC20267514ByT = T();
        DiggGroupEventListeners diggGroupEventListeners = diggViewModelU.i;
        if (interfaceC20267514ByT == null) {
            diggGroupEventListeners.getClass();
        } else if (((ArrayList) diggGroupEventListeners.LIZ).contains(interfaceC20267514ByT)) {
            ((ArrayList) diggGroupEventListeners.LIZ).remove(interfaceC20267514ByT);
        }
        InterfaceC1666690tMe interfaceC1666690tMe = this.c;
        QModel qModel = this.b;
        if (interfaceC1666690tMe != null && qModel != null) {
            X(qModel, interfaceC1666690tMe);
        }
        this.c = null;
        this.b = null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        Object objLIZLLL;
        InterfaceC2178808Yt interfaceC2178808Yt;
        this.b = qModel;
        InterfaceC1666690tMe interfaceC1666690tMe = null;
        if ((qModel instanceof InterfaceC2178808Yt) && (interfaceC2178808Yt = (InterfaceC2178808Yt) qModel) != null) {
            objLIZLLL = interfaceC2178808Yt.LIZLLL();
        } else {
            objLIZLLL = null;
        }
        if (objLIZLLL instanceof InterfaceC1666690tMe) {
            interfaceC1666690tMe = (InterfaceC1666690tMe) objLIZLLL;
        }
        this.c = interfaceC1666690tMe;
        QModel qModel2 = this.b;
        if (interfaceC1666690tMe != null && qModel2 != null) {
            W(qModel2, interfaceC1666690tMe);
        }
        DiggViewModel diggViewModelU = U();
        InterfaceC20267514By interfaceC20267514ByT = T();
        DiggGroupEventListeners diggGroupEventListeners = diggViewModelU.i;
        if (interfaceC20267514ByT == null) {
            diggGroupEventListeners.getClass();
        } else {
            if (((ArrayList) diggGroupEventListeners.LIZ).contains(interfaceC20267514ByT)) {
                return;
            }
            ((ArrayList) diggGroupEventListeners.LIZ).add(interfaceC20267514ByT);
        }
    }
}
