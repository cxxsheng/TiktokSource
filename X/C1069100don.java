package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0don, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1069100don extends SharePanelModel {
    public final int r;

    public C1069100don() {
        this(0, null, false, 15);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1069100don(int i, QPresenter presenter, boolean z, int i2) {
        int i3;
        i = (i2 & 1) != 0 ? R.layout.__res_0x7f0d337a : i;
        if ((i2 & 2) != 0) {
            i3 = -1;
        } else {
            i3 = 0;
        }
        presenter = (i2 & 4) != 0 ? new C1069110doo() : presenter;
        z = (i2 & 8) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        super(i, presenter, z);
        this.r = i3;
    }
}
