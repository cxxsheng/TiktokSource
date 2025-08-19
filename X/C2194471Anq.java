package X;

import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService;
import com.ss.android.ugc.aweme.player.plugin.event.AudioEventLoggerService;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListenerRegistry;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Anq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2194471Anq extends C2195731Aps implements InterfaceC2192231AkE, InterfaceC2199061AvF, IMusicQueueListener, InterfaceC2199991Awk, ActivityStack.OnAppBackGroundListener, InterfaceC2194271AnW {
    public final AudioEventLoggerService a;
    public final C2194461Anp b;
    public InterfaceC2199861AwX c;

    public void LJIILL(PageContext pageContext) {
    }

    public void LJJIJIIJI(IAudioLoggerEventService.AudioEventLoggerListener audioEventLoggerListener) {
    }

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

    public void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean pause(C18RH c18rh) {
        return false;
    }

    public boolean play(C18RH c18rh) {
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

    public AudioEventLoggerService LJJJLL() {
        return this.a;
    }

    public C2194461Anp LJJJLZIJ() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService
    public final void LJ() {
        if (this.c instanceof AudioEventLoggerService) {
            LJJJLL().LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService
    public final void LJIJI() {
        if (this.c instanceof AudioEventLoggerService) {
            LJJJLL().LJIJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService
    public final void LJIJJLI() {
        if (this.c instanceof AudioEventLoggerService) {
            LJJJLL().LJIJJLI();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService
    public final void LJJIFFI() {
        if (this.c instanceof AudioEventLoggerService) {
            LJJJLL().LJJIFFI();
        }
    }

    @Override // X.InterfaceC2192231AkE
    public final void LJJJJLI() {
        if (this.c instanceof AudioEventLoggerService) {
            LJJJLL().f = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        ActivityStack.OnAppBackGroundListener onAppBackGroundListener;
        InterfaceC2199861AwX interfaceC2199861AwX = this.c;
        if ((interfaceC2199861AwX instanceof ActivityStack.OnAppBackGroundListener) && (onAppBackGroundListener = (ActivityStack.OnAppBackGroundListener) interfaceC2199861AwX) != null) {
            onAppBackGroundListener.onAppBackground();
        }
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        ActivityStack.OnAppBackGroundListener onAppBackGroundListener;
        InterfaceC2199861AwX interfaceC2199861AwX = this.c;
        if ((interfaceC2199861AwX instanceof ActivityStack.OnAppBackGroundListener) && (onAppBackGroundListener = (ActivityStack.OnAppBackGroundListener) interfaceC2199861AwX) != null) {
            onAppBackGroundListener.onAppForeground();
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
        if (this.c instanceof C2194461Anp) {
            LJJJLZIJ().onCompletion();
        }
    }

    @Override // X.InterfaceC2192231AkE
    public final void onShow() {
        C2194461Anp c2194461AnpLJJJLZIJ = LJJJLZIJ();
        c2194461AnpLJJJLZIJ.d = true;
        c2194461AnpLJJJLZIJ.b.LIZLLL();
    }

    @Override // X.InterfaceC2192231AkE
    public final void onHide() {
        PlaybackState playbackStateLIZ;
        if (this.c instanceof C2194461Anp) {
            C2194461Anp c2194461AnpLJJJLZIJ = LJJJLZIJ();
            c2194461AnpLJJJLZIJ.getClass();
            InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) c2194461AnpLJJJLZIJ.getService(InterfaceC2194661Ao9.class);
            if (interfaceC2194661Ao9 != null && (playbackStateLIZ = interfaceC2194661Ao9.LIZ()) != null && playbackStateLIZ.isPlayingState()) {
                c2194461AnpLJJJLZIJ.LJJJLZIJ(c2194461AnpLJJJLZIJ.b.LIZJ(ActivityStack.isAppBackGround()));
            }
            c2194461AnpLJJJLZIJ.d = false;
        }
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onUnRegister() {
        super.onUnRegister();
        InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194661Ao9 != null) {
            interfaceC2194661Ao9.LJJJJZ(this);
            interfaceC2194661Ao9.LJJ(this);
        }
        IMusicQueueListenerRegistry iMusicQueueListenerRegistry = (IMusicQueueListenerRegistry) getService(InterfaceC2194801AoN.class);
        if (iMusicQueueListenerRegistry != null) {
            iMusicQueueListenerRegistry.removeMusicQueueListener(this);
        }
        InterfaceC2195421ApN interfaceC2195421ApN = (InterfaceC2195421ApN) getService(InterfaceC2195421ApN.class);
        if (interfaceC2195421ApN != null) {
            interfaceC2195421ApN.LJJIJIL(this);
        }
        ActivityStack.removeAppBackGroundListener(this);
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

    @Override // com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService
    public final void LJJJJJ(Map<String, String> eventData) {
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        if (this.c instanceof AudioEventLoggerService) {
            LJJJLL().LJJJJJ(eventData);
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        InterfaceC2199061AvF interfaceC2199061AvF;
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        InterfaceC2199861AwX interfaceC2199861AwX = this.c;
        if ((interfaceC2199861AwX instanceof InterfaceC2199061AvF) && (interfaceC2199061AvF = (InterfaceC2199061AvF) interfaceC2199861AwX) != null) {
            interfaceC2199061AvF.onPlaybackStateChanged(currentState);
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        InterfaceC2199061AvF interfaceC2199061AvF;
        Intrinsics.checkNotNullParameter(seekState, "seekState");
        InterfaceC2199861AwX interfaceC2199861AwX = this.c;
        if ((interfaceC2199861AwX instanceof InterfaceC2199061AvF) && (interfaceC2199061AvF = (InterfaceC2199061AvF) interfaceC2199861AwX) != null) {
            interfaceC2199061AvF.onSeekStateChanged(seekState);
        }
    }

    public C2194471Anq(HashMap<String, String> map) {
        AudioEventLoggerService audioEventLoggerService;
        C2194461Anp c2194461Anp;
        if (map == null) {
            audioEventLoggerService = new AudioEventLoggerService(null);
        } else {
            audioEventLoggerService = new AudioEventLoggerService(map);
        }
        this.a = audioEventLoggerService;
        if (map == null) {
            c2194461Anp = new C2194461Anp(null);
        } else {
            c2194461Anp = new C2194461Anp(map);
        }
        this.b = c2194461Anp;
    }

    public C2195731Aps LJJJLIIL(C2194581Ao1 c2194581Ao1) {
        if (c2194581Ao1 instanceof C2194521Anv) {
            C2194521Anv c2194521Anv = (C2194521Anv) c2194581Ao1;
            if (!Intrinsics.areEqual(c2194521Anv.LIZLLL, "3") && !Intrinsics.areEqual(c2194521Anv.LIZLLL, "4") && !Intrinsics.areEqual(c2194521Anv.LIZLLL, NetMediaType.TRACK.getServerValue())) {
                return LJJJLZIJ();
            }
            return LJJJLL();
        }
        return LJJJLL();
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onRegister(String ns) {
        Intrinsics.checkNotNullParameter(ns, "ns");
        super.onRegister(ns);
        InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194661Ao9 != null) {
            interfaceC2194661Ao9.LJJJJI(this);
            interfaceC2194661Ao9.LJJJIL(this);
        }
        IMusicQueueListenerRegistry iMusicQueueListenerRegistry = (IMusicQueueListenerRegistry) getService(InterfaceC2194801AoN.class);
        if (iMusicQueueListenerRegistry != null) {
            iMusicQueueListenerRegistry.addMusicQueueListener(this);
        }
        InterfaceC2195421ApN interfaceC2195421ApN = (InterfaceC2195421ApN) getService(InterfaceC2195421ApN.class);
        if (interfaceC2195421ApN != null) {
            interfaceC2195421ApN.LJJIIJZLJL(this);
        }
        ActivityStack.addAppBackGroundListener(this);
        LJJJLL().LJJLJ(ns);
        LJJJLZIJ().LJJL(ns);
    }

    @Override // X.InterfaceC2194271AnW
    public final void LJIIZILJ(C2194581Ao1 dataSource, C1920200zxX c1920200zxX) {
        InterfaceC2194271AnW interfaceC2194271AnW;
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        InterfaceC2199861AwX interfaceC2199861AwX = this.c;
        if ((interfaceC2199861AwX instanceof InterfaceC2194271AnW) && (interfaceC2194271AnW = (InterfaceC2194271AnW) interfaceC2199861AwX) != null) {
            interfaceC2194271AnW.LJIIZILJ(dataSource, c1920200zxX);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        IMusicQueueListener iMusicQueueListener;
        InterfaceC2199861AwX interfaceC2199861AwXLJJJLIIL = LJJJLIIL(c2194581Ao1);
        this.c = interfaceC2199861AwXLJJJLIIL;
        if ((interfaceC2199861AwXLJJJLIIL instanceof IMusicQueueListener) && (iMusicQueueListener = (IMusicQueueListener) interfaceC2199861AwXLJJJLIIL) != null) {
            iMusicQueueListener.onCurrentDataSourceChanged(c2194581Ao1, c18rh);
        }
    }
}
