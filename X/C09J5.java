package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09J5, reason: invalid class name */
/* loaded from: classes45.dex */
public abstract class C09J5 extends OBasePlayerPresenter {
    public final LVTPlayerViewModel b;
    public C09K8 c;
    public Aweme d;

    public abstract void U();

    public C09J5(LVTPlayerViewModel playerVM) {
        Intrinsics.checkNotNullParameter(playerVM, "playerVM");
        this.b = playerVM;
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        Aweme aweme;
        super.onBind(qModel);
        if (!(qModel instanceof C09K8)) {
            return;
        }
        C09K8 c09k8 = (C09K8) qModel;
        this.c = c09k8;
        EntItemStruct entItemStruct = c09k8.a;
        if (entItemStruct != null) {
            aweme = entItemStruct.getAweme();
        } else {
            aweme = null;
        }
        this.d = aweme;
        U();
    }

    public final void T(MutableLiveData mutableLiveData, Observer observer) {
        LifecycleOwner lifecycleOwner;
        Intrinsics.checkNotNullParameter(observer, "observer");
        C09K8 c09k8 = this.c;
        if (c09k8 != null && (lifecycleOwner = c09k8.d) != null && mutableLiveData != null) {
            mutableLiveData.observe(lifecycleOwner, observer);
        }
    }
}
