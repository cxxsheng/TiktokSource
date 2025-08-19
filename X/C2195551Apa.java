package X;

import Y.AConsumerS127S0100000_40;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.PerformanceEvent;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Apa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2195551Apa extends C2195731Aps implements InterfaceC2194211AnQ, ActivityStack.OnAppBackGroundListener, IMusicQueueListener, InterfaceC2199061AvF {
    public final HashMap<String, String> a;
    public final PerformanceEvent b = new PerformanceEvent();

    public final void LJJJLIIL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlaylistChanged(InterfaceC2195061Aon interfaceC2195061Aon) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    public void onAppForeground() {
        this.b.LIZ();
        this.b.LIZJ().LIZLLL = SystemClock.uptimeMillis();
    }

    public void onAppBackground() {
        PerformanceEvent performanceEvent = this.b;
        HashMap<String, String> map = performanceEvent.LIZJ().LIZ;
        Intrinsics.checkNotNullParameter(map, "map");
        if (performanceEvent.LIZJ().LIZIZ == 0) {
            performanceEvent.LIZJ().LIZIZ = SystemClock.uptimeMillis();
        }
        performanceEvent.LIZJ().LIZJ = Observable.interval(10L, 10L, TimeUnit.SECONDS).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS518S0200000_46((Map) map, (Map<String, String>) performanceEvent, (PerformanceEvent) 51), 19));
        PerformanceEvent performanceEvent2 = this.b;
        performanceEvent2.getClass();
        LJJJLZIJ(SystemClock.uptimeMillis() - performanceEvent2.LIZJ().LIZLLL);
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public void onUnRegister() {
        super.onUnRegister();
        InterfaceC2194161AnL interfaceC2194161AnL = (InterfaceC2194161AnL) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194161AnL != null) {
            interfaceC2194161AnL.LJJJJZ(this);
        }
        PerformanceEvent performanceEvent = this.b;
        C2195591Ape c2195591ApeLIZJ = performanceEvent.LIZJ();
        c2195591ApeLIZJ.LIZ.clear();
        c2195591ApeLIZJ.LIZIZ = 0L;
        Disposable disposable = c2195591ApeLIZJ.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        c2195591ApeLIZJ.LIZJ = null;
        c2195591ApeLIZJ.LIZLLL = 0L;
        c2195591ApeLIZJ.LJ = 0L;
        c2195591ApeLIZJ.LJFF = false;
        C2195611Apg c2195611ApgLIZIZ = performanceEvent.LIZIZ();
        c2195611ApgLIZIZ.LIZ = 0L;
        c2195611ApgLIZIZ.LIZIZ = 0L;
        c2195611ApgLIZIZ.LIZLLL = 0L;
        c2195611ApgLIZIZ.LIZJ = 0L;
        c2195611ApgLIZIZ.LJ = null;
        ActivityStack.removeAppBackGroundListener(this);
        this.b.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlayModeChanged(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    public C2195551Apa(HashMap<String, String> map) {
        this.a = map;
    }

    public final void LJJJLL(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) this.b.LIZJ().LIZ);
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) this.a);
        eventMapBuilder.appendParam((Map<? extends String, ? extends String>) this.b.LIZJ.getValue());
    }

    public final void LJJJLZIJ(long j) {
        if (j > 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("foreground_duration", j);
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LJJJLL(eventMapBuilderNewBuilder);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            TrackerAttributionWrapper.mobClickHelperOnEventV3("process_alive", mapBuilder, "com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.ProcessLoggerService", "com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.ProcessLoggerService", "logForegroundProcessTime", "(J)V", "0");
            LJJJLIIL("process_alive: " + mapBuilder);
        }
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public void onRegister(String namespace) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        super.onRegister(namespace);
        InterfaceC2194161AnL interfaceC2194161AnL = (InterfaceC2194161AnL) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194161AnL != null) {
            interfaceC2194161AnL.LJJJJI(this);
        }
        ActivityStack.addAppBackGroundListener(this);
        this.b.getClass();
        try {
            JSONObject jSONObject = new JSONObject((String) MusicKVUtils.LIZLLL("background_info", ""));
            MusicKVUtils.LJI("", "background_info");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("process_alive", jSONObject, "com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.ProcessLoggerService", "com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.ProcessLoggerService", "logBackgroundProcessTime", "(Lorg/json/JSONObject;)V", "0");
            LJJJLIIL("process_alive: " + jSONObject);
            this.b.LIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla12.con2.plu.per27.PerformanceEvent", "getBackgroundInfo", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        if (c2194581Ao1 != null) {
            PerformanceEvent performanceEvent = this.b;
            HashMap<String, String> eventData = c2194581Ao1.getLoggerExtras();
            performanceEvent.getClass();
            Intrinsics.checkNotNullParameter(eventData, "eventData");
            performanceEvent.LIZJ().LIZ.putAll(eventData);
        }
    }
}
