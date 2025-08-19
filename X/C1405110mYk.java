package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.collection.WeakEqualReference;
import com.ss.android.ugc.aweme.experiment.MessageImageDetailExemptFilteringSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;

/* renamed from: X.0mYk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1405110mYk implements InterfaceC1351250l9s {
    public WeakEqualReference a;
    public final C0G2I b = new C0G2I(true);
    public final C2264681Ddn c = new C2264681Ddn();

    @Override // X.InterfaceC1351250l9s
    public final boolean cannotLoadLatest() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean cannotLoadMore() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean deleteItemByUid(String str) {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public int getPageType(int i) {
        return i + 3000;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean inOriginState() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean init(Fragment fragment) {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isDataEmpty() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isHasMore() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean isLoadMoreWhileDelete() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final Object getViewModel() {
        return this.b;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isLoading() {
        return this.c.isLoading();
    }

    @Override // X.InterfaceC1351250l9s
    public final void unInit() {
        this.c.unBindView();
        this.c.unBindModel();
    }

    @Override // X.InterfaceC1351250l9s
    public final void bindView(InterfaceC2264641Ddj interfaceC2264641Ddj) {
        this.a = new WeakEqualReference(interfaceC2264641Ddj);
        this.c.LJJ(interfaceC2264641Ddj);
        this.c.bindModel(this.b);
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean deleteItem(String str) {
        WeakEqualReference weakEqualReference;
        Aweme data = this.b.getData();
        if ((!C21629519e6.LJJLIIIJLJLI(data) || data.getStoryGroup().getStoryList().size() <= 1) && (weakEqualReference = this.a) != null && weakEqualReference.get() != 0) {
            ((InterfaceC2264641Ddj) this.a.get()).back();
        }
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public void request(int i, FeedParam feedParam, int i2, boolean z) {
        boolean booleanExtra;
        InterfaceC2264641Ddj interfaceC2264641Ddj;
        FragmentActivity activity;
        int collectFeedback = feedParam.getCollectFeedback();
        if (feedParam.getEventType() != null) {
            this.c.a = feedParam.getEventType();
        }
        if (1 == i && (interfaceC2264641Ddj = (InterfaceC2264641Ddj) this.a.get()) != null && (activity = interfaceC2264641Ddj.getFragment().getActivity()) != null && activity.getIntent() != null) {
            booleanExtra = activity.getIntent().getBooleanExtra("key_perf_push_preload", false);
        } else {
            booleanExtra = false;
        }
        boolean isFromPushAndReset = feedParam.getIsFromPushAndReset();
        String eventType = feedParam.getEventType();
        if (feedParam.getOringinType() != null && feedParam.getOringinType().equals("notice") && ((Boolean) MessageImageDetailExemptFilteringSetting.LIZ.getValue()).booleanValue()) {
            eventType = feedParam.getOringinType();
        }
        int pageType = feedParam.getPageType();
        HashMap<String, String> awemeRequestParams = feedParam.getAwemeRequestParams();
        if (feedParam.isStory()) {
            this.c.sendRequest(feedParam.getAid(), eventType, Boolean.valueOf(feedParam.isStory()), Integer.valueOf(collectFeedback), Boolean.valueOf(booleanExtra), Boolean.valueOf(isFromPushAndReset), feedParam.getAwemeType(), feedParam.getSceneFrom(), feedParam.getSubScene(), Integer.valueOf(pageType), awemeRequestParams);
        } else if (C1085760eFf.LIZ()) {
            this.c.sendRequest(feedParam.getAid(), eventType, Boolean.FALSE, Integer.valueOf(collectFeedback), Boolean.valueOf(booleanExtra), Boolean.valueOf(isFromPushAndReset), feedParam.getAwemeType(), feedParam.getSceneFrom(), feedParam.getSubScene(), Integer.valueOf(pageType), awemeRequestParams);
        } else {
            this.c.sendRequest(feedParam.getAid(), eventType, Boolean.FALSE, Integer.valueOf(collectFeedback), Boolean.valueOf(booleanExtra), Boolean.valueOf(isFromPushAndReset), feedParam.getAwemeType(), feedParam.getSceneFrom(), feedParam.getSubScene(), Integer.valueOf(pageType), awemeRequestParams);
        }
    }
}
