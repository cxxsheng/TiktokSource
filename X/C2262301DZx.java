package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.experiment.ProfileUnloginGuideSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.profile.experiment.PreloadPostLocateExp;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.settings.MockProfileSetting;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab.locateaweme.PostLocateAwemePresenter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListClickComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListEventComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListMonitorComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListScrollComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabRootContainerComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.user.PostTabListActionUserComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.user.PostTabListRVUserComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostEffectManagementComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostTabNetworkOptComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostTabPreloadOptComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostTabProfileShareComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.user.PostLocateSmartPreLoadComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.user.PostTabLocateAwemeComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.user.PostUnLoginGuideComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.user.PostUnWatchComponent;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;

/* renamed from: X.1DZx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262301DZx extends PostTabFragment2 {
    public boolean I;

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, X.AbstractC2262411Da8, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/tab2/post_tab/PostTabUserFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, X.AbstractC2262411Da8, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PostTabUserFragment";
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void Zs() {
        gz0();
        MV();
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, X.AbstractC19287710Rc
    public final void hh() {
        KV().LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, X.AbstractC19287710Rc
    public final int j7() {
        return this.q - this.f11873t.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2
    public final C2244751Cmk IV() {
        return new C2244751Cmk(new C1DZ8() { // from class: X.1Da7
            @Override // X.C1DZ8, X.AbstractC2244771Cmm
            public final void LIZ(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                super.LIZ(fragment);
                if (C11JL.LIZIZ()) {
                    PostTabRootContainerComponent postTabRootContainerComponent = new PostTabRootContainerComponent();
                    C788130Up6.LIZ.getClass();
                    C788130Up6.LIZ(InterfaceC2263331Dbc.class, postTabRootContainerComponent, fragment);
                    LIZJ(postTabRootContainerComponent);
                }
                PostTabListRVUserComponent postTabListRVUserComponent = new PostTabListRVUserComponent();
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                c788130Up6.getClass();
                C788130Up6.LIZ(InterfaceC2262521DaJ.class, postTabListRVUserComponent, fragment);
                LIZJ(postTabListRVUserComponent);
                PostTabListActionUserComponent postTabListActionUserComponent = new PostTabListActionUserComponent();
                c788130Up6.getClass();
                C788130Up6.LIZ(InterfaceC2263171DbM.class, postTabListActionUserComponent, fragment);
                LIZJ(postTabListActionUserComponent);
                PostTabListScrollComponent postTabListScrollComponent = new PostTabListScrollComponent();
                c788130Up6.getClass();
                C788130Up6.LIZ(InterfaceC2262851Daq.class, postTabListScrollComponent, fragment);
                LIZJ(postTabListScrollComponent);
                PostTabListClickComponent postTabListClickComponent = new PostTabListClickComponent();
                c788130Up6.getClass();
                C788130Up6.LIZ(InterfaceC2263541Dbx.class, postTabListClickComponent, fragment);
                LIZJ(postTabListClickComponent);
                PostTabListMonitorComponent postTabListMonitorComponent = new PostTabListMonitorComponent();
                c788130Up6.getClass();
                C788130Up6.LIZ(InterfaceC2263251DbU.class, postTabListMonitorComponent, fragment);
                LIZJ(postTabListMonitorComponent);
                LIZJ(new PostTabListEventComponent());
                if (C11JL.LIZIZ()) {
                    PostTabLocateAwemeComponent postTabLocateAwemeComponent = new PostTabLocateAwemeComponent();
                    c788130Up6.getClass();
                    C788130Up6.LIZ(InterfaceC2262891Dau.class, postTabLocateAwemeComponent, fragment);
                    LIZJ(postTabLocateAwemeComponent);
                }
                PostTabPreloadOptComponent postTabPreloadOptComponent = new PostTabPreloadOptComponent();
                c788130Up6.getClass();
                C788130Up6.LIZ(InterfaceC2263351Dbe.class, postTabPreloadOptComponent, fragment);
                LIZJ(postTabPreloadOptComponent);
                PostTabNetworkOptComponent postTabNetworkOptComponent = new PostTabNetworkOptComponent();
                c788130Up6.getClass();
                C788130Up6.LIZ(InterfaceC2263591Dc2.class, postTabNetworkOptComponent, fragment);
                LIZJ(postTabNetworkOptComponent);
                PostEffectManagementComponent postEffectManagementComponent = new PostEffectManagementComponent();
                c788130Up6.getClass();
                C788130Up6.LIZ(InterfaceC2263581Dc1.class, postEffectManagementComponent, fragment);
                LIZJ(postEffectManagementComponent);
                PostTabProfileShareComponent postTabProfileShareComponent = new PostTabProfileShareComponent();
                c788130Up6.getClass();
                C788130Up6.LIZ(InterfaceC2263131DbI.class, postTabProfileShareComponent, fragment);
                LIZJ(postTabProfileShareComponent);
                LIZJ(new PostUnWatchComponent());
                if (((Number) ProfileUnloginGuideSettings.LIZ.getValue()).intValue() == 1) {
                    PostUnLoginGuideComponent postUnLoginGuideComponent = new PostUnLoginGuideComponent();
                    c788130Up6.getClass();
                    C788130Up6.LIZ(InterfaceC2263271DbW.class, postUnLoginGuideComponent, fragment);
                    LIZJ(postUnLoginGuideComponent);
                }
                if (PreloadPostLocateExp.LIZ()) {
                    LIZJ(new PostLocateSmartPreLoadComponent());
                }
            }
        });
    }

    @Override // X.AbstractC19287710Rc
    public final void xV() {
        OV("onTabUnselected");
        C10UV c10uv = this.f11873t.LIZ;
        if (c10uv != null) {
            c10uv.setPinOnSticked(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, X.InterfaceC19289810Rx
    public final void Yg() {
        InterfaceC2262521DaJ interfaceC2262521DaJLJ;
        C2262321DZz c2262321DZzKV = KV();
        if (!c2262321DZzKV.a.g && (interfaceC2262521DaJLJ = c2262321DZzKV.LJ()) != null) {
            interfaceC2262521DaJLJ.Yg();
        }
    }

    @Override // X.AbstractC2262411Da8, X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
        C2244751Cmk c2244751Cmk = this.B;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.CLEAR_DATA_BEFORE_SUPER, null, null);
        }
        gz0();
        C2244751Cmk c2244751Cmk2 = this.B;
        if (c2244751Cmk2 != null) {
            c2244751Cmk2.LIZ(TabPageState.CLEAR_DATA, null, null);
        }
        this.u.LJIJI = -1;
    }

    public final void MV() {
        C0UYO c0uyo = this.u.LJJIJL;
        if (c0uyo == null) {
            C20106413f1 c20106413f1 = C20106413f1.LIZ;
        } else {
            ((WeakHashMap) C20106413f1.LIZIZ).remove(c0uyo);
            Stack<C0UYO> stack = C20106413f1.LIZLLL;
            stack.remove(c0uyo);
            if (stack.size() > 0) {
                C20106413f1.LIZJ = stack.peek();
            }
        }
        C2262381Da5 c2262381Da5 = this.u;
        c2262381Da5.LJJIJL = null;
        c2262381Da5.LJJIJLIJ = null;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, X.InterfaceC19289810Rx
    public final void Zi() {
        InterfaceC2262891Dau interfaceC2262891Dau;
        OV("onViewPagerLayoutChanged");
        if (SM0(false)) {
            C2262321DZz c2262321DZzKV = KV();
            if (!c2262321DZzKV.a.g && (interfaceC2262891Dau = (InterfaceC2262891Dau) c2262321DZzKV.LIZ(InterfaceC2262891Dau.class)) != null) {
                interfaceC2262891Dau.Zi();
                return;
            }
            return;
        }
        ce1().LJJIJ(false);
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        if (SM0(false)) {
            return;
        }
        PostLocateAwemePresenter postLocateAwemePresenterCe1 = ce1();
        CoroutineScopeKt.cancel$default(postLocateAwemePresenterCe1.LJIILLIIL, null, 1, null);
        postLocateAwemePresenterCe1.LJI = null;
        InterfaceC2262951Db0 interfaceC2262951Db0LJIIIZ = postLocateAwemePresenterCe1.LJIIIZ();
        if (interfaceC2262951Db0LJIIIZ != null) {
            interfaceC2262951Db0LJIIIZ.setOnClickListener(null);
        }
        postLocateAwemePresenterCe1.LJII = null;
        postLocateAwemePresenterCe1.LJIIJ = null;
        postLocateAwemePresenterCe1.LJIIJJI = null;
        postLocateAwemePresenterCe1.LJFF = null;
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void Od() {
        InterfaceC2262951Db0 interfaceC2262951Db0;
        OV("initListFragment");
        C565660M0j c565660M0jQq = qq();
        if (c565660M0jQq != null && (interfaceC2262951Db0 = (InterfaceC2262951Db0) c565660M0jQq.LIZIZ(InterfaceC2262951Db0.class)) != null) {
            if (SM0(false)) {
                InterfaceC2262891Dau interfaceC2262891Dau = (InterfaceC2262891Dau) uV(InterfaceC2262891Dau.class);
                if (interfaceC2262891Dau != null) {
                    interfaceC2262891Dau.Pg0(this.r.LIZ);
                }
            } else {
                ce1().LJFF = interfaceC2262951Db0;
                ce1().LJJIJIIJI(this.r.LIZ);
            }
            InterfaceC2263501Dbt interfaceC2263501Dbt = (InterfaceC2263501Dbt) uV(InterfaceC2263501Dbt.class);
            if (interfaceC2263501Dbt != null) {
                interfaceC2263501Dbt.Od();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2
    public final boolean SM0(boolean z) {
        return C11JL.LIZIZ();
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void h9(C1050920dLT c1050920dLT) {
        clearData();
        if (c1050920dLT != null && c1050920dLT.LIZJ == 1) {
            EV(true);
        }
    }

    public static void OV(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PostTabUserFragment: ");
        sb.append(str);
        new IllegalStateException(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        OV("onCreate");
        super.onCreate(bundle);
        if (SM0(false)) {
            return;
        }
        ce1().LJIIJ = this;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) throws JSONException {
        OV("setUserVisibleHint");
        super.setUserVisibleHint(z);
        if (SM0(false)) {
            return;
        }
        ce1().LJIJJ(z);
    }

    @Override // X.AbstractC19287710Rc
    public final boolean AV(int i) {
        C2262321DZz c2262321DZzKV = KV();
        c2262321DZzKV.getClass();
        InterfaceC2262851Daq interfaceC2262851Daq = (InterfaceC2262851Daq) c2262321DZzKV.LIZ(InterfaceC2262851Daq.class);
        if (interfaceC2262851Daq != null) {
            interfaceC2262851Daq.q21();
        }
        InterfaceC2262851Daq interfaceC2262851Daq2 = (InterfaceC2262851Daq) uV(InterfaceC2262851Daq.class);
        if (interfaceC2262851Daq2 != null) {
            interfaceC2262851Daq2.y4(i, false);
            return true;
        }
        return true;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLZZZZ(int i) throws JSONException {
        OV("onTabSelected");
        if (SM0(false)) {
            KV().LJIIIZ(i);
        } else {
            ce1().LJJ();
            KV().LJIIIZ(i);
        }
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void gG(Bundle bundle) {
        String str;
        String str2;
        OV("onPagerInitView");
        if (bundle != null) {
            String str3 = "";
            if (!StringUtils.isEmpty(bundle.getString("from_discover", ""))) {
                this.e = bundle.getString("from_discover", "");
            }
            C19348710g6 c19348710g6 = this.r.LIZ;
            if (c19348710g6 != null && (str2 = c19348710g6.LJIJ) != null) {
                str3 = str2;
            }
            if (!TextUtils.isEmpty(str3)) {
                C19348710g6 c19348710g62 = this.r.LIZ;
                if (c19348710g62 != null) {
                    str = c19348710g62.LJIJ;
                } else {
                    str = null;
                }
                this.e = str;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2
    public final void setUser(User user) {
        super.setUser(user);
        C2262741Daf c2262741Daf = this.s;
        if (c2262741Daf.LIZ != null && C10RI.LJIIL(user, c2262741Daf.LIZIZ, c2262741Daf.LIZJ) && MockProfileSetting.LIZ()) {
            CrashlyticsWrapper.catchException(new RuntimeException("onLoadUserSuccess的user与userId不匹配"));
        }
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void fe(C19290510Se c19290510Se) {
        String str;
        OV("onPageChangeBySwip");
        if (Intrinsics.areEqual(this, c19290510Se.LIZIZ)) {
            if (c19290510Se.LIZ) {
                C0UYO session = C20106413f1.LIZIZ();
                Intrinsics.checkNotNullParameter(session, "session");
                this.u.LJJIJL = session;
                InterfaceC20107513fC interfaceC20107513fCLJJJLL = C2397141Ilx.LIZIZ.LJJJLL();
                C2262381Da5 c2262381Da5 = this.u;
                c2262381Da5.LJJIJLIJ = interfaceC20107513fCLJJJLL;
                C19348710g6 c19348710g6 = this.r.LIZ;
                String str2 = null;
                if (c19348710g6 != null) {
                    str = c19348710g6.LIZJ;
                } else {
                    str = null;
                }
                c2262381Da5.LJIIJJI = str;
                if (c19348710g6 != null) {
                    str2 = c19348710g6.LJFF;
                }
                this.e = str2;
                return;
            }
            MV();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018 A[PHI: r1
      0x0018: PHI (r1v32 java.lang.String) = (r1v0 java.lang.String), (r1v33 java.lang.String) binds: [B:7:0x0010, B:9:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0012 A[PHI: r1
      0x0012: PHI (r1v33 java.lang.String) = (r1v0 java.lang.String), (r1v34 java.lang.String) binds: [B:7:0x0010, B:5:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ba  */
    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W(com.ss.android.ugc.aweme.profile.model.User r11) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2262301DZx.W(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener
    public final void V0(boolean z, IProfileTabVisibleListener.VisibleChangeType changeType) {
        InterfaceC2263251DbU interfaceC2263251DbU;
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        super.V0(z, changeType);
        if (z && (interfaceC2263251DbU = (InterfaceC2263251DbU) uV(InterfaceC2263251DbU.class)) != null) {
            interfaceC2263251DbU.yN0();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, X.AbstractC2262411Da8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        FragmentActivity activity;
        LiveData<C0XZ2> liveDataLJJI;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (SM0(false)) {
            return;
        }
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        if (iPadMultiScreenDelegate.LJI(this) && (activity = getActivity()) != null && (liveDataLJJI = iPadMultiScreenDelegate.LJJI(activity)) != null) {
            liveDataLJJI.observe(this, new C511430Jus(new ALambdaS932S0100000_48(this, 378)));
        }
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void vz(FollowStatus status, User user) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (!this.g && isViewValid() && status.getFollowStatus() != 0 && user != null && user.isBlock()) {
            clearData();
        }
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void updateAweme(Aweme aweme, boolean z) {
        String authorUid;
        String secAuthorUid;
        String str;
        InterfaceC2263281DbX interfaceC2263281DbX;
        InterfaceC2262951Db0 interfaceC2262951Db0;
        boolean zAreEqual;
        Boolean boolValueOf;
        boolean zAreEqual2;
        User author;
        User author2;
        OV("updateAweme");
        super.updateAweme(aweme, z);
        Aweme awemeFV0 = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
            secAuthorUid = aweme.getSecAuthorUid();
        } else {
            authorUid = null;
            secAuthorUid = null;
        }
        EV(false);
        qF0(authorUid, secAuthorUid);
        FV(false);
        if (!this.z) {
            if (aweme != null && (author2 = aweme.getAuthor()) != null) {
                zAreEqual = Intrinsics.areEqual(author2.isSeriesUser, Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            this.s.LJ = zAreEqual;
            if (C160500ci.LIZ) {
                if (aweme != null && (author = aweme.getAuthor()) != null) {
                    zAreEqual2 = Intrinsics.areEqual(author.getIsMixUser(), Boolean.TRUE);
                } else {
                    zAreEqual2 = false;
                }
                boolValueOf = Boolean.valueOf(zAreEqual2);
            } else {
                boolValueOf = Boolean.TRUE;
            }
            this.s.LIZLLL = boolValueOf;
        }
        if (!SM0(false)) {
            PostLocateAwemePresenter postLocateAwemePresenterCe1 = ce1();
            C565660M0j c565660M0jQq = qq();
            if (c565660M0jQq != null) {
                interfaceC2262951Db0 = (InterfaceC2262951Db0) c565660M0jQq.LIZIZ(InterfaceC2262951Db0.class);
            } else {
                interfaceC2262951Db0 = null;
            }
            postLocateAwemePresenterCe1.LJFF = interfaceC2262951Db0;
        }
        C565660M0j c565660M0jQq2 = qq();
        if (c565660M0jQq2 != null && (interfaceC2263281DbX = (InterfaceC2263281DbX) c565660M0jQq2.LIZIZ(InterfaceC2263281DbX.class)) != null) {
            awemeFV0 = interfaceC2263281DbX.FV0();
        }
        LJIJJ(awemeFV0);
        C19348710g6 c19348710g6 = this.r.LIZ;
        if (c19348710g6 == null || (str = c19348710g6.LIZJ) == null) {
            str = "";
        }
        this.u.LJIIL = str;
    }

    public final void NV(long j, String str, boolean z) {
        C2262751Dag c2262751Dag = new C2262751Dag();
        c2262751Dag.LIZ = 0;
        c2262751Dag.LIZIZ = UserPublishActiveness.INVALID_VALUE;
        C19293210Tf.LIZ(this, this.z).LJIIL(c2262751Dag.LIZ());
        this.v.zp(new C2262581DaP(UserPublishActiveness.INVALID_VALUE, str, j, 0, 0, null, ProfileManager.VERSION, false, z, 0, null, null, 3744));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerView;
        InterfaceC2262771Dai interfaceC2262771DaiA60;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (SM0(false)) {
            return super.onCreateView(inflater, viewGroup, bundle);
        }
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        PostLocateAwemePresenter postLocateAwemePresenterCe1 = ce1();
        InterfaceC2262521DaJ interfaceC2262521DaJ = (InterfaceC2262521DaJ) uV(InterfaceC2262521DaJ.class);
        if (interfaceC2262521DaJ != null && (interfaceC2262771DaiA60 = interfaceC2262521DaJ.a60()) != null) {
            recyclerView = interfaceC2262771DaiA60.getRecyclerView();
        } else {
            recyclerView = null;
        }
        postLocateAwemePresenterCe1.LJI = recyclerView;
        return viewOnCreateView;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, X.AbstractC2262411Da8, X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) {
        C19348710g6 c19348710g6;
        long followerCount;
        String str;
        String string;
        List<String> list;
        List list2;
        Intrinsics.checkNotNullParameter(data, "data");
        OV("initFragmentData");
        super.vV(data, z, i);
        Object obj = data.LJIIZILJ;
        if (obj instanceof C19348710g6) {
            this.r.LIZ = (C19348710g6) obj;
        }
        C19348710g6 c19348710g62 = this.r.LIZ;
        if (c19348710g62 != null) {
            String str2 = c19348710g62.LJ;
            String str3 = c19348710g62.LJJIIZI;
            if (str2 != null && str3 != null && C797102xC.LIZ != 0 && (list2 = (List) GsonProtectorUtils.fromJson(new Gson(), str2, new TypeToken<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.profile.FrequentlyVisitedListUnreadUtils$onEnterProfilePage$unreadList$1
            }.getType())) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list2) {
                    if (((String) obj2).length() > 0 && str3.length() != 0) {
                        arrayList.add(obj2);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next();
                    Intrinsics.checkNotNull(str3);
                    C140S.b.a.LJ(str3);
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(new C19470910zo(it2.next(), str3, false, 12));
                    }
                    linkedHashMap.put(str3, CollectionsKt___CollectionsKt.toSet(arrayList2));
                }
                C140S c140s = C140S.b;
                c140s.getClass();
                c140s.a.LIZLLL(linkedHashMap);
            }
            String str4 = c19348710g62.LJ;
            String str5 = c19348710g62.LJJIIZI;
            if (str4 != null && str5 != null && (list = (List) GsonProtectorUtils.fromJson(new Gson(), str4, new TypeToken<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.profile.UserProfileLoyalFansListUnwatchUtils$onEnterProfilePage$unreadList$1
            }.getType())) != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : list) {
                    if (((String) obj3).length() > 0 && str5.length() != 0) {
                        arrayList3.add(obj3);
                    }
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10)), 16));
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    it3.next();
                    Intrinsics.checkNotNull(str5);
                    C140T.b.a.LJ(str5);
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (String str6 : list) {
                        str6.toString();
                        arrayList4.add(new C19470910zo((Object) str6, str5, false, 12));
                    }
                    Set set = CollectionsKt___CollectionsKt.toSet(arrayList4);
                    if (set == null) {
                        set = SetsKt__SetsKt.emptySet();
                    }
                    linkedHashMap2.put(str5, set);
                }
                C140T c140t = C140T.b;
                c140t.getClass();
                c140t.a.LIZLLL(linkedHashMap2);
            }
        }
        if (z && (c19348710g6 = this.r.LIZ) != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("follow_from_type_pre", c19348710g6.LJJJJ);
            bundle.putInt("impl_order_from_recommend_card", c19348710g6.LJJJLZIJ);
            User user = this.s.LIZ;
            if (user != null) {
                followerCount = user.getFollowerCount();
            } else {
                followerCount = 0;
            }
            bundle.putLong("fans_count_from_recommend_card", followerCount);
            bundle.putString("enter_from_request_id", c19348710g6.LJJIII);
            bundle.putString("previous_recommend_reason", c19348710g6.LJJLIIIIJ);
            Bundle bundle2 = data.LJI;
            if (bundle2 != null && (string = bundle2.getString("ecom_share_track_params")) != null) {
                bundle.putString("ecom_share_track_params", string);
            }
            String str7 = data.LJIIIIZZ;
            if (str7 != null) {
                bundle.putString("event_map_json", str7);
            }
            C2261691DXo c2261691DXo = C2261691DXo.LIZ;
            String str8 = c19348710g6.LJJIIZI;
            String str9 = c19348710g6.LJJIJ;
            c2261691DXo.getClass();
            C2261691DXo.LJIIL(this, 0, str8, str9, false, bundle);
            Aweme aweme = data.LIZJ;
            C2262381Da5 c2262381Da5 = this.u;
            c2262381Da5.LJII = aweme;
            this.z = false;
            this.f11873t.LIZIZ = 0;
            if (c19348710g6.LJJJI) {
                c2262381Da5.LJJIJIL = true;
            }
            this.d = data.LIZLLL;
            InterfaceC2262521DaJ interfaceC2262521DaJ = (InterfaceC2262521DaJ) uV(InterfaceC2262521DaJ.class);
            if (interfaceC2262521DaJ != null) {
                interfaceC2262521DaJ.LD();
            }
            C19348710g6 c19348710g63 = this.r.LIZ;
            if (c19348710g63 != null) {
                str = c19348710g63.LJIJ;
            } else {
                str = null;
            }
            this.u.LJIIZILJ = str;
        }
        if (SM0(false)) {
            InterfaceC2262891Dau interfaceC2262891Dau = (InterfaceC2262891Dau) uV(InterfaceC2262891Dau.class);
            if (interfaceC2262891Dau != null) {
                interfaceC2262891Dau.Pg0(this.r.LIZ);
            }
        } else {
            ce1().LJJIJIIJI(this.r.LIZ);
        }
        this.w = data.LJIJI;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2, X.AbstractC19287710Rc
    public final void LLFF(int i, int i2, int i3, int i4) throws JSONException {
        OV("onProfileScroll");
        super.LLFF(i, i2, i3, i4);
        if (SM0(false)) {
            return;
        }
        ce1().LJIL();
    }
}
