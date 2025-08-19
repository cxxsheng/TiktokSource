package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.detail.model.FilterList;
import com.ss.android.ugc.aweme.detail.model.VerificationFilter;
import com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.innerstream.impl.extension.RequestException;
import com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.AwemeRequestStep;
import java.util.List;

/* renamed from: X.1DdS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264471DdS implements IBatchDetailView {
    public final /* synthetic */ AwemeRequestStep a;

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final /* synthetic */ void deleteItem(Object obj) {
        IBatchDetailView.CC.$default$deleteItem(this, obj);
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final /* synthetic */ void deleteItemWithSearchPosition(Object obj) {
        IBatchDetailView.CC.$default$deleteItemWithSearchPosition(this, obj);
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final /* synthetic */ void onBatchDetailLoading() {
        IBatchDetailView.CC.$default$onBatchDetailLoading(this);
    }

    public C2264471DdS(AwemeRequestStep awemeRequestStep) {
        this.a = awemeRequestStep;
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final void onBatchDetailFailed(Exception exc) {
        AwemeRequestStep awemeRequestStep = this.a;
        if (exc == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request aweme fail: ");
            sb.append((String) null);
            exc = new RequestException(StringBuilderCache.release(sb));
        }
        awemeRequestStep.LJIJI(exc, this.a.LIZLLL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final void onBatchDetailSuccess(List<Aweme> list, List<VerificationFilter> list2) {
        List<FilterList> filterList;
        AwemeRequestStep awemeRequestStep = this.a;
        C2264571Ddc<FROM> c2264571Ddc = awemeRequestStep.LIZJ;
        if (c2264571Ddc == 0) {
            awemeRequestStep.LJIJI(new RequestException("stepResult is null"), awemeRequestStep.LIZLLL);
            return;
        }
        BatchDetailList batchDetailList = (BatchDetailList) ((C0G80) awemeRequestStep.LJII.getValue()).getData();
        if (batchDetailList != null) {
            filterList = batchDetailList.getFilterList();
        } else {
            filterList = null;
        }
        this.a.LJIJ(new C2264571Ddc(new C2264581Ddd(list, filterList, list2, (C2264421DdN) c2264571Ddc.LIZ), c2264571Ddc.LIZIZ));
    }
}
