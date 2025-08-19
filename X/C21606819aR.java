package X;

import Y.ACListenerS81S0100000_44;
import Y.AObjectS746S0100000_28;
import Y.ARunnableS380S0100000_44;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.util.Pair;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.utils.ReportFeedAdAction;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.IStarListApi;
import com.ss.android.ugc.aweme.discover.StarListHelper;
import com.ss.android.ugc.aweme.discover.hitrank.IHitRankService;
import com.ss.android.ugc.aweme.feed.helper.ReportNewUserBehavior;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.feed.widget.DiggAnimationView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.aweme.metrics.LikeVideoEvent;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Map;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.19aR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21606819aR extends AbstractC21601019Yv implements C0W3M {
    public Drawable A;
    public final String B;
    public final String C;
    public final String D;
    public final InterfaceC1666590tMU E;
    public final String F;
    public final CompositeDisposable G;
    public View H;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public final ACListenerS81S0100000_44 f4527J;
    public DiggAnimationView r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public View f4528t;
    public long u;
    public boolean v;
    public long w;
    public int x;
    public C0W3N y;
    public View z;

    @Override // X.AbstractC21601019Yv
    public final void LJIIJJI() {
        EventBusWrapper.unregister(this);
        this.G.dispose();
    }

    public final void LJJI() {
        int i;
        Context context = this.i;
        if (this.v) {
            i = R.string.__res_0x7f110dc7;
        } else {
            i = R.string.__res_0x7f110dc9;
        }
        String string = context.getString(i, C1HGI.LIZ(this.u));
        this.z.setContentDescription(string);
        this.r.setContentDescription(string);
    }

    @Override // X.AbstractC21601019Yv
    public final void LIZ(VideoItemParams videoItemParams) {
        LJ(videoItemParams);
    }

    @Subscribe
    public void onEventDiggUpdate(C788780Uq9 c788780Uq9) {
        if (c788780Uq9 != null && TextUtils.equals(c788780Uq9.LIZ, C16EO.LIZIZ(this.d))) {
            LJJIII(this.d, c788780Uq9.LIZIZ, false);
        }
    }

    @Override // X.AbstractC21601019Yv
    public final void LJIIIZ(C1318760kJT c1318760kJT) {
        c1318760kJT.al1("video_resume_play", this.b, false);
        c1318760kJT.al1("handle_double_click", this.b, false);
        c1318760kJT.al1("show_festival_activity_icon", this.b, false);
        c1318760kJT.al1("on_viewpager_page_selected", this.b, false);
        c1318760kJT.al1("video_on_render_first_frame", this.b, false);
        c1318760kJT.al1("video_on_resume_play_in_continue", this.b, false);
        c1318760kJT.al1("key_story_event", this.b, false);
    }

    public final void LJIJ(Exception exc) {
        int i;
        C14AC.LIZ(C21629519e6.LJFF(this.d));
        Aweme aweme = this.d;
        if (this.i != null && aweme != null) {
            C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new RunnableC21609019an(this, aweme), this.a));
        }
        Context context = this.i;
        T t2 = this.y.mModel;
        if (t2 != 0 && ((AbstractC1074370dxI) t2).LJIIJJI() == 1) {
            i = R.string.__res_0x7f112497;
        } else {
            i = R.string.__res_0x7f11b4dc;
        }
        C819590Vyk.LJFF(context, exc, i);
    }

    public final void LJIJJLI(Aweme aweme) {
        if (aweme == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(aweme));
        eventMapBuilderNewBuilder.appendParam("enter_from", this.B);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_first_item_encourage", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.VideoDiggView", "com.ss.android.ugc.aweme.feed.ui.VideoDiggView", "logShowEncourage", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    @Override // X.AbstractC21601019Yv
    public final void LIZLLL(C09BC c09bc) {
        boolean z = true;
        if (!this.c) {
            this.c = true;
            View view = this.H;
            if (view instanceof FrameLayout) {
                ((ViewGroup) view).addView(this.I);
            }
        }
        if (c09bc == null) {
            return;
        }
        Object obj = c09bc.LIZIZ;
        if (obj == null) {
            obj = null;
        }
        Map<String, Object> map = (Map) obj;
        Aweme aweme = (Aweme) map.get("aweme_state");
        if (aweme == null) {
            CrashlyticsWrapper.log(6, "VideoDiggView", "dig dispathDiffStateOnMainThread ");
            return;
        }
        C1012950cME.LIZJ(this.j);
        LJJIFFI(map);
        this.r.setVisibility(0);
        this.s.setVisibility(0);
        if (aweme.getUserDigg() != 1) {
            z = false;
        }
        LJJII(z, aweme, map, false);
    }

    @Override // X.AbstractC21601019Yv
    public final void LJFF(View view) {
        this.H = view;
        View view2 = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(this.i, R.layout.__res_0x7f0d08ff);
        this.I = view2;
        this.r = (DiggAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.f55);
        this.s = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.f6g);
        this.f4528t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.f6f);
        this.z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.f64);
        C0W3N c0w3n = new C0W3N();
        this.y = c0w3n;
        c0w3n.bindModel(new C1074380dxJ());
        this.y.LJJ(this);
        this.A = this.i.getResources().getDrawable(R.drawable.__res_0x7f0841eb);
        EventBusWrapper.register(this);
    }

    @Override // X.AbstractC21601019Yv
    public final C09BC LJIILLIIL(C09BC c09bc) {
        long diggCount;
        if (c09bc == null) {
            return null;
        }
        super.LJIILLIIL(c09bc);
        if (!c09bc.LIZ.equals("video_params")) {
            return null;
        }
        CrashlyticsWrapper.log(4, "VideoDiggView", "dig prepare ");
        HashMap map = new HashMap();
        C09BC c09bc2 = new C09BC("uistate", map);
        Aweme aweme = this.d;
        if (aweme == null) {
            return null;
        }
        map.put("aweme_state", aweme);
        if (this.d.getStatistics() == null) {
            diggCount = 0;
        } else {
            diggCount = this.d.getStatistics().getDiggCount();
        }
        this.u = diggCount;
        this.w = diggCount;
        this.x = this.d.getUserDigg();
        map.put("isInActivityState", Boolean.valueOf(C0W45.LIZLLL()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f4528t, this.f4527J);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.s, this.f4527J);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.z, this.f4527J);
        boolean z = true;
        if (aweme.getUserDigg() != 1) {
            z = false;
        }
        LJJIIJ(aweme, map, z);
        return c09bc2;
    }

    public final void LJJIFFI(Map<String, Object> map) {
        if (map != null) {
            try {
                if (!((Boolean) map.get("isInActivityState")).booleanValue()) {
                    C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new ARunnableS380S0100000_44(this, 66), false));
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.vid80", "sfesicifnee", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else if (!C0W45.LIZLLL()) {
            C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new ARunnableS380S0100000_44(this, 67), false));
            return;
        }
        C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new ARunnableS380S0100000_44(this, 70), false));
    }

    @Override // X.C0W3M
    public final void onItemDiggFailed(Exception exc) throws Throwable {
        Activity currentActivity;
        Context context = this.i;
        if (context instanceof Activity) {
            currentActivity = (Activity) context;
        } else if ((context instanceof ContextThemeWrapper) && (((ContextWrapper) context).getBaseContext() instanceof Activity)) {
            currentActivity = (Activity) ((ContextWrapper) this.i).getBaseContext();
        } else {
            currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        }
        if (currentActivity != null && this.v && TextUtils.equals(this.B, "homepage_hot")) {
            C813750VpK.LIZ(currentActivity, exc, new C21607919ac(this, exc));
        } else {
            LJIJ(exc);
        }
    }

    @Override // X.C0W3M
    public final void onItemDiggSuccess(Pair<String, Integer> pair) {
        C14AC.LIZIZ(pair.second, pair.first);
        if (C709902j8.LIZ(pair.second, 1)) {
            ReportFeedAdAction.RetrofitApi retrofitApi = ReportFeedAdAction.LIZ;
            ReportFeedAdAction.LIZIZ(this.B, this.d, 2);
        }
        this.h.bl1(pair, "digg_success");
        if (this.n.getActivity() != null) {
            C1025120cfr c1025120cfr = this.n;
            ((C1655810t56) ViewModelProviders.of(c1025120cfr, c1025120cfr.getFactory()).get(C1655810t56.class)).o.setValue(pair);
        }
        EventBusWrapper.post(new C21629419e5(13, pair.first));
        Aweme aweme = this.d;
        if (aweme != null && aweme.getCity() != null && TextUtils.equals(this.d.getCity(), C1006140cBF.LIZJ()) && TextUtils.equals(this.B, "homepage_hot") && C0W1N.LIZIZ.LIZIZ().booleanValue() && C709902j8.LIZ(pair.second, 1) && C0HUT.LIZJ.LIZ(AccountProxyService.userService().getCurUser().getUid()).booleanValue()) {
            DmtToast.makeNeutralToast(this.i, R.string.__res_0x7f1183aa).show();
        }
        IHitRankService.LIZ.getClass();
        C194868115r.LIZ();
        C421970GZs.LIZ.LIZ(4, this.d);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0103  */
    @Override // X.AbstractC21601019Yv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(X.C09BC r13) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21606819aR.LJIIL(X.09BC):void");
    }

    public final String LJIJI(long j, Aweme aweme) {
        if (C2026907q4.LIZIZ(aweme)) {
            return String.valueOf(0);
        }
        if (j <= 0) {
            return this.i.getString(R.string.__res_0x7f112493);
        }
        return C1HGI.LIZ(j);
    }

    public final void LJIJJ(Aweme aweme, String str) {
        String vsResultId;
        boolean z;
        long duration;
        String str2;
        int type;
        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
        eventJsonBuilder.addValuePair("author_id", C16EO.LIZJ(aweme));
        eventJsonBuilder.addValuePair("request_id", C16EO.LJJIIZ(this.g, aweme));
        eventJsonBuilder.addValuePair("is_photo", C16EO.LJIILLIIL(aweme));
        if (!TextUtils.isEmpty(C16EO.LJJIFFI(aweme))) {
            eventJsonBuilder.addValuePair("poi_id", C16EO.LJJIFFI(aweme));
        }
        if (C16EO.LJJJJJ(this.B)) {
            eventJsonBuilder.addValuePair("poi_type", C16EO.LJJII(aweme));
            eventJsonBuilder.addValuePair("poi_channel", "");
            eventJsonBuilder.addValuePair("city_info", C16EO.LJI());
            eventJsonBuilder.addValuePair("distance_info", C16EO.LJIIIZ(aweme));
        }
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("like");
        mobClickObtain.setLabelName(this.B);
        mobClickObtain.setValue(C16EO.LIZIZ(aweme));
        mobClickObtain.setJsonObject(eventJsonBuilder.build());
        MobClickHelper.onEvent(mobClickObtain);
        if (TextUtils.isEmpty(C1994307ko.Yk1(this.i).getVsResultId())) {
            vsResultId = C16EO.LIZIZ(aweme);
        } else {
            vsResultId = C1994307ko.Yk1(this.i).getVsResultId();
        }
        LikeVideoEvent likeVideoEvent = new LikeVideoEvent();
        if (this.d.isForwardAweme() && TextUtils.isEmpty(this.d.getDesc())) {
            z = true;
        } else {
            z = false;
        }
        if (C1667410tNo.LIZLLL(aweme)) {
            likeVideoEvent.LJLIIIL = C1667410tNo.LIZIZ(aweme);
            likeVideoEvent.LJLI = "trailer_prop_like";
        }
        if (!TextUtils.isEmpty(this.F)) {
            likeVideoEvent.LJJJJI = this.F;
        }
        C0YWG.LIZIZ(this.i).installToMetrics(likeVideoEvent);
        INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
        likeVideoEvent.LIZLLL("share_id", C16EO.LJIILJJIL(aweme, C1994307ko.Yk1(this.i)));
        likeVideoEvent.LIZJ = this.B;
        likeVideoEvent.LJJJJIZL = SearchAdDataService.LJI().getAdExtraData(aweme.getAid());
        likeVideoEvent.LJJL = this.C;
        likeVideoEvent.LJJJJJ = C14BS.LIZIZ.getMobService().LIZLLL(this.f4519m);
        likeVideoEvent.LJJJLZIJ = this.g;
        likeVideoEvent.LJJJJIZL(aweme);
        likeVideoEvent.LJJLIL = z;
        likeVideoEvent.LJJLIIIJ = str;
        InterfaceC1666590tMU interfaceC1666590tMU = this.E;
        if (interfaceC1666590tMU != null) {
            duration = interfaceC1666590tMU.getDuration();
        } else {
            duration = 0;
        }
        likeVideoEvent.LJJZ = duration;
        likeVideoEvent.LJJJJI(C1994307ko.Yk1(this.i));
        likeVideoEvent.LJIIIZ = this.D;
        likeVideoEvent.LJJIIZI = C16EO.LIZIZ(aweme);
        C21629519e6.LJJJJLI(aweme);
        likeVideoEvent.LJJIL = C1994307ko.Yk1(this.i).getSearchId();
        likeVideoEvent.LJJIZ = C1994307ko.Yk1(this.i).getVsEnterFrom();
        likeVideoEvent.LJJJ = C1994307ko.Yk1(this.i).getVsEntranceType();
        likeVideoEvent.LJJJI = C1994307ko.Yk1(this.i).getVsSessionId();
        likeVideoEvent.LJJJIL = vsResultId;
        likeVideoEvent.LJJZZIII = C1994307ko.Yk1(this.i).getFromGroupId();
        if (iNearbyServiceLIZIZ.LLLLLILLIL().LIZ(aweme)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        likeVideoEvent.LJJJJLI = str2;
        likeVideoEvent.LJJJJJL = iNearbyServiceLIZIZ.LLLLLILLIL().LIZLLL(aweme, TokenCert.with("bpea-nearby_video_digg_view_handle_digg_like_get_mob_distance_from_cache"));
        likeVideoEvent.LJJJJL = iNearbyServiceLIZIZ.getCurrentCityCode();
        if (aweme.getRelationLabel() == null) {
            type = -1;
        } else {
            type = aweme.getRelationLabel().getType();
        }
        likeVideoEvent.LJLIL = type;
        likeVideoEvent.appendExtraParams(C0YR2.LIZLLL(this.d, "like", this.B));
        C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
        VideoItemParams videoItemParams = this.q;
        c1067490dmC.getClass();
        likeVideoEvent.LJIJJ(C1067490dmC.LIZIZ(videoItemParams), new String[0]);
        iNearbyServiceLIZIZ.LJIJJLI().LIZIZ(aweme, this.B, "like", new AObjectS746S0100000_28(likeVideoEvent, 1));
        likeVideoEvent.post();
        IStarListApi iStarListApi = StarListHelper.LIZ;
        StarListHelper.LIZ(C1994307ko.Yk1(this.i), aweme, new C20846816b9(1, C1994307ko.Yk1(this.i).getChallengeId(), "", aweme.getAid(), aweme.getAuthorUid(), ""));
        if (aweme.getAwemeType() != 34) {
            LJIL(aweme.getAid(), aweme, 1);
        } else {
            FeedRawAdLogServiceImpl.LJLLI().LJJLIIJ(this.i, aweme);
        }
        RelationService.INSTANCE.feedService().LJIIL(aweme.getAid(), "like");
    }

    public final void LJJIII(Aweme aweme, boolean z, boolean z2) {
        HashMap map = new HashMap();
        LJJIIJ(aweme, map, z);
        LJJII(z, aweme, map, z2);
    }

    public final void LJJIIJ(Aweme aweme, Map map, boolean z) {
        long j;
        if (aweme != null) {
            this.v = z;
            if (z) {
                if (this.x == 1) {
                    if (this.w < 1 && !aweme.isDelete()) {
                        this.w = 1L;
                    }
                    j = this.w;
                } else {
                    j = this.w + 1;
                }
            } else if (this.x == 1 && !aweme.isDelete()) {
                j = this.w - 1;
            } else {
                j = this.w;
            }
            ((HashMap) map).put("digg_count_state", Long.valueOf(j));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateDiggView when aweme is null:");
        sb.append(Log.getStackTraceString(new Throwable()));
        CrashlyticsWrapper.log(6, "VideoDiggView", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIL(String str, Aweme aweme, int i) {
        if (!C2374909Ce.LIZ()) {
            C2374909Ce.LIZIZ();
        }
        if (!TextUtils.isEmpty(this.B) && ReportNewUserBehavior.LIZJ() && i == 1) {
            ReportNewUserBehavior.LIZ(new C1987207jf(aweme.getAid(), 1, System.currentTimeMillis(), this.B));
        }
        Pair pairLJJJJ = C2253641D2p.LIZIZ.LJJJJ(i, this.d);
        Aweme aweme2 = this.d;
        if (aweme2 != null && aweme2.isForwardAweme() && this.d.getForwardItem() != null) {
            C817240Vux.LIZ(this.y, str, i, false, this.d.getForwardItem().getAid(), this.B, 0, (Integer) pairLJJJJ.first, (String) pairLJJJJ.second, 256);
        } else {
            C817240Vux.LIZ(this.y, str, i, false, null, this.B, 0, (Integer) pairLJJJJ.first, (String) pairLJJJJ.second, 256);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(long r5, com.ss.android.ugc.aweme.feed.model.Aweme r7, boolean r8, boolean r9) {
        /*
            r4 = this;
            int r3 = X.C234400od.LIZ
            if (r7 == 0) goto L17
            boolean r0 = r7.isDelete()
            if (r0 == 0) goto L17
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 != 0) goto L17
            android.widget.TextView r1 = r4.s
            r0 = 4
            r1.setVisibility(r0)
            return
        L17:
            r2 = 0
            if (r7 == 0) goto L6f
            long r0 = (long) r3
            int r3 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r3 > 0) goto L6f
            boolean r0 = r7.isFirstVideo()
            if (r0 == 0) goto L6f
            if (r8 != 0) goto L6f
            java.lang.String r1 = r4.B
            java.lang.String r0 = "homepage_familiar"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            r3 = 1
            if (r0 != 0) goto L5a
            java.lang.String r1 = r4.B
            java.lang.String r0 = "homepage_hot"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L5a
            java.lang.String r1 = r4.B
            java.lang.String r0 = "homepage_follow"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L5a
            java.lang.String r1 = r4.B
            java.lang.String r0 = "homepage_friends"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L5a
            java.lang.String r1 = r4.B
            java.lang.String r0 = "homepage_fresh"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L6f
        L5a:
            android.widget.TextView r0 = r4.s
            r0.setVisibility(r2)
            if (r3 == 0) goto L71
            if (r9 == 0) goto L66
            r4.LJIJJLI(r7)
        L66:
            android.widget.TextView r1 = r4.s
            r0 = 2131827332(0x7f111a84, float:1.9287574E38)
            r1.setText(r0)
            return
        L6f:
            r3 = 0
            goto L5a
        L71:
            android.widget.TextView r1 = r4.s
            java.lang.String r0 = r4.LJIJI(r5, r7)
            r1.setText(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21606819aR.LJJ(long, com.ss.android.ugc.aweme.feed.model.Aweme, boolean, boolean):void");
    }

    public final void LJJII(boolean z, Aweme aweme, Map<String, Object> map, boolean z2) {
        long jLongValue;
        if (aweme != null) {
            aweme.isAd();
        }
        if (aweme != null) {
            LJJI();
            this.r.setSelected(z);
            jLongValue = ((Long) map.get("digg_count_state")).longValue();
            this.h.bl1(Boolean.valueOf(z), "update_diig_view");
            if (jLongValue < 0) {
                jLongValue = 0;
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateDiggView when aweme is null:");
            sb.append(Log.getStackTraceString(new Throwable()));
            CrashlyticsWrapper.log(6, "VideoDiggView", StringBuilderCache.release(sb));
            jLongValue = 0;
        }
        try {
            LJJ(jLongValue, aweme, z, z2);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.vid80", "udigv", "java/lang/NullPointerException", ProfileManager.VERSION);
            this.s.setText(LJIJI(0L, aweme));
            CrashlyticsWrapper.logException(e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C21606819aR(View view, String str, String str2, String str3, String str4, InterfaceC1666590tMU interfaceC1666590tMU) {
        super(view);
        this.G = new CompositeDisposable();
        this.f4527J = new ACListenerS81S0100000_44(this, 25);
        this.B = str;
        this.C = str2;
        this.E = interfaceC1666590tMU;
        this.D = str3;
        this.F = str4;
    }
}
