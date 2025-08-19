package X;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.NearbyC2FeedPlayStrategy;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.controller.NearbyC2RefreshPlayController;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.GrouponFeedCacheAbility;
import com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.GrouponFeedDataAbility;
import com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.GrouponFeedUIAbility;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2MultiTabFoldOptSetting;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bcM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984510bcM extends Fragment implements InterfaceC983250baK, InterfaceC985210bdU, LazyFragmentPagerAdapter.Laziable, SceneInterface {
    public InterfaceC973680bKt c;
    public C983450bae d;
    public C982690bZQ e;
    public C2Feed f;
    public final C984620bcX g = new C984620bcX();
    public C984580bcT h;
    public boolean j;
    public boolean k;
    public final C985670beE l;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/bizmodule/c2feed/multitab/fragment/c2/GrouponC2FeedFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GrouponC2FeedFragment";
    }

    @Override // X.InterfaceC983560bap
    public final C984620bcX uD() {
        return this.g;
    }

    @Override // X.InterfaceC983250baK
    public final InterfaceC982730bZU Dq() {
        return this.g.LIZLLL;
    }

    @Override // X.InterfaceC983250baK
    public final InterfaceC983750bb8 bC() {
        return this.g.LJ;
    }

    public final List<NearbyC2CardData> getDataList() {
        return vV().LJIILIIL;
    }

    @Override // X.InterfaceC983250baK
    public final InterfaceC983730bb6 o4() {
        return this.g.LIZJ;
    }

    @Override // X.InterfaceC983250baK
    public final InterfaceC982860bZh s0() {
        return this.g.LIZIZ;
    }

    @Override // X.InterfaceC983250baK
    public final InterfaceC983740bb7 xR() {
        return this.g.LIZ;
    }

    public final InterfaceC973680bKt uV() {
        InterfaceC973680bKt interfaceC973680bKt = this.c;
        if (interfaceC973680bKt != null) {
            return interfaceC973680bKt;
        }
        Intrinsics.throwUninitializedPropertyAccessException("c2Context");
        return null;
    }

    public final C983450bae vV() {
        C983450bae c983450bae = this.d;
        if (c983450bae != null) {
            return c983450bae;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currTabViewModel");
        return null;
    }

    public final C982690bZQ wV() {
        C982690bZQ c982690bZQ = this.e;
        if (c982690bZQ != null) {
            return c982690bZQ;
        }
        Intrinsics.throwUninitializedPropertyAccessException("feedContext");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C984580bcT c984580bcT = this.h;
        if (c984580bcT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
            c984580bcT = null;
        }
        c984580bcT.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        if (vV().LIZJ) {
            C984580bcT c984580bcT = this.h;
            if (c984580bcT == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
                c984580bcT = null;
            }
            c984580bcT.onPause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (vV().LIZJ) {
            C984580bcT c984580bcT = this.h;
            if (c984580bcT == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
                c984580bcT = null;
            }
            c984580bcT.onResume();
        }
    }

    public C984510bcM() {
        C985670beE c985670beE;
        C986050beq c986050beq = C982350bYs.LIZ;
        C986050beq c986050beq2 = C982350bYs.LIZ;
        if (c986050beq2 != null) {
            c985670beE = c986050beq2.LIZJ();
        } else {
            c985670beE = new C985670beE(3, 3, 5, 5, 8, 8, 8, 21, 16);
        }
        this.l = c985670beE;
    }

    @Override // X.InterfaceC983560bap
    public final void showLoading() {
        InterfaceC983740bb7 interfaceC983740bb7 = this.g.LIZ;
        int i = 0;
        if (interfaceC983740bb7 != null) {
            interfaceC983740bb7.LJJJ(false);
        }
        C2Feed c2Feed = this.f;
        if (c2Feed != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add(new C985050bdE());
                i++;
            } while (i < 6);
            arrayList.addAll(arrayList2);
            C2Feed.feed$default(c2Feed, arrayList, false, false, false, 0, 30, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // X.InterfaceC985210bdU
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        if (this.j) {
            C984580bcT c984580bcT = this.h;
            if (c984580bcT == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
                c984580bcT = null;
            }
            c984580bcT.c.handlePauseP(c1690660tzJ);
        }
    }

    @Override // X.InterfaceC985210bdU
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        if (this.j) {
            C984580bcT c984580bcT = this.h;
            if (c984580bcT == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootComponent");
                c984580bcT = null;
            }
            c984580bcT.c.handlePauseP(c1690660tzJ);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!((Boolean) NearbyC2MultiTabFoldOptSetting.LIZ.getValue()).booleanValue()) {
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GrouponC2FeedFragment_onConfigurationChanged");
        transmitHandler.post(new Runnable() { // from class: X.0bcn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView;
                RecyclerView.Adapter adapter;
                try {
                    C2Feed c2Feed = this.a.f;
                    if (c2Feed != null && (recyclerView = c2Feed.getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                        adapter.notifyItemRangeChanged(0, adapter.getItemCount());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.mul.fra.c2.GrouponC2FeedFragment$onConfigurationChanged$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        C984610bcW c984610bcWLIZ;
        RecyclerView recyclerView;
        super.setUserVisibleHint(z);
        vV().LJI.setValue(Boolean.valueOf(z));
        if (z && (c984610bcWLIZ = C976310bP8.LIZ(uV().getFragment())) != null) {
            C2Feed c2Feed = this.f;
            if (c2Feed != null) {
                recyclerView = c2Feed.getRecyclerView();
            } else {
                recyclerView = null;
            }
            c984610bcWLIZ.d = recyclerView;
        }
    }

    public final void xV(InterfaceC973680bKt c2Context, C983450bae currTabViewModel) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(currTabViewModel, "currTabViewModel");
        this.c = c2Context;
        this.d = currTabViewModel;
        List<NearbyC2CardData> dataList = getDataList();
        C983450bae c983450baeVV = vV();
        C2Feed c2Feed = this.f;
        InterfaceC973680bKt interfaceC973680bKtUV = uV();
        C990460blx lifecycleOwner = uV().getLifecycleOwner();
        Context context = uV().getFragment().getContext();
        NearbyC2DialogHelper nearbyC2DialogHelperLJIIIZ = null;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        C984690bce c984690bceLIZ = C984980bd7.LIZ(fragmentActivity);
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new C982310bYo(), NearbyC2RefreshPlayController.LIZ, C1017960cUJ.LIZ, new C990520bm3(uV()));
        InterfaceC981650bXk interfaceC981650bXkLIZ = uV().LIZ();
        if (interfaceC981650bXkLIZ != null) {
            nearbyC2DialogHelperLJIIIZ = interfaceC981650bXkLIZ.LJIIIZ();
        }
        NearbyC2FeedPlayStrategy nearbyC2FeedPlayStrategy = new NearbyC2FeedPlayStrategy(arrayListArrayListOf, nearbyC2DialogHelperLJIIIZ);
        uV().getLifecycleOwner().c.addObserver(nearbyC2FeedPlayStrategy);
        this.e = new C982690bZQ(this, c983450baeVV, interfaceC973680bKtUV, c984690bceLIZ, lifecycleOwner, vV().LIZ, vV().LIZIZ, this, c2Feed, dataList, nearbyC2FeedPlayStrategy);
        C982690bZQ c982690bZQWV = wV();
        if (c982690bZQWV != null) {
            C984620bcX c984620bcX = this.g;
            GrouponFeedUIAbility grouponFeedUIAbility = new GrouponFeedUIAbility(c982690bZQWV);
            c984620bcX.getClass();
            c984620bcX.LIZ = grouponFeedUIAbility;
            C984620bcX c984620bcX2 = this.g;
            GrouponFeedDataAbility grouponFeedDataAbility = new GrouponFeedDataAbility(c982690bZQWV);
            c984620bcX2.getClass();
            c984620bcX2.LIZIZ = grouponFeedDataAbility;
            C984620bcX c984620bcX3 = this.g;
            C983830bbG c983830bbG = new C983830bbG(c982690bZQWV);
            c984620bcX3.getClass();
            c984620bcX3.LIZJ = c983830bbG;
            C984620bcX c984620bcX4 = this.g;
            C983110ba6 c983110ba6 = new C983110ba6(c982690bZQWV);
            c984620bcX4.getClass();
            c984620bcX4.LIZLLL = c983110ba6;
            if (vV().LIZ == FeedTab.RECOMMEND.getTabId()) {
                C984620bcX c984620bcX5 = this.g;
                GrouponFeedCacheAbility grouponFeedCacheAbility = new GrouponFeedCacheAbility(c982690bZQWV);
                c984620bcX5.getClass();
                c984620bcX5.LJ = grouponFeedCacheAbility;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x01d2  */
    /* JADX WARN: Type inference failed for: r4v87, types: [X.0bbM] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r30, android.view.ViewGroup r31, android.os.Bundle r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 886
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C984510bcM.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
