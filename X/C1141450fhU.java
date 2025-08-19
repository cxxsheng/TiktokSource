package X;

import Y.AObserverS255S0100000_25;
import Y.AObserverS394S0200000_25;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import io.reactivex.disposables.Disposable;

/* renamed from: X.0fhU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1141450fhU extends QPresenter {
    public View a;
    public C1009150cG6 b;
    public Disposable c;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c = null;
        this.b = null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C992003nX c992003nX;
        String str;
        ShareFissionFeedVM shareFissionFeedVMLIZ;
        QLiveData<Boolean> qLiveData;
        QLiveData<String> qLiveData2;
        QLiveData<C1141390fhO> qLiveData3;
        QLiveData<Boolean> qLiveData4;
        ALog.i("ShareFissionFeedRootPresenter", "onBind");
        C1009150cG6 c1009150cG6 = new C1009150cG6();
        Bundle bundle = new Bundle();
        bundle.putString("FullFeedExtensionsFactoryKey", "share_fission_inner_feed");
        c1009150cG6.setArguments(bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = getQContext().activity().getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.x25, c1009150cG6);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        this.b = c1009150cG6;
        C992703ne c992703ne = ShareFissionFeedVM.s;
        c1009150cG6.cW(true);
        this.a = getQuery().find(R.id.x25).viewNullable();
        if (qModel instanceof C992003nX) {
            c992003nX = (C992003nX) qModel;
            if (c992003nX != null) {
                ShareFissionFeedVM shareFissionFeedVMLIZ2 = c992003nX.LIZ();
                if (shareFissionFeedVMLIZ2 != null && (qLiveData4 = shareFissionFeedVMLIZ2.a) != null) {
                    qLiveData4.observe(getQContext().lifecycleOwner(), new AObserverS255S0100000_25(this, 6), false);
                }
                ShareFissionFeedVM shareFissionFeedVMLIZ3 = c992003nX.LIZ();
                if (shareFissionFeedVMLIZ3 != null && (qLiveData3 = shareFissionFeedVMLIZ3.f) != null) {
                    qLiveData3.observe(getQContext().lifecycleOwner(), new AObserverS394S0200000_25(this, c992003nX, 0), true);
                }
                ShareFissionFeedVM shareFissionFeedVMLIZ4 = c992003nX.LIZ();
                if (shareFissionFeedVMLIZ4 != null && (qLiveData2 = shareFissionFeedVMLIZ4.l) != null) {
                    qLiveData2.observe(getQContext().lifecycleOwner(), new AObserverS255S0100000_25(this, 7), false);
                }
                ShareFissionFeedVM shareFissionFeedVMLIZ5 = c992003nX.LIZ();
                if (shareFissionFeedVMLIZ5 != null && (qLiveData = shareFissionFeedVMLIZ5.f12340m) != null) {
                    qLiveData.observe(getQContext().lifecycleOwner(), new AObserverS255S0100000_25(this, c992003nX, 8), false);
                }
            }
        } else {
            c992003nX = null;
        }
        if (c992003nX == null || (shareFissionFeedVMLIZ = c992003nX.LIZ()) == null || (str = shareFissionFeedVMLIZ.r) == null) {
            str = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("params_for_activity", "ug_activity");
        eventMapBuilderNewBuilder.appendParam("activity_name", "fission_video_share");
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("sdk_activity_landing_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share_fission.applog.ShareFissionAppLog", "com.ss.android.ugc.aweme.share_fission.applog.ShareFissionAppLog", "mobFeedPageShow", "(Ljava/lang/String;)V", "0");
    }
}
