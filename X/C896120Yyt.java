package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.visualsearch.VisualSearchActivity;
import com.ss.android.ugc.aweme.search.visualsearch.mob.SearchSessionFinishMobEvent;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yyt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896120Yyt extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public final NextLiveData<Boolean> a = new NextLiveData<>(Boolean.FALSE);
    public C896140Yyv b;
    public long c;

    public final void Yk1(FragmentActivity fragmentActivity, Fragment fragment) {
        VisualSearchViewModel visualSearchViewModelLIZ;
        com.bytedance.ies.sdk.widgets.NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchParams value;
        String str;
        String str2;
        String str3;
        String str4;
        if (this.c == 0) {
            return;
        }
        if ((fragmentActivity instanceof VisualSearchActivity) && fragmentActivity != null && (visualSearchViewModelLIZ = C1194790h5W.LIZ(fragmentActivity)) != null && (nextLiveDataAl1 = visualSearchViewModelLIZ.al1()) != null && (value = nextLiveDataAl1.getValue()) != null) {
            SearchSessionFinishMobEvent searchSessionFinishMobEvent = new SearchSessionFinishMobEvent();
            C896140Yyv c896140Yyv = this.b;
            if (c896140Yyv != null) {
                str = c896140Yyv.LIZ;
            } else {
                str = null;
            }
            searchSessionFinishMobEvent.LJJLL(str);
            C896140Yyv c896140Yyv2 = this.b;
            if (c896140Yyv2 == null || (str2 = c896140Yyv2.LIZIZ) == null) {
                str2 = "";
            }
            searchSessionFinishMobEvent.LJJZ(str2);
            C896140Yyv c896140Yyv3 = this.b;
            if (c896140Yyv3 != null) {
                str3 = c896140Yyv3.LIZJ;
            } else {
                str3 = null;
            }
            searchSessionFinishMobEvent.LJJJLZIJ(str3);
            C896140Yyv c896140Yyv4 = this.b;
            if (c896140Yyv4 != null) {
                str4 = c896140Yyv4.LIZLLL;
            } else {
                str4 = null;
            }
            searchSessionFinishMobEvent.LJLIIIL(str4);
            searchSessionFinishMobEvent.LJJIJIIJI(value.getEnterFrom());
            searchSessionFinishMobEvent.LJJIJIL(value.getGroupId());
            searchSessionFinishMobEvent.LJJJLIIL(System.currentTimeMillis() - this.c);
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("", null);
            btmItemBuilder.withPageFinder(PageFinder.via(fragment));
            searchSessionFinishMobEvent.LJJI("btm_id", btmItemBuilder.obtainEventBtmParams());
            searchSessionFinishMobEvent.post();
            this.c = 0L;
            return;
        }
        this.c = 0L;
    }

    public final void al1(C896140Yyv visualSearchTabInfo, FragmentActivity fragmentActivity, Fragment fragment) {
        Intrinsics.checkNotNullParameter(visualSearchTabInfo, "visualSearchTabInfo");
        if (fragment == null) {
            return;
        }
        if (Intrinsics.areEqual(this.a.getValue(), Boolean.TRUE) && this.b != null) {
            Yk1(fragmentActivity, fragment);
            this.c = System.currentTimeMillis();
        }
        this.b = visualSearchTabInfo;
    }

    public final void Zk1(FragmentActivity fragmentActivity, Fragment fragment, boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (Intrinsics.areEqual(this.a.getValue(), Boolean.FALSE) && z) {
            this.c = System.currentTimeMillis();
            this.a.setValue(Boolean.valueOf(z));
        } else {
            if (!Intrinsics.areEqual(this.a.getValue(), Boolean.TRUE) || z) {
                return;
            }
            Yk1(fragmentActivity, fragment);
            this.a.setValue(Boolean.valueOf(z));
        }
    }
}
