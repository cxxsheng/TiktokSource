package X;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.detail.experiment.JxFeListenEntranceExp;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.lang.ref.WeakReference;

/* renamed from: X.0mYb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1405020mYb implements InterfaceC1351250l9s {
    public final String a;
    public final String b;
    public WeakReference<InterfaceC2264641Ddj> c;
    public final C410300Fw9 d;
    public final C2264441DdP e;

    @Override // X.InterfaceC1351250l9s
    public final boolean cannotLoadLatest() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean cannotLoadMore() {
        return true;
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
    public final /* synthetic */ boolean isHasMore() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean isLoadMoreWhileDelete() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final Object getViewModel() {
        return this.d;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isLoading() {
        return this.e.isLoading();
    }

    @Override // X.InterfaceC1351250l9s
    public final void unInit() {
        this.e.unBindView();
        this.e.unBindModel();
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isDataEmpty() {
        if (this.d.getData() != null && !CollectionUtils.isEmpty(this.d.getData().getItems())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final void bindView(InterfaceC2264641Ddj interfaceC2264641Ddj) {
        this.c = new WeakReference<>(interfaceC2264641Ddj);
        this.e.LJJ(interfaceC2264641Ddj);
        this.e.bindModel(this.d);
    }

    public C1405020mYb(String str) {
        String strRelease;
        this.d = new C410300Fw9(1);
        this.e = new C2264441DdP();
        if (TextUtils.isEmpty(str)) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[");
            sb.append(str);
            sb.append("]");
            strRelease = StringBuilderCache.release(sb);
        }
        this.a = strRelease;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean deleteItem(String str) {
        C2264441DdP c2264441DdP;
        T t2;
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
        if (awemeById == null) {
            awemeById = AwemeService.LJIJI().LLIIJI(str);
        }
        if (awemeById == null || (t2 = (c2264441DdP = this.e).mModel) == 0 || t2.getData() == null || ((BatchDetailList) c2264441DdP.mModel.getData()).getItems() == null || !((BatchDetailList) c2264441DdP.mModel.getData()).getItems().remove(awemeById)) {
            return false;
        }
        ((IBatchDetailView) c2264441DdP.mView).deleteItem(awemeById);
        return true;
    }

    public C1405020mYb(String str, C0G80 c0g80) {
        String strRelease;
        this.d = new C410300Fw9(1);
        this.e = new C2264441DdP();
        if (TextUtils.isEmpty(str)) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[");
            sb.append(str);
            sb.append("]");
            strRelease = StringBuilderCache.release(sb);
        }
        this.a = strRelease;
        if (JxFeListenEntranceExp.LIZ() && c0g80 != null && (c0g80 instanceof C410300Fw9)) {
            this.d = (C410300Fw9) c0g80;
        } else {
            this.d = new C410300Fw9(1);
        }
    }

    public C1405020mYb(String str, String str2) {
        String strRelease;
        this.d = new C410300Fw9(1);
        this.e = new C2264441DdP();
        String strRelease2 = "";
        if (TextUtils.isEmpty(str)) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[");
            sb.append(str);
            sb.append("]");
            strRelease = StringBuilderCache.release(sb);
        }
        this.a = strRelease;
        if (!TextUtils.isEmpty(str2)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[");
            sb2.append(str2);
            sb2.append("]");
            strRelease2 = StringBuilderCache.release(sb2);
        }
        this.b = strRelease2;
    }

    @Override // X.InterfaceC1351250l9s
    public void request(int i, FeedParam feedParam, int i2, boolean z) {
        boolean booleanExtra;
        InterfaceC2264641Ddj interfaceC2264641Ddj;
        FragmentActivity activity;
        if (1 == i && (interfaceC2264641Ddj = this.c.get()) != null && (activity = interfaceC2264641Ddj.getFragment().getActivity()) != null && activity.getIntent() != null) {
            booleanExtra = activity.getIntent().getBooleanExtra("key_perf_push_preload", false);
        } else {
            booleanExtra = false;
        }
        this.e.sendRequest(this.a, feedParam.getPushParams(), feedParam.getEventType(), Boolean.valueOf(booleanExtra), Boolean.valueOf(feedParam.getIsFromPushAndReset()), this.b, feedParam.getRawAdMap(), feedParam.getAwemeRequestParams());
    }
}
