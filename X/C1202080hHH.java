package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.presenter.BaseAiPauseMiddlePresenter;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageShowEvent;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageStayEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hHH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202080hHH extends BaseAiPauseMiddlePresenter implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public long b;
    public boolean c = true;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = getQContext().lifecycleOwner();
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        Lifecycle lifecycle;
        getQContext().setFragment(getQContext().getUiManager().getFragment());
        Fragment fragment = getQContext().getFragment();
        if (fragment != null && (lifecycle = fragment.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner owner) {
        String str;
        String str2;
        Aweme selectedAwemeInCurTab;
        C1201420hGD c1201420hGD;
        C1201420hGD c1201420hGD2;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        SearchAiPageStayEvent searchAiPageStayEvent = new SearchAiPageStayEvent();
        searchAiPageStayEvent.LJJJLIIL(System.currentTimeMillis() - this.b);
        C1201600hGV c1201600hGVT = T();
        String aid = null;
        if (c1201600hGVT != null && (c1201420hGD2 = c1201600hGVT.a) != null) {
            str = c1201420hGD2.LIZIZ;
        } else {
            str = null;
        }
        searchAiPageStayEvent.LJJIJIIJI(str);
        C1201600hGV c1201600hGVT2 = T();
        if (c1201600hGVT2 != null && (c1201420hGD = c1201600hGVT2.a) != null) {
            str2 = c1201420hGD.LIZJ;
        } else {
            str2 = null;
        }
        searchAiPageStayEvent.LJJJLL(str2);
        searchAiPageStayEvent.LJLJLLL("feed_pause_middle_page");
        InterfaceC21628319du mainPageAbility = EzHomePage.INSTANCE.getMainPageAbility();
        if (mainPageAbility != null && (selectedAwemeInCurTab = mainPageAbility.getSelectedAwemeInCurTab()) != null) {
            aid = selectedAwemeInCurTab.getAid();
        }
        searchAiPageStayEvent.LJJIJIL(aid);
        searchAiPageStayEvent.LJJIIZ(C897670Z3i.LIZ(getQContext().getUiManager().getFragment(), "a1128.b076101"));
        searchAiPageStayEvent.post();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        String str;
        C1201420hGD c1201420hGD;
        C1201420hGD c1201420hGD2;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.c) {
            this.c = false;
            SearchAiPageShowEvent searchAiPageShowEvent = new SearchAiPageShowEvent();
            C1201600hGV c1201600hGVT = T();
            String str2 = null;
            if (c1201600hGVT != null && (c1201420hGD2 = c1201600hGVT.a) != null) {
                str = c1201420hGD2.LIZIZ;
            } else {
                str = null;
            }
            searchAiPageShowEvent.LJJIJIIJI(str);
            C1201600hGV c1201600hGVT2 = T();
            if (c1201600hGVT2 != null && (c1201420hGD = c1201600hGVT2.a) != null) {
                str2 = c1201420hGD.LIZJ;
            }
            searchAiPageShowEvent.LJJJLL(str2);
            searchAiPageShowEvent.LJLJLLL("feed_pause_middle_page");
            searchAiPageShowEvent.LJJIIZ(C897670Z3i.LIZ(getQContext().getUiManager().getFragment(), "a1128.b076101"));
            searchAiPageShowEvent.post();
        }
        this.b = System.currentTimeMillis();
    }
}
