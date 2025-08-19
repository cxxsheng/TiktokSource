package X;

import android.app.KeyguardManager;
import android.content.Context;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1AmE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2193471AmE extends AbstractC1363300lTJ implements InterfaceC2199061AvF, ActivityStack.OnAppBackGroundListener {
    public final ViewStub e;
    public int f;
    public boolean g;
    public final Context h;
    public final C20279914Gs i;
    public boolean j;
    public boolean k;
    public KeyguardManager l;

    /* renamed from: m, reason: collision with root package name */
    public RemoteImageView f4592m;

    public abstract Surface LJJ();

    public abstract void LJJI();

    public abstract void LJJIFFI(ViewGroup viewGroup);

    public abstract void LJJIII();

    public abstract void LJJIIJZLJL();

    public abstract void LJJIIZ(int i);

    public abstract String LJJIIZI();

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        this.k = false;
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

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
        LJJIIJZLJL();
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        TimonTransmit.android_view_View_postDelayed(this.e, new Runnable() { // from class: X.1AmK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean zIsKeyguardLocked;
                PlaybackState playbackStateLIZ;
                boolean z;
                AbstractC2194381Anh abstractC2194381AnhLJLLLL;
                KeyguardManager keyguardManager = this.a.l;
                boolean z2 = false;
                if (keyguardManager != null) {
                    zIsKeyguardLocked = keyguardManager.isKeyguardLocked();
                } else {
                    zIsKeyguardLocked = false;
                }
                InterfaceC2193541AmL interfaceC2193541AmL = this.a.a;
                if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null) {
                    playbackStateLIZ = abstractC2194381AnhLJLLLL.LIZ();
                } else {
                    playbackStateLIZ = null;
                }
                if (playbackStateLIZ == PlaybackState.PLAYBACK_STATE_PAUSED) {
                    z = true;
                } else {
                    z = false;
                }
                AbstractC2193471AmE abstractC2193471AmE = this.a;
                if (zIsKeyguardLocked && z) {
                    z2 = true;
                }
                abstractC2193471AmE.k = z2;
                if (z2) {
                    abstractC2193471AmE.LJJI();
                }
            }
        }, 500L);
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
        if (LJJII()) {
            LJJIJ(8);
        }
    }

    @Override // X.AbstractC1363300lTJ
    public final ViewGroup LJIJI() {
        View viewInflate = this.e.inflate();
        this.f4592m = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fam);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewInflate;
    }

    @Override // X.AbstractC1363300lTJ
    public final void LJIJJ() {
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        if (LJJII()) {
            InterfaceC2193541AmL interfaceC2193541AmL = this.a;
            if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null) {
                abstractC2194381AnhLJLLLL.LJII(this);
            }
            ActivityStack.removeAppBackGroundListener(this);
            this.l = null;
            LJJIII();
        }
    }

    @Override // X.AbstractC1363300lTJ, X.InterfaceC1384620m1h
    public final void onDetach() {
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        hide();
        InterfaceC2193541AmL interfaceC2193541AmL = this.a;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null) {
            abstractC2194381AnhLJLLLL.LJII(this);
        }
        ActivityStack.removeAppBackGroundListener(this);
    }

    @Override // X.AbstractC1363300lTJ
    public final void LJIJJLI() {
        KeyguardManager keyguardManager;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        if (LJIILL()) {
            InterfaceC2193541AmL interfaceC2193541AmL = this.a;
            if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null) {
                abstractC2194381AnhLJLLLL.LJIJ(this);
            }
            ActivityStack.addAppBackGroundListener(this);
            ViewGroup viewGroupLJIJI = this.d;
            if (viewGroupLJIJI == null) {
                viewGroupLJIJI = LJIJI();
                this.d = viewGroupLJIJI;
            }
            LJJIFFI(viewGroupLJIJI);
            if (this.l == null) {
                Object systemService = this.h.getSystemService("keyguard");
                if (systemService instanceof KeyguardManager) {
                    keyguardManager = (KeyguardManager) systemService;
                } else {
                    keyguardManager = null;
                }
                this.l = keyguardManager;
            }
        }
    }

    public final void LJIL() {
        Surface surfaceLJJ;
        InterfaceC2193541AmL interfaceC2193541AmL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIL;
        C1362700lSL c1362700lSL = InterfaceC2193541AmL.s0;
        InterfaceC2193541AmL interfaceC2193541AmL2 = this.a;
        c1362700lSL.getClass();
        if (C1362700lSL.LIZ(interfaceC2193541AmL2) && (surfaceLJJ = LJJ()) != null && surfaceLJJ.isValid() && (interfaceC2193541AmL = this.a) != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null && (interfaceC2194661Ao9LJIIL = abstractC2194381AnhLJLLLL.LJIIL()) != null) {
            interfaceC2194661Ao9LJIIL.setSurface(surfaceLJJ);
        }
    }

    public final boolean LJJII() {
        PlaybackState playbackStateLIZ;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        InterfaceC2193541AmL interfaceC2193541AmL = this.a;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null) {
            playbackStateLIZ = abstractC2194381AnhLJLLLL.LIZ();
        } else {
            playbackStateLIZ = null;
        }
        C1362700lSL c1362700lSL = InterfaceC2193541AmL.s0;
        InterfaceC2193541AmL interfaceC2193541AmL2 = this.a;
        c1362700lSL.getClass();
        if (C1362700lSL.LIZ(interfaceC2193541AmL2) && LJIILLIIL() && playbackStateLIZ != null) {
            if (playbackStateLIZ.isPlayingState() || playbackStateLIZ == PlaybackState.PLAYBACK_STATE_PAUSED) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    public AbstractC2193471AmE(ViewStub mVsVideoPlayer) {
        Intrinsics.checkNotNullParameter(mVsVideoPlayer, "mVsVideoPlayer");
        this.e = mVsVideoPlayer;
        this.f = -1;
        this.h = mVsVideoPlayer.getContext();
        this.i = new C20279914Gs();
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        if (!this.k && !this.j) {
            if (LJJII()) {
                LJJIJ(8);
            }
            this.j = false;
            return;
        }
        LJJIJ(0);
    }

    @Override // X.AbstractC1363300lTJ
    public void LJIIZILJ(C2194521Anv c2194521Anv) {
        int i;
        String str;
        UrlModel urlModel;
        List<String> urlList;
        LJJIIJ(c2194521Anv);
        RemoteImageView remoteImageView = this.f4592m;
        if (remoteImageView != null) {
            if (c2194521Anv != null && (urlModel = c2194521Anv.LJIILLIIL) != null && (urlList = urlModel.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            } else {
                str = null;
            }
            remoteImageView.setImageURI(str);
        }
        if (LJJII()) {
            i = 8;
        } else {
            i = 0;
        }
        LJJIJ(i);
    }

    @Override // X.AbstractC1363300lTJ
    public void LJIJ(C2194521Anv c2194521Anv) {
        String str;
        UrlModel urlModel;
        List<String> urlList;
        LJJIIJ(c2194521Anv);
        RemoteImageView remoteImageView = this.f4592m;
        if (remoteImageView != null) {
            if (c2194521Anv != null && (urlModel = c2194521Anv.LJIILLIIL) != null && (urlList = urlModel.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            } else {
                str = null;
            }
            remoteImageView.setImageURI(str);
        }
        LJJIJ(0);
    }

    public final void LJJIJ(final int i) {
        String songName;
        RemoteImageView remoteImageView;
        String strLJJIIZI = LJJIIZI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCoverVisibility ->  pos: ");
        sb.append(this.f);
        sb.append(", song: ");
        C2194521Anv c2194521Anv = this.c;
        if (c2194521Anv != null) {
            songName = c2194521Anv.getSongName();
        } else {
            songName = null;
        }
        sb.append(songName);
        sb.append(", state:");
        sb.append(i);
        sb.append(", ");
        sb.append(hashCode());
        Logger.d(strLJJIIZI, StringBuilderCache.release(sb));
        if (this.g) {
            if (i == 0 && (remoteImageView = this.f4592m) != null) {
                remoteImageView.setVisibility(i);
                return;
            }
            return;
        }
        if (i == 8) {
            RemoteImageView remoteImageView2 = this.f4592m;
            if (remoteImageView2 != null) {
                TimonTransmit.android_view_View_postDelayed(remoteImageView2, new Runnable() { // from class: X.1AmU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RemoteImageView remoteImageView3 = this.a.f4592m;
                        if (remoteImageView3 != null) {
                            remoteImageView3.setVisibility(i);
                        }
                    }
                }, 200L);
                return;
            }
            return;
        }
        RemoteImageView remoteImageView3 = this.f4592m;
        if (remoteImageView3 == null) {
            return;
        }
        remoteImageView3.setVisibility(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0154 A[PHI: r5
      0x0154: PHI (r5v3 int) = (r5v1 int), (r5v5 int), (r5v5 int), (r5v5 int) binds: [B:76:0x014c, B:15:0x001f, B:17:0x0025, B:19:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ(X.C2194521Anv r14) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2193471AmE.LJJIIJ(X.1Anv):void");
    }
}
