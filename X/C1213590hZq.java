package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.crossplatform.SearchCrossPlatformServiceImpl;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeedList;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.detail.RNAweme;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hZq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213590hZq extends AbstractC897200Z1n<Aweme, SearchAwemeFeedList> {
    public final C1213640hZv a;
    public boolean b;
    public final C1213640hZv c;
    public final ArrayList<Aweme> d;

    @Override // X.AbstractC897200Z1n
    public final int LJJJJJ() {
        return 3;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.AbstractC897200Z1n, X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        return this.d;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.b;
    }

    @Override // X.AbstractC897200Z1n
    public final void LJIL(String str) {
        this.d.clear();
    }

    public C1213590hZq(C1213640hZv dataFetcher) {
        Intrinsics.checkNotNullParameter(dataFetcher, "dataFetcher");
        this.a = dataFetcher;
        this.mIsLoading = false;
        this.c = dataFetcher;
        this.d = new ArrayList<>();
    }

    @Override // X.AbstractC1023460cdB
    public final void loadLatestList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.c.LIZIZ = new InterfaceC1213620hZt() { // from class: X.0hZr
            @Override // X.InterfaceC1213620hZt
            public final void onFail() {
                C1213590hZq c1213590hZq = this.LIZ;
                c1213590hZq.mIsLoading = false;
                List<InterfaceC410620Fwf> list = c1213590hZq.mNotifyListeners;
                if (list != null) {
                    Iterator<InterfaceC410620Fwf> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().onFailed(new Exception());
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1213620hZt
            public final void LIZ(List<? extends Aweme> data, boolean z) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZ.b = z;
                List listReversed = CollectionsKt___CollectionsKt.reversed(data);
                this.LIZ.LJJLL(data);
                for (Object obj : listReversed) {
                    if (!this.LIZ.d.contains(obj)) {
                        this.LIZ.d.add(0, obj);
                    }
                }
                List<InterfaceC410620Fwf> list = this.LIZ.mNotifyListeners;
                if (list != null) {
                    Iterator<InterfaceC410620Fwf> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().onSuccess();
                    }
                }
                this.LIZ.mIsLoading = false;
            }
        };
        SearchCrossPlatformServiceImpl.LIZ().LJFF("loadLatest");
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.c.LIZ = new InterfaceC1213620hZt() { // from class: X.0hZs
            @Override // X.InterfaceC1213620hZt
            public final void onFail() {
                C1213590hZq c1213590hZq = this.LIZ;
                c1213590hZq.mIsLoading = false;
                List<InterfaceC410620Fwf> list = c1213590hZq.mNotifyListeners;
                if (list != null) {
                    Iterator<InterfaceC410620Fwf> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().onFailed(new Exception());
                    }
                }
            }

            @Override // X.InterfaceC1213620hZt
            public final void LIZ(List<? extends Aweme> data, boolean z) {
                Intrinsics.checkNotNullParameter(data, "data");
                C1213590hZq c1213590hZq = this.LIZ;
                c1213590hZq.b = z;
                c1213590hZq.LJJLL(data);
                for (Aweme aweme : data) {
                    if (!this.LIZ.d.contains(aweme)) {
                        this.LIZ.d.add(aweme);
                    }
                }
                List<InterfaceC410620Fwf> list = this.LIZ.mNotifyListeners;
                if (list != null) {
                    Iterator<InterfaceC410620Fwf> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().onSuccess();
                    }
                }
                this.LIZ.mIsLoading = false;
            }
        };
        SearchCrossPlatformServiceImpl.LIZ().LJFF("loadMore");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJLL(List<? extends Aweme> list) {
        int size;
        String imprId;
        int size2 = list.size();
        for (int i = 0; i < size2; i++) {
            Aweme aweme = list.get(i);
            ArrayList<Aweme> arrayList = this.d;
            if (arrayList == null) {
                size = 0;
            } else {
                size = arrayList.size();
            }
            if (aweme instanceof RNAweme) {
                try {
                    if (TextUtils.isEmpty(((RNAweme) aweme).getRequestIdFromRN())) {
                        RNAweme rNAweme = (RNAweme) aweme;
                        LogPbBean logPb = ((SearchAwemeFeedList) getData()).getLogPb();
                        if (logPb == null || (imprId = logPb.getImprId()) == null) {
                            imprId = "";
                        }
                        rNAweme.setRequestIdFromRN(imprId);
                    }
                    aweme.setRequestId(((RNAweme) aweme).getRequestIdFromRN());
                    AwemeService.LJIJI().LLIIIZ(aweme);
                    LJJLIIIJLJLI(((RNAweme) aweme).getRequestIdFromRN());
                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(((RNAweme) aweme).getAid());
                    sb.append('9');
                    iRequestIdServiceLJ.LIZJ(size + i, StringBuilderCache.release(sb), ((RNAweme) aweme).getRequestIdFromRN());
                    C1972707hK.LIZ.LJII(((RNAweme) aweme).logPbBean, ((RNAweme) aweme).getRequestIdFromRN());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.de.rns", "areid", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    public final void LJJZ(List<? extends Aweme> awemes, boolean z) {
        Intrinsics.checkNotNullParameter(awemes, "awemes");
        this.mIsLoading = false;
        this.d.clear();
        LJJLL(awemes);
        this.d.addAll(awemes);
        this.b = z;
    }
}
