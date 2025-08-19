package X;

import Y.ACListenerS59S0100000_22;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewCleanScreenExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zqe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916490Zqe extends FrameLayout implements InterfaceC920600ZxH {
    public final String a;
    public VHPreviewContext b;
    public Room c;
    public Aweme d;
    public final String e;

    @Override // X.InterfaceC920600ZxH
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC920600ZxH
    public View getView() {
        return this;
    }

    public final void setShowing(boolean z) {
    }

    public final Aweme getAweme() {
        return this.d;
    }

    public final String getEventType() {
        return this.a;
    }

    public final VHPreviewContext getPreviewCont() {
        return this.b;
    }

    public final Room getRoom() {
        return this.c;
    }

    @Override // X.InterfaceC920600ZxH
    public final void LIZJ() {
        getView();
        if (getVisibility() == 0) {
            LIZ();
        }
    }

    @Override // X.InterfaceC920600ZxH
    public final void unBind() {
        getView();
        setVisibility(8);
        VHPreviewContext vHPreviewContext = this.b;
        if (vHPreviewContext != null) {
            vHPreviewContext.P0 = false;
        }
    }

    public final void LIZ() {
        String ownerUserIdString;
        Long lValueOf;
        String str;
        String requestId;
        EpisodeExtraInfo episodeExtraInfo;
        boolean z;
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Room room = this.c;
        String logStage = null;
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", ownerUserIdString);
        Room room2 = this.c;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", lValueOf);
        VHPreviewContext vHPreviewContext = this.b;
        if (vHPreviewContext != null) {
            str = vHPreviewContext.j;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        Aweme aweme = this.d;
        String str3 = "0";
        if (aweme == null || (requestId = aweme.getRequestId()) == null) {
            requestId = "0";
        }
        eventMapBuilderNewBuilder.appendParam("request_id", requestId);
        eventMapBuilderNewBuilder.appendParam("show_page", "preview");
        Room room3 = this.c;
        if (room3 != null && (episodeExtraInfo = room3.episodeExtra) != null) {
            eventMapBuilderNewBuilder.appendParam("vs_episode_id", String.valueOf(episodeExtraInfo.id));
            eventMapBuilderNewBuilder.appendParam("vs_ep_group_id", episodeExtraInfo.itemId);
            Room room4 = this.c;
            if (room4 != null && room4.isMergeVSRoom()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_vs", str2);
            eventMapBuilderNewBuilder.appendParam("vs_season_id", episodeExtraInfo.seasonId);
            EpisodeMod episodeMod = episodeExtraInfo.mod;
            if (episodeMod != null || (episodeMod = episodeExtraInfo.episodeMod) != null) {
                logStage = episodeMod.getLogStage();
            }
            eventMapBuilderNewBuilder.appendParam("vs_episode_stage", logStage);
            eventMapBuilderNewBuilder.appendParam("vs_screen_type", "portrait");
            Room room5 = this.c;
            if (room5 != null) {
                boolean z2 = C07PV.LIZ;
                if (C07PV.LIZIZ(room5) == 2) {
                    str3 = ProfileManager.VERSION;
                }
            }
            eventMapBuilderNewBuilder.appendParam("vs_is_portraid_content", str3);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(this.e, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.enterguidearea.view.LiveExtraCleanScreenGuideView", "com.ss.android.ugc.aweme.feed.widget.enterguidearea.view.LiveExtraCleanScreenGuideView", "mobCleanScreenShow", "()V", "0");
    }

    public final void setAweme(Aweme aweme) {
        this.d = aweme;
    }

    public final void setPreviewCont(VHPreviewContext vHPreviewContext) {
        this.b = vHPreviewContext;
    }

    public final void setRoom(Room room) {
        this.c = room;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ent17.v.LiveExtraCleanScreenGuideView", "com_ss_android_ugc_aweme_feed_widget_enterguidearea_view_LiveExtraCleanScreenGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C916490Zqe(Context context, String str) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = str;
        this.e = "livesdk_clean_screen_icon_show";
        FrameLayout.inflate(context, R.layout.__res_0x7f0d2257, this);
    }

    @Override // X.InterfaceC920600ZxH
    public final void LIZLLL(VHPreviewContext vHPreviewContext, C0ZVG c0zvg, Aweme aweme) {
        Room room;
        boolean z;
        Aweme aweme2;
        Aweme aweme3;
        IRoom liveRoom;
        this.d = aweme;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
            room = AwemeUtilsKt.toRoom(liveRoom);
        } else {
            room = null;
        }
        this.c = room;
        this.b = vHPreviewContext;
        if (LivePreviewCleanScreenExp.LIZ().LIZ()) {
            if (LivePreviewCleanScreenExp.LIZ().LIZIZ() && (aweme3 = this.d) != null && aweme3.isAd()) {
                ALog.i("CleanScreenEntrance", "skip ad room");
            } else if (LivePreviewCleanScreenExp.LIZ().LIZJ() && (aweme2 = this.d) != null && aweme2.isEcomAweme()) {
                ALog.i("CleanScreenEntrance", "skip ecom room");
            } else {
                ALog.i("CleanScreenEntrance", "will show");
                z = true;
            }
            z = false;
        } else {
            z = false;
        }
        if (z) {
            getView();
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uh__res_0x7f0a86a7)).setImageResource(R.drawable.__res_0x7f08434e);
            getView();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS59S0100000_22(this, 35));
            getView();
            if (getVisibility() == 8) {
                getView();
                setAlpha(0.0f);
                getView();
                setVisibility(0);
                getView();
                animate().alpha(1.0f).setDuration(350L);
                VHPreviewContext vHPreviewContext2 = this.b;
                if (vHPreviewContext2 != null) {
                    vHPreviewContext2.P0 = true;
                }
                LIZ();
                return;
            }
            return;
        }
        getView();
        setVisibility(8);
        VHPreviewContext vHPreviewContext3 = this.b;
        if (vHPreviewContext3 == null) {
            return;
        }
        vHPreviewContext3.P0 = false;
    }
}
