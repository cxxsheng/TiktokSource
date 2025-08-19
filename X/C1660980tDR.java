package X;

import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.base.model.HorizonModel;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.music.MusicPlayVM;
import com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tDR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1660980tDR extends BaseHorizonViewPresenter {
    public final MusicPlayVM i;
    public InterfaceC20076613aD j;
    public final List<IPlayListener> k;
    public final C20112313fy l;

    public final InterfaceC1662260tFV getMusicPlayer() {
        MusicPlayVM musicPlayVM = this.i;
        if (musicPlayVM != null && musicPlayVM.a) {
            return musicPlayVM.Yk1();
        }
        return null;
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void onUnbind() {
        InterfaceC1662260tFV musicPlayer = getMusicPlayer();
        if (musicPlayer != null) {
            musicPlayer.stop();
        }
    }

    public final void startMusic() {
        MusicPlayVM musicPlayVM;
        InterfaceC1662260tFV interfaceC1662260tFVYk1;
        if (this.j != null && (musicPlayVM = this.i) != null && (interfaceC1662260tFVYk1 = musicPlayVM.Yk1()) != null) {
            interfaceC1662260tFVYk1.LIZ(this.j);
        }
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void onBindInner$horizon_release(HorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.onBindInner$horizon_release(model);
        model.getClass();
        LJJIJIIJI(null);
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void onSelected(boolean z) {
        super.onSelected(z);
        if (this.j == null) {
            return;
        }
        if (z) {
            startMusic();
            return;
        }
        InterfaceC1662260tFV musicPlayer = getMusicPlayer();
        if (musicPlayer == null) {
            return;
        }
        musicPlayer.stop();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.13fy] */
    public C1660980tDR(HorizonParams params) {
        MusicPlayVM musicPlayVMLIZ;
        Fragment fragment;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        final ArrayList arrayList = new ArrayList();
        this.k = arrayList;
        this.l = new IPlayListener(arrayList) { // from class: X.13fy
            public final List<IPlayListener> a;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(arrayList, "listeners");
                this.a = arrayList;
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onBuffering(boolean z) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onBuffering(z);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onDecoderBuffering(boolean z) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onDecoderBuffering(z);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPausePlay(String str) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onPausePlay(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayCompleted(String str) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onPlayCompleted(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayCompletedFirstTime(String str) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onPlayCompletedFirstTime(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayFailed(MediaError mediaError) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onPlayFailed(mediaError);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayPause(String str) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onPlayPause(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayPrepare(String str) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onPlayPrepare(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayProgressChange(float f) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onPlayProgressChange(f);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayRelease(String str) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onPlayRelease(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayStop(String str) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onPlayStop(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlaying(String str) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onPlaying(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
            public final void onPreRenderReady(String str) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((OnPreRenderListener) it.next()).onPreRenderReady(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPreparePlay(String str) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onPreparePlay(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onRenderFirstFrame(playerFirstFrameEvent);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onRenderFirstFrameFromResume(String str) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onRenderFirstFrameFromResume(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onRenderReady(PlayerEvent playerEvent) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onRenderReady(playerEvent);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onResumePlay(String str) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onResumePlay(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onRetryOnError(MediaError mediaError) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onRetryOnError(mediaError);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onBufferedTimeMs(String str, long j) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onBufferedTimeMs(str, j);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onCompleteLoaded(String str, boolean z) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onCompleteLoaded(str, z);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onSeekEnd(String str, boolean z) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onSeekEnd(str, z);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onBuffering(String str, boolean z) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onBuffering(str, z);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onDecoderBuffering(String str, boolean z) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onDecoderBuffering(str, z);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayCompleted(String str, int i) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onPlayCompleted(str, i);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayFailed(String str, MediaError mediaError) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onPlayFailed(str, mediaError);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayStop(String str, JSONObject jSONObject) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onPlayStop(str, jSONObject);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onRenderFirstFrame(str, playerFirstFrameEvent);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onRetryOnError(String str, MediaError mediaError) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onRetryOnError(str, mediaError);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onBufferedPercent(String str, long j, int i) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onBufferedPercent(str, j, i);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onPlayerInternalEvent(str, i, jSONObject);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onSeekStart(String str, int i, float f) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onSeekStart(str, i, f);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onVideoBitrateChanged(str, iResolution, i);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onVideoSizeChanged(String str, int i, int i2) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onVideoSizeChanged(str, i, i2);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayProgressChange(String str, long j, long j2) {
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    ((IPlayListener) it.next()).onPlayProgressChange(str, j, j2);
                }
            }
        };
        FragmentActivity activity = params.LIZIZ;
        if (activity == null && ((fragment = params.getFragment()) == null || (activity = fragment.getActivity()) == null)) {
            InterfaceC1660220tCD interfaceC1660220tCDLIZLLL = params.LIZLLL();
            MusicPlayVM.e.getClass();
            musicPlayVMLIZ = C1660990tDS.LIZIZ(interfaceC1660220tCDLIZLLL);
        } else {
            MusicPlayVM.e.getClass();
            musicPlayVMLIZ = C1660990tDS.LIZ(activity);
        }
        this.i = musicPlayVMLIZ;
    }

    public final void LJJIJIIJI(InterfaceC20076613aD interfaceC20076613aD) {
        String key;
        String key2;
        MusicPlayVM musicPlayVM;
        InterfaceC20076613aD interfaceC20076613aD2 = this.j;
        if (interfaceC20076613aD2 != null && (key2 = interfaceC20076613aD2.getKey()) != null && (musicPlayVM = this.i) != null) {
            musicPlayVM.d.remove(key2);
        }
        this.j = interfaceC20076613aD;
        MusicPlayVM musicPlayVM2 = this.i;
        if (musicPlayVM2 != null && interfaceC20076613aD != null && (key = interfaceC20076613aD.getKey()) != null) {
            if (!musicPlayVM2.a) {
                musicPlayVM2.Yk1().LIZLLL(new InterfaceC20091213cZ() { // from class: X.0tD3
                    @Override // X.InterfaceC20091213cZ
                    public final /* synthetic */ Surface getSurface() {
                        return null;
                    }

                    @Override // X.InterfaceC20091213cZ
                    public final /* synthetic */ boolean isUseTextureViewDirectly() {
                        return false;
                    }

                    @Override // X.InterfaceC20091213cZ
                    public final /* synthetic */ boolean useForSharePlayer() {
                        return false;
                    }

                    @Override // X.InterfaceC20091213cZ
                    public final FrameLayout getPlayViewContainer() {
                        View rootView = this.a.getParams$horizon_release().getRootView();
                        if (rootView != null) {
                            return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.rtw);
                        }
                        return null;
                    }
                });
            }
            C20112313fy listener = this.l;
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (!musicPlayVM2.b) {
                musicPlayVM2.b = true;
                musicPlayVM2.Yk1().LJIIIZ(new C20180713r0(new C1662200tFP(musicPlayVM2.Yk1()), musicPlayVM2.d));
            }
            musicPlayVM2.d.put(key, listener);
        }
    }
}
