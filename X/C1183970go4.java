package X;

import bolts.Task;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ai.viewmodel.ECAiSearchRequestViewModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0go4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183970go4 {
    public final ECAiSearchRequestViewModel LIZ;
    public final int LIZIZ;
    public final SearchResultParam LIZJ;
    public int LIZLLL;
    public String LJ;
    public String LJFF;
    public final String LJI;
    public C1894850zIe LJII;
    public Task<?> LJIIIIZZ;
    public int LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public RunnableC1184000go7 LJIILJJIL;

    public final boolean LIZ() {
        C1894850zIe c1894850zIe;
        Task<?> task = this.LJIIIIZZ;
        if ((task != null && task.isCancelled()) || (((c1894850zIe = this.LJII) != null && c1894850zIe.LIZIZ()) || this.LJII == null)) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (Intrinsics.areEqual(this.LJIIJ, "done")) {
            C1181120gjT.LIZLLL("ECSseDataCallback", "not NeedRetryRequest, lastType is done");
            return false;
        }
        String str = this.LJFF;
        if (str != null && str.length() != 0) {
            int i = this.LIZLLL;
            C0ISI c0isi = C0ISH.LIZ;
            if (i >= C0ISH.LIZIZ.LIZJ()) {
                C1181120gjT.LIZLLL("ECSseDataCallback", "not NeedRetryRequest, retryRequestCount >= 3");
                return false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can RetryRequest, retryRequestCount is ");
            sb.append(this.LIZLLL);
            C1181120gjT.LIZLLL("ECSseDataCallback", StringBuilderCache.release(sb));
            return true;
        }
        C1181120gjT.LIZLLL("ECSseDataCallback", "not NeedRetryRequest, lastNextKey is empty");
        return false;
    }

    public final void LIZJ(Throwable th) {
        if (LIZ()) {
            return;
        }
        if (LIZIZ()) {
            C1181120gjT.LIZLLL("ECSseDataCallback", "onFailed, retryRequest");
            LIZLLL(false);
            return;
        }
        C1181120gjT.LIZLLL("ECSseDataCallback", "onFailed, not retryRequest and handleSseException");
        this.LIZ.Zk1(1);
        ECAiSearchRequestViewModel eCAiSearchRequestViewModel = this.LIZ;
        SearchResultParam searchResultParam = this.LIZJ;
        InterfaceC1183310gn0 interfaceC1183310gn0 = eCAiSearchRequestViewModel.l;
        if (interfaceC1183310gn0 == null) {
            return;
        }
        if (th != null) {
            th.getMessage();
        }
        interfaceC1183310gn0.LJIIJ(1, searchResultParam);
    }

    public final void LIZLLL(boolean z) {
        if (LIZ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start retryRequest， fromNetChange: ");
        sb.append(z);
        C1181120gjT.LIZLLL("ECSseDataCallback", StringBuilderCache.release(sb));
        Runnable runnable = new Runnable() { // from class: X.0go6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("start retryRequest， retryRequestCount:");
                    sb2.append(this.a.LIZLLL + 1);
                    sb2.append(", searchId:");
                    sb2.append(this.a.LJ);
                    sb2.append(", lastKey:");
                    sb2.append(this.a.LJIIJJI);
                    sb2.append(", searchUniqueId:");
                    sb2.append(this.a.LJI);
                    C1181120gjT.LIZLLL("ECSseDataCallback", StringBuilderCache.release(sb2));
                    C1183970go4 c1183970go4 = this.a;
                    ECAiSearchRequestViewModel eCAiSearchRequestViewModel = c1183970go4.LIZ;
                    int i = c1183970go4.LIZLLL + 1;
                    String str = c1183970go4.LJ;
                    String str2 = c1183970go4.LJIIJJI;
                    String str3 = c1183970go4.LJI;
                    eCAiSearchRequestViewModel.Zk1(1);
                    eCAiSearchRequestViewModel.al1(i, str, str2, str3);
                    return;
                }
                this.a.LJIILIIL = true;
                C1181120gjT.LIZLLL("ECSseDataCallback", "start retryRequest， but no network");
            }
        };
        if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            if (this.LIZLLL != 0 && !z) {
                C0ISI c0isi = C0ISH.LIZ;
                ThreadUtils.LIZJ(C0ISH.LIZIZ.LIZLLL() * 1000, runnable);
                return;
            } else {
                ThreadUtils.runOnUiThread(runnable);
                return;
            }
        }
        this.LJIILIIL = true;
    }

    public C1183970go4(ECAiSearchRequestViewModel requestViewModel, SearchResultParam searchResultParam, int i, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(requestViewModel, "requestViewModel");
        this.LIZ = requestViewModel;
        this.LIZIZ = 1;
        this.LIZJ = searchResultParam;
        this.LIZLLL = i;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJIIL = true;
    }
}
