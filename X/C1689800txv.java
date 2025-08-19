package X;

import Y.ARunnableS0S1100200_40;
import Y.ARunnableS369S0100000_33;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0txv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689800txv implements OnUIPlayListener {
    public OnUIPlayListener a;
    public OnUIPlayListener b;
    public final WeakReference<C13ZJ> c;

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
        OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreRenderSessionMissed(String str) {
        OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
    }

    public final OnUIPlayListener LIZ() {
        OnUIPlayListener onUIPlayListener = this.b;
        if (onUIPlayListener == null) {
            return null;
        }
        return onUIPlayListener;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final OnUIPlayListener getWrapperedListener() {
        OnUIPlayListener onUIPlayListener = this.a;
        if (onUIPlayListener == null) {
            return null;
        }
        return onUIPlayListener;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(boolean z) {
        OnUIPlayListener onUIPlayListener = this.a;
        if (onUIPlayListener != null) {
            onUIPlayListener.onBuffering(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(boolean z) {
        OnUIPlayListener onUIPlayListener = this.a;
        if (onUIPlayListener != null) {
            onUIPlayListener.onDecoderBuffering(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(float f) {
        OnUIPlayListener onUIPlayListener = this.a;
        if (onUIPlayListener != null) {
            onUIPlayListener.onPlayProgressChange(f);
        }
    }

    public C1689800txv(C13ZJ c13zj) {
        this.c = new WeakReference<>(c13zj);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onPausePlay(str);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onPausePlay(str);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onPausePlay(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(String str) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onPlayPause(str);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onPlayPause(str);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onPlayPause(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onPlayPrepare(str);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onPlayPrepare(str);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onPlayPrepare(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepared(String str) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onPlayPrepared(str);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onPlayPrepared(str);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onPlayPrepared(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayRelease(String str) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onPlayRelease(str);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onPlayRelease(str);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onPlayRelease(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrameFromResume(String str) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onRenderFirstFrameFromResume(str);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onRenderFirstFrameFromResume(str);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onRenderFirstFrameFromResume(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onResumePlay(str);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onResumePlay(str);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onResumePlay(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onPlayCompletedFirstTime(str);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onPlayCompletedFirstTime(str);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onPlayCompletedFirstTime(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onPlaying(str);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onPlaying(str);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onPlaying(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onPreparePlay(str);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onPreparePlay(str);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onPreparePlay(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str = c13zj.e;
        String str2 = c13zj.f;
        if (playerFirstFrameEvent.getId() != null && playerFirstFrameEvent.getId().equals(str)) {
            OnUIPlayListener onUIPlayListener = this.a;
            if (onUIPlayListener != null) {
                onUIPlayListener.onRenderFirstFrame(playerFirstFrameEvent);
                return;
            }
            return;
        }
        if (playerFirstFrameEvent.getId() != null && playerFirstFrameEvent.getId().equals(str2)) {
            OnUIPlayListener onUIPlayListener2 = this.b;
            if (onUIPlayListener2 == null) {
                return;
            }
            onUIPlayListener2.onRenderFirstFrame(playerFirstFrameEvent);
            return;
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onRenderFirstFrame(playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderReady(PlayerEvent playerEvent) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str = c13zj.e;
        String str2 = c13zj.f;
        if (!TextUtils.isEmpty(playerEvent.LIZ) && playerEvent.LIZ.equals(str)) {
            OnUIPlayListener onUIPlayListener = this.a;
            if (onUIPlayListener != null) {
                onUIPlayListener.onRenderReady(playerEvent);
                return;
            }
            return;
        }
        if (!TextUtils.isEmpty(playerEvent.LIZ) && playerEvent.LIZ.equals(str2)) {
            OnUIPlayListener onUIPlayListener2 = this.b;
            if (onUIPlayListener2 == null) {
                return;
            }
            onUIPlayListener2.onRenderReady(playerEvent);
            return;
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onRenderReady(playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(MediaError mediaError) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str = c13zj.e;
        String str2 = c13zj.f;
        String str3 = mediaError.sourceId;
        if (str3 != null && str3.equals(str)) {
            OnUIPlayListener onUIPlayListener = this.a;
            if (onUIPlayListener != null) {
                onUIPlayListener.onRetryOnError(mediaError);
                return;
            }
            return;
        }
        String str4 = mediaError.sourceId;
        if (str4 != null && str4.equals(str2)) {
            OnUIPlayListener onUIPlayListener2 = this.b;
            if (onUIPlayListener2 == null) {
                return;
            }
            onUIPlayListener2.onRetryOnError(mediaError);
            return;
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onRetryOnError(mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        C13ZJ c13zj = this.c.get();
        if (c13zj != null) {
            if (c13zj.LJJJLL()) {
                if (c13zj.s.getWrapperedListener() != null) {
                    c13zj.s.getWrapperedListener().onPlayCompleted(str);
                }
            } else {
                if (str.equals(c13zj.e)) {
                    c13zj.l = 0;
                    if (c13zj.s.getWrapperedListener() == null) {
                        return;
                    }
                    c13zj.s.getWrapperedListener().onPlayCompleted(str);
                    return;
                }
                if (str.equals(c13zj.f) && c13zj.s.LIZ() != null) {
                    c13zj.s.LIZ().onPlayCompleted(str);
                }
                c13zj.x.post(new ARunnableS369S0100000_33(c13zj, 5));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(MediaError mediaError) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str = c13zj.e;
        String str2 = c13zj.f;
        String str3 = mediaError.sourceId;
        if (str3 != null && str3.equals(str)) {
            OnUIPlayListener onUIPlayListener = this.a;
            if (onUIPlayListener != null) {
                onUIPlayListener.onPlayFailed(mediaError);
                return;
            }
            return;
        }
        String str4 = mediaError.sourceId;
        if (str4 != null && str4.equals(str2)) {
            OnUIPlayListener onUIPlayListener2 = this.b;
            if (onUIPlayListener2 == null) {
                return;
            }
            onUIPlayListener2.onPlayFailed(mediaError);
            return;
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onPlayFailed(mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onPlayStop(str);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onPlayStop(str);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onPlayStop(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSpeedChanged(String str, float f) {
        OnUIPlayListener onUIPlayListener = this.a;
        if (onUIPlayListener != null) {
            onUIPlayListener.onSpeedChanged(str, f);
        }
        OnUIPlayListener onUIPlayListener2 = this.b;
        if (onUIPlayListener2 != null) {
            onUIPlayListener2.onSpeedChanged(str, f);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedTimeMs(String str, long j) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onBufferedTimeMs(str, j);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onBufferedTimeMs(str, j);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onBufferedTimeMs(str, j);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onBuffering(str, z);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onBuffering(str, z);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onBuffering(str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onCompleteLoaded(String str, boolean z) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onCompleteLoaded(str, z);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onCompleteLoaded(str, z);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onCompleteLoaded(str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onDecoderBuffering(str, z);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onDecoderBuffering(str, z);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onDecoderBuffering(str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onMaskInfoCallback(str, barrageMaskData);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onMaskInfoCallback(str, barrageMaskData);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onMaskInfoCallback(str, barrageMaskData);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onPlayCompletedFirstTime(str, playerEvent);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onPlayCompletedFirstTime(str, playerEvent);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onPlayCompletedFirstTime(str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onPlayFailed(str, mediaError);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onPlayFailed(str, mediaError);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onPlayFailed(str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, boolean z) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onPlayStop(str, z);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onPlayStop(str, z);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onPlayStop(str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str, PlayerEvent playerEvent) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onPlaying(str, playerEvent);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onPlaying(str, playerEvent);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onPlaying(str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str, PlayerEvent playerEvent) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onPreparePlay(str, playerEvent);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onPreparePlay(str, playerEvent);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onPreparePlay(str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onRenderFirstFrame(str, playerFirstFrameEvent);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onRenderFirstFrame(str, playerFirstFrameEvent);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onRenderFirstFrame(str, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(String str, MediaError mediaError) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onRetryOnError(str, mediaError);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onRetryOnError(str, mediaError);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onRetryOnError(str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekEnd(String str, boolean z) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onSeekEnd(str, z);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onSeekEnd(str, z);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onSeekEnd(str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str, PlayerEvent playerEvent) {
        C13ZJ c13zj = this.c.get();
        if (c13zj != null) {
            if (c13zj.g && !str.equals(c13zj.e)) {
                if (c13zj.s.getWrapperedListener() != null) {
                    c13zj.s.getWrapperedListener().onPausePlay(c13zj.e, playerEvent);
                }
                if (str.equals(c13zj.f) && c13zj.s.LIZ() != null) {
                    c13zj.s.LIZ().onPausePlay(str, playerEvent);
                    return;
                }
                return;
            }
            if (c13zj.s.getWrapperedListener() == null) {
                return;
            }
            c13zj.s.getWrapperedListener().onPausePlay(str, playerEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str, int i) {
        C13ZJ c13zj = this.c.get();
        if (c13zj != null) {
            if (c13zj.LJJJLL()) {
                if (c13zj.s.getWrapperedListener() != null) {
                    c13zj.s.getWrapperedListener().onPlayCompleted(str, i);
                    return;
                }
                return;
            }
            if (str.equals(c13zj.e)) {
                c13zj.l = 0;
                if (c13zj.s.getWrapperedListener() != null) {
                    c13zj.s.getWrapperedListener().onPlayCompleted(str, i);
                }
            }
            if (!str.equals(c13zj.f) || c13zj.s.LIZ() == null) {
                return;
            }
            c13zj.s.LIZ().onPlayCompleted(str, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str, PlayerEvent playerEvent) {
        C13ZJ c13zj = this.c.get();
        if (c13zj != null) {
            if (c13zj.g && !str.equals(c13zj.e)) {
                if (c13zj.s.getWrapperedListener() != null) {
                    c13zj.s.getWrapperedListener().onResumePlay(c13zj.e, playerEvent);
                }
                if (str.equals(c13zj.f) && c13zj.s.LIZ() != null) {
                    c13zj.s.LIZ().onResumePlay(str, playerEvent);
                    return;
                }
                return;
            }
            if (c13zj.s.getWrapperedListener() == null) {
                return;
            }
            c13zj.s.getWrapperedListener().onResumePlay(str, playerEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedPercent(String str, long j, int i) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onBufferedPercent(str, j, i);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onBufferedPercent(str, j, i);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onBufferedPercent(str, j, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onManualResolutionChanged(str, manualResolution, i);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onManualResolutionChanged(str, manualResolution, i);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onManualResolutionChanged(str, manualResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, final long j, final long j2) {
        final C13ZJ c13zj = this.c.get();
        if (c13zj != null) {
            if (c13zj.LJJJLL()) {
                if (c13zj.s.getWrapperedListener() != null) {
                    c13zj.s.getWrapperedListener().onPlayProgressChange(str, j, j2);
                }
                c13zj.x.post(new Runnable() { // from class: X.0txw
                    @Override // java.lang.Runnable
                    public final void run() {
                        C13ZJ c13zj2 = c13zj;
                        long j3 = j2;
                        long j4 = j;
                        c13zj2.h = j3;
                        c13zj2.k = j4;
                    }
                });
                return;
            }
            c13zj.x.post(new ARunnableS0S1100200_40(c13zj, j2, j, str, 0));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onPlayerInternalEvent(str, i, jSONObject);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onPlayerInternalEvent(str, i, jSONObject);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onPlayerInternalEvent(str, i, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekStart(String str, int i, float f) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onSeekStart(str, i, f);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onSeekStart(str, i, f);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onSeekStart(str, i, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onVideoBitrateChanged(str, iResolution, i);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onVideoBitrateChanged(str, iResolution, i);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onVideoBitrateChanged(str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoSizeChanged(String str, int i, int i2) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onVideoSizeChanged(str, i, i2);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onVideoSizeChanged(str, i, i2);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onVideoSizeChanged(str, i, i2);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onBuffering(str, z, playerEvent);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onBuffering(str, z, playerEvent);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onBuffering(str, z, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onDecoderBuffering(str, z, playerEvent);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onDecoderBuffering(str, z, playerEvent);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onDecoderBuffering(str, z, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onPlayFailed(str, mediaError, playerEvent);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onPlayFailed(str, mediaError, playerEvent);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onPlayFailed(str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
        C13ZJ c13zj = this.c.get();
        if (c13zj == null) {
            return;
        }
        String str2 = c13zj.e;
        String str3 = c13zj.f;
        if (str != null) {
            if (str.equals(str2)) {
                OnUIPlayListener onUIPlayListener = this.a;
                if (onUIPlayListener != null) {
                    onUIPlayListener.onPlayStop(str, jSONObject, playerEvent);
                    return;
                }
                return;
            }
            if (str.equals(str3)) {
                OnUIPlayListener onUIPlayListener2 = this.b;
                if (onUIPlayListener2 == null) {
                    return;
                }
                onUIPlayListener2.onPlayStop(str, jSONObject, playerEvent);
                return;
            }
        }
        OnUIPlayListener onUIPlayListener3 = this.a;
        if (onUIPlayListener3 == null) {
            return;
        }
        onUIPlayListener3.onPlayStop(str, jSONObject, playerEvent);
    }
}
