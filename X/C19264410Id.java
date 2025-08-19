package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsFragmentTab;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Id, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19264410Id extends AmeBaseFragment implements InterfaceC19264610If, InterfaceC1512505pI, C0XH9<Aweme>, InterfaceC19265010Ij {
    public final FlsFragmentTab c;
    public final AwemeListPanelParams d;
    public final InterfaceC830090Waa e;
    public final C10KT f;
    public String g;
    public String h;
    public String j;
    public String k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f3894m;
    public View n;
    public final CompositeDisposable o;
    public C148P p;
    public C414190G5u q;
    public C19272210Ld r;
    public RecyclerView s;

    /* renamed from: t, reason: collision with root package name */
    public DmtStatusView f3895t;
    public DmtStatusView.Builder u;
    public long v;
    public final C19264710Ig w;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feedliveshare/screen/fragment/FlsSearchVideoResultFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FlsSearchVideoResultFragment";
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Aweme> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
    }

    @Override // X.InterfaceC19265010Ij
    public final void dw() {
        RecyclerView recyclerView = this.s;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.o.dispose();
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        C19272210Ld c19272210Ld;
        if (isViewValid() && (c19272210Ld = this.r) != null) {
            c19272210Ld.showLoadMoreLoading();
        }
    }

    @Override // X.C0XH9
    public final void showLoading() {
        DmtStatusView dmtStatusView;
        if (isViewValid() && (dmtStatusView = this.f3895t) != null) {
            dmtStatusView.showLoading();
        }
    }

    @Override // X.InterfaceC19265010Ij
    public final void zw() {
        RecyclerView recyclerView = this.s;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        C19272210Ld c19272210Ld = this.r;
        if (c19272210Ld != null) {
            c19272210Ld.showLoadMoreLoading();
        }
        this.v = 0L;
        C148P c148p = this.p;
        if (c148p != null) {
            c148p.sendRequest(4);
        }
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        if (!isViewValid()) {
            return;
        }
        View view = this.l;
        if (view != null) {
            C2193408bp.LIZIZ(view);
        }
        DmtStatusView dmtStatusView = this.f3895t;
        if (dmtStatusView != null) {
            dmtStatusView.reset(true);
        }
    }

    public final void uV() {
        View view = this.l;
        if (view != null) {
            C2193408bp.LIZ(view);
        }
        View view2 = this.f3894m;
        if (view2 != null) {
            C2193408bp.LIZ(view2);
        }
        C19272210Ld c19272210Ld = this.r;
        if (c19272210Ld != null) {
            c19272210Ld.setData(null);
            c19272210Ld.C = true;
        }
        C414190G5u c414190G5u = this.q;
        if (c414190G5u != null) {
            String input = this.g;
            Intrinsics.checkNotNullParameter(input, "input");
            c414190G5u.e = input;
        }
        DmtStatusView dmtStatusView = this.f3895t;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
        this.v = System.currentTimeMillis();
        C148P c148p = this.p;
        if (c148p != null) {
            c148p.sendRequest(1);
        }
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        View view = this.f3894m;
        if (view != null) {
            C2193408bp.LIZIZ(view);
        }
        wV(0);
        C19272210Ld c19272210Ld = this.r;
        if (c19272210Ld != null) {
            c19272210Ld.resetLoadMoreState();
        }
        DmtStatusView dmtStatusView = this.f3895t;
        if (dmtStatusView != null) {
            dmtStatusView.reset(true);
        }
    }

    public final void vV(FlsFragmentTab flsFragmentTab) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String curUserId = AccountProxyService.userService().getCurUserId();
        C19273510Lq c19273510Lq = this.d.LJ;
        String str9 = null;
        if (c19273510Lq != null) {
            str = c19273510Lq.LIZJ;
        } else {
            str = null;
        }
        if (!TextUtils.equals(curUserId, str)) {
            str2 = "guest";
        } else {
            str2 = "anchor";
        }
        if (flsFragmentTab == FlsFragmentTab.SearchLive) {
            str3 = "live";
        } else {
            str3 = UGCMonitor.TYPE_VIDEO;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("function_type", "co_play_watch");
        C19273510Lq c19273510Lq2 = this.d.LJ;
        if (c19273510Lq2 != null) {
            str4 = c19273510Lq2.LIZJ;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", str4);
        C19273510Lq c19273510Lq3 = this.d.LJ;
        if (c19273510Lq3 != null) {
            str5 = c19273510Lq3.LIZLLL;
        } else {
            str5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", str5);
        C19273510Lq c19273510Lq4 = this.d.LJ;
        if (c19273510Lq4 != null) {
            str6 = c19273510Lq4.LJFF;
        } else {
            str6 = null;
        }
        eventMapBuilderNewBuilder.appendParam("privacy_status", str6);
        eventMapBuilderNewBuilder.appendParam("user_type", str2);
        eventMapBuilderNewBuilder.appendParam("search_keyword", this.g);
        eventMapBuilderNewBuilder.appendParam("search_method", this.h);
        eventMapBuilderNewBuilder.appendParam("tab_name", str3);
        if (Intrinsics.areEqual(str2, "guest")) {
            C19273510Lq c19273510Lq5 = this.d.LJ;
            if (c19273510Lq5 != null) {
                str7 = c19273510Lq5.LJI;
            } else {
                str7 = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", str7);
            C19273510Lq c19273510Lq6 = this.d.LJ;
            if (c19273510Lq6 != null) {
                str8 = c19273510Lq6.LJII;
            } else {
                str8 = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", str8);
            C19273510Lq c19273510Lq7 = this.d.LJ;
            if (c19273510Lq7 != null) {
                str9 = c19273510Lq7.LJIIIIZZ;
            }
            eventMapBuilderNewBuilder.appendParam("action_type", str9);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_search_session_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsSearchVideoResultFragment", "com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsSearchVideoResultFragment", "reportSearchPageShow", "(Lcom/ss/android/ugc/aweme/feedliveshare/screen/fragment/FlsFragmentTab;)V", "0");
    }

    public final void wV(int i) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        if (this.v <= 0) {
            return;
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        C19273510Lq c19273510Lq = this.d.LJ;
        String str8 = null;
        if (c19273510Lq != null) {
            str = c19273510Lq.LIZJ;
        } else {
            str = null;
        }
        if (!TextUtils.equals(curUserId, str)) {
            str2 = "guest";
        } else {
            str2 = "anchor";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.v;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("function_type", "co_play_watch");
        C19273510Lq c19273510Lq2 = this.d.LJ;
        if (c19273510Lq2 != null) {
            str3 = c19273510Lq2.LIZJ;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", str3);
        C19273510Lq c19273510Lq3 = this.d.LJ;
        if (c19273510Lq3 != null) {
            str4 = c19273510Lq3.LIZLLL;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", str4);
        C19273510Lq c19273510Lq4 = this.d.LJ;
        if (c19273510Lq4 != null) {
            str5 = c19273510Lq4.LJFF;
        } else {
            str5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("privacy_status", str5);
        eventMapBuilderNewBuilder.appendParam("user_type", str2);
        eventMapBuilderNewBuilder.appendParam("search_keyword", this.g);
        eventMapBuilderNewBuilder.appendParam("search_method", this.h);
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        eventMapBuilderNewBuilder.appendParam("is_success", i);
        if (Intrinsics.areEqual(str2, "guest")) {
            C19273510Lq c19273510Lq5 = this.d.LJ;
            if (c19273510Lq5 != null) {
                str6 = c19273510Lq5.LJI;
            } else {
                str6 = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", str6);
            C19273510Lq c19273510Lq6 = this.d.LJ;
            if (c19273510Lq6 != null) {
                str7 = c19273510Lq6.LJII;
            } else {
                str7 = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", str7);
            C19273510Lq c19273510Lq7 = this.d.LJ;
            if (c19273510Lq7 != null) {
                str8 = c19273510Lq7.LJIIIIZZ;
            }
            eventMapBuilderNewBuilder.appendParam("action_type", str8);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_search", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsSearchVideoResultFragment", "com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsSearchVideoResultFragment", "reportSearchResult", "(I)V", "0");
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) {
        RecyclerView recyclerView = this.s;
        if (recyclerView != null) {
            C2193408bp.LIZIZ(recyclerView);
        }
        C19272210Ld c19272210Ld = this.r;
        if (c19272210Ld != null) {
            c19272210Ld.setData(list);
        }
        C19272210Ld c19272210Ld2 = this.r;
        if (c19272210Ld2 != null) {
            c19272210Ld2.resetLoadMoreState();
        }
        C19272210Ld c19272210Ld3 = this.r;
        if (c19272210Ld3 != null) {
            if (z && !c19272210Ld3.C) {
                c19272210Ld3.C = z;
                c19272210Ld3.notifyDataSetChanged();
            } else {
                c19272210Ld3.C = z;
            }
        }
        C19272210Ld c19272210Ld4 = this.r;
        if (c19272210Ld4 != null) {
            c19272210Ld4.notifyDataSetChanged();
        }
        DmtStatusView dmtStatusView = this.f3895t;
        if (dmtStatusView != null) {
            dmtStatusView.reset(true);
        }
        RecyclerView recyclerView2 = this.s;
        if (recyclerView2 != null) {
            recyclerView2.smoothScrollToPosition(0);
        }
        wV(1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x006d, code lost:
    
        if (r5 != false) goto L47;
     */
    @Override // X.C0XH9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoadMoreResult(java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r4, boolean r5) {
        /*
            r3 = this;
            boolean r0 = r3.isViewValid()
            if (r0 != 0) goto L7
            return
        L7:
            X.10Ld r1 = r3.r
            r2 = 1
            if (r1 == 0) goto L6d
            r1.resetLoadMoreState()
            if (r5 == 0) goto L5d
            boolean r0 = r1.C
            if (r0 != 0) goto L5d
            r1.C = r5
            r1.notifyDataSetChanged()
        L1a:
            r1.LLLLZI(r4)
            int r0 = r1.getBasicItemCount()
            if (r0 != 0) goto L70
            if (r5 != 0) goto L70
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r3.f3895t
            if (r0 == 0) goto L70
            boolean r0 = r0.isLoading()
            if (r0 != r2) goto L70
            android.view.View r0 = r3.l
            if (r0 == 0) goto L36
            X.C2193408bp.LIZIZ(r0)
        L36:
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r3.f3895t
            if (r0 == 0) goto L3d
            r0.reset(r2)
        L3d:
            X.10Ld r1 = r3.r
            if (r1 == 0) goto L4e
            r0 = 0
            r1.o = r0
            r0 = 2131833105(0x7f113111, float:1.9299283E38)
            java.lang.String r0 = X.C817760Vvn.LJFF(r0)
            r1.LLLLLIL(r0)
        L4e:
            X.10Ld r0 = r3.r
            if (r0 == 0) goto L55
            r0.LLLLLLLLLL()
        L55:
            X.10Ld r0 = r3.r
            if (r0 == 0) goto L5c
            r0.setShowFooter(r2)
        L5c:
            return
        L5d:
            r1.C = r5
            goto L1a
        L60:
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r4)
            if (r0 != 0) goto L6d
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r3.f3895t
            if (r0 == 0) goto L6d
            r0.reset(r2)
        L6d:
            if (r5 == 0) goto L3d
            goto L7b
        L70:
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r4)
            if (r0 == 0) goto L60
            if (r5 == 0) goto L60
            r3.loadMore()
        L7b:
            X.10Ld r0 = r3.r
            if (r0 == 0) goto L5c
            r0.o = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19264410Id.onLoadMoreResult(java.util.List, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.s = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wpt);
        C19272210Ld c19272210Ld = new C19272210Ld(this.e, this.w);
        this.r = c19272210Ld;
        c19272210Ld.setShowFooter(true);
        c19272210Ld.o = this;
        RecyclerView recyclerView = this.s;
        if (recyclerView != null) {
            recyclerView.setOverScrollMode(2);
            recyclerView.addItemDecoration(new C359660Dwf((int) UIUtils.dip2Px(getContext(), 1.5f)));
            recyclerView.setLayoutManager(new WrapGridLayoutManager(getActivity(), 2, 0));
            recyclerView.setAdapter(this.r);
        }
        this.f3895t = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y0u);
        this.f3894m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y0z);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y00);
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2189));
        }
        this.q = new C414190G5u(this.c);
        C148P c148p = new C148P();
        this.p = c148p;
        c148p.LJJ(this);
        C148P c148p2 = this.p;
        if (c148p2 != null) {
            c148p2.unBindModel();
        }
        C148P c148p3 = this.p;
        if (c148p3 != null) {
            c148p3.bindModel(this.q);
        }
        Context context = getContext();
        if (context != null) {
            this.u = DmtStatusView.Builder.createDefaultBuilder(context);
            DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextSecondary));
            dmtTextView.setText(R.string.__res_0x7f11312b);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 2191));
            DmtStatusView.Builder builder = this.u;
            if (builder != null) {
                builder.setErrorView(dmtTextView);
            }
            DmtTextView dmtTextView2 = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextSecondary));
            dmtTextView2.setText(R.string.__res_0x7f11312b);
            DmtStatusView.Builder builder2 = this.u;
            if (builder2 != null) {
                builder2.setEmptyView(dmtTextView2);
            }
            DmtStatusView dmtStatusView = this.f3895t;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
            }
            DmtStatusView dmtStatusView2 = this.f3895t;
            if (dmtStatusView2 != null) {
                dmtStatusView2.setBuilder(this.u);
            }
        }
        An(this.j, this.k, false);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d11b5, viewGroup, false);
    }

    @Override // X.InterfaceC19264610If
    public final void An(String keyword, String source, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.s == null) {
            this.j = keyword;
            this.k = source;
            return;
        }
        C10LK.LJFF(getContext(), this.s);
        if (StringUtils.isEmpty(keyword)) {
            return;
        }
        AwemeListPanelParams param = this.d;
        Intrinsics.checkNotNullParameter(param, "param");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("function_type", "co_play_watch");
        eventMapBuilderNewBuilder.appendParam("room_id", param.LIZJ);
        C19273510Lq c19273510Lq = param.LJ;
        String str6 = null;
        if (c19273510Lq != null) {
            str = c19273510Lq.LIZJ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", str);
        C19273510Lq c19273510Lq2 = param.LJ;
        if (c19273510Lq2 != null) {
            str2 = c19273510Lq2.LJFF;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("privacy_status", str2);
        C19273510Lq c19273510Lq3 = param.LJ;
        if (c19273510Lq3 != null) {
            str3 = c19273510Lq3.LIZJ;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("user_type", C19273010Ll.LIZIZ(str3));
        C19273510Lq c19273510Lq4 = param.LJ;
        if (c19273510Lq4 != null) {
            str4 = c19273510Lq4.LIZJ;
        } else {
            str4 = null;
        }
        if (Intrinsics.areEqual(C19273010Ll.LIZIZ(str4), "guest")) {
            C19273510Lq c19273510Lq5 = param.LJ;
            if (c19273510Lq5 != null) {
                str5 = c19273510Lq5.LJI;
            } else {
                str5 = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", str5);
            C19273510Lq c19273510Lq6 = param.LJ;
            if (c19273510Lq6 != null) {
                str6 = c19273510Lq6.LJII;
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", str6);
            eventMapBuilderNewBuilder.appendParam("action_type", "click");
        }
        eventMapBuilderNewBuilder.appendParam("video_enter_from", "general_search");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_share_video_tab_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "mobSearchVideoTabShow", "(Lcom/ss/android/ugc/aweme/feedliveshare/api/model/AwemeListPanelParams;)V", "0");
        if (z) {
            this.g = "";
        }
        if (Intrinsics.areEqual(keyword, this.g)) {
            vV(this.c);
            return;
        }
        this.g = keyword;
        this.h = source;
        vV(this.c);
        uV();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.10Ig] */
    public C19264410Id(FlsFragmentTab tab, AwemeListPanelParams params, InterfaceC830090Waa searchListener, C10KT listener) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(searchListener, "searchListener");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = tab;
        this.d = params;
        this.e = searchListener;
        this.f = listener;
        this.g = "";
        this.h = "";
        this.j = "";
        this.k = "";
        this.o = new CompositeDisposable();
        this.w = new InterfaceC1276704sM() { // from class: X.10Ig
            @Override // X.InterfaceC1276704sM
            public final void LIZ(Aweme aweme) {
                C10KT c10kt = this.LIZ.f;
                C10LS c10ls = new C10LS();
                C19264410Id c19264410Id = this.LIZ;
                c10ls.LIZJ(AwemeListPanelParams.ShareFeedStreamType.SEARCH_LIST);
                c10ls.LIZIZ(aweme);
                c10ls.LJIIJJI = c19264410Id.d.LIZJ;
                c10ls.LJ = c19264410Id.q;
                Intrinsics.checkNotNullParameter(c19264410Id.g, "<set-?>");
                Intrinsics.checkNotNullParameter(c19264410Id.h, "<set-?>");
                c10kt.LIZIZ(c10ls);
                this.LIZ.e.dismissDialog();
            }
        };
    }
}
