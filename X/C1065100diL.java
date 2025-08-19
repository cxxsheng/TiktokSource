package X;

import Y.ASListenerS15S0100000_24;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0diL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1065100diL extends QPresenter {
    public List<QUIModule> a = new ArrayList();
    public LinearLayoutManager b;

    public void T(C1069070dok model, C1065090diK qModel, RecyclerView recycleView) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(qModel, "qModel");
        Intrinsics.checkNotNullParameter(recycleView, "recycleView");
    }

    public void W(C1069070dok panelModel, RecyclerView recycleView, List<? extends QUIModule> qUIModuleList) {
        Intrinsics.checkNotNullParameter(panelModel, "panelModel");
        Intrinsics.checkNotNullParameter(recycleView, "recycleView");
        Intrinsics.checkNotNullParameter(qUIModuleList, "qUIModuleList");
    }

    public C1065130diO V(C1069070dok panelModel) {
        Intrinsics.checkNotNullParameter(panelModel, "panelModel");
        return new C1065130diO(this.a, getQContext().context(), panelModel);
    }

    public final void U(int i) {
        int iFindLastVisibleItemPosition;
        AbstractC1066610dkm abstractC1066610dkm;
        List<QUIModule> list = this.a;
        if (list != null && !list.isEmpty()) {
            LinearLayoutManager linearLayoutManager = this.b;
            int iFindFirstVisibleItemPosition = -1;
            if (linearLayoutManager != null) {
                iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            } else {
                iFindLastVisibleItemPosition = -1;
            }
            LinearLayoutManager linearLayoutManager2 = this.b;
            if (linearLayoutManager2 != null) {
                iFindFirstVisibleItemPosition = linearLayoutManager2.findFirstVisibleItemPosition();
            }
            if (iFindLastVisibleItemPosition < 0 || iFindFirstVisibleItemPosition < 0 || iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
                return;
            }
            while (true) {
                QIPresenter qIPresenterPresenter = this.a.get(iFindFirstVisibleItemPosition).presenter();
                if ((qIPresenterPresenter instanceof AbstractC1066610dkm) && (abstractC1066610dkm = (AbstractC1066610dkm) qIPresenterPresenter) != null) {
                    abstractC1066610dkm.V(i);
                }
                if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                    iFindFirstVisibleItemPosition++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        if (!(qModel instanceof C1069070dok)) {
            return;
        }
        C1069070dok c1069070dok = (C1069070dok) qModel;
        QModel qModel2 = (QModel) ((LinkedHashMap) c1069070dok.j).get(this);
        if (!(qModel2 instanceof C1065090diK)) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.sr_);
        Intrinsics.checkNotNull(recyclerView);
        W(c1069070dok, recyclerView, this.a);
        C1065090diK c1065090diK = (C1065090diK) qModel2;
        C1067890dmq.LIZ(recyclerView, c1065090diK.n, getQContext().context());
        if (this.a.isEmpty()) {
            recyclerView.setVisibility(8);
        }
        C1065130diO c1065130diOV = V(c1069070dok);
        this.b = new LinearLayoutManager(getQContext().context(), 0, false);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "ScrollPresenter_onBind");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0diM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.U(0);
            }
        }, 300L);
        recyclerView.setLayoutManager(this.b);
        recyclerView.setAdapter(c1065130diOV);
        recyclerView.addOnScrollListener(new ASListenerS15S0100000_24(this, 0));
        T(c1069070dok, c1065090diK, recyclerView);
    }
}
