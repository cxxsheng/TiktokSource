package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.MDBackgroundPlayControllerService;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider;
import com.ss.android.ugc.aweme.player.MusicPlayerServiceProvider;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.ScaleType;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListenerRegistry;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Anj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194401Anj extends AbstractC2194381Anh implements InterfaceC2199061AvF, IMusicQueueListener {
    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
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

    public C2194401Anj() {
        super("custom");
    }

    @Override // X.AbstractC2194381Anh
    public final void LJIJI() {
        MDPageKey mDPageKey;
        String str;
        IMusicQueueListener iMusicQueueListener;
        C2194581Ao1 current;
        PageContext pageContext = this.b;
        if (pageContext != null && pageContext.b != null) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            IMusicPlayerServiceProvider iMusicPlayerServiceProviderLJIIZILJ = MusicPlayerServiceProvider.LJIIZILJ();
            PageContext pageContext2 = this.b;
            if (pageContext2 != null && (mDPageKey = pageContext2.b) != null && (str = C2191621AjF.LIZ(mDPageKey).LJ) != null) {
                this.a = str;
                ServiceCenter serviceCenter = ServiceCenter.LIZ;
                serviceCenter.getClass();
                InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, str);
                if (interfaceC2194661Ao9 != null) {
                    interfaceC2194661Ao9.LJFF(ScaleType.ASPECT_FILL);
                    interfaceC2194661Ao9.LJJJJI(this);
                }
                IMusicQueueListenerRegistry iMusicQueueListenerRegistry = (IMusicQueueListenerRegistry) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, str);
                if (iMusicQueueListenerRegistry != null) {
                    iMusicQueueListenerRegistry.addMusicQueueListener(this);
                }
                serviceCenter.LIZIZ(str, InterfaceC2195411ApM.class, iMusicPlayerServiceProviderLJIIZILJ.LJIIL(applicationContext));
                serviceCenter.LIZIZ(str, InterfaceC2197421Asb.class, new MDBackgroundPlayControllerService());
                serviceCenter.LIZIZ(str, InterfaceC2192601Akp.class, iMusicPlayerServiceProviderLJIIZILJ.LIZLLL(applicationContext));
                InterfaceC2195411ApM interfaceC2195411ApM = (InterfaceC2195411ApM) ServiceCenter.LIZLLL(InterfaceC2195411ApM.class, str);
                if (interfaceC2195411ApM != null) {
                    if ((interfaceC2195411ApM instanceof IMusicQueueListener) && (iMusicQueueListener = (IMusicQueueListener) interfaceC2195411ApM) != null) {
                        InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL = LJIILLIIL();
                        if (interfaceC2194801AoNLJIILLIIL != null) {
                            current = interfaceC2194801AoNLJIILLIIL.getCurrent();
                        } else {
                            current = null;
                        }
                        iMusicQueueListener.onCurrentDataSourceChanged(current, null);
                    }
                    interfaceC2195411ApM.LJJIII(true);
                    return;
                }
                return;
            }
            super.LJIJI();
            return;
        }
        super.LJIJI();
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
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIL(boolean r6, boolean r7) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.player.player.PageContext r0 = r5.b
            if (r0 == 0) goto La1
            com.ss.android.ugc.aweme.dsp.MDPageKey r0 = r0.b
            if (r0 == 0) goto La1
            X.1AjH r0 = X.C2191621AjF.LIZ(r0)
            java.lang.String r4 = r0.LJ
            if (r4 != 0) goto L14
            java.lang.String r4 = r5.a
            if (r4 == 0) goto La1
        L14:
            com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter r1 = com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter.LIZ
            java.lang.Class<X.1Asf> r0 = X.InterfaceC2197461Asf.class
            r1.getClass()
            com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter.LJFF(r0, r4)
            java.lang.Class<X.1ApM> r0 = X.InterfaceC2195411ApM.class
            com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter.LJFF(r0, r4)
            java.lang.Class<X.1Asb> r0 = X.InterfaceC2197421Asb.class
            com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter.LJFF(r0, r4)
            java.lang.Class<X.1Akp> r0 = X.InterfaceC2192601Akp.class
            com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter.LJFF(r0, r4)
            java.lang.Class<X.1Ao9> r0 = X.InterfaceC2194661Ao9.class
            X.1AwX r0 = com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter.LIZLLL(r0, r4)
            X.1AnL r0 = (X.InterfaceC2194161AnL) r0
            if (r0 == 0) goto L3a
            r0.LJJJJZ(r5)
        L3a:
            java.lang.Class<X.1AoN> r0 = X.InterfaceC2194801AoN.class
            X.1AwX r0 = com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter.LIZLLL(r0, r4)
            com.ss.android.ugc.aweme.player.queue.IMusicQueueListenerRegistry r0 = (com.ss.android.ugc.aweme.player.queue.IMusicQueueListenerRegistry) r0
            if (r0 == 0) goto L47
            r0.removeMusicQueueListener(r5)
        L47:
            java.lang.String r3 = "STOP_FROM_PAGE_EXIT"
            if (r6 != 0) goto L70
            X.1Ao1 r2 = r5.getCurrent()
            boolean r0 = r2 instanceof X.C2194521Anv
            r1 = 0
            if (r0 == 0) goto L60
            X.1Anv r2 = (X.C2194521Anv) r2
            if (r2 == 0) goto L60
            com.ss.android.ugc.aweme.musicdsp.MDMediaStruct r0 = r2.LIZ
            if (r0 == 0) goto L60
            java.lang.String r1 = r0.getMediaType()
        L60:
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L70
            java.lang.String r0 = "2"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L82
        L70:
            java.lang.Class<X.1Ao9> r0 = X.InterfaceC2194661Ao9.class
            X.1AwX r1 = com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter.LIZLLL(r0, r4)
            X.1Ao9 r1 = (X.InterfaceC2194661Ao9) r1
            if (r1 == 0) goto L82
            X.18RH r0 = new X.18RH
            r0.<init>(r3)
            r1.stop(r0)
        L82:
            if (r7 == 0) goto La1
            java.lang.Class<X.1Ao9> r0 = X.InterfaceC2194661Ao9.class
            X.1AwX r2 = com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter.LIZLLL(r0, r4)
            X.1Ao9 r2 = (X.InterfaceC2194661Ao9) r2
            if (r2 == 0) goto L9e
            com.ss.android.ugc.aweme.player.player.PlaybackState r1 = r2.LIZ()
            com.ss.android.ugc.aweme.player.player.PlaybackState r0 = com.ss.android.ugc.aweme.player.player.PlaybackState.PLAYBACK_STATE_STOPPED
            if (r1 == r0) goto L9e
            X.18RH r0 = new X.18RH
            r0.<init>(r3)
            r2.stop(r0)
        L9e:
            com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter.LJ(r4)
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2194401Anj.LJJIJIL(boolean, boolean):void");
    }
}
