package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;

/* renamed from: X.08jG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2239508jG extends QViewModel implements InterfaceC1341470ku6 {
    public final MutableLiveData<C2239408jF> a;
    public final MutableLiveData b;
    public final CollectActionPresenter c;
    public boolean d;

    public C2239508jG() {
        MutableLiveData<C2239408jF> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        this.b = mutableLiveData;
        CollectActionPresenter collectActionPresenter = new CollectActionPresenter();
        collectActionPresenter.LJJ(this);
        this.c = collectActionPresenter;
        this.d = true;
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectFailed(Exception exc) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("collect fail error = ");
        sb.append(exc);
        C01UB.LIZ(StringBuilderCache.release(sb), "CollectVM.onCollectFailed");
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectSuccess(BaseResponse baseResponse) {
        C2239408jF c2239408jFLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("collect success, resp = ");
        sb.append(baseResponse);
        C01UB.LIZ(StringBuilderCache.release(sb), "CollectVM.onCollectSuccess");
        C2239408jF value = this.a.getValue();
        if (value == null) {
            return;
        }
        boolean z = value.LIZJ;
        if (this.d) {
            c2239408jFLIZ = C2239408jF.LIZ(value, !z, 59);
            this.d = false;
        } else {
            c2239408jFLIZ = C2239408jF.LIZ(value, !z, 27);
        }
        this.a.setValue(c2239408jFLIZ);
    }
}
