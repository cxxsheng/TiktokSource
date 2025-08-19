package X;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0dhy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064870dhy extends C1064880dhz {
    public final List<InterfaceC1064900di1> a = new ArrayList();

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        Iterator<InterfaceC1064900di1> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onUnBind();
        }
    }

    @Override // X.C1064880dhz, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        Iterator<InterfaceC1064900di1> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZ(qModel);
        }
    }
}
