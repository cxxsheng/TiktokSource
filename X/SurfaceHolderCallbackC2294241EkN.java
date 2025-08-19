package X;

import android.net.Uri;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.backtrack.LiveVideoPreviewView;
import com.bytedance.android.livesdk.chatroom.backtrack.OnVideoPlayListener;
import com.bytedance.android.livesdk.chatroom.record.RecordPreviewMediaPlayerWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ttm.player.MediaPlayer;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.io.IOException;

/* renamed from: X.1EkN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class SurfaceHolderCallbackC2294241EkN implements SurfaceHolder.Callback {
    public AsyncContext _async_context;
    public final /* synthetic */ LiveVideoPreviewView a;

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        CallbackContextCarrier.restore(CallbackContextCarrier.replay(this._async_context));
    }

    public SurfaceHolderCallbackC2294241EkN(LiveVideoPreviewView liveVideoPreviewView) {
        this.a = liveVideoPreviewView;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        MediaPlayer mediaPlayer = this.a.h;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (surfaceHolder != null) {
            LiveVideoPreviewView liveVideoPreviewView = this.a;
            if (liveVideoPreviewView.o != null) {
                MediaPlayer mediaPlayer = liveVideoPreviewView.h;
                if (mediaPlayer != null) {
                    if (liveVideoPreviewView.enableReSet) {
                        mediaPlayer.reset();
                    } else {
                        liveVideoPreviewView.H1();
                    }
                } else {
                    liveVideoPreviewView.h = RecordPreviewMediaPlayerWrapper.create(liveVideoPreviewView.getContext());
                }
                this.a.h.setSurface(surfaceHolder.getSurface());
                try {
                    this.a.h.setIntOption(36, 1);
                    this.a.h.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: X.1EkP
                        @Override // com.ss.ttm.player.MediaPlayer.OnCompletionListener
                        public final void onCompletion(MediaPlayer mediaPlayer2) {
                            if (mediaPlayer2 == null) {
                                return;
                            }
                            LiveVideoPreviewView liveVideoPreviewView2 = this.a.a;
                            if (liveVideoPreviewView2.cyclePlay) {
                                liveVideoPreviewView2.I1();
                                return;
                            }
                            liveVideoPreviewView2.D1(liveVideoPreviewView2.n);
                            this.a.a.g.setProgress(100);
                            this.a.a.c.setVisibility(0);
                        }
                    });
                    this.a.h.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: X.1EkR
                        @Override // com.ss.ttm.player.MediaPlayer.OnPreparedListener
                        public final void onPrepared(MediaPlayer mediaPlayer2) {
                            if (mediaPlayer2 == null) {
                                return;
                            }
                            LiveVideoPreviewView liveVideoPreviewView2 = this.a.a;
                            liveVideoPreviewView2.l = true;
                            liveVideoPreviewView2.n = mediaPlayer2.getDuration();
                            LiveVideoPreviewView liveVideoPreviewView3 = this.a.a;
                            if (liveVideoPreviewView3.defaultShowTime) {
                                liveVideoPreviewView3.D1(0);
                            }
                            LiveVideoPreviewView liveVideoPreviewView4 = this.a.a;
                            if (liveVideoPreviewView4.isAutoPlay) {
                                liveVideoPreviewView4.I1();
                            }
                            OnVideoPlayListener onVideoPlayListener = this.a.a.playListener;
                            if (onVideoPlayListener != null) {
                                onVideoPlayListener.onPrepared();
                            }
                        }
                    });
                    this.a.h.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: X.1EkQ
                        @Override // com.ss.ttm.player.MediaPlayer.OnErrorListener
                        public final boolean onError(MediaPlayer mediaPlayer2, int i4, int i5) {
                            if (mediaPlayer2 != null) {
                                mediaPlayer2.release();
                            }
                            ToastUtil.centerToast(R.string.__res_0x7f11a457);
                            this.a.a.c.setVisibility(0);
                            OnVideoPlayListener onVideoPlayListener = this.a.a.playListener;
                            if (onVideoPlayListener != null) {
                                onVideoPlayListener.onError(String.valueOf(i4));
                            }
                            return false;
                        }
                    });
                    if (!TextUtils.isEmpty(this.a.o.LIZIZ)) {
                        LiveVideoPreviewView liveVideoPreviewView2 = this.a;
                        LiveVideoPreviewView.Data data = liveVideoPreviewView2.o;
                        if (data.LIZ == 1) {
                            liveVideoPreviewView2.h.setDataSource(liveVideoPreviewView2.getContext(), Uri.parse(this.a.o.LIZIZ));
                        } else {
                            liveVideoPreviewView2.h.setDataSource(data.LIZIZ);
                        }
                        this.a.h.prepareAsync();
                    }
                    LiveVideoPreviewView liveVideoPreviewView3 = this.a;
                    if (liveVideoPreviewView3.r == 2) {
                        liveVideoPreviewView3.c.setVisibility(8);
                    } else {
                        liveVideoPreviewView3.c.setVisibility(0);
                    }
                    liveVideoPreviewView3.f.setText("");
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bac3.LiveVideoPreviewView$4", "surcha1", "java/io/IOException", ProfileManager.VERSION);
                    LiveVideoPreviewView liveVideoPreviewView4 = this.a;
                    liveVideoPreviewView4.h = null;
                    OnVideoPlayListener onVideoPlayListener = liveVideoPreviewView4.playListener;
                    if (onVideoPlayListener != null) {
                        onVideoPlayListener.onError(BgAudioManagerClient.API_CALLBACK_EXCEPTION);
                    }
                    ToastUtil.centerToast(R.string.__res_0x7f11a457);
                }
            }
        }
    }
}
