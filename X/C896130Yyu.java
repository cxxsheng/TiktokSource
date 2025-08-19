package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.search.visualsearch.VisualSearchActivity;
import com.ss.android.ugc.aweme.search.visualsearch.mob.BackSearchSessionMobEvent;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yyu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896130Yyu extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public long a;

    public final void Yk1(FragmentActivity fragmentActivity, Fragment fragment) {
        VisualSearchViewModel visualSearchViewModelLIZ;
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchParams value;
        C896140Yyv c896140Yyv;
        if (this.a == 0) {
            return;
        }
        if ((fragmentActivity instanceof VisualSearchActivity) && fragmentActivity != null && (visualSearchViewModelLIZ = C1194790h5W.LIZ(fragmentActivity)) != null && (nextLiveDataAl1 = visualSearchViewModelLIZ.al1()) != null && (value = nextLiveDataAl1.getValue()) != null) {
            C896120Yyt c896120YytLIZ = C891230Yr0.LIZ(fragment);
            if (c896120YytLIZ != null && (c896140Yyv = c896120YytLIZ.b) != null) {
                BackSearchSessionMobEvent backSearchSessionMobEvent = new BackSearchSessionMobEvent();
                backSearchSessionMobEvent.LJJLL(c896140Yyv.LIZ);
                String str = c896140Yyv.LIZIZ;
                if (str == null) {
                    str = "";
                }
                backSearchSessionMobEvent.LJJZ(str);
                backSearchSessionMobEvent.LJJJLZIJ(c896140Yyv.LIZJ);
                backSearchSessionMobEvent.LJLIIIL(c896140Yyv.LIZLLL);
                backSearchSessionMobEvent.LJJIJIIJI(value.getEnterFrom());
                backSearchSessionMobEvent.LJJIJIL(value.getGroupId());
                backSearchSessionMobEvent.LJJJLIIL(System.currentTimeMillis() - this.a);
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(fragment);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                backSearchSessionMobEvent.LJJIIZ(btmSDK.createReportParams("c0.d0", pageFinderVia));
                backSearchSessionMobEvent.post();
                this.a = 0L;
                return;
            }
            this.a = 0L;
            return;
        }
        this.a = 0L;
    }
}
