package X;

import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.notification.model.UrgeModelV2;

/* renamed from: X.0kUJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325480kUJ extends BaseListPresenter<UrgeModelV2> {
    public final UrgeModelV2.Data LJJJJZI() {
        UrgeModelV2.Data data;
        T t2 = this.mModel;
        if (t2 == 0 || (data = (UrgeModelV2.Data) t2.getData()) == null) {
            return new UrgeModelV2.Data(0);
        }
        return data;
    }
}
