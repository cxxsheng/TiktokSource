package X;

import android.os.Handler;
import androidx.core.view.MotionEventCompat;
import com.bytedance.cloudplay.common.api.CloudPlayer;
import com.bytedance.cloudplay.common.model.VideoFrame;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scx.constants.SCXError;
import com.bytedance.scx.core.ISCXGameProxy;
import com.bytedance.scx.core.SCXEventName;
import com.bytedance.scx.utils.SCXMonitor;
import com.bytedance.scx.utils.ScxPool;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerEvent;
import com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XplayViewInterface;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12Db, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19760812Db implements PlayerListener {
    public static final List<Integer> LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{13, 15, 26, 40});
    public final C12DM LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function1<String, Unit> LIZLLL;
    public final C12DZ LJ;

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onSwitchResolution(Integer num, String str) {
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onVideoFrame(VideoFrame videoFrame) {
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onInitReqSuccess() {
        C19802412Tb.LIZ("XplayGameListener", "onInitReqSuccess");
        this.LIZ.LIZIZ(SCXEventName.XPLAY_REQ_INIT_SUCCESS, null);
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onInitSuccess() {
        C19802412Tb.LIZ("XplayGameListener", "onInitSuccess");
        this.LIZ.LJIL(ISCXGameProxy.State.INITIALIZED);
        C405550FoU.LIZ("xplay_init", "init_success", null);
        this.LIZ.LIZIZ(SCXEventName.XPLAY_INIT_SUCCESS, null);
        this.LIZIZ.invoke();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onPlaySuccess() {
        C19802412Tb.LIZ("XplayGameListener", "onPlaySuccess()");
        this.LIZ.LJIL(ISCXGameProxy.State.PLAYING);
        this.LIZJ.invoke();
        C405550FoU.LIZ("xplay_init", "play_success", null);
        Lazy lazy = ScxPool.LIZ;
        C12DZ runnable = this.LJ;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        ((Handler) ScxPool.LIZIZ.getValue()).postDelayed(runnable, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        C405550FoU.LJ("first_frame", null);
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onCloudPlayerList(List<? extends CloudPlayer> players) {
        Intrinsics.checkNotNullParameter(players, "players");
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public void onPlayEvent(PlayerEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!LJFF.contains(Integer.valueOf(event.LIZ))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPlayEvent -->");
            sb.append(event);
            C19802412Tb.LIZ("XplayGameListener", StringBuilderCache.release(sb));
        }
        int i = event.LIZ;
        if (i != 0) {
            if (i != 22) {
                if (i != 31) {
                    if (i != 33) {
                        if (i != 37) {
                            switch (i) {
                                case 2:
                                    this.LIZ.LJIL(ISCXGameProxy.State.PLAYING);
                                    this.LIZ.LIZIZ(SCXEventName.XPLAY_PLAY, null);
                                    break;
                                case 3:
                                    this.LIZ.LIZIZ(SCXEventName.XPLAY_STOP, null);
                                    break;
                                case 4:
                                    this.LIZ.LJIL(ISCXGameProxy.State.PAUSED);
                                    this.LIZ.LIZIZ(SCXEventName.XPLAY_PAUSE, null);
                                    break;
                                case 5:
                                    this.LIZ.LIZIZ(SCXEventName.XPLAY_RECONNECTION, event.LIZIZ);
                                    break;
                                case 6:
                                    this.LIZ.LIZIZ(SCXEventName.XPLAY_RECONNECTION_FAIL, event.LIZIZ);
                                    break;
                                case 7:
                                    this.LIZ.LIZIZ(SCXEventName.XPLAY_TOKEN_EXPIRE, event.LIZIZ);
                                    break;
                                case 8:
                                    this.LIZ.LIZIZ(SCXEventName.XPLAY_FIRST_FRAME, null);
                                    this.LIZ.LIZIZ(SCXEventName.ENGINE_READY, null);
                                    C405550FoU.LIZ("xplay_init", "first_frame", null);
                                    C405550FoU.LIZJ("xplay_init", null);
                                    C405550FoU.LJ("launch_unity", null);
                                    Lazy lazy = ScxPool.LIZ;
                                    C12DZ runnable = this.LJ;
                                    Intrinsics.checkNotNullParameter(runnable, "runnable");
                                    QmiHandler.removeCallbacks2((Handler) ScxPool.LIZIZ.getValue(), runnable);
                                    C405550FoU.LIZJ("first_frame", null);
                                    break;
                                default:
                                    switch (i) {
                                        case 11:
                                            this.LIZ.LIZIZ(SCXEventName.XPLAY_TIME_OVER, event.LIZIZ);
                                            break;
                                        case 12:
                                            this.LIZ.LIZIZ(SCXEventName.XPLAY_DETECT_DELAY, event.LIZIZ);
                                            break;
                                        case 13:
                                            this.LIZ.LIZIZ(SCXEventName.XPLAY_PERFORMANCE_STATS, event.LIZIZ);
                                            break;
                                        case 14:
                                            this.LIZ.LIZIZ(SCXEventName.XPLAY_TIME_DOWN_START, event.LIZIZ);
                                            break;
                                        case 15:
                                            this.LIZ.LIZIZ(SCXEventName.XPLAY_TIME_DOWN_CALLBACK, event.LIZIZ);
                                            break;
                                        case 16:
                                            this.LIZ.LIZIZ(SCXEventName.XPLAY_CONNECTION_INTERRUPTED, event.LIZIZ);
                                            break;
                                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("receive event EVENT_GAME_EXIT, code:");
                                            sb2.append(event.LIZ);
                                            sb2.append(", data:");
                                            sb2.append(event.LIZIZ);
                                            SCXMonitor.LIZ("xplay_onPlayEvent", StringBuilderCache.release(sb2));
                                            this.LIZ.LJII(C19761212Df.LIZ(SCXError.Companion, event.LIZ, String.valueOf(event.LIZIZ), 12));
                                            this.LIZ.LIZIZ(SCXEventName.XPLAY_GAME_EXIT, event.LIZIZ);
                                            break;
                                        case 18:
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("receive event EVENT_GAME_CLOSE, code:");
                                            sb3.append(event.LIZ);
                                            sb3.append(", data:");
                                            sb3.append(event.LIZIZ);
                                            SCXMonitor.LIZ("xplay_onPlayEvent", StringBuilderCache.release(sb3));
                                            this.LIZ.LJII(C19761212Df.LIZ(SCXError.Companion, event.LIZ, String.valueOf(event.LIZIZ), 12));
                                            this.LIZ.LIZIZ(SCXEventName.XPLAY_GAME_CLOSE, null);
                                            break;
                                        default:
                                            switch (i) {
                                                case 26:
                                                    this.LIZ.LIZIZ(SCXEventName.XPLAY_NETWORK_QUALITY_FLUCTUATED, event.LIZIZ);
                                                    break;
                                                case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                                                    this.LIZ.LIZIZ(SCXEventName.XPLAY_TIME_UPDATE, event.LIZIZ);
                                                    break;
                                                case 28:
                                                    this.LIZ.LIZIZ(SCXEventName.XPLAY_NETWORK_DETECTION_RESULT, event.LIZIZ);
                                                    break;
                                                case 29:
                                                    this.LIZ.LIZIZ(SCXEventName.XPLAY_NETWORK_DETECTION_STOP, event.LIZIZ);
                                                    break;
                                            }
                                    }
                            }
                            return;
                        }
                        this.LIZ.LIZIZ(SCXEventName.XPLAY_REMOTE_VIDEO_ROTATION_CHANGED, event.LIZIZ);
                        return;
                    }
                    this.LIZ.LIZIZ(SCXEventName.XPLAY_VIDEO_STATE_CHANGE, event.LIZIZ);
                    return;
                }
                this.LIZ.LIZIZ(SCXEventName.XPLAY_AUD_UPSTREAM, event.LIZIZ);
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("receive event EVENT_CONNECTION_LOST, code:");
            sb4.append(event.LIZ);
            sb4.append(", data:");
            sb4.append(event.LIZIZ);
            SCXMonitor.LIZ("xplay_onPlayEvent", StringBuilderCache.release(sb4));
            this.LIZ.LJII(C19761212Df.LIZ(SCXError.Companion, event.LIZ, String.valueOf(event.LIZIZ), 4));
            this.LIZ.LIZIZ(SCXEventName.XPLAY_CONNECTION_LOST, event.LIZIZ);
            return;
        }
        this.LIZ.LIZIZ(SCXEventName.XPLAY_EVENT_NETWORK_CHANGE, event.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onError(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error-->");
        sb.append(str);
        sb.append(", message-->");
        sb.append(str2);
        SCXMonitor.LIZ("xplay_onError", StringBuilderCache.release(sb));
        C12DM c12dm = this.LIZ;
        C19761212Df c19761212Df = SCXError.Companion;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(' ');
        sb2.append(str2);
        c12dm.LJII(C19761212Df.LIZ(c19761212Df, -1, StringBuilderCache.release(sb2), 4));
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onPlayFail(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errCode-->");
        sb.append(i);
        sb.append(", errMsg-->");
        sb.append(str);
        SCXMonitor.LIZ("xplay_onPlayFail", StringBuilderCache.release(sb));
        this.LIZ.LJII(C19761212Df.LIZ(SCXError.Companion, i, str, 12));
        C405550FoU.LIZIZ("xplay_init");
        this.LIZ.LIZIZ(SCXEventName.XPLAY_PLAY_FAILED, null);
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onInitFail(int i, String str) throws JSONException {
        Integer numValueOf;
        C405550FoU.LIZIZ("xplay_init");
        XplayViewInterface xplayViewInterface = this.LIZ.LJFF;
        if (xplayViewInterface != null) {
            numValueOf = Integer.valueOf(xplayViewInterface.getCodeForQueueFull());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && i == numValueOf.intValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onInitFail, onQueueFull, errCode-->");
            sb.append(i);
            sb.append(", errMsg-->");
            sb.append(str);
            C19802412Tb.LIZ("XplayGameListener", StringBuilderCache.release(sb));
            this.LIZLLL.invoke(str);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("errCode-->");
        sb2.append(i);
        sb2.append(", errMsg-->");
        sb2.append(str);
        SCXMonitor.LIZ("xplay_onInitFail", StringBuilderCache.release(sb2));
        this.LIZ.LJII(C19761212Df.LIZ(SCXError.Companion, i, str, 12));
        C12DM c12dm = this.LIZ;
        SCXEventName sCXEventName = SCXEventName.XPLAY_INIT_FAILED;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errCode", i);
        jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        c12dm.LIZIZ(sCXEventName, jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.12DZ] */
    public C19760812Db(C12DM xplayGameEngineProxy, Function0<Unit> onInitSuccess, Function0<Unit> onPlaySuccess, Function1<? super String, Unit> onQueueFull) {
        Intrinsics.checkNotNullParameter(xplayGameEngineProxy, "xplayGameEngineProxy");
        Intrinsics.checkNotNullParameter(onInitSuccess, "onInitSuccess");
        Intrinsics.checkNotNullParameter(onPlaySuccess, "onPlaySuccess");
        Intrinsics.checkNotNullParameter(onQueueFull, "onQueueFull");
        this.LIZ = xplayGameEngineProxy;
        this.LIZIZ = onInitSuccess;
        this.LIZJ = onPlaySuccess;
        this.LIZLLL = onQueueFull;
        this.LJ = new Runnable() { // from class: X.12DZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19802412Tb.LIZ("XplayGameListener", "onFirstFrameTimeout");
                this.a.LIZ.LIZIZ(SCXEventName.XPLAY_FIRST_FRAME_TIMEOUT, null);
            }
        };
    }
}
