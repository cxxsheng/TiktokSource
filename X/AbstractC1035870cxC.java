package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cxC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1035870cxC extends QPresenter {
    public final CommentFeedFragment a;
    public boolean b;
    public boolean c;

    public abstract Aweme T();

    public abstract Class<? extends QUIModule> U();

    public void X(int i) {
    }

    public abstract boolean Y();

    public boolean Z() {
        return this instanceof C1035340cwL;
    }

    public void a0() {
    }

    public void b0() {
    }

    public void c0() {
    }

    public void d0(int i) {
    }

    public final C1036530cyG V() {
        return C0BE3.LIZ(this.a);
    }

    public void W() {
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData<Integer> mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4;
        C1036530cyG c1036530cyGV = V();
        if (c1036530cyGV != null && (mutableLiveData4 = c1036530cyGV.n) != null) {
            mutableLiveData4.observe(this.a, new C286340B4b(new ALambdaS908S0100000_24(this, 318)));
        }
        C1036530cyG c1036530cyGV2 = V();
        if (c1036530cyGV2 != null && (mutableLiveData3 = c1036530cyGV2.B) != null) {
            mutableLiveData3.observe(this.a, new C286340B4b(new ALambdaS908S0100000_24(this, 315)));
        }
        C1036530cyG c1036530cyGV3 = V();
        if (c1036530cyGV3 != null && (mutableLiveData2 = c1036530cyGV3.q) != null) {
            mutableLiveData2.observe(this.a, new C286340B4b(new ALambdaS908S0100000_24(this, 317)));
        }
        C1036530cyG c1036530cyGV4 = V();
        if (c1036530cyGV4 != null && (mutableLiveData = c1036530cyGV4.u) != null) {
            mutableLiveData.observe(this.a, new C286340B4b(new ALambdaS908S0100000_24(this, 316)));
        }
    }

    public AbstractC1035870cxC(CommentFeedFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        if (!this.b) {
            this.b = true;
            W();
        }
    }
}
