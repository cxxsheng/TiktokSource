package X;

import com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;

/* renamed from: X.0Ww4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC843410Ww4 extends BasePresenter {
    public abstract void s0(QModel qModel);

    public void u0(QModel qModel) {
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter
    public final void T(QModel qModel) {
        if (!hasBind()) {
            s0(qModel);
        } else {
            u0(qModel);
        }
    }
}
