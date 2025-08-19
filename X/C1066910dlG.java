package X;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0dlG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066910dlG extends QPresenter {
    public List<QUIModule> a = new ArrayList();

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        int size;
        if (!(qModel instanceof SharePanelModel)) {
            return;
        }
        SharePanelModel sharePanelModel = (SharePanelModel) qModel;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.j88);
        C1036050cxU c1036050cxU = new C1036050cxU(this.a, getQContext().context(), sharePanelModel);
        List<ShareChannelModel> list = sharePanelModel.LJIIJ().LJIIZILJ.get("actions");
        int size2 = 0;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        List<ShareChannelModel> list2 = sharePanelModel.LJIIJ().LJIIZILJ.get("channels");
        if (list2 != null) {
            size2 = list2.size();
        }
        int iMax = Math.max(size, size2);
        if (iMax >= 4) {
            iMax = 4;
        } else if (iMax == 0) {
            iMax = 1;
        }
        recyclerView.setLayoutManager(new GridLayoutManager(getQContext().context(), iMax));
        recyclerView.setAdapter(c1036050cxU);
        sharePanelModel.LJIIJJI().LIZ();
    }
}
