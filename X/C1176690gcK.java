package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.keyword.SearchKeywordViewModel;
import com.ss.android.ugc.aweme.partshow.mob.SearchResultSeventySlideMobEvent;
import com.ss.android.ugc.aweme.partshow.widget.AnimationType;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowLayout;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowScrollHelper;
import com.ss.android.ugc.aweme.partshow.widget.ShowState;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gcK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1176690gcK extends AbstractC1178090gea implements Observer<ShowState> {
    public SearchPartShowLayout b;
    public final C0ZCI c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1176690gcK(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.c = new C0ZCI("general");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        if (obj == ShowState.STATE_FULL) {
            LIZLLL("into_fullscreen");
        } else {
            if (obj != ShowState.STATE_CLOSE) {
                return;
            }
            LIZLLL("exit_fullscreen");
        }
    }

    @Override // X.InterfaceC1176720gcN
    public final void onCreate(Bundle bundle) {
        C1178010geS searchPartShowGestureHandleManager;
        MutableLiveData<ShowState> mutableLiveData;
        SearchPartShowLayout searchPartShowLayout = (SearchPartShowLayout) this.a.findViewById(R.id.xdp);
        this.b = searchPartShowLayout;
        if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (mutableLiveData = searchPartShowGestureHandleManager.LIZIZ) != null) {
            mutableLiveData.observe(this.a, this);
        }
    }

    public final void LIZLLL(String str) {
        String enterSearchFrom;
        String awemeId;
        AnimationType animationTypeLJFF;
        String str2;
        String str3;
        String str4;
        Map<C0ZCI, String> map;
        Map<C0ZCI, String> map2;
        C1178010geS searchPartShowGestureHandleManager;
        SearchPartShowScrollHelper searchPartShowScrollHelper;
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(this.a).a;
        String str5 = null;
        if (searchEnterParam != null) {
            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        SearchEnterParam searchEnterParam2 = C1168140gOX.LJIJI(this.a).a;
        if (searchEnterParam2 != null) {
            awemeId = searchEnterParam2.getAwemeId();
        } else {
            awemeId = null;
        }
        SearchPartShowLayout searchPartShowLayout = this.b;
        if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (searchPartShowScrollHelper = searchPartShowGestureHandleManager.LIZLLL) != null) {
            animationTypeLJFF = searchPartShowScrollHelper.LJFF();
        } else {
            animationTypeLJFF = null;
        }
        if (animationTypeLJFF == AnimationType.ANIMATION_DRAG_FINISH) {
            str2 = "slide";
        } else {
            str2 = "click";
        }
        C0ZCH c0zch = (C0ZCH) C841670WtG.LIZ(this.a, C0ZCH.class);
        if (c0zch != null && (map2 = c0zch.a) != null) {
            str3 = (String) ((LinkedHashMap) map2).get(this.c);
        } else {
            str3 = null;
        }
        C0ZCH c0zch2 = (C0ZCH) C841670WtG.LIZ(this.a, C0ZCH.class);
        if (c0zch2 != null && (map = c0zch2.b) != null) {
            str4 = (String) ((LinkedHashMap) map).get(this.c);
        } else {
            str4 = null;
        }
        C899580ZAr value = ((SearchKeywordViewModel) ViewModelProviders.of(this.a).get(SearchKeywordViewModel.class)).Yk1().getValue();
        if (value != null) {
            str5 = value.LIZ;
        }
        SearchResultSeventySlideMobEvent searchResultSeventySlideMobEvent = new SearchResultSeventySlideMobEvent();
        searchResultSeventySlideMobEvent.LJJIJIIJI(enterSearchFrom);
        searchResultSeventySlideMobEvent.LJJJLZIJ(str2);
        searchResultSeventySlideMobEvent.LJJIJIL(awemeId);
        searchResultSeventySlideMobEvent.LJJLIIIJ(str4);
        searchResultSeventySlideMobEvent.LJJJI(str4);
        searchResultSeventySlideMobEvent.LJJLL(str3);
        searchResultSeventySlideMobEvent.LJJZ(str5);
        searchResultSeventySlideMobEvent.LJJI("slide_type", str);
        searchResultSeventySlideMobEvent.post();
    }
}
