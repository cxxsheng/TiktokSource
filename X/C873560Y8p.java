package X;

import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayFinishMobEvent;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayMobEvent;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayTimeMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Y8p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873560Y8p extends SearchMultiVideoItemViewHolder {
    public static final /* synthetic */ int y = 0;
    public final View k;
    public final C873610Y8u l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC549410LZw f2545m;
    public C0JY2 n;
    public final SearchVideoView o;
    public final SmartImageView p;
    public final View q;
    public final View r;
    public final View s;

    /* renamed from: t, reason: collision with root package name */
    public final DmtTextView f2546t;
    public final DmtTextView u;
    public Aweme v;
    public final ChoreographerFrameCallbackC873590Y8s w;
    public final ViewOnAttachStateChangeListenerC873580Y8r x;

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder
    public final ImageView j2() {
        return this.p;
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder
    public final SearchVideoView l2() {
        return this.o;
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder, X.InterfaceC872110Y3a
    public final void LJIIIZ() {
        C873610Y8u c873610Y8u;
        setIsRecyclable(true);
        C873610Y8u c873610Y8u2 = this.l;
        if (c873610Y8u2 != null && c873610Y8u2.LIZ(this.v) && (c873610Y8u = this.l) != null) {
            c873610Y8u.LIZIZ(null, null, null, null);
        }
        q2();
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder, X.InterfaceC872110Y3a
    public final void LJJLI() {
        InterfaceC872040Y2t core;
        SearchVideoDataProvider dataProvider;
        p pVarLIZJ;
        IPlayerManager iPlayerManager;
        C873610Y8u c873610Y8u = this.l;
        if (c873610Y8u != null && c873610Y8u.LIZ(this.v) && (core = this.o.getCore()) != null && (dataProvider = core.getDataProvider()) != null && (pVarLIZJ = dataProvider.LIZJ()) != null && (iPlayerManager = pVarLIZJ.LJI) != null) {
            iPlayerManager.LJLJJI();
        }
        LJIIIZ();
    }

    public final void q2() {
        C873610Y8u c873610Y8u = this.l;
        if (c873610Y8u != null && c873610Y8u.LIZ(this.v)) {
            this.w.LIZ();
            this.u.setVisibility(8);
            return;
        }
        ChoreographerFrameCallbackC873590Y8s choreographerFrameCallbackC873590Y8s = this.w;
        if (choreographerFrameCallbackC873590Y8s.e <= 0) {
            choreographerFrameCallbackC873590Y8s.e = System.currentTimeMillis();
            choreographerFrameCallbackC873590Y8s.a.postFrameCallback(choreographerFrameCallbackC873590Y8s);
        }
        if (!C873630Y8w.LIZIZ) {
            return;
        }
        this.u.setVisibility(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
    
        if (com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper.LIZIZ(r0) != false) goto L8;
     */
    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder, X.InterfaceC872110Y3a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLJLLL(long r5) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r4.v
            if (r2 == 0) goto L24
            boolean r0 = r2.getSearchRecalled()
            if (r0 != 0) goto L19
            com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper r1 = com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper.LIZ
            java.lang.String r0 = r2.getAid()
            r1.getClass()
            boolean r0 = com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper.LIZIZ(r0)
            if (r0 == 0) goto L24
        L19:
            r4.LJIIIZ()
            r0 = 1
            r2.setSearchRecalled(r0)
            r4.o2()
            return
        L24:
            r0 = 0
            r4.setIsRecyclable(r0)
            X.0Y8u r3 = r4.l
            if (r3 == 0) goto L49
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r4.v
            com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView r0 = r4.o
            X.0Y2t r0 = r0.getCore()
            if (r0 == 0) goto L57
            com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider r0 = r0.getDataProvider()
            if (r0 == 0) goto L57
            X.0Y3a r1 = r0.o
        L3e:
            int r0 = r4.getAdapterPosition()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.LIZIZ(r2, r1, r0, r4)
        L49:
            X.0JY2 r0 = r4.n
            if (r0 == 0) goto L50
            r0.pauseMusic()
        L50:
            r4.q2()
            super.LJLJLLL(r5)
            return
        L57:
            r1 = 0
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C873560Y8p.LJLJLLL(long):void");
    }

    public final void p2(String str) {
        ItemMobParam itemMobParam;
        String str2;
        String aid;
        SearchVideoDataProvider searchVideoDataProviderT0 = T0();
        if (searchVideoDataProviderT0 == null || (itemMobParam = searchVideoDataProviderT0.x) == null) {
            ItemMobParam.LJLIL.getClass();
            itemMobParam = new ItemMobParam();
        }
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(itemMobParam);
        searchResultClickMobEventLIZIZ.LJZ("music_with_video");
        SearchVideoDataProvider searchVideoDataProviderT02 = T0();
        if (searchVideoDataProviderT02 != null) {
            str2 = searchVideoDataProviderT02.y;
        } else {
            str2 = null;
        }
        searchResultClickMobEventLIZIZ.LJLI(str2);
        searchResultClickMobEventLIZIZ.LJJI("direction", "horizontal");
        Intrinsics.checkNotNull(searchResultClickMobEventLIZIZ, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
        searchResultClickMobEventLIZIZ.LJJI("aladdin_button_type", str);
        searchResultClickMobEventLIZIZ.LJLLJ(UGCMonitor.TYPE_VIDEO);
        searchResultClickMobEventLIZIZ.LJLJL(Integer.valueOf(getAdapterPosition()));
        Aweme aweme = this.v;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        searchResultClickMobEventLIZIZ.LJLLILLLL(aid);
        searchResultClickMobEventLIZIZ.post();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C873560Y8p(View itemView, InterfaceC872300Y3t mContainerStatusProvider, a0 scrollManager, C0Y11 mPlayVideoObserver, View parent, C873610Y8u c873610Y8u) {
        SearchVideoDataProvider dataProvider;
        final SearchVideoDataProvider dataProvider2;
        super(itemView, mContainerStatusProvider, scrollManager, mPlayVideoObserver);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mContainerStatusProvider, "mContainerStatusProvider");
        Intrinsics.checkNotNullParameter(scrollManager, "scrollManager");
        Intrinsics.checkNotNullParameter(mPlayVideoObserver, "mPlayVideoObserver");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.k = parent;
        this.l = c873610Y8u;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.video_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SearchVideoView searchVideoView = (SearchVideoView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.o = searchVideoView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.p = smartImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4f__res_0x7f0ac5a7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k09);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cqg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fwr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f2546t = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gmo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.u = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: X.0Y8q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC873570Y8q.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC873570Y8q viewOnClickListenerC873570Y8q, View view) throws JSONException {
                MusicModel musicModel;
                String str;
                LogPbBean logPbBean;
                int i;
                String str2;
                String aid;
                ItemMobParam itemMobParam;
                ItemMobParam itemMobParam2;
                ItemMobParam itemMobParam3;
                ItemMobParam itemMobParam4;
                Music music;
                String simpleName = null;
                int i2 = 0;
                if (!Intrinsics.areEqual(view, viewOnClickListenerC873570Y8q.a.r) && !Intrinsics.areEqual(view, viewOnClickListenerC873570Y8q.a.o)) {
                    if (Intrinsics.areEqual(view, viewOnClickListenerC873570Y8q.a.s)) {
                        Aweme aweme = viewOnClickListenerC873570Y8q.a.v;
                        if (aweme == null || (music = aweme.getMusic()) == null || (musicModel = music.convertToMusicModel()) == null) {
                            musicModel = new MusicModel();
                        }
                        SearchVideoDataProvider searchVideoDataProviderT0 = viewOnClickListenerC873570Y8q.a.T0();
                        if (searchVideoDataProviderT0 != null && (itemMobParam4 = searchVideoDataProviderT0.x) != null) {
                            str = itemMobParam4.LJFF;
                        } else {
                            str = null;
                        }
                        musicModel.setSearchKeyWords(str);
                        musicModel.setAladdinRank(viewOnClickListenerC873570Y8q.a.getAdapterPosition());
                        musicModel.setIsAladdin(1);
                        SearchVideoDataProvider searchVideoDataProviderT02 = viewOnClickListenerC873570Y8q.a.T0();
                        if (searchVideoDataProviderT02 != null && (itemMobParam3 = searchVideoDataProviderT02.x) != null) {
                            logPbBean = itemMobParam3.LJIILL;
                        } else {
                            logPbBean = null;
                        }
                        musicModel.setLogPb(logPbBean);
                        SearchVideoDataProvider searchVideoDataProviderT03 = viewOnClickListenerC873570Y8q.a.T0();
                        if (searchVideoDataProviderT03 != null && (itemMobParam2 = searchVideoDataProviderT03.x) != null) {
                            i = itemMobParam2.LJIIZILJ;
                        } else {
                            i = 0;
                        }
                        musicModel.setPosition(i);
                        SearchVideoDataProvider searchVideoDataProviderT04 = viewOnClickListenerC873570Y8q.a.T0();
                        if (searchVideoDataProviderT04 != null) {
                            str2 = searchVideoDataProviderT04.y;
                        } else {
                            str2 = null;
                        }
                        musicModel.setDocId(str2);
                        Aweme aweme2 = viewOnClickListenerC873570Y8q.a.v;
                        if (aweme2 != null) {
                            aid = aweme2.getAid();
                        } else {
                            aid = null;
                        }
                        musicModel.setAwemeId(aid);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        C873560Y8p c873560Y8p = viewOnClickListenerC873570Y8q.a;
                        Aweme aweme3 = c873560Y8p.v;
                        SearchVideoDataProvider searchVideoDataProviderT05 = c873560Y8p.T0();
                        JSONObject jSONObject = new JSONObject();
                        if (searchVideoDataProviderT05 != null) {
                            ItemMobParam itemMobParam5 = searchVideoDataProviderT05.x;
                            if (itemMobParam5 != null) {
                                jSONObject.put("search_id", itemMobParam5.LJIIL);
                                jSONObject.put("search_keyword", itemMobParam5.LJFF);
                                jSONObject.put("search_enter_from", "search_music");
                                jSONObject.put("token_type", "music_with_video");
                            }
                            jSONObject.put("search_result_id", searchVideoDataProviderT05.y);
                        }
                        if (aweme3 != null) {
                            String aid2 = aweme3.getAid();
                            if (aid2 == null) {
                                aid2 = "";
                            }
                            jSONObject.put("list_item_id", aid2);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("buildSearchParams: ");
                        sb.append(jSONObject);
                        C1181120gjT.LIZ("SearchMusicMultiVideoItemHolder", StringBuilderCache.release(sb));
                        linkedHashMap.put("logExtra", jSONObject);
                        C873560Y8p c873560Y8p2 = viewOnClickListenerC873570Y8q.a;
                        C0JY2 c0jy2 = c873560Y8p2.n;
                        if (c0jy2 != null) {
                            SearchVideoDataProvider searchVideoDataProviderT06 = c873560Y8p2.T0();
                            if (searchVideoDataProviderT06 != null && (itemMobParam = searchVideoDataProviderT06.x) != null) {
                                i2 = itemMobParam.LJIIZILJ;
                            }
                            c0jy2.LIZ(musicModel, Integer.valueOf(i2), UGCMonitor.TYPE_VIDEO, linkedHashMap);
                        }
                        viewOnClickListenerC873570Y8q.a.p2("click_add_music");
                    }
                } else {
                    C873560Y8p c873560Y8p3 = viewOnClickListenerC873570Y8q.a;
                    C873610Y8u c873610Y8u2 = c873560Y8p3.l;
                    if (c873610Y8u2 != null && c873610Y8u2.LIZ(c873560Y8p3.v)) {
                        viewOnClickListenerC873570Y8q.a.LJIIIZ();
                        viewOnClickListenerC873570Y8q.a.p2("click_pause_video");
                    } else {
                        viewOnClickListenerC873570Y8q.a.LJLJLLL(150L);
                        viewOnClickListenerC873570Y8q.a.p2("click_play_video");
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(viewOnClickListenerC873570Y8q.toString());
                        sb2.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mu.vi.SearchMusicMultiVideoItemHolder$OnClickListenerImpl", "com_ss_android_ugc_aweme_search_music_video_SearchMusicMultiVideoItemHolder$OnClickListenerImpl_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        this.w = new ChoreographerFrameCallbackC873590Y8s(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        ViewOnAttachStateChangeListenerC873580Y8r viewOnAttachStateChangeListenerC873580Y8r = new ViewOnAttachStateChangeListenerC873580Y8r(this);
        this.x = viewOnAttachStateChangeListenerC873580Y8r;
        C873620Y8v c873620Y8v = new C873620Y8v(searchVideoView);
        c873620Y8v.b = onClickListener;
        LJJLL(c873620Y8v);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, onClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, onClickListener);
        searchVideoView.setLoadingViewPosition(17);
        searchVideoView.LIZ(smartImageView);
        InterfaceC872040Y2t core = searchVideoView.getCore();
        if (core != null && (dataProvider = core.getDataProvider()) != null) {
            C0Y3F[] c0y3fArr = new C0Y3F[1];
            InterfaceC872040Y2t core2 = searchVideoView.getCore();
            if (core2 != null) {
                dataProvider2 = core2.getDataProvider();
            } else {
                dataProvider2 = null;
            }
            c0y3fArr[0] = new SearchVideoMob(dataProvider2) { // from class: X.0Y34
                @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob
                public final VideoPlayFinishMobEvent LIZIZ() {
                    VideoPlayFinishMobEvent videoPlayFinishMobEventLIZIZ = super.LIZIZ();
                    videoPlayFinishMobEventLIZIZ.LIZLLL("direction", "horizontal");
                    return videoPlayFinishMobEventLIZIZ;
                }

                @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob
                public final VideoPlayMobEvent LIZJ() {
                    VideoPlayMobEvent videoPlayMobEventLIZJ = super.LIZJ();
                    videoPlayMobEventLIZJ.LIZLLL("direction", "horizontal");
                    return videoPlayMobEventLIZJ;
                }

                @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob
                public final VideoPlayTimeMobEvent LJ(long j) {
                    VideoPlayTimeMobEvent videoPlayTimeMobEventLJ = super.LJ(j);
                    videoPlayTimeMobEventLJ.LIZLLL("direction", "horizontal");
                    return videoPlayTimeMobEventLJ;
                }
            };
            dataProvider.LIZ(c0y3fArr);
        }
        itemView.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC873580Y8r);
        C10838045p c10838045p = new C10838045p(SearchTools.LIZ(2.0f));
        for (View view : CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{itemView, searchVideoView, smartImageView})) {
            view.setOutlineProvider(c10838045p);
            view.setClipToOutline(true);
        }
    }
}
