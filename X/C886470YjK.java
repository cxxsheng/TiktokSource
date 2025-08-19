package X;

import Y.AContinuationS307S0200000_21;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.api.SuggestWordsApi;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendRequestData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YjK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886470YjK implements InterfaceC886910Yk2 {
    public final InterfaceC886530YjQ LIZ;

    @Override // X.InterfaceC886930Yk4
    public final void onAttach() {
    }

    @Override // X.InterfaceC886930Yk4
    public final void onDetach() {
        this.LIZ.LJJLIIIJJI().setValue(new C886180Yir(LoadState.FINISH, null));
    }

    public C886470YjK(C886710Yji cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.LIZ = cardContext;
    }

    @Override // X.InterfaceC886910Yk2
    public final void LJFF(PopularRecommendRequestData requestData) {
        LoadState loadState;
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        if (this.LIZ.LJJJJL().LIZIZ(requestData)) {
            InterfaceC886480YjL interfaceC886480YjLLJJJLZIJ = this.LIZ.LJJJLZIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trendingSource: ");
            sb.append(requestData.LJIILL());
            sb.append(" has been intercepted fetch");
            interfaceC886480YjLLJJJLZIJ.e(StringBuilderCache.release(sb));
            return;
        }
        C886180Yir value = this.LIZ.LJJLIIIJJI().getValue();
        if (value != null) {
            loadState = value.LIZ;
        } else {
            loadState = null;
        }
        LoadState loadState2 = LoadState.START;
        if (loadState == loadState2) {
            this.LIZ.LJJJLZIJ().e("repeat fetch data");
            return;
        }
        this.LIZ.LJJLIIIJJI().setValue(new C886180Yir(loadState2, null));
        this.LIZ.LJJJLZIJ().i("start fetching data");
        SuggestWordsApi.LIZ.getClass();
        SuggestWordsApi.Companion.LIZ().getRecommendWords(requestData.LJIIIIZZ(), requestData.LJIIL(), requestData.LJIIJ(), requestData.LJFF(), requestData.LIZLLL(), requestData.LIZ(), requestData.LJIILJJIL(), FormatExtensionKtKt.toJSONString(requestData.LJIIJJI())).continueWith(new AContinuationS307S0200000_21(this, requestData, 1), Task.UI_THREAD_EXECUTOR);
    }
}
