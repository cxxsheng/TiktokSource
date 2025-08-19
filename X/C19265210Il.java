package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedVoipShareServiceImpl;
import com.ss.android.ugc.aweme.feedliveshare.screen.model.FlsMediaDetailListModel;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19265210Il extends AmeBaseFragment implements C0XH9<Aweme>, AnonymousClass0582, InterfaceC1512505pI {
    public final boolean c;
    public final MixStruct d;
    public final C19273510Lq e;
    public final C10KT f;
    public final InterfaceC1256904pA g;
    public View h;
    public DmtTextView j;
    public View k;
    public RecyclerView l;

    /* renamed from: m, reason: collision with root package name */
    public DmtStatusView f3897m;
    public DmtStatusView.Builder n;
    public C10K1 o;
    public C148O p;
    public FlsMediaDetailListModel q;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feedliveshare/screen/fragment/FlsMediaDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FlsMediaDetailFragment";
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Aweme> list, boolean z) {
    }

    @Override // X.AnonymousClass0582
    public final void onMediaItemClick(MixStruct mixStruct) {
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

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        DmtStatusView dmtStatusView;
        if (isViewValid() && (dmtStatusView = this.f3897m) != null) {
            dmtStatusView.showEmpty();
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        C10K1 c10k1;
        if (isViewValid() && (c10k1 = this.o) != null) {
            c10k1.showLoadMoreLoading();
        }
    }

    @Override // X.C0XH9
    public final void showLoading() {
        C10K1 c10k1;
        DmtStatusView dmtStatusView;
        if (isViewValid() && (c10k1 = this.o) != null && c10k1.getItemCount() == 0 && (dmtStatusView = this.f3897m) != null) {
            dmtStatusView.showLoading();
        }
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        FlsMediaDetailListModel flsMediaDetailListModel;
        C148O c148o;
        if (isViewValid() && (flsMediaDetailListModel = this.q) != null && flsMediaDetailListModel.isHasMore() && (c148o = this.p) != null) {
            c148o.sendRequest(4);
        }
    }

    public final boolean tryRefreshList() {
        boolean zIsLoading;
        DmtStatusView dmtStatusView;
        if (!isViewValid()) {
            return false;
        }
        C10K1 c10k1 = this.o;
        if (c10k1 != null && c10k1.getItemCount() == 0 && (dmtStatusView = this.f3897m) != null) {
            dmtStatusView.showLoading();
        }
        C148O c148o = this.p;
        if (c148o != null) {
            zIsLoading = c148o.isLoading();
        } else {
            zIsLoading = false;
        }
        C148O c148o2 = this.p;
        if (c148o2 != null) {
            c148o2.sendRequest(1);
        }
        return zIsLoading;
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        DmtStatusView dmtStatusView;
        if (isViewValid() && (dmtStatusView = this.f3897m) != null) {
            dmtStatusView.showError();
        }
    }

    @Override // X.AnonymousClass0582
    public final void onAwemeItemClick(Aweme aweme) {
        C10KT c10kt = this.f;
        C10LS c10ls = new C10LS();
        c10ls.LIZJ(AwemeListPanelParams.ShareFeedStreamType.MEDIA_LIST);
        c10ls.LIZIZ(aweme);
        c10ls.LJ = this.q;
        MixStruct mixStruct = this.d;
        c10ls.LJIIIIZZ = mixStruct.mixId;
        c10ls.LJIIJ = mixStruct;
        c10kt.LIZIZ(c10ls);
        this.g.onClickClose();
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) {
        DmtStatusView dmtStatusView = this.f3897m;
        if (dmtStatusView != null) {
            dmtStatusView.reset(true);
        }
        C10K1 c10k1 = this.o;
        if (c10k1 != null) {
            c10k1.resetLoadMoreState();
        }
        C10K1 c10k12 = this.o;
        if (c10k12 != null) {
            if (z && !c10k12.B) {
                c10k12.B = z;
                c10k12.notifyDataSetChanged();
            } else {
                c10k12.B = z;
            }
        }
        C10K1 c10k13 = this.o;
        if (c10k13 != null) {
            c10k13.setData(list);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0066, code lost:
    
        if (r5 != false) goto L44;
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
            X.10K1 r1 = r3.o
            r2 = 1
            if (r1 == 0) goto L66
            r1.resetLoadMoreState()
            if (r5 == 0) goto L56
            boolean r0 = r1.B
            if (r0 != 0) goto L56
            r1.B = r5
            r1.notifyDataSetChanged()
        L1a:
            r1.LLLLZI(r4)
            int r0 = r1.getBasicItemCount()
            if (r0 != 0) goto L69
            if (r5 != 0) goto L69
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r3.f3897m
            if (r0 == 0) goto L69
            boolean r0 = r0.isLoading()
            if (r0 != r2) goto L69
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r3.f3897m
            if (r0 == 0) goto L36
            r0.showEmpty()
        L36:
            X.10K1 r1 = r3.o
            if (r1 == 0) goto L47
            r0 = 0
            r1.o = r0
            r0 = 2131833105(0x7f113111, float:1.9299283E38)
            java.lang.String r0 = X.C817760Vvn.LJFF(r0)
            r1.LLLLLIL(r0)
        L47:
            X.10K1 r0 = r3.o
            if (r0 == 0) goto L4e
            r0.LLLLLLLLLL()
        L4e:
            X.10K1 r0 = r3.o
            if (r0 == 0) goto L55
            r0.setShowFooter(r2)
        L55:
            return
        L56:
            r1.B = r5
            goto L1a
        L59:
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r4)
            if (r0 != 0) goto L66
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r3.f3897m
            if (r0 == 0) goto L66
            r0.reset(r2)
        L66:
            if (r5 == 0) goto L36
            goto L74
        L69:
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r4)
            if (r0 == 0) goto L59
            if (r5 == 0) goto L59
            r3.loadMore()
        L74:
            X.10K1 r0 = r3.o
            if (r0 == 0) goto L55
            r0.o = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19265210Il.onLoadMoreResult(java.util.List, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C19273510Lq c19273510Lq = this.e;
        String str8 = null;
        if (c19273510Lq != null) {
            str = c19273510Lq.LIZLLL;
        } else {
            str = null;
        }
        String str9 = this.d.mixId;
        FeedVoipShareServiceImpl feedVoipShareServiceImpl = FeedVoipShareServiceImpl.LIZ;
        if (!FeedVoipShareServiceImpl.LJIJJLI() && !FeedVoipShareServiceImpl.LJIL()) {
            str2 = "co_play_game";
        } else {
            str2 = "co_play_watch";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("function_type", str2);
        eventMapBuilderNewBuilder.appendParam("room_id", str);
        if (c19273510Lq != null) {
            str3 = c19273510Lq.LIZJ;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", str3);
        if (c19273510Lq != null) {
            str4 = c19273510Lq.LJFF;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("privacy_status", str4);
        if (c19273510Lq != null) {
            str5 = c19273510Lq.LIZJ;
        } else {
            str5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("user_type", C19273010Ll.LIZIZ(str5));
        if (c19273510Lq != null) {
            str6 = c19273510Lq.LIZJ;
        } else {
            str6 = null;
        }
        if (Intrinsics.areEqual(C19273010Ll.LIZIZ(str6), "guest")) {
            if (c19273510Lq != null) {
                str7 = c19273510Lq.LJI;
            } else {
                str7 = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", str7);
            if (c19273510Lq != null) {
                str8 = c19273510Lq.LJII;
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", str8);
            eventMapBuilderNewBuilder.appendParam("action_type", "click");
        }
        eventMapBuilderNewBuilder.appendParam("video_enter_from", "compilation_detail");
        eventMapBuilderNewBuilder.appendParam("compilation_id", str9);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_share_video_tab_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "mobShareVideoCompilationTabShow", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feedliveshare/api/model/FlsReportParam;)V", "0");
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
        this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close);
        this.l = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        this.f3897m = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        DmtTextView dmtTextView = this.j;
        if (dmtTextView != null) {
            dmtTextView.setText(this.d.mixName);
        }
        if (this.c) {
            View view2 = this.h;
            if (view2 != null) {
                C2193408bp.LIZIZ(view2);
            }
        } else {
            View view3 = this.h;
            if (view3 != null) {
                C2193408bp.LIZ(view3);
            }
        }
        View view4 = this.k;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS40S0100000_2(this, 2194));
        }
        View view5 = this.h;
        if (view5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS40S0100000_2(this, 2195));
        }
        Context context = getContext();
        if (context != null) {
            this.n = DmtStatusView.Builder.createDefaultBuilder(context);
            DmtTextView dmtTextView2 = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextSecondary));
            dmtTextView2.setText(R.string.__res_0x7f11312b);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS40S0100000_2(this, 2193));
            DmtStatusView.Builder builder = this.n;
            if (builder != null) {
                builder.setErrorView(dmtTextView2);
            }
            DmtTextView dmtTextView3 = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
            dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextSecondary));
            dmtTextView3.setText(R.string.__res_0x7f11312b);
            DmtStatusView.Builder builder2 = this.n;
            if (builder2 != null) {
                builder2.setEmptyView(dmtTextView3);
            }
            DmtStatusView dmtStatusView = this.f3897m;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
            }
            DmtStatusView dmtStatusView2 = this.f3897m;
            if (dmtStatusView2 != null) {
                dmtStatusView2.setBuilder(this.n);
            }
        }
        C10K1 c10k1 = new C10K1();
        this.o = c10k1;
        c10k1.D = this;
        c10k1.o = this;
        RecyclerView recyclerView = this.l;
        if (recyclerView != null) {
            recyclerView.setOverScrollMode(2);
            recyclerView.setLayoutManager(new WrapGridLayoutManager(getActivity(), 1, 0));
            recyclerView.setAdapter(this.o);
        }
        String str10 = this.d.mixId;
        if (str10 == null) {
            str10 = "";
        }
        this.q = new FlsMediaDetailListModel(str10);
        C148O c148o = new C148O();
        this.p = c148o;
        c148o.LJJ(this);
        C148O c148o2 = this.p;
        if (c148o2 != null) {
            c148o2.unBindModel();
        }
        C148O c148o3 = this.p;
        if (c148o3 != null) {
            c148o3.bindModel(this.q);
        }
        tryRefreshList();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d11b6, (ViewGroup) null);
    }

    public C19265210Il(boolean z, MixStruct mixStruct, C19273510Lq c19273510Lq, C10KT listener, InterfaceC1256904pA operateListener) {
        Intrinsics.checkNotNullParameter(mixStruct, "mixStruct");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(operateListener, "operateListener");
        this.c = z;
        this.d = mixStruct;
        this.e = c19273510Lq;
        this.f = listener;
        this.g = operateListener;
    }
}
