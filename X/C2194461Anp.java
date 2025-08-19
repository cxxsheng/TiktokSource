package X;

import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.videoevent.VideoEventContext;
import com.ss.android.ugc.aweme.musicdsp.MusicPermission;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListenerRegistry;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Anp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2194461Anp extends C2195731Aps implements InterfaceC2199061AvF, IMusicQueueListener, InterfaceC2199991Awk, ActivityStack.OnAppBackGroundListener, InterfaceC2194271AnW {
    public final HashMap<String, String> a;
    public final VideoEventContext b;
    public PlaybackState c;
    public boolean d;
    public boolean e;
    public C2194581Ao1 f;
    public String g;

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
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
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean pause(C18RH c18rh) {
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean play(C18RH c18rh) {
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean resume(C18RH c18rh) {
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean seek() {
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean stop(C18RH c18rh) {
        return false;
    }

    public C2194461Anp() {
        this(null);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        PlaybackState playbackStateLIZ;
        InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194661Ao9 != null && (playbackStateLIZ = interfaceC2194661Ao9.LIZ()) != null && playbackStateLIZ.isPlayingState()) {
            this.b.LIZJ(true ^ ActivityStack.isAppBackGround());
        }
        if (this.c.isPlayingState()) {
            LJJJLL("forward");
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
        if (!ActivityStack.isAppBackGround() && this.d && this.e) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LJJJLIIL(eventMapBuilderNewBuilder);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            LJJJZ("video_play_finish", mapBuilder);
        }
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onUnRegister() {
        super.onUnRegister();
        IMusicQueueListenerRegistry iMusicQueueListenerRegistry = (IMusicQueueListenerRegistry) getService(InterfaceC2194801AoN.class);
        if (iMusicQueueListenerRegistry != null) {
            iMusicQueueListenerRegistry.removeMusicQueueListener(this);
        }
        InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194661Ao9 != null) {
            interfaceC2194661Ao9.LJJJJZ(this);
            interfaceC2194661Ao9.LJJ(this);
        }
        ActivityStack.removeAppBackGroundListener(this);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        PlaybackState playbackStateLIZ;
        PlaybackState playbackStateLIZ2;
        InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194661Ao9 != null && (playbackStateLIZ2 = interfaceC2194661Ao9.LIZ()) != null && playbackStateLIZ2.isPlayingState()) {
            this.b.LIZJ(!ActivityStack.isAppBackGround());
        }
        if (this.c.isPlayingState()) {
            LJJJLL("backward");
        }
        this.b.LIZ().LJFF = true;
        InterfaceC2194661Ao9 interfaceC2194661Ao92 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194661Ao92 != null && (playbackStateLIZ = interfaceC2194661Ao92.LIZ()) != null && playbackStateLIZ.isPlayingState()) {
            LJJJLZIJ(this.b.LIZ().LIZ.LIZIZ);
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlayModeChanged(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199991Awk
    public final C2194581Ao1 processPlayable(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
        return playable;
    }

    public final void LJJL(String namespace) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        super.onRegister(namespace);
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
        this.b.LIZ().LJ = true;
    }

    public C2194461Anp(HashMap<String, String> map) {
        this.a = map;
        this.b = new VideoEventContext();
        this.c = PlaybackState.PLAYBACK_STATE_STOPPED;
        this.g = "douyin+luna_streaming";
    }

    public final void LJJJLIIL(EventMapBuilder eventMapBuilder) {
        PlayMode playMode;
        InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) getService(InterfaceC2194801AoN.class);
        if (interfaceC2194751AoI == null || (playMode = interfaceC2194751AoI.getPlayMode()) == null) {
            playMode = PlayMode.LIST_LOOP;
        }
        eventMapBuilder.appendParam("play_mode", C2194691AoC.LJFF(playMode));
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) this.b.LIZIZ().LIZIZ);
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) this.a);
    }

    public final void LJJJLZIJ(long j) {
        if (100 <= j && j < 86400000 && this.d && this.e) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("duration", j);
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LJJJLIIL(eventMapBuilderNewBuilder);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            LJJJZ("play_time", mapBuilder);
        }
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onRegister(String namespace) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        super.onRegister(namespace);
        InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194661Ao9 != null) {
            interfaceC2194661Ao9.LJJJJI(this);
            interfaceC2194661Ao9.LJJJIL(this);
        }
        IMusicQueueListenerRegistry iMusicQueueListenerRegistry = (IMusicQueueListenerRegistry) getService(InterfaceC2194801AoN.class);
        if (iMusicQueueListenerRegistry != null) {
            iMusicQueueListenerRegistry.addMusicQueueListener(this);
        }
        ActivityStack.addAppBackGroundListener(this);
    }

    public final void LJJJLL(String str) {
        C2194521Anv c2194521Anv;
        MusicPermission musicPermission;
        Boolean downloadavailable;
        long j = this.b.LIZ().LIZ.LIZIZ;
        int i = 1;
        boolean zBooleanValue = false;
        if (100 <= j && j < 86400000) {
            String str2 = this.g;
            if (!Intrinsics.areEqual(str, "forward") && (Intrinsics.areEqual(str, "backward") || !ActivityStack.isAppBackGround())) {
                i = 0;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("is_background", i);
            eventMapBuilderNewBuilder.appendParam("audio_over_status", str);
            eventMapBuilderNewBuilder.appendParam("duration", j);
            eventMapBuilderNewBuilder.appendParam("copyright_type", str2);
            C2194581Ao1 c2194581Ao1 = this.f;
            Long dspStatus = null;
            if (c2194581Ao1 != null) {
                dspStatus = c2194581Ao1.getDspStatus();
            }
            C2194581Ao1 c2194581Ao12 = this.f;
            if ((c2194581Ao12 instanceof C2194521Anv) && (c2194521Anv = (C2194521Anv) c2194581Ao12) != null && (musicPermission = c2194521Anv.LJIJJ) != null && (downloadavailable = musicPermission.getDownloadavailable()) != null) {
                zBooleanValue = downloadavailable.booleanValue();
            }
            eventMapBuilderNewBuilder.appendParam("premium_type", C2195761Apv.LIZ(dspStatus, zBooleanValue));
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LJJJLIIL(eventMapBuilderNewBuilder);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNull(mapBuilder);
            LJJJZ("audio_over", mapBuilder);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0069  */
    @Override // X.InterfaceC2199061AvF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPlaybackStateChanged(com.ss.android.ugc.aweme.player.player.PlaybackState r22) {
        /*
            Method dump skipped, instructions count: 980
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2194461Anp.onPlaybackStateChanged(com.ss.android.ugc.aweme.player.player.PlaybackState):void");
    }

    public final void LJJJZ(String str, Map<String, String> map) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, map, "com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.videoevent.VideoEventLoggerService", "com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.videoevent.VideoEventLoggerService", "onEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    @Override // X.InterfaceC2194271AnW
    public final void LJIIZILJ(C2194581Ao1 dataSource, C1920200zxX c1920200zxX) {
        String id;
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        String id2 = dataSource.getId();
        C2194581Ao1 c2194581Ao1 = this.f;
        if (c2194581Ao1 != null) {
            id = c2194581Ao1.getId();
        } else {
            id = null;
        }
        if (!Intrinsics.areEqual(id2, id)) {
            return;
        }
        VideoEventContext videoEventContext = this.b;
        HashMap<String, String> eventData = C2194231AnS.LIZ(c1920200zxX);
        videoEventContext.getClass();
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        videoEventContext.LIZIZ().LIZIZ.putAll(eventData);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009d  */
    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCurrentDataSourceChanged(X.C2194581Ao1 r6, X.C18RH r7) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.player.player.PlaybackState r0 = com.ss.android.ugc.aweme.player.player.PlaybackState.PLAYBACK_STATE_STOPPED
            r5.c = r0
            com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.videoevent.VideoEventContext r4 = r5.b
            X.1Aoy r3 = r4.LIZ()
            X.1Aq5 r2 = r3.LIZ
            r0 = 0
            r2.LIZ = r0
            r3.LIZLLL = r0
            r3.LIZJ = r0
            r3.LIZIZ = r0
            r4.LIZLLL()
            if (r6 == 0) goto L43
            com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.videoevent.VideoEventContext r2 = r5.b
            java.util.HashMap r1 = r6.getLoggerExtras()
            X.0zxX r0 = r6.getRiskInfo()
            java.util.HashMap r1 = X.C2194231AnS.LIZJ(r1, r0)
            r2.getClass()
            java.lang.String r0 = "eventData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.videoevent.GlobalInfo r0 = r2.LIZIZ()
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r0.LIZIZ
            r0.clear()
            com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.videoevent.GlobalInfo r0 = r2.LIZIZ()
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r0.LIZIZ
            r0.putAll(r1)
        L43:
            r5.f = r6
            boolean r1 = r6 instanceof X.C2194521Anv
            r3 = 0
            if (r1 == 0) goto La4
            r0 = r6
        L4b:
            boolean r0 = X.C2193281Alv.LIZJ(r0)
            if (r0 == 0) goto La1
            java.lang.String r0 = "douyin_test_play"
        L53:
            r5.g = r0
            if (r1 == 0) goto L9f
            r0 = r6
            X.1Anv r0 = (X.C2194521Anv) r0
            if (r0 == 0) goto L9f
            com.ss.android.ugc.aweme.musicdsp.MDMediaStruct r0 = r0.LIZ
            if (r0 == 0) goto L9f
            java.lang.String r1 = r0.getMediaType()
        L64:
            java.lang.String r0 = "2"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L9d
            boolean r2 = r6 instanceof com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource
            if (r2 == 0) goto L9b
            r0 = r6
            X.1Anv r0 = (X.C2194521Anv) r0
            if (r0 == 0) goto L9b
            java.lang.String r1 = r0.LIZLLL
        L77:
            com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType r0 = com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType.UGC_VIDEO
            java.lang.String r0 = r0.getServerValue()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L9d
            if (r2 == 0) goto L8b
            X.1Anv r6 = (X.C2194521Anv) r6
            if (r6 == 0) goto L8b
            java.lang.String r3 = r6.LIZLLL
        L8b:
            com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType r0 = com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType.MV
            java.lang.String r0 = r0.getServerValue()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L9d
            r0 = 0
        L98:
            r5.e = r0
            return
        L9b:
            r1 = r3
            goto L77
        L9d:
            r0 = 1
            goto L98
        L9f:
            r1 = r3
            goto L64
        La1:
            java.lang.String r0 = "douyin+luna_streaming"
            goto L53
        La4:
            r0 = r3
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2194461Anp.onCurrentDataSourceChanged(X.1Ao1, X.18RH):void");
    }
}
