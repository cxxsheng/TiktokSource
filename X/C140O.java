package X;

import android.os.Bundle;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.experiment.FixSkyLightCleanModeExp;
import com.ss.android.ugc.aweme.feed.experiment.FollowPageSkylightLivePreloadExp;
import com.ss.android.ugc.aweme.feed.newfollow.component.FollowFeedSkyLightWatchedComponent;
import com.ss.android.ugc.aweme.feed.newfollow.component.FollowStatusWatchedComponent;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowPageBehaviorRecordComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowPageFeedComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowPageSkylightComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowPageSkylightLivePreloadComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowPageTopBarComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowPageWatchLiveBehaviorComponent;
import com.ss.android.ugc.aweme.hotsoon.feed.follow.ab.HtsFollowTwoColumnsAb;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CFragmentFeed;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.140O, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C140O extends C1B2O implements LazyFragmentPagerAdapter.Laziable, InterfaceC933860aIf, InterfaceC202384140t, InterfaceC994480bsR, InterfaceC1090940eO1, InterfaceC1681770tky {
    public final C202375140k l;

    @Override // X.C1B2O
    public final void AV() {
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/pioneer/FollowPageContainerFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FollowPageContainerFragment";
    }

    @Override // X.C1B2O
    public final void zV() {
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.l.LIZ(FollowPageState.ON_PAUSE, null, null);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.l.LIZ(FollowPageState.ON_RESUME, null, null);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.l.LIZ(FollowPageState.ON_STOP, null, null);
    }

    @Override // X.InterfaceC1090940eO1
    public final Fragment LJJLIL() {
        C140P c140p = (C140P) this.l.LIZIZ(C140P.class);
        if (c140p != null) {
            return c140p.W81();
        }
        return null;
    }

    @Override // X.InterfaceC1681770tky
    public final IBaseListFragmentPanel Ll() {
        ActivityResultCaller activityResultCallerLJJLIL = LJJLIL();
        if (activityResultCallerLJJLIL instanceof InterfaceC1681770tky) {
            return ((InterfaceC1681770tky) activityResultCallerLJJLIL).Ll();
        }
        return null;
    }

    @Override // X.InterfaceC994480bsR
    public final String f1() {
        String strF1;
        C140P c140p = (C140P) this.l.LIZIZ(C140P.class);
        if (c140p != null && (strF1 = c140p.f1()) != null) {
            return strF1;
        }
        return "";
    }

    @Override // X.InterfaceC1681770tky
    public final IFeedViewHolder getViewHolder() {
        ActivityResultCaller activityResultCallerLJJLIL = LJJLIL();
        if (activityResultCallerLJJLIL instanceof InterfaceC1681770tky) {
            return ((InterfaceC1681770tky) activityResultCallerLJJLIL).getViewHolder();
        }
        return null;
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.l.LIZ(FollowPageState.ON_DESTROY, null, null);
        this.l.LIZJ = true;
    }

    public C140O() {
        C202375140k c202375140k;
        if (HtsFollowTwoColumnsAb.LIZ()) {
            c202375140k = new C202375140k(new AbstractC20205613v1() { // from class: X.13uz
                @Override // X.AbstractC20205613v1
                public final void LIZ(Fragment fragment) {
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    FollowPageFeedComponent followPageFeedComponent = new FollowPageFeedComponent();
                    LIZJ(followPageFeedComponent);
                    AbstractC20205613v1.LIZIZ(C140P.class, followPageFeedComponent, fragment);
                }
            });
        } else {
            c202375140k = new C202375140k(new AbstractC20205613v1() { // from class: X.13uy
                @Override // X.AbstractC20205613v1
                public final void LIZ(Fragment fragment) {
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    FollowPageFeedComponent followPageFeedComponent = new FollowPageFeedComponent();
                    LIZJ(followPageFeedComponent);
                    AbstractC20205613v1.LIZIZ(C140P.class, followPageFeedComponent, fragment);
                    FollowPageSkylightComponent followPageSkylightComponent = new FollowPageSkylightComponent();
                    LIZJ(followPageSkylightComponent);
                    AbstractC20205613v1.LIZIZ(InterfaceC927910a94.class, followPageSkylightComponent, fragment);
                    if (C215600lb.LIZ) {
                        LIZJ(new FollowPageWatchLiveBehaviorComponent());
                    }
                    LIZJ(new FollowPageBehaviorRecordComponent());
                    if (FollowPageSkylightLivePreloadExp.LIZIZ) {
                        LIZJ(new FollowPageSkylightLivePreloadComponent());
                    }
                    LIZJ(new FollowFeedSkyLightWatchedComponent());
                    LIZJ(new FollowStatusWatchedComponent());
                    if (AnonymousClass1415.LIZ()) {
                        FollowPageTopBarComponent followPageTopBarComponent = new FollowPageTopBarComponent();
                        LIZJ(followPageTopBarComponent);
                        AbstractC20205613v1.LIZIZ(InterfaceC20205513v0.class, followPageTopBarComponent, fragment);
                    }
                }
            });
        }
        this.l = c202375140k;
        BtmSDK.INSTANCE.registerPageClass(C140O.class, "a1128.b8477", true, true);
        c202375140k.LIZLLL(this, this);
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.l.LIZ(FollowPageState.ON_DESTROY_VIEW, null, null);
        if (((Boolean) FixSkyLightCleanModeExp.LIZ.getValue()).booleanValue()) {
            FragmentActivity activity = getActivity();
            CleanModeService cleanModeService = CleanModeService.INSTANCE;
            CleanModeCommand cleanModeCommand = new CleanModeCommand(false, "FollowSkyHelper");
            cleanModeCommand.LJFF = false;
            cleanModeCommand.LIZ();
            cleanModeCommand.LIZLLL();
            cleanModeService.toggleCleanMode(activity, "homepage_follow", cleanModeCommand);
        }
    }

    @Override // X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        C140P c140p = (C140P) this.l.LIZIZ(C140P.class);
        if (c140p != null) {
            c140p.Pf(interfaceC202449143g);
        }
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        super.handlePageStop(z);
        BtmSDK.INSTANCE.onPageHide((Fragment) this, Boolean.TRUE);
        this.l.LIZ(FollowPageState.ON_HANDLE_PAGE_STOP, null, new C20206313v8(null, Boolean.valueOf(z), null, 5));
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        SceneContextTracker.pop(SceneContextTracker.push(this, "handlePauseP", "fragment"));
        this.l.LIZ(FollowPageState.ON_HANDLE_PAUSE_P, null, new C20206313v8(null, null, c1690660tzJ, 3));
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        SceneContextTracker.pop(SceneContextTracker.push(this, "handleResumeP", "fragment"));
        this.l.LIZ(FollowPageState.ON_HANDLE_RESUME_P, null, new C20206313v8(null, null, c1690660tzJ, 3));
    }

    @Override // X.C1B2O
    public final boolean nf(boolean z) {
        C140P c140p = (C140P) this.l.LIZIZ(C140P.class);
        if (c140p != null) {
            return c140p.nf(z);
        }
        return false;
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.l.LIZ(FollowPageState.USER_VISIBLE_HINT, null, new C20206313v8(Boolean.valueOf(z), null, null, 6));
    }

    @Override // X.C1B2O
    public final void handlePageResume(boolean z) {
        super.handlePageResume(z);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageShowParams pageShowParams = new PageShowParams();
        pageShowParams.setReuse(true);
        btmSDK.onPageShow((Fragment) this, (Boolean) null, pageShowParams);
        this.l.LIZ(FollowPageState.ON_HANDLE_PAGE_RESUME, null, new C20206313v8(null, Boolean.valueOf(z), null, 5));
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        C1233880i6Z.LIZIZ("container_frame_start");
        C1233880i6Z.LIZIZ("container_create_start");
        if (C1233890i6a.LIZ) {
            Choreographer choreographer = Choreographer.getInstance();
            Intrinsics.checkNotNullExpressionValue(choreographer, "getInstance(...)");
            C2272091Dpk.LIZIZ(choreographer, new Runnable() { // from class: X.0i6b
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1233880i6Z.LIZIZ("container_frame_end");
                }
            });
        }
        super.onCreate(bundle);
        this.l.LIZ(FollowPageState.ON_CREATE, bundle, null);
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.l.LJ(view);
        this.l.LIZ(FollowPageState.ON_VIEW_CREATED, null, null);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (C143X.LIZIZ(R.layout.__res_0x7f0d11d1)) {
            str = "nita_cache";
        } else {
            str = "nita";
        }
        View viewLIZ = C143X.LIZ(getActivity(), R.layout.__res_0x7f0d11d1);
        if (viewLIZ == null) {
            viewLIZ = C2397141Ilx.LIZIZ.LJJLIIIJL(R.layout.__res_0x7f0d11d1);
            if (viewLIZ != null) {
                str = "follow_service";
            } else {
                viewLIZ = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CFragmentFeed.class)).getView(getContext(), R.layout.__res_0x7f0d11d1);
                if (viewLIZ != null) {
                    str = "default";
                } else {
                    viewLIZ = null;
                }
            }
        }
        C1233880i6Z.LIZ("container_view_cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        C1233880i6Z.LIZ("container_view_from", str);
        return viewLIZ;
    }
}
