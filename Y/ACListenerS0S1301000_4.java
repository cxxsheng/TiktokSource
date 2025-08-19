package Y;

import X.C08OO;
import X.C08OQ;
import X.C0XNL;
import X.C18DW;
import X.C19NP;
import X.InterfaceC2300608t7;
import X.InterfaceC23475091q;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.resolution.LandscapeResolutionFragment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.resolution.LandscapeResolutionFragment$adapter$1;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longvideo.panel.LongVideoResolutionDialogPanel;
import com.ss.android.ugc.aweme.longvideo.panel.PadLongVideoResolutionDialogPanel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS15S1201000_4;

/* loaded from: classes45.dex */
public class ACListenerS0S1301000_4 implements View.OnClickListener {
    public final int $t;
    public int i4;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS0S1301000_4 aCListenerS0S1301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS0S1301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1301000_4.class.getName());
            LIZ$0(aCListenerS0S1301000_4, view);
        }
    }

    public static final void onClick$1(ACListenerS0S1301000_4 aCListenerS0S1301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS0S1301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1301000_4.class.getName());
            LIZ$1(aCListenerS0S1301000_4, view);
        }
    }

    public static final void onClick$2(ACListenerS0S1301000_4 aCListenerS0S1301000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS0S1301000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1301000_4.class.getName());
            LIZ$2(aCListenerS0S1301000_4, view);
        }
    }

    public static void LIZ$1(ACListenerS0S1301000_4 aCListenerS0S1301000_4, View view) {
        String simpleName;
        C08OQ c08oq;
        int i;
        int i2;
        QLiveData<Pair<String, Boolean>> currentResolution;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS0S1301000_4.l1) && (i = (c08oq = (C08OQ) aCListenerS0S1301000_4.l2).b) != (i2 = aCListenerS0S1301000_4.i4)) {
            c08oq.b = i2;
            c08oq.notifyItemChanged(i);
            c08oq.notifyItemChanged(c08oq.b);
            InterfaceC23475091q interfaceC23475091q = ((LongVideoResolutionDialogPanel) aCListenerS0S1301000_4.l3).activityVM;
            if (interfaceC23475091q != null && (currentResolution = interfaceC23475091q.getCurrentResolution()) != null) {
                currentResolution.postValue(TuplesKt.to(aCListenerS0S1301000_4.s0, Boolean.TRUE));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select resolution: ");
            sb.append(aCListenerS0S1301000_4.s0);
            sb.append(" by user.");
            ALog.i("lv_feed_share_tag", StringBuilderCache.release(sb));
            ((LongVideoResolutionDialogPanel) aCListenerS0S1301000_4.l3).dismissAllowingStateLoss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS0S1301000_4.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon10.pa.LongVideoResolutionDialogPanel$adapter$1$onBindViewHolder$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longvideo_panel_LongVideoResolutionDialogPanel$adapter$1$onBindViewHolder$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS0S1301000_4 aCListenerS0S1301000_4, View view) {
        String simpleName;
        C08OO c08oo;
        int i;
        int i2;
        QLiveData<Pair<String, Boolean>> currentResolution;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS0S1301000_4.l1) && (i = (c08oo = (C08OO) aCListenerS0S1301000_4.l2).b) != (i2 = aCListenerS0S1301000_4.i4)) {
            c08oo.b = i2;
            c08oo.notifyItemChanged(i);
            c08oo.notifyItemChanged(c08oo.b);
            InterfaceC23475091q interfaceC23475091q = ((PadLongVideoResolutionDialogPanel) aCListenerS0S1301000_4.l3).activityVM;
            if (interfaceC23475091q != null && (currentResolution = interfaceC23475091q.getCurrentResolution()) != null) {
                currentResolution.postValue(TuplesKt.to(aCListenerS0S1301000_4.s0, Boolean.TRUE));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select resolution: ");
            sb.append(aCListenerS0S1301000_4.s0);
            sb.append(" by user.");
            ALog.i("lv_feed_share_tag", StringBuilderCache.release(sb));
            ((PadLongVideoResolutionDialogPanel) aCListenerS0S1301000_4.l3).dismissAllowingStateLoss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS0S1301000_4.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon10.pa.PadLongVideoResolutionDialogPanel$adapter$1$onBindViewHolder$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longvideo_panel_PadLongVideoResolutionDialogPanel$adapter$1$onBindViewHolder$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS0S1301000_4 aCListenerS0S1301000_4, View view) {
        Aweme aweme;
        String fromPage;
        String aid;
        long j;
        String str;
        Aweme aweme2;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        String str2;
        Aweme aweme3;
        LVideoBriefStruct lVideoBriefStruct2;
        EpisodeInfoStructNew episodeInfoStructNew;
        Aweme aweme4;
        LVideoBriefStruct lVideoBriefStruct3;
        EpisodeInfoStructNew episodeInfoStructNew2;
        Aweme aweme5;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS0S1301000_4.l1)) {
            LandscapeResolutionFragment$adapter$1 landscapeResolutionFragment$adapter$1 = (LandscapeResolutionFragment$adapter$1) aCListenerS0S1301000_4.l2;
            int i = landscapeResolutionFragment$adapter$1.b;
            int i2 = aCListenerS0S1301000_4.i4;
            if (i != i2) {
                ALambdaS15S1201000_4 aLambdaS15S1201000_4 = new ALambdaS15S1201000_4(landscapeResolutionFragment$adapter$1, i2, (LandscapeResolutionFragment) aCListenerS0S1301000_4.l3, aCListenerS0S1301000_4.s0, 1);
                int i3 = aCListenerS0S1301000_4.i4;
                LandscapeResolutionFragment landscapeResolutionFragment = (LandscapeResolutionFragment) aCListenerS0S1301000_4.l3;
                if (i3 < landscapeResolutionFragment.e) {
                    InterfaceC2300608t7 interfaceC2300608t7 = (InterfaceC2300608t7) landscapeResolutionFragment.c;
                    if (interfaceC2300608t7 != null) {
                        interfaceC2300608t7.LJIILLIIL();
                    }
                    C19NP c19np = (C19NP) ((LandscapeResolutionFragment) aCListenerS0S1301000_4.l3).f.getValue();
                    LandscapeFeedItem landscapeFeedItem = ((LandscapeResolutionFragment) aCListenerS0S1301000_4.l3).d;
                    if (landscapeFeedItem != null) {
                        aweme = landscapeFeedItem.getAweme();
                    } else {
                        aweme = null;
                    }
                    c19np.LIZ(new C18DW(aweme, aLambdaS15S1201000_4, null, null, 26));
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    LandscapeFeedItem landscapeFeedItem2 = ((LandscapeResolutionFragment) aCListenerS0S1301000_4.l3).d;
                    String str3 = "";
                    if (landscapeFeedItem2 == null || (fromPage = landscapeFeedItem2.getFromPage()) == null) {
                        fromPage = "";
                    }
                    eventMapBuilder.appendParam("enter_from", fromPage);
                    LandscapeFeedItem landscapeFeedItem3 = ((LandscapeResolutionFragment) aCListenerS0S1301000_4.l3).d;
                    if (landscapeFeedItem3 == null || (aweme5 = landscapeFeedItem3.getAweme()) == null || (aid = aweme5.getAid()) == null) {
                        aid = "";
                    }
                    eventMapBuilder.appendParam("group_id", aid);
                    LandscapeFeedItem landscapeFeedItem4 = ((LandscapeResolutionFragment) aCListenerS0S1301000_4.l3).d;
                    if (landscapeFeedItem4 != null && (aweme4 = landscapeFeedItem4.getAweme()) != null && (lVideoBriefStruct3 = aweme4.lvideoBrief) != null && (episodeInfoStructNew2 = lVideoBriefStruct3.episodeInfo) != null) {
                        j = episodeInfoStructNew2.episodeType;
                    } else {
                        j = -1;
                    }
                    eventMapBuilder.appendParam("episode_type", j);
                    LandscapeFeedItem landscapeFeedItem5 = ((LandscapeResolutionFragment) aCListenerS0S1301000_4.l3).d;
                    if (landscapeFeedItem5 == null || (aweme3 = landscapeFeedItem5.getAweme()) == null || (lVideoBriefStruct2 = aweme3.lvideoBrief) == null || (episodeInfoStructNew = lVideoBriefStruct2.episodeInfo) == null || (str = episodeInfoStructNew.episodeId) == null) {
                        str = "";
                    }
                    eventMapBuilder.appendParam("episode_id", str);
                    LandscapeFeedItem landscapeFeedItem6 = ((LandscapeResolutionFragment) aCListenerS0S1301000_4.l3).d;
                    if (landscapeFeedItem6 != null && (aweme2 = landscapeFeedItem6.getAweme()) != null && (lVideoBriefStruct = aweme2.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (str2 = albumInfoStruct.albumId) != null) {
                        str3 = str2;
                    }
                    eventMapBuilder.appendParam("album_id", str3);
                    eventMapBuilder.appendParam("to_state", aCListenerS0S1301000_4.s0);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("clarity_button_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.resolution.LandscapeResolutionFragment", "com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.resolution.LandscapeResolutionFragment$adapter$1$onBindViewHolder$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_newui_uimodule_panel_resolution_LandscapeResolutionFragment$adapter$1$onBindViewHolder$$inlined$setDebounceClickListener$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
                } else {
                    aLambdaS15S1201000_4.invoke(Boolean.FALSE);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1301000_4.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.new5.uim.pa.res11.LandscapeResolutionFragment$adapter$1$onBindViewHolder$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_newui_uimodule_panel_resolution_LandscapeResolutionFragment$adapter$1$onBindViewHolder$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS0S1301000_4(Object obj, Object obj2, int i, Object obj3, String str, int i2) {
        this.$t = i2;
        this.l1 = obj;
        this.l2 = obj2;
        this.i4 = i;
        this.l3 = obj3;
        this.s0 = str;
    }
}
