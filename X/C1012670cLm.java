package X;

import Y.ACallableS396S0100000_9;
import Y.AConsumerS110S0100000_23;
import Y.AConsumerS177S0000000_9;
import Y.ARunnableS359S0100000_23;
import Y.ASListenerS14S0100000_23;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.event.RoomStatusEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.NearbyJankOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.notmaintenance.diamond.NearbyDiamondView;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PageLoadReporter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.0cLm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C1012670cLm extends AbstractC1017760cTz implements InterfaceC1002270c50, InterfaceC1008690cFM, InterfaceC993950bra, InterfaceC13396055z, InterfaceC1012730cLs, InterfaceC1012740cLt, InterfaceC1012660cLl {
    public C1012570cLc A;
    public boolean B;
    public final List<RecyclerView.OnScrollListener> C;
    public Boolean D;
    public C993940brZ E;
    public Disposable F;
    public boolean G;
    public boolean H;

    /* renamed from: t, reason: collision with root package name */
    public ViewOnLayoutChangeListenerC1012680cLn f2797t;
    public final C1012670cLm u;
    public boolean v;
    public int w;
    public boolean x;
    public boolean y;
    public Disposable z;

    @Override // X.InterfaceC13396055z
    public final void LJLJL() {
    }

    @Override // X.InterfaceC1012730cLs
    public final void b4() {
    }

    @Override // X.AbstractC1017770cU0, X.AbstractC1979207iN, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC1012730cLs
    public final void oa() {
    }

    @Override // X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // X.AbstractC1017750cTy, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onResume() throws JSONException {
        super.onResume();
    }

    @Override // X.AbstractC1017760cTz, X.AbstractC1017750cTy, X.AbstractC1017770cU0
    public final RecyclerView.ItemDecoration LLIFFJFJJ() {
        return new RecyclerView.ItemDecoration() { // from class: X.0BLq
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                if (view instanceof InterfaceC290920BLr) {
                    return;
                }
                if (((StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams()).getSpanIndex() % 2 == 0) {
                    rect.left = UnitUtils.dp2px(0.0d);
                    rect.right = UnitUtils.dp2px(1.5d);
                } else {
                    rect.left = UnitUtils.dp2px(1.5d);
                    rect.right = UnitUtils.dp2px(0.0d);
                }
            }
        };
    }

    @Override // X.AbstractC1970207gv
    public final Activity getActivity() {
        Activity activity = super.getActivity();
        if (activity == null) {
            return AppMonitor.INSTANCE.getCurrentActivity();
        }
        return activity;
    }

    @Override // X.InterfaceC1008690cFM
    public final boolean isRefreshing() {
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.j;
        if (feedSwipeRefreshLayout != null && feedSwipeRefreshLayout.isRefreshing()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1979207iN
    public final void onChangeNetwork() {
        C883750Yew c883750Yew;
        AbstractC1017700cTt abstractC1017700cTt = this.f;
        if (abstractC1017700cTt != null && abstractC1017700cTt.I && (c883750Yew = abstractC1017700cTt.G) != null) {
            c883750Yew.LIZIZ();
        }
    }

    @Override // X.AbstractC1017770cU0
    public final AbstractC1017700cTt LLI() {
        int i;
        AbstractC1017700cTt abstractC1017700cTt = this.f;
        if (abstractC1017700cTt != null) {
            return abstractC1017700cTt;
        }
        if (this.q == 7) {
            i = 1;
        } else {
            i = 0;
        }
        C1017690cTs c1017690cTs = new C1017690cTs(this, this.o, this.a, this, i, this.q);
        c1017690cTs.D = this.u;
        return c1017690cTs;
    }

    @Override // X.AbstractC1017750cTy
    public void LLIILZL() {
        super.LLIILZL();
        if (getActivity() instanceof FragmentActivity) {
            C1477805jh.LIZ((FragmentActivity) getActivity()).a.setValue(null);
        }
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onStart() {
        C1012570cLc c1012570cLc;
        NearbyDiamondView nearbyDiamondView;
        super.onStart();
        if (getUserVisibleHint() && !this.x && (c1012570cLc = this.A) != null && (nearbyDiamondView = c1012570cLc.a) != null) {
            nearbyDiamondView.LIZIZ();
        }
        this.x = false;
        this.y = false;
    }

    @Override // X.AbstractC1017750cTy, X.C0XH9
    public final void showLoadMoreLoading() {
        super.showLoadMoreLoading();
        C1289380jY5.LJIIJJI(C1006110cBC.LIZ ? 1 : 0, 4, "feed", "nearby");
        C1006110cBC.LIZ = false;
    }

    @Override // X.AbstractC1017750cTy
    public final boolean LLIIIZ() {
        try {
            C0B3H c0b3h = new C0B3H();
            c0b3h.LIZ = false;
            return ((C0B3H) LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("live_enable_open_topic", c0b3h)).LIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.pa.sta53", "enalivcha4", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.AbstractC1017750cTy
    public final Aweme LLIIJI() {
        List<T> list;
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.e.getLayoutManager();
        if (staggeredGridLayoutManager != null && (list = this.f.mItems) != 0 && !list.isEmpty()) {
            return this.f.LLLZLL(staggeredGridLayoutManager.findFirstVisibleItemPositions(new int[staggeredGridLayoutManager.getSpanCount()])[0]);
        }
        return null;
    }

    @Override // X.AbstractC1017750cTy
    public void handlePageResume() throws JSONException {
        NearbyDiamondView nearbyDiamondView;
        super.handlePageResume();
        if (!MainPageExperimentServiceImpl.LJI().LJFF()) {
            this.D = Boolean.FALSE;
        }
        if (this.D.booleanValue()) {
            this.D = Boolean.FALSE;
            return;
        }
        C1012570cLc c1012570cLc = this.A;
        if (c1012570cLc == null || (nearbyDiamondView = c1012570cLc.a) == null) {
            return;
        }
        nearbyDiamondView.LIZIZ();
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onDestroy() {
        ViewOnLayoutChangeListenerC1012680cLn viewOnLayoutChangeListenerC1012680cLn = this.f2797t;
        if (viewOnLayoutChangeListenerC1012680cLn != null) {
            C993940brZ c993940brZ = viewOnLayoutChangeListenerC1012680cLn.d;
            if (c993940brZ != null) {
                c993940brZ.unBindView();
                viewOnLayoutChangeListenerC1012680cLn.d.unBindModel();
            }
            AccountProxyService.get().removeLoginOrLogoutListener(viewOnLayoutChangeListenerC1012680cLn);
        }
        Disposable disposable = this.F;
        if (disposable != null && !disposable.isDisposed()) {
            this.F.dispose();
        }
        Disposable disposable2 = this.z;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.z.dispose();
        }
        super.onDestroy();
    }

    @Override // X.AbstractC1017750cTy, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onStop() {
        super.onStop();
        this.y = true;
        if (getActivity() instanceof FragmentActivity) {
            C1477805jh.LIZ((FragmentActivity) getActivity()).a.setValue(null);
        }
        ViewOnLayoutChangeListenerC1012680cLn viewOnLayoutChangeListenerC1012680cLn = this.f2797t;
        if (viewOnLayoutChangeListenerC1012680cLn != null) {
            viewOnLayoutChangeListenerC1012680cLn.LIZIZ(false);
        }
    }

    @Override // X.AbstractC1017750cTy, X.C0XH9
    public final void showLoading() {
        if (!isViewValid()) {
            return;
        }
        if (!this.v) {
            this.l.setRefreshing(false);
            this.d.setVisibility(0);
            this.d.showLoading();
        } else {
            this.l.setRefreshing(true);
        }
        C1289380jY5.LJIIJJI(C1006110cBC.LIZ ? 1 : 0, 1, "feed", "nearby");
        C1006110cBC.LIZ = false;
    }

    @Override // X.AbstractC1017750cTy, X.C0XH9
    public void showLoadEmpty() {
        C1289380jY5.LJI("feed", "nearby", null);
        C19353610gt.LIZIZ(this.o);
        View statusView = this.d.getStatusView(1);
        if (statusView instanceof C1000540c2D) {
            C1000540c2D c1000540c2D = (C1000540c2D) statusView;
            Lazy lazy = NearbyUtils.LIZ;
            c1000540c2D.b.setText(statusView.getContext().getString(R.string.__res_0x7f116178));
        }
        C1006620cC1.LJ(0);
        super.showLoadEmpty();
        TimonTransmit.android_view_View_post(this.d, new ARunnableS359S0100000_23(this, 5));
        this.f.clearData();
        this.f.LLLLLLLLLL();
    }

    @Override // X.AbstractC1017770cU0
    public final void LLFZ(RecyclerView.OnScrollListener onScrollListener) {
        ((ArrayList) this.C).add(onScrollListener);
    }

    @Subscribe
    public void onEvent(RoomStatusEvent roomStatusEvent) {
        if (roomStatusEvent.d) {
            LLILLJJLI(String.valueOf(roomStatusEvent.b));
        }
    }

    @Override // X.AbstractC1017750cTy, X.InterfaceC1023630cdS
    public final void onItemDeleted(int i) {
        if (this.f.x != null) {
            i++;
        }
        super.onItemDeleted(i);
    }

    public void i20(Exception exc) {
        C1012690cLo c1012690cLo;
        View view;
        CrashlyticsWrapper.log(exc.getMessage());
        ViewOnLayoutChangeListenerC1012680cLn viewOnLayoutChangeListenerC1012680cLn = this.f2797t;
        if (viewOnLayoutChangeListenerC1012680cLn != null && (c1012690cLo = viewOnLayoutChangeListenerC1012680cLn.a) != null && (view = c1012690cLo.LIZIZ) != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.AbstractC1017750cTy, X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        super.showLoadMoreError(exc);
        C1289380jY5.LIZIZ(C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), exc), "feed", "nearby", null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1017750cTy
    /* renamed from: LLILII */
    public final void LJFF(AbstractC874350YBq abstractC874350YBq) throws JSONException {
        super.LJFF(abstractC874350YBq);
        if (abstractC874350YBq != 0 && isViewValid() && isResumed() && (abstractC874350YBq instanceof InterfaceC1012830cM2)) {
            ((InterfaceC1012830cM2) abstractC874350YBq).m1((Aweme) abstractC874350YBq.a);
        }
    }

    public final void LLILLJJLI(String str) {
        AbstractC1017700cTt abstractC1017700cTt;
        if (!TextUtils.isEmpty(str) && (abstractC1017700cTt = this.f) != null) {
            for (T t2 : abstractC1017700cTt.mItems) {
                if (t2 != null && t2.isLive() && str.equals(t2.getAuthorUid())) {
                    LLIIIL(t2.getAid());
                    return;
                }
            }
        }
    }

    @Override // X.AbstractC1979207iN
    public void setUserVisibleHint(boolean z) {
        C883750Yew c883750Yew;
        if (z == getUserVisibleHint()) {
            return;
        }
        AbstractC1017700cTt abstractC1017700cTt = this.f;
        if (abstractC1017700cTt != null && (c883750Yew = abstractC1017700cTt.G) != null) {
            c883750Yew.LJ = z;
            if (z) {
                c883750Yew.LIZLLL();
            } else {
                c883750Yew.LIZJ();
            }
        }
        ViewOnLayoutChangeListenerC1012680cLn viewOnLayoutChangeListenerC1012680cLn = this.f2797t;
        if (viewOnLayoutChangeListenerC1012680cLn != null) {
            viewOnLayoutChangeListenerC1012680cLn.LIZIZ(z);
        }
        super.setUserVisibleHint(z);
    }

    @Override // X.InterfaceC13396055z
    public final void LJJIFFI(Aweme aweme) {
        int i;
        if (aweme != null) {
            LLIIIL(aweme.getAid());
        }
        Context context = getContext();
        Context context2 = getContext();
        if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            i = R.string.__res_0x7f112543;
        } else {
            i = R.string.__res_0x7f112544;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, context2.getString(i), 0));
        C2244551CmQ<C410320FwB, InterfaceC1012730cLs> c2244551CmQ = new C2244551CmQ<C410320FwB, InterfaceC1012730cLs>() { // from class: X.0cLp
            @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                T t2;
                K k = this.mView;
                if (k != 0 && (t2 = this.mModel) != 0) {
                    t2.getData();
                    ((InterfaceC1012730cLs) k).oa();
                }
            }

            @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                K k = this.mView;
                if (k != 0) {
                    ((InterfaceC1012730cLs) k).b4();
                }
            }
        };
        c2244551CmQ.bindModel(new C0G80<String>() { // from class: X.0FwB
            @Override // X.C0G80
            public final boolean checkParams(Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.length == 1) {
                    return true;
                }
                return false;
            }

            @Override // X.C0G80
            public final boolean sendRequest(Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (!super.sendRequest(params)) {
                    return false;
                }
                C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS396S0100000_9(params, 31), 0);
                return true;
            }
        });
        c2244551CmQ.LJJ(this);
        c2244551CmQ.sendRequest(aweme);
        this.H = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    @Override // X.AbstractC1017770cU0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIIII(int r4) {
        /*
            r3 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r3.e
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.getLayoutManager()
            android.view.View r0 = r0.findViewByPosition(r4)
            r2 = 0
            if (r0 != 0) goto L59
            int r1 = r4 + (-1)
            if (r1 < 0) goto L33
            androidx.recyclerview.widget.RecyclerView r0 = r3.e
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.getLayoutManager()
            android.view.View r0 = r0.findViewByPosition(r1)
            if (r0 == 0) goto L27
            androidx.recyclerview.widget.RecyclerView r1 = r3.e
            float r0 = r0.getY()
            int r0 = (int) r0
            r1.scrollBy(r2, r0)
        L27:
            androidx.recyclerview.widget.RecyclerView r0 = r3.e
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.getLayoutManager()
            android.view.View r0 = r0.findViewByPosition(r4)
            if (r0 != 0) goto L59
        L33:
            int r1 = r4 + 1
            if (r1 < 0) goto L63
            androidx.recyclerview.widget.RecyclerView r0 = r3.e
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.getLayoutManager()
            android.view.View r0 = r0.findViewByPosition(r1)
            if (r0 == 0) goto L4d
            androidx.recyclerview.widget.RecyclerView r1 = r3.e
            float r0 = r0.getY()
            int r0 = (int) r0
            r1.scrollBy(r2, r0)
        L4d:
            androidx.recyclerview.widget.RecyclerView r0 = r3.e
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.getLayoutManager()
            android.view.View r0 = r0.findViewByPosition(r4)
            if (r0 == 0) goto L63
        L59:
            androidx.recyclerview.widget.RecyclerView r1 = r3.e
            float r0 = r0.getY()
            int r0 = (int) r0
            r1.scrollBy(r2, r0)
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1012670cLm.LLIIII(int):void");
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (getContext() != null) {
            Context context = getContext();
            if (C930110aCc.LIZ == 0) {
                Display defaultDisplay = ((Activity) context).getWindowManager().getDefaultDisplay();
                DisplayMetrics displayMetrics = new DisplayMetrics();
                defaultDisplay.getRealMetrics(displayMetrics);
                C930110aCc.LIZ = displayMetrics.widthPixels;
            }
            if (UnitUtils.px2dp(C930110aCc.LIZ) != configuration.screenWidthDp) {
                this.B = true;
                Display defaultDisplay2 = ((Activity) getContext()).getWindowManager().getDefaultDisplay();
                DisplayMetrics displayMetrics2 = new DisplayMetrics();
                defaultDisplay2.getRealMetrics(displayMetrics2);
                C930110aCc.LIZ = displayMetrics2.widthPixels;
                this.f.notifyDataSetChanged();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a3  */
    @Override // X.InterfaceC1012740cLt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLL(boolean r23) {
        /*
            r22 = this;
            r3 = r22
            android.content.Context r0 = r3.getContext()
            boolean r0 = com.ss.android.ugc.aweme.utils.NetworkUtils.isNetworkAvailable(r0)
            if (r0 != 0) goto Ld
            return
        Ld:
            X.0brZ r0 = r3.E
            if (r0 != 0) goto L25
            X.0brZ r0 = new X.0brZ
            r0.<init>()
            r3.E = r0
            r0.LJJ(r3)
            X.0brZ r1 = r3.E
            X.0G1p r0 = new X.0G1p
            r0.<init>()
            r1.bindModel(r0)
        L25:
            X.0brZ r0 = r3.E
            boolean r0 = r0.isLoading()
            if (r0 != 0) goto L95
            java.lang.String r0 = X.C1006140cBF.LJIIJJI()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto La9
            java.lang.String r5 = X.C1006140cBF.LIZJ()
        L3b:
            android.os.Bundle r0 = r3.getArguments()
            r12 = 0
            if (r0 == 0) goto La7
            android.os.Bundle r1 = r3.getArguments()
            java.lang.String r0 = "com.ss.android.ugc.aweme.intent.extra.nearby_in_level_2_stage"
            boolean r1 = r1.getBoolean(r0, r12)
        L4c:
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r0 = X.C1006140cBF.LJIIIZ()
            r2 = 1
            if (r0 == 0) goto La5
            r6 = 1
        L54:
            r9 = 2
            if (r1 == 0) goto L66
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            com.ss.android.ugc.aweme.profile.model.HometownStruct r0 = r0.getHometownStruct()
            java.lang.String r5 = r0.city_code
            r6 = 2
        L66:
            java.lang.String r8 = ""
            if (r5 != 0) goto L6b
            r5 = r8
        L6b:
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r1 = X.C1006140cBF.LJIIIZ()
            if (r1 != 0) goto L96
            r7 = r8
        L72:
            if (r1 != 0) goto L9f
            r9 = 0
        L75:
            X.0brG r4 = new X.0brG
            r11 = 0
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r20 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_NEARBY
            java.lang.String r21 = ""
            r10 = r23
            r13 = r11
            r14 = r11
            r15 = r12
            r16 = r12
            r17 = r11
            r18 = r12
            r19 = r12
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            X.0brZ r1 = r3.E
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r0[r12] = r4
            r1.sendRequest(r0)
        L95:
            return
        L96:
            java.lang.String r7 = r1.getName()
            java.lang.String r0 = r1.roamCityCode
            if (r0 == 0) goto L72
            r8 = r0
        L9f:
            boolean r0 = r1.isL3
            if (r0 == 0) goto L75
            r9 = 3
            goto L75
        La5:
            r6 = 0
            goto L54
        La7:
            r1 = 0
            goto L4c
        La9:
            java.lang.String r5 = X.C1006140cBF.LJIIJJI()
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1012670cLm.LJLLL(boolean):void");
    }

    @Subscribe
    public void onEvent(FollowStatus followStatus) {
        boolean zBooleanValue = ((Boolean) LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("relation_lable_switch", Boolean.FALSE)).booleanValue();
        if (this.f != null && followStatus.getUserId() != null && zBooleanValue) {
            for (T t2 : this.f.mItems) {
                if (t2 != null && t2.isLive() && followStatus.getUserId().equals(t2.getAuthorUid())) {
                    if (t2.getAuthor() != null && t2.getFollowStatus() != followStatus.getFollowerStatus()) {
                        t2.getAuthor().setFollowStatus(followStatus.getFollowStatus());
                    }
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.e.findViewHolderForAdapterPosition(this.f.LJIJ(t2.getAid()));
                    if (viewHolderFindViewHolderForAdapterPosition instanceof C926510a6o) {
                        ((C926510a6o) viewHolderFindViewHolderForAdapterPosition).onFollowEvent(followStatus);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Subscribe
    public void onVideoEvent(C410460FwP c410460FwP) {
        List<T> list = this.f.mItems;
        int i = c410460FwP.LIZ;
        int i2 = 0;
        if (i != 1) {
            if (i == 2 && c410460FwP.LIZLLL != null) {
                while (i2 < list.size()) {
                    Aweme aweme = (Aweme) list.get(i2);
                    if (aweme.isPoiRegion() && aweme.getNearbyCardStruct().getCardType() == 2) {
                        aweme.getNearbyCardStruct().setCoverAvatarUrl(c410460FwP.LIZLLL);
                        aweme.getNearbyCardStruct().setCardContentText(c410460FwP.LJ);
                        break;
                    }
                    i2++;
                }
                i2 = -1;
            } else {
                i2 = -1;
            }
        } else {
            while (i2 < list.size()) {
                Aweme aweme2 = (Aweme) list.get(i2);
                if (aweme2.isPoiRegion() && aweme2.getNearbyCardStruct().getCardType() == 1) {
                    if (c410460FwP.LIZJ != null) {
                        aweme2.getNearbyCardStruct().setCoverAwemeId(Long.valueOf(c410460FwP.LIZJ));
                    }
                    aweme2.getNearbyCardStruct().setCoverUrl(c410460FwP.LIZIZ);
                    aweme2.getNearbyCardStruct().setCardContentText(c410460FwP.LJ);
                } else {
                    i2++;
                }
            }
            i2 = -1;
        }
        AbstractC1017700cTt abstractC1017700cTt = this.f;
        if (abstractC1017700cTt.x != null) {
            i2++;
        }
        if (i2 != -1) {
            abstractC1017700cTt.notifyItemChanged(i2);
        }
    }

    @Override // X.AbstractC1017750cTy, X.InterfaceC1023630cdS
    public final void onItemDeletedNew(int i, String str) {
        onItemDeleted(i);
    }

    public C1012670cLm(InterfaceC1477705jg interfaceC1477705jg, InterfaceC1017920cUF interfaceC1017920cUF) {
        super(interfaceC1477705jg, interfaceC1017920cUF);
        this.w = -1;
        this.C = new ArrayList();
        this.D = Boolean.FALSE;
        this.G = false;
        this.H = false;
        this.u = this;
    }

    @Override // X.AbstractC1017750cTy, X.C0XH9
    public void onLoadMoreResult(List<Aweme> list, boolean z) {
        C1289380jY5.LJI("feed", "nearby", null);
        if (NearbyJankOptAB.LIZLLL) {
            C1012790cLy.LIZIZ.LIZ = new C1012780cLx();
        }
        if (!isViewValid()) {
            return;
        }
        super.onLoadMoreResult(list, z);
    }

    public void LJJIJIIJIL(NearbyCities.CityBean cityBean, int i) {
        if (((getActivity() instanceof InterfaceC1006050cB6) && !((InterfaceC1006050cB6) getActivity()).LIZ()) || cityBean == null) {
            return;
        }
        if (C1006140cBF.LJIIIZ() == null) {
            if (C1006140cBF.LIZ() == null) {
                this.f2797t.getClass();
                EventBusWrapper.post(new C1006070cB8(cityBean));
                EventBusWrapper.post(new C995390btu(cityBean, true, NearbyPageType.TAB_NEARBY, false));
                return;
            } else {
                if (!SimpleLocationHelper.isLocationEnabled()) {
                    C1006140cBF.LJIJI(cityBean);
                }
                if (!TextUtils.equals(C1006140cBF.LIZJ(), cityBean.getCode()) && SimpleLocationHelper.isLocationEnabled()) {
                    return;
                }
            }
        }
        this.f2797t.getClass();
        EventBusWrapper.post(new C1006070cB8(cityBean));
    }

    public void nQ(NearbySettingResponse nearbySettingResponse, C993750brG c993750brG) {
        String imprId;
        if ((!(getActivity() instanceof InterfaceC1006050cB6) || ((InterfaceC1006050cB6) getActivity()).LIZ()) && nearbySettingResponse != null) {
            if (nearbySettingResponse.diamond != null) {
                StringBuilder sb = new StringBuilder();
                if (!nearbySettingResponse.diamond.isEmpty()) {
                    String str = nearbySettingResponse.diamond.get(0).title;
                    if (!TextUtils.isEmpty(str)) {
                        sb.append(" title: ");
                        sb.append(str);
                    }
                }
                LogPbBean logPbBean = nearbySettingResponse.logPb;
                if (logPbBean != null && !TextUtils.isEmpty(logPbBean.getImprId())) {
                    imprId = nearbySettingResponse.logPb.getImprId();
                } else {
                    imprId = "";
                }
                sb.append(" requestId: ");
                sb.append(imprId);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" NearbyDiamondCell ");
                sb2.append(sb.toString());
                CrashlyticsWrapper.logExcludePoorDevice(4, "Diamond", StringBuilderCache.release(sb2));
            }
            C1012570cLc c1012570cLc = this.A;
            if (c1012570cLc != null) {
                c1012570cLc.LLJJIJIL(nearbySettingResponse.diamond);
            }
        }
    }

    @Override // X.AbstractC1017750cTy, X.C0XH9
    public void onRefreshResult(List<Aweme> list, boolean z) {
        int size;
        if (Lists.isEmpty(list)) {
            size = 0;
        } else {
            size = list.size();
        }
        C1289380jY5.LJI("feed", "nearby", null);
        C19353610gt.LIZJ(this.o).LJII(size);
        this.w = -1;
        if (NearbyJankOptAB.LIZLLL) {
            C1012790cLy.LIZIZ.LIZ = new C1012780cLx();
        }
        super.onRefreshResult(list, z);
        this.e.getLayoutManager().scrollToPosition(0);
        this.e.scrollBy(0, 0);
        if (!this.v && !Lists.isEmpty(list)) {
            this.v = true;
        }
        C1006620cC1.LJ(list.size());
        final C883750Yew c883750Yew = this.f.G;
        if (c883750Yew != null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "StaggeredGridScrollStateManager_dispatchPlayTargetChangedEventInDelay");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0cLr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c883750Yew.LIZIZ();
                }
            }, 1000L);
        }
        C1012570cLc c1012570cLc = this.A;
        if (c1012570cLc != null) {
            c1012570cLc.c = 0;
            NearbyDiamondView nearbyDiamondView = c1012570cLc.a;
            if (nearbyDiamondView.g) {
                nearbyDiamondView.LIZJ();
            }
        }
    }

    @Override // X.AbstractC1017760cTz, X.AbstractC1017750cTy, X.AbstractC1017770cU0, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.e.addOnScrollListener(new ASListenerS14S0100000_23(this, 21));
        this.e.setHasFixedSize(true);
        this.f2797t = new ViewOnLayoutChangeListenerC1012680cLn(getContext());
        if (!(getActivity() instanceof InterfaceC1006050cB6) || ((InterfaceC1006050cB6) getActivity()).LIZ()) {
            this.f.LLLZ(this.f2797t);
        }
        DmtStatusView dmtStatusView = this.d;
        DmtStatusView.Builder builderNewBuilder = dmtStatusView.newBuilder();
        builderNewBuilder.setEmptyView(new C1000540c2D(getContext()));
        dmtStatusView.setBuilder(builderNewBuilder);
        if (!(getActivity() instanceof InterfaceC1006050cB6) || ((InterfaceC1006050cB6) getActivity()).LIZ()) {
            C1012570cLc c1012570cLc = new C1012570cLc((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lwo), (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ojv), this, this.e);
            this.A = c1012570cLc;
            LLFZ(c1012570cLc);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(this.e.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0cBA
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                PageLoadReporter.LJIJJLI(this.a.o).LIZLLL();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.e.getViewTreeObserver(), this);
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        });
        this.F = C982570bZE.LIZ.LIZ.hide().subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23(this, 80), new AConsumerS177S0000000_9(1));
        this.z = AppMonitor.INSTANCE.getAppEnterBackgroundOb().observeOn(Schedulers.io()).subscribe(new AConsumerS110S0100000_23(this, 81));
    }

    @Override // X.AbstractC1017760cTz, X.AbstractC1970207gv
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.D = Boolean.TRUE;
        return viewOnCreateView;
    }
}
