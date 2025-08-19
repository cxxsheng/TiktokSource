package X;

import Y.ACListenerS34S0200000_21;
import Y.AObjectS159S0100000_21;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sight.SightBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.DcmInfo;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Xpd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864900Xpd extends SearchBasePresenter {
    public FollowFeedCommentLayout i;
    public View j;
    public RecyclerView k;
    public final AObjectS159S0100000_21 l = new AObjectS159S0100000_21(this, 401);

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS159S0100000_21 f2461m = new AObjectS159S0100000_21(this, 397);
    public final AObjectS159S0100000_21 n = new AObjectS159S0100000_21(this, 400);
    public final AObjectS159S0100000_21 o = new AObjectS159S0100000_21(this, 399);
    public final AObjectS159S0100000_21 p = new AObjectS159S0100000_21(this, 398);
    public C1BGL q;

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C1BGL c1bgl = this.q;
        if (c1bgl != null) {
            c1bgl.LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(final SearchCardParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!C389501Wo.LIZ) {
            this.i = (FollowFeedCommentLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ocf);
            this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n_7);
            this.k = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.vqe);
        }
        View view = this.j;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS34S0200000_21(model, this, 48));
        }
        FollowFeedCommentLayout followFeedCommentLayout = this.i;
        if (followFeedCommentLayout != null) {
            followFeedCommentLayout.setFirstFrameTime(0L);
        }
        if (model.l) {
            TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.0Xpe
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c0(model);
                }
            });
        } else {
            c0(model);
        }
        C861140XjZ c861140XjZ = (C861140XjZ) getQContext().vmOfManager(C861140XjZ.class);
        if (c861140XjZ != null) {
            c861140XjZ.e.observe(getQContext().lifecycleOwner(), this.l);
            c861140XjZ.f.observe(getQContext().lifecycleOwner(), this.f2461m);
            c861140XjZ.g.observe(getQContext().lifecycleOwner(), this.n);
            c861140XjZ.h.observe(getQContext().lifecycleOwner(), this.o);
            c861140XjZ.i.observe(getQContext().lifecycleOwner(), this.p);
        }
    }

    public final void c0(final SearchCardParams searchCardParams) {
        float f;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        RecyclerView recyclerView;
        if (Intrinsics.areEqual(searchCardParams.getEventType(), "general_search") && (C433901fi.LIZ() == 1 || C433901fi.LIZ() == 2)) {
            return;
        }
        if (C1IQT.LIZIZ.getBoolean("search_mix_correct_tools", false) && (recyclerView = this.k) != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
        final FollowFeedCommentLayout followFeedCommentLayout = this.i;
        if (followFeedCommentLayout != null) {
            if (searchCardParams.F) {
                f = 0.0f;
            } else {
                f = 4.0f;
            }
            ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(getView().getContext(), f);
            }
            followFeedCommentLayout.setVisibility(0);
            followFeedCommentLayout.setPageType(searchCardParams.c);
            followFeedCommentLayout.setEventType(searchCardParams.getEventType());
            followFeedCommentLayout.LIZ(searchCardParams.f8617m, searchCardParams.n, searchCardParams.o, searchCardParams.a.LJIJJLI());
            InterfaceC864890Xpc interfaceC864890Xpc = searchCardParams.s;
            if (interfaceC864890Xpc != null) {
                interfaceC864890Xpc.LIZ(followFeedCommentLayout.getLayoutLikes());
            }
            List<Runnable> list = searchCardParams.h;
            if (list != null) {
                list.add(new Runnable() { // from class: X.0XlE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (C860170Xi0.LIZ) {
                            FollowFeedCommentLayout followFeedCommentLayout2 = followFeedCommentLayout;
                            followFeedCommentLayout2.measure(View.MeasureSpec.makeMeasureSpec(SearchPerformanceHelper.LIZ(followFeedCommentLayout2), 1073741824), 0);
                        } else {
                            followFeedCommentLayout.measure(View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenWidth(this.getView().getContext()), 1073741824), 0);
                        }
                    }
                });
            }
            C1BGL c1bglBuild = new SightBuilder().build(getView());
            c1bglBuild.LIZIZ(new InterfaceC2206261BGj() { // from class: X.0XmD
                @Override // X.InterfaceC2206261BGj
                public final void LIZ(boolean z) {
                    String cid;
                    DcmInfo dcmInfo;
                    Comment comment;
                    if (z) {
                        C864900Xpd c864900Xpd = this;
                        SearchCardParams searchCardParams2 = searchCardParams;
                        c864900Xpd.getClass();
                        ItemMobParam itemMobParamLIZJ = searchCardParams2.LIZJ();
                        if (itemMobParamLIZJ != null) {
                            SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(itemMobParamLIZJ);
                            List<Comment> list2 = searchCardParams2.n;
                            String authorUid = null;
                            if (list2 != null && (comment = (Comment) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                                cid = comment.getCid();
                            } else {
                                cid = null;
                            }
                            searchResultShowMobEvent.LJLLILLLL(cid);
                            searchResultShowMobEvent.LJLLJ("out_comment_area");
                            searchResultShowMobEvent.LJJIIJ("a1128.b9768.c58056.d91309");
                            Aweme aweme = c864900Xpd.getAweme();
                            if (aweme != null) {
                                dcmInfo = aweme.getDcmInfo();
                            } else {
                                dcmInfo = null;
                            }
                            searchResultShowMobEvent.LJJIJ(dcmInfo, false);
                            searchResultShowMobEvent.LJZ(SearchCardMobHelper.LIZLLL(c864900Xpd.getAweme()));
                            searchResultShowMobEvent.LJJLIIIJL(itemMobParamLIZJ.LJIILLIIL);
                            searchResultShowMobEvent.LJJLIIIJ(itemMobParamLIZJ.LJIILJJIL);
                            searchResultShowMobEvent.LJJLL(itemMobParamLIZJ.LJIIL);
                            searchResultShowMobEvent.LJJZ(itemMobParamLIZJ.LJFF);
                            searchResultShowMobEvent.LJLI(itemMobParamLIZJ.LJIL.invoke(c864900Xpd.getAweme()));
                            searchResultShowMobEvent.LJJIJIIJI(itemMobParamLIZJ.LJII);
                            searchResultShowMobEvent.LJJLIIJ(Integer.valueOf(itemMobParamLIZJ.LJIIZILJ));
                            Aweme aweme2 = c864900Xpd.getAweme();
                            if (aweme2 != null) {
                                authorUid = aweme2.getAuthorUid();
                            }
                            searchResultShowMobEvent.LJJIFFI(authorUid);
                            searchResultShowMobEvent.post();
                        }
                    }
                }
            });
            this.q = c1bglBuild;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, X.InterfaceC862420Xld
    public final void LLLFZ(View view, SearchCardParams searchCardParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.i = (FollowFeedCommentLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ocf);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_7);
        this.k = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vqe);
    }
}
