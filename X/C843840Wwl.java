package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.classroom.hostapi.platform.IHostAppLog;
import com.bytedance.classroom.hostapi.platform.base.IBaseHostAppLog;
import com.bytedance.ies.ugc.aweme.classroom.api.HistoryRequestParams;
import com.bytedance.ies.ugc.aweme.classroom.player.EPVideoView;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0Wwl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843840Wwl implements InterfaceC2362161HRz, C1HS4 {
    public long a;
    public long b;
    public long c = System.currentTimeMillis();
    public long d = System.currentTimeMillis();
    public float e = 1.0f;
    public boolean f;
    public InterfaceC843860Wwn g;
    public InterfaceC843780Wwf h;
    public Function1<? super HistoryRequestParams, Unit> i;

    @Override // X.C1HS4
    public final void LJZL(EPVideoView ePVideoView, String str, boolean z) {
    }

    @Override // X.C1HS4
    public final void LLLZZ(EPVideoView ePVideoView, String str, boolean z) {
    }

    @Override // X.InterfaceC2362161HRz
    public final void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
    }

    public final long LIZIZ() {
        InterfaceC842820Wv7 videoStateInquirer;
        InterfaceC843780Wwf interfaceC843780Wwf = this.h;
        if (interfaceC843780Wwf != null && (videoStateInquirer = interfaceC843780Wwf.getVideoStateInquirer()) != null) {
            return videoStateInquirer.getCurrentPlayPosition();
        }
        return 0L;
    }

    public final boolean LIZJ() {
        InterfaceC842820Wv7 videoStateInquirer;
        InterfaceC843780Wwf interfaceC843780Wwf = this.h;
        if (interfaceC843780Wwf != null && (videoStateInquirer = interfaceC843780Wwf.getVideoStateInquirer()) != null) {
            return videoStateInquirer.isPlaying();
        }
        return false;
    }

    @Override // X.C1HS4
    public final void LLJL(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // X.C1HS4
    public final void LLZLLLL(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // X.C1HS4
    public final void l(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    public final void LJFF(Long l) {
        long jLongValue;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        this.b = jLongValue;
        this.d = System.currentTimeMillis();
    }

    public final void LJI(Long l) {
        long jLongValue;
        this.c = System.currentTimeMillis();
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        this.a = jLongValue;
    }

    public final HistoryRequestParams LIZ(boolean z) {
        HistoryRequestParams historyRequestParams;
        long j;
        InterfaceC843860Wwn interfaceC843860Wwn = this.g;
        if (interfaceC843860Wwn == null || (historyRequestParams = interfaceC843860Wwn.LLLIIIIL()) == null) {
            historyRequestParams = new HistoryRequestParams();
        }
        long j2 = 1000;
        historyRequestParams.playStartSec(this.a / j2);
        if (z) {
            j = (this.b + j2) / j2;
        } else {
            j = this.b / j2;
        }
        historyRequestParams.playEndSec(j);
        historyRequestParams.startTs(this.c);
        historyRequestParams.endTs(this.d);
        return historyRequestParams;
    }

    @Override // X.C1HS4
    public final void LLLLLLJ(LifecycleOwner owner, InterfaceC843780Wwf interfaceC843780Wwf) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // X.C1HS4
    public final void LLLZLL(LifecycleOwner owner, InterfaceC843780Wwf interfaceC843780Wwf) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPrepare(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPlay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.C1HS4
    public final void w(LifecycleOwner owner, InterfaceC843780Wwf interfaceC843780Wwf) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoReplay(EPVideoStateInquirer videoStateInquirer, String str) {
        HashMap<String, String> mapLJJJJLL;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        LJI(0L);
        InterfaceC843860Wwn interfaceC843860Wwn = this.g;
        if (interfaceC843860Wwn != null) {
            mapLJJJJLL = interfaceC843860Wwn.LJJJJLL();
        } else {
            mapLJJJJLL = null;
        }
        LJ("onReplay", mapLJJJJLL);
    }

    public final void LIZLLL(String str, HashMap<String, String> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video ");
        sb.append(str);
        sb.append(" update playEndTime ");
        sb.append(this.b);
        sb.append("  playEndTimeStamp ");
        sb.append(this.d);
        sb.append(" params");
        sb.append(map);
        C844080Wx9.LIZ("classroom_duration", StringBuilderCache.release(sb));
    }

    public final void LJ(String str, HashMap<String, String> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video ");
        sb.append(str);
        sb.append(" update playStartTime ");
        sb.append(this.a);
        sb.append("  playStartTimeStamp ");
        sb.append(this.c);
        sb.append(" params");
        sb.append(map);
        C844080Wx9.LIZ("classroom_duration", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekStart(EPVideoStateInquirer videoStateInquirer, long j) {
        HashMap<String, String> mapLJJJJLL;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        LJFF(Long.valueOf(LIZIZ()));
        InterfaceC843860Wwn interfaceC843860Wwn = this.g;
        if (interfaceC843860Wwn != null) {
            mapLJJJJLL = interfaceC843860Wwn.LJJJJLL();
        } else {
            mapLJJJJLL = null;
        }
        LIZLLL("onUserVideoSeekEnd", mapLJJJJLL);
        LJII(this, false, null, 3);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPause(EPVideoStateInquirer videoStateInquirer, String str) {
        HashMap<String, String> mapLJJJJLL;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        long jLIZIZ = LIZIZ();
        LJFF(Long.valueOf(jLIZIZ));
        InterfaceC843860Wwn interfaceC843860Wwn = this.g;
        HashMap<String, String> mapLJJJJLL2 = null;
        if (interfaceC843860Wwn != null) {
            mapLJJJJLL = interfaceC843860Wwn.LJJJJLL();
        } else {
            mapLJJJJLL = null;
        }
        LIZLLL("onPause", mapLJJJJLL);
        LJII(this, false, null, 3);
        LJI(Long.valueOf(jLIZIZ));
        InterfaceC843860Wwn interfaceC843860Wwn2 = this.g;
        if (interfaceC843860Wwn2 != null) {
            mapLJJJJLL2 = interfaceC843860Wwn2.LJJJJLL();
        }
        LJ("onPause", mapLJJJJLL2);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRelease(EPVideoStateInquirer videoStateInquirer, String str) {
        HashMap<String, String> mapLJJJJLL;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        long jLIZIZ = LIZIZ();
        LJFF(Long.valueOf(jLIZIZ));
        InterfaceC843860Wwn interfaceC843860Wwn = this.g;
        HashMap<String, String> mapLJJJJLL2 = null;
        if (interfaceC843860Wwn != null) {
            mapLJJJJLL = interfaceC843860Wwn.LJJJJLL();
        } else {
            mapLJJJJLL = null;
        }
        LIZLLL("onVideoRelease", mapLJJJJLL);
        LJII(this, false, null, 3);
        LJI(Long.valueOf(jLIZIZ));
        InterfaceC843860Wwn interfaceC843860Wwn2 = this.g;
        if (interfaceC843860Wwn2 != null) {
            mapLJJJJLL2 = interfaceC843860Wwn2.LJJJJLL();
        }
        LJ("onVideoRelease", mapLJJJJLL2);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoResume(EPVideoStateInquirer videoStateInquirer, String str) {
        long videoDuration;
        HashMap<String, String> mapLJJJJLL;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        long jLIZIZ = LIZIZ();
        InterfaceC843860Wwn interfaceC843860Wwn = this.g;
        if (interfaceC843860Wwn != null) {
            videoDuration = interfaceC843860Wwn.getVideoDuration();
        } else {
            videoDuration = 0;
        }
        if (jLIZIZ == videoDuration) {
            return;
        }
        LJI(Long.valueOf(jLIZIZ));
        InterfaceC843860Wwn interfaceC843860Wwn2 = this.g;
        if (interfaceC843860Wwn2 != null) {
            mapLJJJJLL = interfaceC843860Wwn2.LJJJJLL();
        } else {
            mapLJJJJLL = null;
        }
        LJ("onResume", mapLJJJJLL);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoStop(EPVideoStateInquirer videoStateInquirer, String str) {
        HashMap<String, String> mapLJJJJLL;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        long jLIZIZ = LIZIZ();
        LJFF(Long.valueOf(jLIZIZ));
        InterfaceC843860Wwn interfaceC843860Wwn = this.g;
        HashMap<String, String> mapLJJJJLL2 = null;
        if (interfaceC843860Wwn != null) {
            mapLJJJJLL = interfaceC843860Wwn.LJJJJLL();
        } else {
            mapLJJJJLL = null;
        }
        LIZLLL("onPlayStop", mapLJJJJLL);
        LJII(this, false, null, 3);
        LJI(Long.valueOf(jLIZIZ));
        InterfaceC843860Wwn interfaceC843860Wwn2 = this.g;
        if (interfaceC843860Wwn2 != null) {
            mapLJJJJLL2 = interfaceC843860Wwn2.LJJJJLL();
        }
        LJ("onPlayStop", mapLJJJJLL2);
    }

    @Override // X.C1HS4
    public final void LLLLLLLLL(EPVideoView ePVideoView, boolean z) {
        HashMap<String, String> mapLJJJJLL;
        HashMap<String, String> mapLJJJJLL2;
        HashMap<String, String> mapLJJJJLL3 = null;
        if (z) {
            if (LIZJ()) {
                LJFF(Long.valueOf(LIZIZ()));
                InterfaceC843860Wwn interfaceC843860Wwn = this.g;
                if (interfaceC843860Wwn != null) {
                    mapLJJJJLL2 = interfaceC843860Wwn.LJJJJLL();
                } else {
                    mapLJJJJLL2 = null;
                }
                LIZLLL("onBackground", mapLJJJJLL2);
                LJII(this, false, null, 3);
                LJI(Long.valueOf(LIZIZ()));
                InterfaceC843860Wwn interfaceC843860Wwn2 = this.g;
                if (interfaceC843860Wwn2 != null) {
                    mapLJJJJLL3 = interfaceC843860Wwn2.LJJJJLL();
                }
                LJ("onBackground", mapLJJJJLL3);
            }
            this.f = true;
            return;
        }
        if (LIZJ()) {
            LJFF(Long.valueOf(LIZIZ()));
            InterfaceC843860Wwn interfaceC843860Wwn3 = this.g;
            if (interfaceC843860Wwn3 != null) {
                mapLJJJJLL = interfaceC843860Wwn3.LJJJJLL();
            } else {
                mapLJJJJLL = null;
            }
            LIZLLL("onFront", mapLJJJJLL);
            LJII(this, false, null, 3);
            LJI(Long.valueOf(LIZIZ()));
            InterfaceC843860Wwn interfaceC843860Wwn4 = this.g;
            if (interfaceC843860Wwn4 != null) {
                mapLJJJJLL3 = interfaceC843860Wwn4.LJJJJLL();
            }
            LJ("onFront", mapLJJJJLL3);
        }
        this.f = false;
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoCompleted(EPVideoStateInquirer videoStateInquirer, String str) {
        HashMap<String, String> mapLJJJJLL;
        boolean zIsLoop;
        InterfaceC843860Wwn interfaceC843860Wwn;
        InterfaceC842820Wv7 videoStateInquirer2;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        LJFF(Long.valueOf(LIZIZ()));
        InterfaceC843860Wwn interfaceC843860Wwn2 = this.g;
        HashMap<String, String> mapLJJJJLL2 = null;
        if (interfaceC843860Wwn2 != null) {
            mapLJJJJLL = interfaceC843860Wwn2.LJJJJLL();
        } else {
            mapLJJJJLL = null;
        }
        LIZLLL("onPlayCompleted", mapLJJJJLL);
        LJII(this, true, null, 2);
        C843890Wwq.LIZ(LIZ(true));
        InterfaceC843780Wwf interfaceC843780Wwf = this.h;
        if (interfaceC843780Wwf != null && (videoStateInquirer2 = interfaceC843780Wwf.getVideoStateInquirer()) != null) {
            zIsLoop = videoStateInquirer2.isLoop();
        } else {
            zIsLoop = false;
        }
        long videoDuration = 0;
        if (!zIsLoop && (interfaceC843860Wwn = this.g) != null) {
            videoDuration = interfaceC843860Wwn.getVideoDuration();
        }
        LJI(Long.valueOf(videoDuration));
        InterfaceC843860Wwn interfaceC843860Wwn3 = this.g;
        if (interfaceC843860Wwn3 != null) {
            mapLJJJJLL2 = interfaceC843860Wwn3.LJJJJLL();
        }
        LJ("onPlayCompleted", mapLJJJJLL2);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBuffering(EPVideoStateInquirer videoStateInquirer, String str, boolean z) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekEnd(EPVideoStateInquirer videoStateInquirer, boolean z, long j) {
        HashMap<String, String> mapLJJJJLL;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        LJI(Long.valueOf(LIZIZ()));
        InterfaceC843860Wwn interfaceC843860Wwn = this.g;
        if (interfaceC843860Wwn != null) {
            mapLJJJJLL = interfaceC843860Wwn.LJJJJLL();
        } else {
            mapLJJJJLL = null;
        }
        LJ("onSeekEnd", mapLJJJJLL);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRenderStart(InterfaceC842820Wv7 stateInquirer, String str, FirstFrameEvent event) {
        float currentSpeed;
        HashMap<String, String> mapLJJJJLL;
        InterfaceC842820Wv7 videoStateInquirer;
        Intrinsics.checkNotNullParameter(stateInquirer, "stateInquirer");
        Intrinsics.checkNotNullParameter(event, "event");
        C844740WyD.LIZIZ(stateInquirer, event);
        InterfaceC843780Wwf interfaceC843780Wwf = this.h;
        if (interfaceC843780Wwf != null && (videoStateInquirer = interfaceC843780Wwf.getVideoStateInquirer()) != null) {
            currentSpeed = videoStateInquirer.getCurrentSpeed();
        } else {
            currentSpeed = 1.0f;
        }
        this.e = currentSpeed;
        LJI(Long.valueOf(LIZIZ()));
        InterfaceC843860Wwn interfaceC843860Wwn = this.g;
        if (interfaceC843860Wwn != null) {
            mapLJJJJLL = interfaceC843860Wwn.LJJJJLL();
        } else {
            mapLJJJJLL = null;
        }
        LJ("onRenderFirstFrame", mapLJJJJLL);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeepedChange(EPVideoStateInquirer videoStateInquirer, float f, float f2) {
        HashMap<String, String> mapLJJJJLL;
        HashMap<String, String> mapLJJJJLL2;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        if (LIZJ()) {
            LJFF(Long.valueOf(LIZIZ()));
            InterfaceC843860Wwn interfaceC843860Wwn = this.g;
            HashMap<String, String> map = null;
            if (interfaceC843860Wwn != null && (mapLJJJJLL = interfaceC843860Wwn.LJJJJLL()) != null) {
                mapLJJJJLL.put("currentSpeed", String.valueOf(f));
                mapLJJJJLL.put("target", String.valueOf(f2));
            } else {
                mapLJJJJLL = null;
            }
            LIZLLL("onSpeedChanged", mapLJJJJLL);
            LJII(this, false, null, 3);
            LJI(Long.valueOf(LIZIZ()));
            InterfaceC843860Wwn interfaceC843860Wwn2 = this.g;
            if (interfaceC843860Wwn2 != null && (mapLJJJJLL2 = interfaceC843860Wwn2.LJJJJLL()) != null) {
                mapLJJJJLL2.put("currentSpeed", String.valueOf(f));
                mapLJJJJLL2.put("target", String.valueOf(f2));
                map = mapLJJJJLL2;
            }
            LJ("onSpeedChanged", map);
        }
        this.e = f2;
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPlayStateChange(EPVideoStateInquirer ePVideoStateInquirer, String str, EPPlayerState ePPlayerState, EPPlayerState ePPlayerState2) {
        C844740WyD.LIZ(ePVideoStateInquirer, ePPlayerState, ePPlayerState2);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBufferedPercent(EPVideoStateInquirer videoStateInquirer, String str, long j, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onProgressUpdate(EPVideoStateInquirer videoStateInquirer, String str, long j, long j2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoBitrateChanged(EPVideoStateInquirer videoStateInquirer, String str, IEPVideoResolution iEPVideoResolution, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoError(EPVideoStateInquirer videoStateInquirer, String str, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoSizeChange(EPVideoStateInquirer videoStateInquirer, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    public static void LJII(C843840Wwl c843840Wwl, boolean z, Boolean bool, int i) {
        HashMap<String, String> map;
        String str;
        String strName;
        String str2;
        InterfaceC843780Wwf interfaceC843780Wwf;
        InterfaceC842820Wv7 videoStateInquirer;
        InterfaceC842820Wv7 videoStateInquirer2;
        IEPVideoResolution currentResolution;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            bool = null;
        }
        long j = c843840Wwl.a;
        if (j < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uploadDuration fail video not start play playEndTime ");
            sb.append(c843840Wwl.b);
            sb.append(" playStartTime ");
            sb.append(c843840Wwl.a);
            C844080Wx9.LIZIZ("classroom_duration", StringBuilderCache.release(sb));
            return;
        }
        long j2 = c843840Wwl.b - j;
        if (j2 > 100) {
            HashMap map2 = new HashMap();
            InterfaceC843860Wwn interfaceC843860Wwn = c843840Wwl.g;
            if (interfaceC843860Wwn == null || (map = interfaceC843860Wwn.LJJJJLL()) == null) {
                map = new HashMap<>();
            }
            map2.putAll(map);
            if (c843840Wwl.f) {
                str = "backstage";
            } else {
                str = "forestage";
            }
            map2.put("status", str);
            map2.put("rate", String.valueOf(c843840Wwl.e));
            map2.put("duration", String.valueOf(j2));
            InterfaceC843780Wwf interfaceC843780Wwf2 = c843840Wwl.h;
            if (interfaceC843780Wwf2 == null || (videoStateInquirer2 = interfaceC843780Wwf2.getVideoStateInquirer()) == null || (currentResolution = videoStateInquirer2.getCurrentResolution()) == null || (strName = currentResolution.name()) == null) {
                strName = "";
            }
            map2.put("resolution", strName);
            map2.put("clock_duration", String.valueOf(j2 / c843840Wwl.e));
            if ((bool != null || ((interfaceC843780Wwf = c843840Wwl.h) != null && (videoStateInquirer = interfaceC843780Wwf.getVideoStateInquirer()) != null && (bool = Boolean.valueOf(videoStateInquirer.isFullScreen())) != null)) && bool.booleanValue()) {
                str2 = "course_play";
            } else {
                str2 = "course_play_detail_page";
            }
            map2.put("page_name", str2);
            IBaseHostAppLog iBaseHostAppLog = (IBaseHostAppLog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostAppLog.class));
            if (iBaseHostAppLog != null) {
                C842870WvC c842870WvC = new C842870WvC();
                c842870WvC.LJ(map2);
                iBaseHostAppLog.onEventV3("ep_video_play_duration", c842870WvC.LIZ);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mobVideoDuration:  ");
            sb2.append(map2);
            C844080Wx9.LIZ("classroom_duration", StringBuilderCache.release(sb2));
            HistoryRequestParams historyRequestParamsLIZ = c843840Wwl.LIZ(z);
            Function1<? super HistoryRequestParams, Unit> function1 = c843840Wwl.i;
            if (function1 != null) {
                function1.invoke(historyRequestParamsLIZ);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("uploadDuration success duration ");
            sb3.append(j2);
            sb3.append(" playEndTime ");
            sb3.append(c843840Wwl.b);
            sb3.append(" playStartTime ");
            sb3.append(c843840Wwl.a);
            C844080Wx9.LJ("classroom_duration", StringBuilderCache.release(sb3));
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("uploadDuration fail !  duration ");
        sb4.append(j2);
        sb4.append(" < 100ms playEndTime ");
        sb4.append(c843840Wwl.b);
        sb4.append(" playStartTime ");
        sb4.append(c843840Wwl.a);
        C844080Wx9.LIZIZ("classroom_duration", StringBuilderCache.release(sb4));
    }

    @Override // X.InterfaceC2362161HRz
    public final boolean onInterceptFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        return false;
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPreFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        HashMap<String, String> mapLJJJJLL;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        if (LIZJ()) {
            long jLIZIZ = LIZIZ();
            LJFF(Long.valueOf(jLIZIZ));
            InterfaceC843860Wwn interfaceC843860Wwn = this.g;
            HashMap<String, String> mapLJJJJLL2 = null;
            if (interfaceC843860Wwn != null) {
                mapLJJJJLL = interfaceC843860Wwn.LJJJJLL();
            } else {
                mapLJJJJLL = null;
            }
            LIZLLL("onFullScreen", mapLJJJJLL);
            LJII(this, false, Boolean.valueOf(!z), 1);
            LJI(Long.valueOf(jLIZIZ));
            InterfaceC843860Wwn interfaceC843860Wwn2 = this.g;
            if (interfaceC843860Wwn2 != null) {
                mapLJJJJLL2 = interfaceC843860Wwn2.LJJJJLL();
            }
            LJ("onFullScreen", mapLJJJJLL2);
        }
    }
}
