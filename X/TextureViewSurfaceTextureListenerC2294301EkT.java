package X;

import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.backtrack.HighlightVideoPreviewView;
import com.bytedance.android.livesdk.chatroom.record.RecordPreviewMediaPlayerWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import java.io.IOException;

/* renamed from: X.1EkT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class TextureViewSurfaceTextureListenerC2294301EkT implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ HighlightVideoPreviewView a;

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public TextureViewSurfaceTextureListenerC2294301EkT(HighlightVideoPreviewView highlightVideoPreviewView) {
        this.a = highlightVideoPreviewView;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        MediaPlayer mediaPlayer = this.a.g;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            return true;
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        HighlightVideoPreviewView highlightVideoPreviewView = this.a;
        if (highlightVideoPreviewView.o == null) {
            return;
        }
        MediaPlayer mediaPlayer = highlightVideoPreviewView.g;
        if (mediaPlayer != null) {
            if (highlightVideoPreviewView.q) {
                mediaPlayer.reset();
            } else {
                highlightVideoPreviewView.LIZIZ();
            }
        } else {
            highlightVideoPreviewView.g = RecordPreviewMediaPlayerWrapper.create(highlightVideoPreviewView.getContext());
        }
        this.a.g.setSurface(new Surface(surfaceTexture));
        try {
            this.a.g.setIntOption(36, 1);
            this.a.g.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: X.1EkW
                @Override // com.ss.ttm.player.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    if (mediaPlayer2 == null) {
                        return;
                    }
                    HighlightVideoPreviewView highlightVideoPreviewView2 = this.a.a;
                    if (highlightVideoPreviewView2.k) {
                        highlightVideoPreviewView2.LIZJ();
                        return;
                    }
                    highlightVideoPreviewView2.LIZ(highlightVideoPreviewView2.n);
                    this.a.a.f.setProgress(100);
                    this.a.a.b.setVisibility(0);
                }
            });
            this.a.g.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: X.1EkV
                @Override // com.ss.ttm.player.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer2) {
                    float f;
                    if (mediaPlayer2 == null) {
                        return;
                    }
                    HighlightVideoPreviewView highlightVideoPreviewView2 = this.a.a;
                    highlightVideoPreviewView2.f6254m = true;
                    highlightVideoPreviewView2.n = mediaPlayer2.getDuration();
                    HighlightVideoPreviewView highlightVideoPreviewView3 = this.a.a;
                    int videoWidth = highlightVideoPreviewView3.g.getVideoWidth();
                    int videoHeight = highlightVideoPreviewView3.g.getVideoHeight();
                    if (videoWidth > 0) {
                        f = videoHeight / videoWidth;
                    } else {
                        f = 1.0f;
                    }
                    int width = (int) (highlightVideoPreviewView3.a.getWidth() * f);
                    ViewGroup.LayoutParams layoutParams = highlightVideoPreviewView3.a.getLayoutParams();
                    layoutParams.height = width;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(highlightVideoPreviewView3.a, layoutParams);
                    HighlightVideoPreviewView highlightVideoPreviewView4 = this.a.a;
                    if (highlightVideoPreviewView4.p) {
                        highlightVideoPreviewView4.LIZJ();
                    }
                    this.a.a.getClass();
                }
            });
            this.a.g.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: X.1EkX
                @Override // com.ss.ttm.player.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer2, int i3, int i4) {
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.release();
                    }
                    ToastUtil.centerToast(R.string.__res_0x7f11a457);
                    this.a.a.b.setVisibility(0);
                    this.a.a.getClass();
                    return false;
                }
            });
            if (!TextUtils.isEmpty(this.a.o.LIZ)) {
                this.a.o.getClass();
                HighlightVideoPreviewView highlightVideoPreviewView2 = this.a;
                highlightVideoPreviewView2.g.setDataSource(highlightVideoPreviewView2.getContext(), Uri.parse(this.a.o.LIZ));
                this.a.g.prepareAsync();
            }
            HighlightVideoPreviewView highlightVideoPreviewView3 = this.a;
            if (highlightVideoPreviewView3.f6255t == 2) {
                highlightVideoPreviewView3.b.setVisibility(8);
            } else {
                highlightVideoPreviewView3.b.setVisibility(0);
            }
            highlightVideoPreviewView3.c.setText("");
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bac3.HighlightVideoPreviewView$4", "onSurfaceTextureAvailable", "java/io/IOException", ProfileManager.VERSION);
            HighlightVideoPreviewView highlightVideoPreviewView4 = this.a;
            highlightVideoPreviewView4.g = null;
            highlightVideoPreviewView4.getClass();
            ToastUtil.centerToast(R.string.__res_0x7f11a457);
        }
    }
}
