package X;

import Y.ARunnableS158S0200000_24;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.comment.AdCommentViewServiceImpl;
import com.ss.android.ugc.aweme.ad.comment.service.IAdCommentViewService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.experiment.CommentSearchAtClickFixSettings;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.feed.PAGE;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.views.MentionTextView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0YVK, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YVK extends C0YV5 {
    public final C0YVH F = new InterfaceC1069260dp3() { // from class: X.0YVH
        @Override // X.InterfaceC1069260dp3
        public final /* synthetic */ void LIZ(Comment comment) {
        }

        @Override // X.InterfaceC1069260dp3
        public final /* synthetic */ void LIZIZ(Comment comment) {
        }

        @Override // X.InterfaceC1069260dp3
        public final /* synthetic */ void onItemClick() {
        }

        @Override // X.InterfaceC1069260dp3
        public final void LIZJ(C1069200dox itemView) {
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            C0YVK c0yvk = this.LIZ;
            FollowFeedCommentLayout.a aVar = c0yvk.A;
            if (aVar != null) {
                aVar.LJJIIJ(itemView, c0yvk.y, false, "search_ad_comment", null);
            }
        }
    };
    public final C644350P9a G;
    public long H;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0YVH] */
    public C0YVK() {
        InterfaceC1039680d3L interfaceC1039680d3L = new InterfaceC1039680d3L() { // from class: X.0YVA
            @Override // X.InterfaceC1039680d3L
            public final boolean LJIJI(User user, Comment comment, boolean z, String str) {
                return true;
            }

            @Override // X.InterfaceC1039680d3L
            public final boolean LJIIJJI(User user, Comment comment, Map map) {
                C0YVK c0yvk = this.a;
                if (user == null) {
                    c0yvk.getClass();
                    return false;
                }
                FollowFeedCommentLayout.a aVar = c0yvk.A;
                if (aVar == null) {
                    return false;
                }
                aVar.LJJIJIIJI(c0yvk.y, user, comment, map);
                return true;
            }
        };
        InterfaceC1039690d3M interfaceC1039690d3M = new InterfaceC1039690d3M() { // from class: X.0YV9
            @Override // X.InterfaceC1039690d3M
            public final void LJJI(Comment comment, CommentMobParameters commentMobParameters) {
                C0YVK c0yvk = this.a;
                FollowFeedCommentLayout.a aVar = c0yvk.A;
                if (aVar != null) {
                    Aweme aweme = c0yvk.y;
                    List<User> list = c0yvk.z;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("aweme_first_frame_time", Long.valueOf(c0yvk.H));
                    linkedHashMap.put("comment_mob_by_out", commentMobParameters);
                    aVar.LIZLLL(aweme, list, comment, "click_comment", linkedHashMap);
                }
            }

            @Override // X.InterfaceC1039690d3M
            public final void LJJIFFI(Comment comment, CommentMobParameters commentMobParameters, View view) {
                C0YVK c0yvk = this.a;
                FollowFeedCommentLayout.a aVar = c0yvk.A;
                if (aVar != null) {
                    Aweme aweme = c0yvk.y;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("aweme_first_frame_time", Long.valueOf(c0yvk.H));
                    linkedHashMap.put("comment_mob_by_out", commentMobParameters);
                    aVar.LJJIJL(aweme, comment, "click_comment", linkedHashMap, view);
                }
            }
        };
        InterfaceC1038170d0u interfaceC1038170d0u = new InterfaceC1038170d0u() { // from class: X.0YVI
            @Override // X.InterfaceC1038170d0u
            public final void LJIL(C1040310d4M c1040310d4M) {
            }

            @Override // X.InterfaceC1038170d0u
            public final void LIZLLL(Comment comment, int i, C1040310d4M c1040310d4M) {
                C0YVK c0yvk = this.a;
                FollowFeedCommentLayout.a aVar = c0yvk.A;
                if (aVar != null) {
                    aVar.LJJIIJZLJL(c0yvk.y, comment, i);
                }
            }
        };
        C0YVC c0yvc = new C0YVC() { // from class: X.0YVB
            @Override // X.C0YVC
            public final void LJIIJ(String str, String str2) {
                FollowFeedCommentLayout.a aVar = this.a.A;
                if (aVar != null) {
                    aVar.LJJJJI(str, str2);
                }
            }
        };
        C0YVG c0yvg = new C0YVG() { // from class: X.0YVF
            @Override // X.C0YVG
            public final void LJIILJJIL(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                C0YVK c0yvk = this.a;
                FollowFeedCommentLayout.a aVar = c0yvk.A;
                if (aVar != null) {
                    aVar.LJJIIJ(itemView, c0yvk.y, false, "search_ad_comment", null);
                }
            }
        };
        if (((Boolean) CommentSearchAtClickFixSettings.LIZ.getValue()).booleanValue()) {
            this.G = new C644350P9a(CollectionsKt__CollectionsKt.mutableListOf(interfaceC1039680d3L, interfaceC1039690d3M, interfaceC1038170d0u, c0yvc, c0yvg, new InterfaceC873830Y9q() { // from class: X.0d5j
                @Override // X.InterfaceC873830Y9q
                public final void LJI(View itemView, Aweme aweme, TextExtraStruct textExtraStruct) {
                    String userId;
                    String secUid;
                    Intrinsics.checkNotNullParameter(itemView, "itemView");
                    AppMonitor appMonitor = AppMonitor.INSTANCE;
                    if (appMonitor.getCurrentActivity() != null) {
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(appMonitor.getCurrentActivity(), "aweme://user/profile/");
                        String aid = null;
                        if (textExtraStruct != null) {
                            userId = textExtraStruct.getUserId();
                        } else {
                            userId = null;
                        }
                        smartRouteBuildRoute.withParam("uid", userId);
                        if (textExtraStruct != null) {
                            secUid = textExtraStruct.getSecUid();
                        } else {
                            secUid = null;
                        }
                        smartRouteBuildRoute.withParam("sec_uid", secUid);
                        smartRouteBuildRoute.withParam("enter_from", UGCMonitor.EVENT_COMMENT);
                        if (aweme != null) {
                            aid = aweme.getAid();
                        }
                        smartRouteBuildRoute.withParam("source_aid", aid);
                        smartRouteBuildRoute.open();
                    }
                    Feed0VVManagerUtils.LIZLLL(PAGE.PROFILE);
                }
            }));
        } else {
            this.G = new C644350P9a(CollectionsKt__CollectionsKt.mutableListOf(interfaceC1039680d3L, interfaceC1039690d3M, interfaceC1038170d0u, c0yvc, c0yvg));
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        List<T> list = this.mItems;
        if (list != 0) {
            if (list.get(i) instanceof CommentStruct) {
                return 10;
            }
            return 1;
        }
        return super.getBasicItemViewType(i);
    }

    @Override // X.C0YV8
    public final RecyclerView.ViewHolder LJLJI(ViewGroup parent, boolean z) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        CommentService.LIZ.getClass();
        ViewOnClickListenerC1042180d7N viewOnClickListenerC1042180d7NLLILLL = CommentServiceImpl.LLLL().LLILLL(parent, this.C, this.G);
        Intrinsics.checkNotNull(viewOnClickListenerC1042180d7NLLILLL, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
        return viewOnClickListenerC1042180d7NLLILLL;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        RecyclerView.ViewHolder viewHolderPoll;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 10) {
            C0YVN c0yvn = new C0YVN();
            c0yvn.LJ = 1;
            c0yvn.LIZLLL = this.C;
            c0yvn.LJIIIIZZ = this.F;
            IAdCommentViewService iAdCommentViewServiceLJI = AdCommentViewServiceImpl.LJI();
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return iAdCommentViewServiceLJI.LIZJ(context, c0yvn);
        }
        if (this.B) {
            return new C0YVL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1192, parent, false), this.G);
        }
        if (this.D == 9 && (viewHolderPoll = this.x.LIZIZ.poll()) != null) {
            return viewHolderPoll;
        }
        return LJLJI(parent, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String authorUid;
        String aid;
        Aweme aweme = this.y;
        String str = "";
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        Aweme aweme2 = this.y;
        if (aweme2 != null && (aid = aweme2.getAid()) != null) {
            str = aid;
        }
        boolean z = true;
        if (viewHolder instanceof AbstractC1041720d6d) {
            C0YVN c0yvn = new C0YVN();
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commercialize.model.CommentStruct");
            c0yvn.LIZIZ = (CommentStruct) obj;
            c0yvn.LIZJ = new Rect(-1, -1, -1, -1);
            c0yvn.LJIIIIZZ = this.F;
            c0yvn.LIZLLL = this.C;
            c0yvn.LJ = 1;
            Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commercialize_ad_api.view.IAdViewHolder<com.ss.android.ugc.aweme.ad.comment.CommentAdViewHolderParams>");
            ((AbstractC1041720d6d) viewHolder).h2(AppContextManager.INSTANCE.getApplicationContext(), c0yvn);
            return;
        }
        if (viewHolder instanceof C0YVL) {
            C0YVL c0yvl = (C0YVL) viewHolder;
            c0yvl.c = this.C;
            c0yvl.d = this.D;
            c0yvl.f = authorUid;
            c0yvl.e = str;
            Comment comment = (Comment) this.mItems.get(i);
            if (comment == null) {
                return;
            }
            c0yvl.a = comment;
            MentionTextView mentionTextView = c0yvl.b;
            if (mentionTextView == null) {
                return;
            }
            TimonTransmit.android_view_View_post(mentionTextView, new ARunnableS158S0200000_24(c0yvl, comment, 1));
            if (c0yvl.d != 9) {
                return;
            }
            c0yvl.b.setLineSpacing(UIUtils.dip2Px(c0yvl.itemView.getContext(), 1.2f), 1.0f);
            return;
        }
        if (!(viewHolder instanceof C0YVM)) {
            return;
        }
        InterfaceC1041550d6M interfaceC1041550d6M = (InterfaceC1041550d6M) viewHolder;
        String str2 = this.C;
        Intrinsics.checkNotNull(str2);
        interfaceC1041550d6M.d1(str2);
        interfaceC1041550d6M.setPageType(this.D);
        interfaceC1041550d6M.setAuthorId(authorUid);
        interfaceC1041550d6M.setAwemeId(str);
        C0YVM c0yvm = (C0YVM) viewHolder;
        c0yvm.A1(this.E);
        FollowFeedCommentLayout.a aVar = this.A;
        if (aVar != null) {
            aVar.LJIILJJIL();
        }
        c0yvm.E1(null);
        Aweme aweme3 = this.y;
        if (aweme3 != null && aweme3.isAwemeFromXiGua() && !ISearchService.Companion.LIZ(ISearchService.LIZ).LLJJL()) {
            z = false;
        }
        c0yvm.C1(z);
        interfaceC1041550d6M.setAweme(this.y);
        interfaceC1041550d6M.D0(new CommentItemViewState((Comment) this.mItems.get(i)));
    }
}
