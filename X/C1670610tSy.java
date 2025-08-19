package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0tSy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1670610tSy {
    public Aweme LIZ;
    public String LIZIZ = "";
    public int LIZJ = 1;
    public HashMap<String, String> LIZLLL;
    public final TransmitHandler LJ;
    public final RunnableC1671690tUi LJFF;

    static {
        new Object() { // from class: X.0tSz
        };
    }

    public final void LIZLLL() {
        QmiHandler.removeCallbacks2(this.LJ, this.LJFF);
        this.LJ.postDelayed(this.LJFF, 60000L);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0tUi] */
    public C1670610tSy() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LongVideoPlayCheckPoint_<init>_mHandler");
        this.LJ = transmitHandler;
        this.LJFF = new Runnable() { // from class: X.0tUi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String desc;
                String aid;
                String authorUid;
                int i;
                LVideoBriefStruct lVideoBriefStruct;
                AlbumInfoStruct albumInfoStruct;
                C1670610tSy c1670610tSy = this.a;
                c1670610tSy.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("report: order = ");
                sb.append(c1670610tSy.LIZJ);
                sb.append(" desc = ");
                Aweme aweme = c1670610tSy.LIZ;
                String playSlideMethod = null;
                if (aweme != null) {
                    desc = aweme.getDesc();
                } else {
                    desc = null;
                }
                sb.append(desc);
                String log = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(log, "log");
                String str = c1670610tSy.LIZIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", c1670610tSy.LIZIZ);
                Aweme aweme2 = c1670610tSy.LIZ;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                Aweme aweme3 = c1670610tSy.LIZ;
                if (aweme3 != null) {
                    authorUid = aweme3.getAuthorUid();
                } else {
                    authorUid = null;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(c1670610tSy.LIZ)));
                eventMapBuilderNewBuilder.appendParam("order", c1670610tSy.LIZJ);
                Aweme aweme4 = c1670610tSy.LIZ;
                if (aweme4 != null) {
                    playSlideMethod = aweme4.getPlaySlideMethod();
                }
                eventMapBuilderNewBuilder.appendParam("play_video_method", playSlideMethod);
                eventMapBuilderNewBuilder.appendParam("is_landscape_status", "0");
                Aweme aweme5 = c1670610tSy.LIZ;
                if (aweme5 != null && aweme5.isCopyRightLongVideo()) {
                    Aweme aweme6 = c1670610tSy.LIZ;
                    if (aweme6 != null && (lVideoBriefStruct = aweme6.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
                        i = albumInfoStruct.groupSource;
                    } else {
                        i = -1;
                    }
                    eventMapBuilderNewBuilder.appendParam("group_source", i);
                    eventMapBuilderNewBuilder.appendParam("album_id", C2378609Dp.LJFF(c1670610tSy.LIZ));
                    eventMapBuilderNewBuilder.appendParam("aweme_album_id", C2378609Dp.LJFF(c1670610tSy.LIZ));
                    eventMapBuilderNewBuilder.appendParam("aweme_episode_id", C2378609Dp.LJI(c1670610tSy.LIZ));
                    eventMapBuilderNewBuilder.appendParam("episode_id", C2378609Dp.LJI(c1670610tSy.LIZ));
                    C1690690tzM.LIZJ().getClass();
                    eventMapBuilderNewBuilder.appendParam("play_time", DPlayerFeedUtilsKt.LJI().getVideoInfoProvider().getCurrentPosition());
                    eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) c1670610tSy.LIZLLL);
                    String strLIZ = C1301740js1.LIZ(MobTracker.INSTANCE, "homepage_hot", c1670610tSy.LIZ);
                    if (strLIZ != null) {
                        eventMapBuilderNewBuilder.appendParam("from_group_id", strLIZ);
                    }
                }
                C1697090u9g.LJIILJJIL(str, "video_play_check_point", eventMapBuilderNewBuilder.builder(), c1670610tSy.LIZ, null);
                c1670610tSy.LIZJ++;
                this.a.LIZLLL();
            }
        };
    }

    @Subscribe
    public final void onAwemeDeleteEvent(DeleteAwemeEvent deleteAwemeEvent) {
        String aid;
        String aid2;
        String str;
        Aweme aweme;
        if (deleteAwemeEvent != null && (aweme = deleteAwemeEvent.LIZ) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = this.LIZ;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        if (Intrinsics.areEqual(aid, aid2)) {
            if (deleteAwemeEvent != null) {
                str = deleteAwemeEvent.LIZIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, this.LIZIZ)) {
                QmiHandler.removeCallbacks2(this.LJ, this.LJFF);
                this.LIZ = null;
                EventBusWrapper.unregister(this);
            }
        }
    }

    public final void LIZ(Aweme aweme) {
        String aid;
        if (this.LIZ == null) {
            this.LIZ = aweme;
        }
        if (aweme != null && aweme.getDistributeType() == 2) {
            String aid2 = aweme.getAid();
            Aweme aweme2 = this.LIZ;
            String desc = null;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (StringsKt__StringsJVMKt.equals$default(aid2, aid, false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPausePlay: order = ");
                sb.append(this.LIZJ);
                sb.append(" desc = ");
                Aweme aweme3 = this.LIZ;
                if (aweme3 != null) {
                    desc = aweme3.getDesc();
                }
                sb.append(desc);
                String log = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(log, "log");
                QmiHandler.removeCallbacks2(this.LJ, this.LJFF);
                return;
            }
        }
        QmiHandler.removeCallbacks2(this.LJ, this.LJFF);
    }

    public final void LIZIZ(Aweme aweme, String str) {
        String desc = null;
        if (aweme != null && aweme.getDistributeType() == 2) {
            this.LIZ = aweme;
            if (str == null) {
                str = "";
            }
            this.LIZIZ = str;
            this.LIZJ = 1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRenderFirstFrame: order = ");
            sb.append(this.LIZJ);
            sb.append(" desc = ");
            Aweme aweme2 = this.LIZ;
            if (aweme2 != null) {
                desc = aweme2.getDesc();
            }
            sb.append(desc);
            String log = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(log, "log");
            LIZLLL();
            EventBusWrapper.register(this);
            return;
        }
        this.LIZ = null;
        QmiHandler.removeCallbacks2(this.LJ, this.LJFF);
    }

    public final void LIZJ(Aweme aweme, String str) {
        String aid;
        if (this.LIZ == null) {
            this.LIZ = aweme;
        }
        if (aweme != null && aweme.getDistributeType() == 2) {
            String aid2 = aweme.getAid();
            Aweme aweme2 = this.LIZ;
            String desc = null;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (StringsKt__StringsJVMKt.equals$default(aid2, aid, false, 2, null)) {
                if (str == null) {
                    str = "";
                }
                this.LIZIZ = str;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onResumePlay: order = ");
                sb.append(this.LIZJ);
                sb.append(" desc = ");
                Aweme aweme3 = this.LIZ;
                if (aweme3 != null) {
                    desc = aweme3.getDesc();
                }
                sb.append(desc);
                sb.append(" mEnterFrom:");
                sb.append(this.LIZIZ);
                String log = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(log, "log");
                if (this.LIZLLL == null) {
                    IRelatedVideoService iRelatedVideoService = IRelatedVideoService.Companion.get();
                    AppMonitor.INSTANCE.getCurrentActivity();
                    iRelatedVideoService.LJJIIZ();
                }
                LIZLLL();
                return;
            }
        }
        QmiHandler.removeCallbacks2(this.LJ, this.LJFF);
    }
}
