package X;

import Y.AContinuationS692S0100000_48;
import Y.ATListenerS647S0100000_42;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.friends.model.AtFriendsViewModel;
import com.ss.android.ugc.aweme.friends.model.SugMonitorBean;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.friends.model.SummonFriendSearchModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.AtFriendLogPbManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.1Clv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244241Clv extends FrameLayout implements C0U2R, InterfaceC2243921ClP {
    public final RecyclerView a;
    public final DmtStatusView b;
    public final DmtTextView c;
    public final AtFriendsViewModel d;
    public final C2244291Cm0 e;
    public final C2244291Cm0 f;
    public final Lazy g;
    public int h;
    public InterfaceC20847716bI i;
    public View.OnTouchListener j;

    public final InterfaceC20847716bI getCallback() {
        return this.i;
    }

    public final int getFrom() {
        return this.h;
    }

    public final View.OnTouchListener getListener() {
        return this.j;
    }

    @Override // X.C0U2R
    public final void LIZJ() {
        C2244291Cm0 c2244291Cm0 = this.f;
        c2244291Cm0.getClass();
        c2244291Cm0.C = String.valueOf(System.currentTimeMillis());
    }

    @Override // X.InterfaceC2243921ClP
    public final void LLIIIILZ() {
        if (this.f.getItemCount() == 0) {
            LJIIIIZZ(0);
        }
    }

    public final C2243911ClO getMSummonFriendSearchPresenter() {
        return (C2243911ClO) this.g.getValue();
    }

    @Override // X.C0U2R
    public final int LJ() {
        List<? extends SummonFriendItem> list = this.e.x;
        if (list != null) {
            return list.size();
        }
        return this.d.LJIIIZ();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.a, this.j);
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
    }

    @Override // X.C0U2R
    public final void LIZIZ() {
        C2244291Cm0 c2244291Cm0 = this.f;
        c2244291Cm0.getClass();
        c2244291Cm0.y = "";
        List<? extends SummonFriendItem> list = this.e.x;
        if (list != null && !list.isEmpty()) {
            LJIIIZ(-1);
            this.a.scrollToPosition(0);
        } else {
            LJIIIIZZ(0);
            LJFF(0, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.a, null);
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        ((LinkedHashMap) C2239541CeL.LIZ).clear();
        ((LinkedHashMap) C2032907r2.LIZ).clear();
        Lazy<AtFriendLogPbManager> lazy = AtFriendLogPbManager.LIZIZ;
        AtFriendLogPbManager atFriendLogPbManagerLIZ = C14SW.LIZ();
        ConcurrentHashMap<String, Map<String, String>> concurrentHashMap = atFriendLogPbManagerLIZ.LIZ;
        if (concurrentHashMap != null) {
            Iterator<Map.Entry<String, Map<String, String>>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().clear();
            }
        }
        atFriendLogPbManagerLIZ.LIZ.clear();
        C1221810hn6.LIZ(this.f.B);
    }

    public final void setCallback(InterfaceC20847716bI interfaceC20847716bI) {
        this.i = interfaceC20847716bI;
    }

    public final void setFrom(int i) {
        this.h = i;
    }

    @Override // X.C0U2R
    public final void LIZLLL(C0UCV c0ucv) {
        this.a.addOnScrollListener(c0ucv);
    }

    public final void setListener(View.OnTouchListener onTouchListener) {
        Intrinsics.checkNotNullParameter(onTouchListener, "<set-?>");
        this.j = onTouchListener;
    }

    @Override // X.C0U2R
    public void setMobParamsGetter(InterfaceC677750QbS interfaceC677750QbS) {
        this.e.D.LIZ = interfaceC677750QbS;
        this.f.D.LIZ = interfaceC677750QbS;
    }

    public final void LJIIIZ(int i) {
        if (!Intrinsics.areEqual(this.a.getAdapter(), this.e)) {
            this.a.setAdapter(this.e);
        }
        LJIIIIZZ(i);
    }

    @Override // X.InterfaceC2243921ClP
    public final void A4(String str) {
        if (!TextUtils.isEmpty(this.f.y) && Intrinsics.areEqual(this.f.y, str)) {
            if (this.f.getItemCount() <= 0) {
                LJI(true);
            } else {
                this.f.LLLLLLLZIL(this.a, true);
            }
        }
    }

    public final void LJIIJ(Integer num) {
        int iIntValue;
        if (!Intrinsics.areEqual(this.a.getAdapter(), this.f)) {
            this.a.setAdapter(this.f);
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else if (this.b.isLoading()) {
            iIntValue = 0;
        } else if (this.b.isShowingEmpty()) {
            iIntValue = 1;
        } else if (this.b.isShowingError()) {
            iIntValue = 2;
        } else {
            iIntValue = -1;
        }
        LJIIIIZZ(iIntValue);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSummonFriendClickEvent(C2244231Clu c2244231Clu) {
        if (c2244231Clu == null) {
            return;
        }
        if (Intrinsics.areEqual(this.a.getAdapter(), this.e)) {
            C2244291Cm0 c2244291Cm0 = this.e;
            c2244291Cm0.x = null;
            c2244291Cm0.notifyDataSetChanged();
        } else if (Intrinsics.areEqual(this.a.getAdapter(), this.f)) {
            C2244291Cm0 c2244291Cm02 = this.f;
            c2244291Cm02.w = null;
            c2244291Cm02.x = null;
            c2244291Cm02.notifyDataSetChanged();
        }
        InterfaceC20847716bI interfaceC20847716bI = this.i;
        if (interfaceC20847716bI != null) {
            interfaceC20847716bI.LJJJJ(c2244231Clu.LIZ);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ui.AtFriendView", "com_ss_android_ugc_aweme_friends_ui_AtFriendView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(final boolean z) {
        List<IMUser> listLIZIZ = this.d.LIZIZ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZIZ) {
            IMUser iMUser = (IMUser) obj;
            if (iMUser.getFollowStatus() == 1 || iMUser.getFollowStatus() == 2) {
                arrayList.add(obj);
            }
        }
        AtFriendsViewModel atFriendsViewModel = this.d;
        atFriendsViewModel.LJIIZILJ(atFriendsViewModel.LJIIJJI(), arrayList).continueWith(new Continuation() { // from class: X.1Clx
            @Override // bolts.Continuation
            public final Object then(Task task) {
                int i = 1;
                if (!task.isCancelled() && !task.isFaulted()) {
                    this.a.f.LLLLLLLLLL();
                    this.a.f.w = (List) task.getResult();
                    C2244291Cm0 c2244291Cm0 = this.a.f;
                    c2244291Cm0.x = null;
                    c2244291Cm0.notifyDataSetChanged();
                    C2244241Clv c2244241Clv = this.a;
                    if (c2244241Clv.f.getItemCount() == 0) {
                        if (z) {
                            i = 2;
                        }
                    } else {
                        i = -1;
                    }
                    c2244241Clv.LJIIJ(Integer.valueOf(i));
                    return null;
                }
                this.a.LJIIIIZZ(1);
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public final void LJII(SugMonitorBean sugMonitorBean) {
        if (sugMonitorBean == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("words_source", "mention_sug");
        eventMapBuilderNewBuilder.appendParam("search_position", "publish");
        eventMapBuilderNewBuilder.appendParam("impr_id", sugMonitorBean.getImprId());
        eventMapBuilderNewBuilder.appendParam("query_id", sugMonitorBean.getQueryId());
        eventMapBuilderNewBuilder.appendParam("raw_query", sugMonitorBean.getRawQuery());
        eventMapBuilderNewBuilder.appendParam("sug_session_id", sugMonitorBean.getSugSessionId());
        eventMapBuilderNewBuilder.appendParam("words_num", sugMonitorBean.getWordsNum());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.ui.AtFriendView", "com.ss.android.ugc.aweme.friends.ui.AtFriendView", "sendTrendingShowMob", "(Lcom/ss/android/ugc/aweme/friends/model/SugMonitorBean;)V", "0");
    }

    public final void LJIIIIZZ(int i) {
        this.b.setStatus(-1);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    this.a.setVisibility(0);
                    this.c.setVisibility(8);
                    this.b.setVisibility(8);
                    return;
                } else {
                    this.a.setVisibility(8);
                    this.c.setVisibility(0);
                    this.b.setVisibility(8);
                    this.c.setText(getContext().getString(R.string.__res_0x7f11b489));
                    return;
                }
            }
            this.a.setVisibility(8);
            this.c.setVisibility(0);
            this.b.setVisibility(8);
            this.c.setText(getContext().getString(R.string.__res_0x7f110699));
            return;
        }
        this.a.setVisibility(8);
        this.c.setVisibility(8);
        this.b.setVisibility(0);
        this.b.showLoading();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2244241Clv(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        AtFriendsViewModel atFriendsViewModel = new AtFriendsViewModel();
        atFriendsViewModel.LJIL();
        this.d = atFriendsViewModel;
        C2244291Cm0 c2244291Cm0 = new C2244291Cm0();
        c2244291Cm0.v = 1;
        this.e = c2244291Cm0;
        C2244291Cm0 c2244291Cm02 = new C2244291Cm0();
        c2244291Cm02.v = 1;
        this.f = c2244291Cm02;
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(184));
        View.inflate(context, R.layout.__res_0x7f0d4468, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rou);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y0f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hnw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        int i = this.h;
        c2244291Cm0.z = i;
        c2244291Cm02.z = i;
        c2244291Cm02.A = new InterfaceC2244221Clt() { // from class: X.1Cm3
            @Override // X.InterfaceC2244221Clt
            public final String getRequestId() {
                String str = this.LIZ.getMSummonFriendSearchPresenter().a;
                Intrinsics.checkNotNullExpressionValue(str, "getRequestId(...)");
                return str;
            }
        };
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(context));
        LJIIIZ(0);
        LJFF(0, true);
        c2244291Cm0.setShowFooter(true);
        c2244291Cm0.o = new InterfaceC1512505pI() { // from class: X.1Cm2
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                this.a.e.showLoadMoreLoading();
                this.a.LJFF(0, false);
            }
        };
        c2244291Cm02.setShowFooter(true);
        c2244291Cm02.o = new InterfaceC1512505pI() { // from class: X.1Clw
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                this.a.f.showLoadMoreLoading();
                this.a.getMSummonFriendSearchPresenter().sendRequest(Boolean.FALSE, this.a.d.LJIIJJI(), this.a.f.x);
            }
        };
        this.j = new ATListenerS647S0100000_42(this, 3);
    }

    @Override // X.C0U2R
    public final void LIZ(String str) {
        C1221810hn6.LIZ(this.f.B);
        if (str != null) {
            C2244291Cm0 c2244291Cm0 = this.f;
            c2244291Cm0.getClass();
            c2244291Cm0.y = str;
            if (!TextUtils.isEmpty(str)) {
                if (!getMSummonFriendSearchPresenter().isBindView()) {
                    getMSummonFriendSearchPresenter().LJJ(this);
                }
                LJIIIIZZ(0);
                if (this.f.x != null && (!r0.isEmpty())) {
                    this.f.x = CollectionsKt__CollectionsKt.emptyList();
                }
                if (this.f.w != null && (!r0.isEmpty())) {
                    this.f.w = CollectionsKt__CollectionsKt.emptyList();
                }
                this.f.notifyDataSetChanged();
                ((LinkedHashMap) C2032907r2.LIZ).clear();
                List<? extends SummonFriendItem> list = this.f.x;
                this.d.LJJIFFI(str);
                getMSummonFriendSearchPresenter().sendRequest(Boolean.TRUE, str, list);
            }
        }
    }

    public final void LJFF(final int i, final boolean z) {
        C2244291Cm0 c2244291Cm0 = this.f;
        c2244291Cm0.getClass();
        c2244291Cm0.y = "";
        this.d.LJIILJJIL(z).continueWith(new Continuation() { // from class: X.1Cly
            @Override // bolts.Continuation
            public final Object then(Task task) {
                AtFriendsViewModel.Companion.DefaultFriends defaultFriends;
                List<SummonFriendItem> listLIZ;
                int size;
                IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                int i2 = 1;
                if (!task.isCancelled() && !task.isFaulted() && iAccountUserServiceUserService.isLogin() && (defaultFriends = (AtFriendsViewModel.Companion.DefaultFriends) task.getResult()) != null && (listLIZ = defaultFriends.LIZ()) != null && !listLIZ.isEmpty()) {
                    if (TextUtils.isEmpty(this.f.y)) {
                        if (((AtFriendsViewModel.Companion.DefaultFriends) task.getResult()).LIZJ()) {
                            this.e.resetLoadMoreState();
                        } else {
                            this.e.LLLLLLLLLL();
                        }
                        C2244241Clv c2244241Clv = this;
                        c2244241Clv.e.x = c2244241Clv.d.LJI();
                        this.e.notifyDataSetChanged();
                        C2244241Clv c2244241Clv2 = this;
                        AtFriendsViewModel atFriendsViewModel = c2244241Clv2.d;
                        List<? extends SummonFriendItem> list = c2244241Clv2.e.x;
                        if (list != null) {
                            size = list.size();
                        } else {
                            size = 0;
                        }
                        atFriendsViewModel.LJJI(size);
                        if (z) {
                            this.a.scrollToPosition(0);
                        }
                        C2244241Clv c2244241Clv3 = this;
                        if (c2244241Clv3.e.getItemCount() != 0) {
                            i2 = -1;
                        }
                        c2244241Clv3.LJIIIZ(i2);
                        return null;
                    }
                    return null;
                }
                if (z) {
                    C2244241Clv c2244241Clv4 = this;
                    c2244241Clv4.d.LJIILIIL().continueWith(new AContinuationS692S0100000_48(c2244241Clv4, 1), Task.UI_THREAD_EXECUTOR);
                    return null;
                }
                if (((AtFriendsViewModel.Companion.DefaultFriends) task.getResult()).LIZJ()) {
                    int i3 = i;
                    if (i3 < 3) {
                        this.LJFF(i3 + 1, false);
                        return null;
                    }
                    C2244241Clv c2244241Clv5 = this;
                    c2244241Clv5.e.LLLLLLLZIL(c2244241Clv5.a, true);
                    return null;
                }
                this.e.LLLLLLLLLL();
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.InterfaceC2243921ClP
    public final void PO0(String str, String str2, List list) {
        SugMonitorBean sugMonitorBean;
        boolean zLJIIZILJ;
        SugMonitorBean sugMonitorBean2;
        SummonFriendItem summonFriendItem;
        SummonFriendList data;
        if (!TextUtils.isEmpty(this.f.y) && Intrinsics.areEqual(this.f.y, str)) {
            this.f.B = str2;
            SummonFriendSearchModel model = getMSummonFriendSearchPresenter().getModel();
            if (model != null && (data = model.getData()) != null) {
                sugMonitorBean = data.sugMonitorBean;
                if (sugMonitorBean != null) {
                    sugMonitorBean.setSugSessionId(this.f.C);
                }
            } else {
                sugMonitorBean = null;
            }
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    SugMonitorBean sugMonitorBean3 = ((SummonFriendItem) it.next()).sugMonitorBean;
                    if (sugMonitorBean3 != null) {
                        sugMonitorBean3.setSugSessionId(this.f.C);
                    }
                }
            }
            SummonFriendSearchModel model2 = getMSummonFriendSearchPresenter().getModel();
            if (model2 != null) {
                zLJIIZILJ = model2.LJIIZILJ();
            } else {
                zLJIIZILJ = false;
            }
            int i = 1;
            if (zLJIIZILJ && (list == null || list.isEmpty())) {
                LJII(sugMonitorBean);
                LJI(false);
                return;
            }
            SummonFriendList data2 = getMSummonFriendSearchPresenter().getModel().getData();
            if (data2 != null && data2.isHasMore()) {
                this.f.resetLoadMoreState();
            } else {
                this.f.LLLLLLLLLL();
            }
            if (list != null && (summonFriendItem = (SummonFriendItem) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
                sugMonitorBean2 = summonFriendItem.sugMonitorBean;
            } else {
                sugMonitorBean2 = null;
            }
            LJII(sugMonitorBean2);
            C2244291Cm0 c2244291Cm0 = this.f;
            c2244291Cm0.w = null;
            c2244291Cm0.x = list;
            c2244291Cm0.notifyDataSetChanged();
            if (this.f.getItemCount() != 0) {
                i = -1;
            }
            LJIIJ(Integer.valueOf(i));
        }
    }
}
