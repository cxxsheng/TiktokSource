package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dhb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064640dhb extends C1069070dok {
    public final int n;

    @Override // X.C1069070dok
    public final C1069070dok LIZIZ(int i, AbstractC1069140dor channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1064640dhb(QPresenter presenter) {
        super(R.layout.__res_0x7f0d33e5, presenter, 4);
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.n = 0;
    }

    @Override // X.C1069070dok
    public final C1069070dok LIZJ(C1069070dok item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.LIZJ(item, R.id.content);
        return this;
    }
}
