package X;

import Y.AObjectS159S0100000_21;
import Y.ASListenerS0S0110000_21;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.controller.CommerceController;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.presenter.ItemDeletePresenter;
import com.ss.android.ugc.aweme.flowfeed.adapter.FlowFeedPlayerHolder;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.player.ab.abs.FlowFeedPlayOptUseSingletonExperiment;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.UserStateFeedModel;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0dw0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1073570dw0 extends AbstractC19287710Rc implements InterfaceC1023630cdS {
    public C1073560dvz l;

    /* renamed from: m, reason: collision with root package name */
    public C1073210dvQ f2909m;
    public UserStateFeedModel n;
    public C1074340dxF o;
    public C1078650e4C p;
    public boolean q;
    public InterfaceC1073580dw1 r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f2910t;
    public String u;
    public boolean v;
    public boolean w;
    public boolean x = true;

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/UserStateFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "UserStateFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onDelete(C083W c083w) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onItemChanged(int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeleted(int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onItemDeletedNew(int i, String str) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeletedWithPosition(int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemInserted(List list, int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ boolean onItemInsertedNew(C21012084x c21012084x) {
        return false;
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        return this.x;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.q = false;
    }

    public final boolean HV() {
        return TextUtils.equals(this.f2910t, AccountProxyService.userService().getCurUserId());
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        C1073560dvz c1073560dvz;
        if (isViewValid() && (c1073560dvz = this.l) != null) {
            return c1073560dvz.b;
        }
        return null;
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C14F5.LJ(1, HV());
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
        T t2;
        C1073560dvz c1073560dvz = this.l;
        if (c1073560dvz != null && (t2 = c1073560dvz.d) != 0) {
            t2.resetLoadMoreState();
            this.l.d.clearData();
        }
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        C1073560dvz c1073560dvz;
        T t2;
        if (isViewValid() && (c1073560dvz = this.l) != null && (t2 = c1073560dvz.d) != 0 && t2.getItemCount() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws JSONException {
        C0YVO c0yvo;
        super.onPause();
        this.mStatusActive = false;
        C1073560dvz c1073560dvz = this.l;
        if (c1073560dvz != null && (c0yvo = c1073560dvz.f) != null) {
            c0yvo.onPause();
        }
        boolean zHV = HV();
        C14F5.LIZJ(1, zHV);
        C14F6.LIZIZ(1, zHV);
        this.q = false;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        C0YVO c0yvo;
        super.onResume();
        if (getUserVisibleHint() && !C1678910tgM.LIZ()) {
            C1073560dvz c1073560dvz = this.l;
            if (c1073560dvz != null && (c0yvo = c1073560dvz.f) != null) {
                c0yvo.onResume();
            }
            this.q = true;
        }
    }

    public final boolean IV() {
        C1073560dvz c1073560dvz;
        if (!isViewValid()) {
            return false;
        }
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            if (!this.x) {
                DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
            }
            this.x = true;
            return false;
        }
        this.x = false;
        boolean z = !this.f2909m.isLoading();
        if (!TextUtils.isEmpty(AccountProxyService.userService().getCurUserId()) && (c1073560dvz = this.l) != null) {
            c1073560dvz.onRefresh();
        }
        return z;
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        if (this.v) {
            if (isViewValid()) {
                C1073560dvz c1073560dvz = this.l;
                if (c1073560dvz != null && c1073560dvz.isViewValid()) {
                    c1073560dvz.LJIJ();
                    c1073560dvz.j.setVisibility(4);
                    c1073560dvz.c.setVisibility(0);
                    c1073560dvz.c.showEmpty();
                }
                InterfaceC1073580dw1 interfaceC1073580dw1 = this.r;
                if (interfaceC1073580dw1 != null) {
                    "personal_homepage".equals(this.s);
                    interfaceC1073580dw1.LIZ();
                    return;
                }
                return;
            }
            return;
        }
        if (this.w) {
            C1073560dvz c1073560dvz2 = this.l;
            if (c1073560dvz2 == null) {
                return;
            }
            c1073560dvz2.c.setVisibility(4);
            c1073560dvz2.j.setVisibility(0);
            return;
        }
        IV();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1073210dvQ c1073210dvQ = this.f2909m;
        if (c1073210dvQ != null) {
            c1073210dvQ.unBindView();
            this.f2909m.unBindModel();
            C1073210dvQ c1073210dvQ2 = this.f2909m;
            InterfaceC1052130dNQ interfaceC1052130dNQ = c1073210dvQ2.e;
            if (interfaceC1052130dNQ != null) {
                interfaceC1052130dNQ.unbind();
            }
            ICommentInputManager iCommentInputManager = c1073210dvQ2.f;
            if (iCommentInputManager != null) {
                iCommentInputManager.destroy();
                c1073210dvQ2.f = null;
            }
            ItemDeletePresenter itemDeletePresenter = c1073210dvQ2.c;
            if (itemDeletePresenter != null) {
                itemDeletePresenter.unBindModel();
                c1073210dvQ2.c.unBindView();
            }
            InterfaceC887950Yli interfaceC887950Yli = c1073210dvQ2.d;
            if (interfaceC887950Yli != null) {
                interfaceC887950Yli.release();
            }
            EventBusWrapper.unregister(c1073210dvQ2);
            C1073210dvQ c1073210dvQ3 = this.f2909m;
            C1093670eSQ c1093670eSQ = c1073210dvQ3.a;
            if (c1093670eSQ != null) {
                c1093670eSQ.onDetach();
            }
            CommerceController commerceController = c1073210dvQ3.b;
            if (commerceController != null) {
                commerceController.onDetach();
            }
        }
        C1074340dxF c1074340dxF = this.o;
        if (c1074340dxF != null) {
            c1074340dxF.unBindView();
            this.o.unBindModel();
            C1074340dxF c1074340dxF2 = this.o;
            c1074340dxF2.getClass();
            EventBusWrapper.unregister(c1074340dxF2);
        }
        C1073560dvz c1073560dvz = this.l;
        if (c1073560dvz != null) {
            c1073560dvz.g = null;
            C0YVO c0yvo = c1073560dvz.f;
            if (c0yvo != null) {
                c0yvo.onDestroy();
            }
        }
        LocalBroadcastManager.getInstance(getContext()).unregisterReceiver(this.p);
    }

    @Override // X.AbstractC19287710Rc
    public final void GV(boolean z) {
        this.w = z;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @Override // X.AbstractC19287710Rc
    public final void FV(boolean z) {
        C1073560dvz c1073560dvz = this.l;
        if (c1073560dvz != null) {
            c1073560dvz.q = z;
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void EV(boolean z) {
        this.v = z;
        C1073560dvz c1073560dvz = this.l;
        if (c1073560dvz != null) {
            c1073560dvz.p = z;
        }
    }

    @Subscribe
    public void onAntiCrawlerEvent(C2263631Dc6 c2263631Dc6) {
        String str = c2263631Dc6.LIZ;
        if (str != null && str.contains("/aweme/v1/forward/list/?")) {
            EventBusWrapper.cancelEventDelivery(c2263631Dc6);
            IV();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.s = arguments.getString("com.ss.android.ugc.aweme.intent.extra.EVENT_TYPE");
        this.f2910t = arguments.getString("uid");
        this.u = arguments.getString("sec_user_id");
        String strLIZLLL = C14F6.LIZLLL(1, HV());
        if (strLIZLLL != null) {
            C19353610gt.LIZ(1114130, strLIZLLL);
        }
        this.d = "trends";
    }

    @Subscribe
    public void onStoryAwemeExchangeEvent(C2081007yn c2081007yn) {
        Aweme aweme = c2081007yn.LIZIZ;
        if (aweme != null && !TextUtils.isEmpty(aweme.getAid())) {
            List<T> list = this.l.d.mItems;
            for (int i = 0; i < list.size(); i++) {
                BaseFlowFeed baseFlowFeed = (BaseFlowFeed) list.get(i);
                if (baseFlowFeed != null && baseFlowFeed.getAweme() != null && TextUtils.equals(baseFlowFeed.getAweme().getAid(), c2081007yn.LIZIZ.getAid())) {
                    Aweme aweme2 = baseFlowFeed.getAweme();
                    if (aweme2.isSelfSee() || aweme2.isProhibited()) {
                        aweme2.update(c2081007yn.LIZIZ);
                    }
                    if (i >= 0 && i < list.size()) {
                        this.l.d.notifyItemChanged(i);
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001d, code lost:
    
        if (r4 == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0020, code lost:
    
        if (r4 != false) goto L8;
     */
    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setUserVisibleHint(boolean r4) throws org.json.JSONException {
        /*
            r3 = this;
            super.setUserVisibleHint(r4)
            X.0dvz r2 = r3.l
            r1 = 1
            if (r2 == 0) goto L20
            X.0YVO r0 = r2.f
            if (r0 == 0) goto L1d
            if (r4 == 0) goto L23
            r0.onResume()
        L11:
            X.0dvz r0 = r3.l
            if (r0 == 0) goto L1c
            X.0YVO r0 = r0.f
            if (r0 == 0) goto L1c
            r0.onResume()
        L1c:
            return
        L1d:
            if (r4 != 0) goto L11
            goto L26
        L20:
            if (r4 == 0) goto L2b
            goto L11
        L23:
            r0.onPause()
        L26:
            boolean r0 = r2.o
            X.C14F6.LIZIZ(r1, r0)
        L2b:
            X.0dvz r0 = r3.l
            if (r0 == 0) goto L36
            X.0YVO r0 = r0.f
            if (r0 == 0) goto L36
            r0.onPause()
        L36:
            boolean r0 = r3.HV()
            X.C14F5.LIZJ(r1, r0)
            X.C14F6.LIZIZ(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1073570dw0.setUserVisibleHint(boolean):void");
    }

    @Override // X.AbstractC19287710Rc
    public final void qF0(String str, String str2) {
        if (TextUtils.isEmpty(str) && this.l == null) {
            return;
        }
        this.f2910t = str;
        this.u = str2;
        C1073560dvz c1073560dvz = this.l;
        if (c1073560dvz != null) {
            c1073560dvz.k = str;
            c1073560dvz.l = str2;
        }
        this.x = true;
        C1073210dvQ c1073210dvQ = this.f2909m;
        if (c1073210dvQ != null) {
            c1073210dvQ.o = str;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0e4C] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        C1074340dxF c1074340dxF = new C1074340dxF(this.s, 0);
        this.o = c1074340dxF;
        EventBusWrapper.register(c1074340dxF);
        this.l = new C1073560dvz(this.f2910t, this.u, HV());
        this.o.bindModel(new C1074380dxJ());
        this.o.LJJ(this.l);
        this.p = new BroadcastReceiver() { // from class: X.0e4C
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Intent intent) {
                C0YVO c0yvo;
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                if ("android.intent.action.USER_PRESENT".equals(intent.getAction()) && this.LIZ.getUserVisibleHint()) {
                    C1073570dw0 c1073570dw0 = this.LIZ;
                    if (c1073570dw0.mStatusActive && !c1073570dw0.q) {
                        C1073560dvz c1073560dvz = c1073570dw0.l;
                        if (c1073560dvz != null && (c0yvo = c1073560dvz.f) != null) {
                            c0yvo.onResume();
                        }
                        this.LIZ.q = true;
                    }
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        LocalBroadcastManager.getInstance(getContext()).registerReceiver(this.p, intentFilter);
        if (this.f2909m == null) {
            C1073210dvQ c1073210dvQ = new C1073210dvQ(this);
            this.f2909m = c1073210dvQ;
            c1073210dvQ.n = this.s;
            c1073210dvQ.o = this.f2910t;
        }
        C1073210dvQ c1073210dvQ2 = this.f2909m;
        this.f2909m = c1073210dvQ2;
        c1073210dvQ2.getClass();
        C1093670eSQ c1093670eSQ = new C1093670eSQ(c1073210dvQ2.f2906m.s, 0, c1073210dvQ2);
        c1073210dvQ2.a = c1093670eSQ;
        c1093670eSQ.LIZIZ(getActivity(), this);
        CommerceController commerceController = new CommerceController(c1073210dvQ2.f2906m.s, 0);
        c1073210dvQ2.b = commerceController;
        commerceController.LIZIZ(getActivity(), this);
        EventBusWrapper.register(c1073210dvQ2);
        this.f2909m.LJJ(this.l);
        final C1073560dvz c1073560dvz = this.l;
        C1073210dvQ c1073210dvQ3 = this.f2909m;
        C1074340dxF c1074340dxF2 = this.o;
        c1073560dvz.n = c1073210dvQ3;
        String str = this.s;
        String str2 = this.d;
        c1073560dvz.g = this;
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLJ();
        C1048150dH0.LIZ.LIZJ(this, new AObjectS159S0100000_21(c1073560dvz, 311));
        c1073560dvz.LJIIZILJ(view);
        WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(c1073560dvz.g.getContext(), 1);
        c1073560dvz.e = wrapLinearLayoutManager;
        c1073560dvz.b.setLayoutManager(wrapLinearLayoutManager);
        C0YVP c0yvpLJIILIIL = c1073560dvz.LJIILIIL();
        c1073560dvz.d = c0yvpLJIILIIL;
        c0yvpLJIILIIL.E = c1073210dvQ3;
        c0yvpLJIILIIL.F = c1074340dxF2;
        c0yvpLJIILIIL.H = new InterfaceC872300Y3t() { // from class: X.0ZAp
            @Override // X.InterfaceC872300Y3t
            public final /* synthetic */ Fragment getContainerFragment() {
                return null;
            }

            @Override // X.InterfaceC872300Y3t
            public final String getIdentifier() {
                return "key_container_dynamic";
            }

            @Override // X.InterfaceC872300Y3t
            public final Object getAdapter() {
                return c1073560dvz.d;
            }

            @Override // X.InterfaceC872300Y3t
            public final boolean isActive() {
                AbsFragment absFragment = c1073560dvz.g;
                if (absFragment != null && absFragment.isViewValid()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC872300Y3t
            public final Context getContext() {
                C1073560dvz c1073560dvz2 = c1073560dvz;
                AbsFragment absFragment = c1073560dvz2.g;
                if (absFragment != null) {
                    return absFragment.getActivity();
                }
                return c1073560dvz2.b.getContext();
            }

            @Override // X.InterfaceC872300Y3t
            public final boolean M() {
                AbsFragment absFragment = c1073560dvz.g;
                if (absFragment != null && absFragment.getLifecycle().getCurrentState().equals(Lifecycle.State.RESUMED) && c1073560dvz.g.getUserVisibleHint()) {
                    return true;
                }
                return false;
            }
        };
        if (FlowFeedPlayOptUseSingletonExperiment.LIZ() && !c0yvpLJIILIIL.Q) {
            c0yvpLJIILIIL.Q = true;
            FlowFeedPlayerHolder flowFeedPlayerHolder = c0yvpLJIILIIL.P;
            Context context = c0yvpLJIILIIL.H.getContext();
            if (flowFeedPlayerHolder.LIZ.get(context) == null) {
                flowFeedPlayerHolder.LIZ.put(context, C1690690tzM.LIZ(true, false));
            }
            FlowFeedPlayerHolder flowFeedPlayerHolder2 = c0yvpLJIILIIL.P;
            Context context2 = c0yvpLJIILIIL.H.getContext();
            final Set<ViewOnAttachStateChangeListenerC868360XvD> set = c0yvpLJIILIIL.C;
            final Set<AbstractViewOnAttachStateChangeListenerC872800Y5r> set2 = c0yvpLJIILIIL.D;
            OnUIPlayListener onUIPlayListener = new OnUIPlayListener(set, set2) { // from class: X.0kR5
                public final Set<ViewOnAttachStateChangeListenerC868360XvD> a;
                public final Set<AbstractViewOnAttachStateChangeListenerC872800Y5r> b;

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final OnUIPlayListener getWrapperedListener() {
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBuffering(String str3, boolean z, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onBuffering(this, str3, z, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onDecoderBuffering(String str3, boolean z, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onDecoderBuffering(this, str3, z, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                    OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onManualResolutionChanged(String str3, ManualResolution manualResolution, int i) {
                    OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str3, manualResolution, i);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onMaskInfoCallback(String str3, BarrageMaskData barrageMaskData) {
                    OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str3, barrageMaskData);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPausePlay(String str3, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPausePlay(this, str3, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayCompletedFirstTime(String str3, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str3, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayFailed(String str3, MediaError mediaError, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPlayFailed(this, str3, mediaError, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayPrepared(String str3) {
                    OnUIPlayListener.CC.$default$onPlayPrepared(this, str3);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayProgressChange(String str3, long j, long j2, boolean z) {
                    OnUIPlayListener.CC.$default$onPlayProgressChange(this, str3, j, j2, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayStop(String str3, JSONObject jSONObject, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPlayStop(this, str3, jSONObject, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlaying(String str3, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPlaying(this, str3, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPreRenderSessionMissed(String str3) {
                    OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str3);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPreparePlay(String str3, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPreparePlay(this, str3, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onResumePlay(String str3, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onResumePlay(this, str3, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRetryOnError(String str3, MediaError mediaError, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onRetryOnError(this, str3, mediaError, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onSpeedChanged(String str3, float f) {
                    OnUIPlayListener.CC.$default$onSpeedChanged(this, str3, f);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onBuffering(boolean z) {
                    for (InterfaceC887930Ylg interfaceC887930Ylg : this.a) {
                        if (interfaceC887930Ylg instanceof OnUIPlayListener) {
                            ((OnUIPlayListener) interfaceC887930Ylg).onBuffering(z);
                        }
                    }
                    Iterator<AbstractViewOnAttachStateChangeListenerC872800Y5r> it = this.b.iterator();
                    while (it.hasNext()) {
                        C0Y6K c0y6k = it.next().S;
                        if (c0y6k instanceof OnUIPlayListener) {
                            ((OnUIPlayListener) c0y6k).onBuffering(z);
                        }
                    }
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onDecoderBuffering(boolean z) {
                    for (InterfaceC887930Ylg interfaceC887930Ylg : this.a) {
                        if (interfaceC887930Ylg instanceof OnUIPlayListener) {
                            ((OnUIPlayListener) interfaceC887930Ylg).onDecoderBuffering(z);
                        }
                    }
                    Iterator<AbstractViewOnAttachStateChangeListenerC872800Y5r> it = this.b.iterator();
                    while (it.hasNext()) {
                        C0Y6K c0y6k = it.next().S;
                        if (c0y6k instanceof OnUIPlayListener) {
                            ((OnUIPlayListener) c0y6k).onDecoderBuffering(z);
                        }
                    }
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayProgressChange(float f) {
                    for (InterfaceC887930Ylg interfaceC887930Ylg : this.a) {
                        if (interfaceC887930Ylg instanceof OnUIPlayListener) {
                            ((OnUIPlayListener) interfaceC887930Ylg).onPlayProgressChange(f);
                        }
                    }
                    Iterator<AbstractViewOnAttachStateChangeListenerC872800Y5r> it = this.b.iterator();
                    while (it.hasNext()) {
                        C0Y6K c0y6k = it.next().S;
                        if (c0y6k instanceof OnUIPlayListener) {
                            ((OnUIPlayListener) c0y6k).onPlayProgressChange(f);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPausePlay(String str3) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onPausePlay(str3);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onPausePlay(str3);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayCompletedFirstTime(String str3) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onPlayCompletedFirstTime(str3);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onPlayCompletedFirstTime(str3);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayFailed(MediaError mediaError) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, mediaError.sourceId)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onPlayFailed(mediaError);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, mediaError.sourceId)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onPlayFailed(mediaError);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayPause(String str3) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onPlayPause(str3);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onPlayPause(str3);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayPrepare(String str3) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3) && !viewOnAttachStateChangeListenerC868360XvD.V2) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onPlayPrepare(str3);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3) && !abstractViewOnAttachStateChangeListenerC872800Y5r.C2()) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onPlayPrepare(str3);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayRelease(String str3) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onPlayRelease(str3);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onPlayRelease(str3);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlaying(String str3) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onPlaying(str3);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onPlaying(str3);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPreparePlay(String str3) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3) && !viewOnAttachStateChangeListenerC868360XvD.V2) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onPreparePlay(str3);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3) && !abstractViewOnAttachStateChangeListenerC872800Y5r.C2()) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onPreparePlay(str3);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onRenderFirstFrameFromResume(String str3) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onRenderFirstFrameFromResume(str3);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onRenderFirstFrameFromResume(str3);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onRenderReady(PlayerEvent playerEvent) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, playerEvent.LIZ) && !viewOnAttachStateChangeListenerC868360XvD.V2) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onRenderReady(playerEvent);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, playerEvent.LIZ) && !abstractViewOnAttachStateChangeListenerC872800Y5r.C2()) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onRenderReady(playerEvent);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onResumePlay(String str3) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onResumePlay(str3);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onResumePlay(str3);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onRetryOnError(MediaError mediaError) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, mediaError.sourceId)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onRetryOnError(mediaError);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, mediaError.sourceId)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onRetryOnError(mediaError);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayCompleted(String str3) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onPlayCompleted(str3);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onPlayCompleted(str3);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, playerFirstFrameEvent.getId()) && !viewOnAttachStateChangeListenerC868360XvD.V2) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onRenderFirstFrame(playerFirstFrameEvent);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, playerFirstFrameEvent.getId()) && !abstractViewOnAttachStateChangeListenerC872800Y5r.C2()) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onRenderFirstFrame(playerFirstFrameEvent);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayStop(String str3) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onPlayStop(str3);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onPlayStop(str3);
                        }
                    }
                }

                {
                    this.a = set;
                    this.b = set2;
                }

                public static boolean LIZ(RecyclerView.ViewHolder viewHolder, String str3) {
                    Aweme aweme;
                    if (viewHolder instanceof ViewOnAttachStateChangeListenerC868360XvD) {
                        aweme = ((ViewOnAttachStateChangeListenerC868360XvD) viewHolder).b;
                    } else if (viewHolder instanceof AbstractViewOnAttachStateChangeListenerC872800Y5r) {
                        aweme = ((AbstractViewOnAttachStateChangeListenerC872800Y5r) viewHolder).G;
                    } else {
                        return false;
                    }
                    if (aweme != null && TextUtils.equals(aweme.getAid(), str3)) {
                        return true;
                    }
                    return false;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onBufferedTimeMs(String str3, long j) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onBufferedTimeMs(str3, j);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onBufferedTimeMs(str3, j);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onBuffering(String str3, boolean z) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onBuffering(str3, z);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onBuffering(str3, z);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onCompleteLoaded(String str3, boolean z) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onCompleteLoaded(str3, z);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onCompleteLoaded(str3, z);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onDecoderBuffering(String str3, boolean z) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onDecoderBuffering(str3, z);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onDecoderBuffering(str3, z);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayCompleted(String str3, int i) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onPlayCompleted(str3, i);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onPlayCompleted(str3, i);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayStop(String str3, boolean z) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onPlayStop(str3, z);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onPlayStop(str3, z);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onRenderFirstFrame(String str3, PlayerFirstFrameEvent playerFirstFrameEvent) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            if (viewOnAttachStateChangeListenerC868360XvD.V2) {
                                OnUIPlayListener onUIPlayListener2 = (OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD;
                                onUIPlayListener2.onResumePlay(str3);
                                onUIPlayListener2.onRenderFirstFrameFromResume(str3);
                            } else {
                                ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onRenderFirstFrame(str3, playerFirstFrameEvent);
                                viewOnAttachStateChangeListenerC868360XvD.V2 = true;
                            }
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            if (abstractViewOnAttachStateChangeListenerC872800Y5r.C2()) {
                                ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onResumePlay(str3);
                                ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onRenderFirstFrameFromResume(str3);
                            } else {
                                ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onRenderFirstFrame(str3, playerFirstFrameEvent);
                                C0Y6K c0y6k = abstractViewOnAttachStateChangeListenerC872800Y5r.S;
                                if (c0y6k != null) {
                                    c0y6k.LIZIZ();
                                }
                            }
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onSeekEnd(String str3, boolean z) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onSeekEnd(str3, z);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onSeekEnd(str3, z);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayFailed(String str3, MediaError mediaError) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onPlayFailed(str3, mediaError);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onPlayFailed(str3, mediaError);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayStop(String str3, JSONObject jSONObject) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onPlayStop(str3, jSONObject);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onPlayStop(str3, jSONObject);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onRetryOnError(String str3, MediaError mediaError) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onRetryOnError(str3, mediaError);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onRetryOnError(str3, mediaError);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onBufferedPercent(String str3, long j, int i) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onBufferedPercent(str3, j, i);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onBufferedPercent(str3, j, i);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayProgressChange(String str3, long j, long j2) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onPlayProgressChange(str3, j, j2);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onPlayProgressChange(str3, j, j2);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public void onPlayerInternalEvent(String str3, int i, JSONObject jSONObject) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onPlayerInternalEvent(str3, i, jSONObject);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onPlayerInternalEvent(str3, i, jSONObject);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onSeekStart(String str3, int i, float f) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onSeekStart(str3, i, f);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onSeekStart(str3, i, f);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onVideoBitrateChanged(String str3, IResolution iResolution, int i) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onVideoBitrateChanged(str3, iResolution, i);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onVideoBitrateChanged(str3, iResolution, i);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onVideoSizeChanged(String str3, int i, int i2) {
                    for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : this.a) {
                        if ((viewOnAttachStateChangeListenerC868360XvD instanceof OnUIPlayListener) && LIZ(viewOnAttachStateChangeListenerC868360XvD, str3)) {
                            ((OnUIPlayListener) viewOnAttachStateChangeListenerC868360XvD).onVideoSizeChanged(str3, i, i2);
                        }
                    }
                    for (AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r : this.b) {
                        if ((abstractViewOnAttachStateChangeListenerC872800Y5r.S instanceof OnUIPlayListener) && LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r, str3)) {
                            ((OnUIPlayListener) abstractViewOnAttachStateChangeListenerC872800Y5r.S).onVideoSizeChanged(str3, i, i2);
                        }
                    }
                }
            };
            flowFeedPlayerHolder2.LIZIZ.put(context2, onUIPlayListener);
            IPlayerManager iPlayerManager = flowFeedPlayerHolder2.LIZ.get(context2);
            if (iPlayerManager != null) {
                iPlayerManager.setOnUIPlayListener(onUIPlayListener);
            }
        }
        T t2 = c1073560dvz.d;
        t2.o = c1073560dvz;
        t2.G = c1073560dvz;
        t2.K = str;
        t2.L = str2;
        t2.N = 0;
        t2.f2602J = "";
        c1073560dvz.b.setAdapter(t2);
        c1073560dvz.b.addOnScrollListener(new ASListenerS0S0110000_21(c1073560dvz, 1));
        InterfaceC1017880cUB interfaceC1017880cUB = c1073560dvz.a;
        if (interfaceC1017880cUB != null) {
            interfaceC1017880cUB.setOnRefreshListener(c1073560dvz);
        }
        T t3 = c1073560dvz.d;
        t3.getClass();
        c1073560dvz.f = t3;
        c1073560dvz.LJIILLIIL();
        c1073560dvz.b.addItemDecoration(new RecyclerView.ItemDecoration(c1073560dvz) { // from class: X.0dvy
            public final Drawable a;

            {
                this.a = ContextCompat.getDrawable(c1073560dvz.getContext(), R.color.__res_0x7f0600f2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
                int childCount = recyclerView.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i);
                    int bottom = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() + ((ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams()).bottomMargin;
                    this.a.setBounds(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() + C1073560dvz.s, bottom, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() - C1073560dvz.f2907t, C1073560dvz.u + bottom);
                    this.a.draw(canvas);
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect rect, View view2, RecyclerView recyclerView, RecyclerView.State state) {
                rect.bottom = C1073560dvz.u;
            }
        });
        c1073560dvz.b.setOverScrollMode(2);
        c1073560dvz.j.setVisibility(4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(c1073560dvz.b.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0dvU
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                C14F6.LIZJ(1, c1073560dvz.o).LIZLLL();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(c1073560dvz.b.getViewTreeObserver(), this);
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        });
        UserStateFeedModel userStateFeedModel = new UserStateFeedModel();
        this.n = userStateFeedModel;
        this.f2909m.bindModel(userStateFeedModel);
        C1073560dvz c1073560dvz2 = this.l;
        if (c1073560dvz2 != null) {
            c1073560dvz2.r = this.r;
        }
        if (this.c) {
            LJIILLIIL();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2acd, viewGroup, false);
    }
}
