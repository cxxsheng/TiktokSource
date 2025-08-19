package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.chatroom.view.PreviewType;
import com.bytedance.android.livesdk.chatroom.view.SharePanelPreviewProgressBar;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import t.TimonTransmit;

/* renamed from: X.0s6A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618030s6A {
    public final InterfaceC1618050s6C LIZ;
    public View LIZIZ;
    public SimpleMediaView LIZJ;
    public HSImageView LIZLLL;
    public View LJ;
    public SharePanelPreviewProgressBar LJFF;
    public TextView LJI;
    public DouyinLoadingLayout LJII;
    public ImageView LJIIIIZZ;
    public PreviewType LJIIIZ;
    public final C1618070s6E LJIIJ;

    public C1618030s6A() {
        this(null);
    }

    public final void LIZIZ() {
        SimpleMediaView simpleMediaView = this.LIZJ;
        if (simpleMediaView != null) {
            simpleMediaView.pause();
        }
        View view = this.LJ;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIL(view);
        }
        SimpleMediaView simpleMediaView2 = this.LIZJ;
        if (simpleMediaView2 != null) {
            simpleMediaView2.unregisterVideoPlayListener(this.LJIIJ);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0s6E] */
    public C1618030s6A(InterfaceC1618050s6C interfaceC1618050s6C) {
        this.LIZ = interfaceC1618050s6C;
        this.LJIIIZ = PreviewType.UNKNOWN;
        this.LJIIJ = new IVideoPlayListener.Stub() { // from class: X.0s6E
            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onPrepare(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onPrepare(videoStateInquirer, playEntity);
                this.a.LIZJ(true);
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onRenderStart(videoStateInquirer, playEntity);
                this.a.LIZJ(false);
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoCompleted(videoStateInquirer, playEntity);
                InterfaceC1618050s6C interfaceC1618050s6C2 = this.a.LIZ;
                if (interfaceC1618050s6C2 != null) {
                    interfaceC1618050s6C2.LIZ();
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoPause(videoStateInquirer, playEntity);
                InterfaceC1618050s6C interfaceC1618050s6C2 = this.a.LIZ;
                if (interfaceC1618050s6C2 != null) {
                    interfaceC1618050s6C2.onPause();
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
                super.onProgressUpdate(videoStateInquirer, playEntity, i, i2);
                SharePanelPreviewProgressBar sharePanelPreviewProgressBar = this.a.LJFF;
                if (sharePanelPreviewProgressBar != null && i2 > 0) {
                    sharePanelPreviewProgressBar.a = ((i * 1.0f) / i2) * 100;
                    sharePanelPreviewProgressBar.invalidate();
                }
                TextView textView = this.a.LJI;
                if (textView != null) {
                    textView.setText(C1911507Ty.LIZJ(i));
                }
            }
        };
    }

    public final void LIZJ(boolean z) {
        if (z) {
            DouyinLoadingLayout douyinLoadingLayout = this.LJII;
            if (douyinLoadingLayout != null) {
                UtilityKotlinExtentionsKt.LJIL(douyinLoadingLayout);
            }
            DouyinLoadingLayout douyinLoadingLayout2 = this.LJII;
            if (douyinLoadingLayout2 != null) {
                douyinLoadingLayout2.LIZIZ();
                return;
            }
            return;
        }
        DouyinLoadingLayout douyinLoadingLayout3 = this.LJII;
        if (douyinLoadingLayout3 != null) {
            douyinLoadingLayout3.LIZJ();
        }
        DouyinLoadingLayout douyinLoadingLayout4 = this.LJII;
        if (douyinLoadingLayout4 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(douyinLoadingLayout4);
    }

    public final void LIZ(boolean z) {
        long j;
        SimpleMediaView simpleMediaView;
        if (PadConfigUtils.LIZJ() && (simpleMediaView = this.LIZJ) != null) {
            VideoContext.getVideoContext(simpleMediaView.getContext()).setScreenOrientation(OrientationUtils.LIZ());
        }
        InterfaceC1618050s6C interfaceC1618050s6C = this.LIZ;
        if (interfaceC1618050s6C != null) {
            interfaceC1618050s6C.onPlay();
        }
        SimpleMediaView simpleMediaView2 = this.LIZJ;
        if (simpleMediaView2 != null) {
            Runnable runnable = new Runnable() { // from class: X.0s6B
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1618030s6A c1618030s6A = this.a;
                    SimpleMediaView simpleMediaView3 = c1618030s6A.LIZJ;
                    if (simpleMediaView3 != null) {
                        simpleMediaView3.registerVideoPlayListener(c1618030s6A.LJIIJ);
                    }
                    SimpleMediaView simpleMediaView4 = this.a.LIZJ;
                    if (simpleMediaView4 != null) {
                        simpleMediaView4.play();
                    }
                    View view = this.a.LJ;
                    if (view != null) {
                        UtilityKotlinExtentionsKt.LJIJI(view);
                    }
                }
            };
            if (z) {
                j = 0;
            } else {
                j = 200;
            }
            TimonTransmit.android_view_View_postDelayed(simpleMediaView2, runnable, j);
        }
    }

    public final void LIZLLL(PreviewType previewType) {
        this.LJIIIZ = previewType;
        View view = this.LIZIZ;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIL(view);
        }
        int i = C0UNY.LIZ[previewType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    SimpleMediaView simpleMediaView = this.LIZJ;
                    if (simpleMediaView != null) {
                        UtilityKotlinExtentionsKt.LJIL(simpleMediaView);
                    }
                    SharePanelPreviewProgressBar sharePanelPreviewProgressBar = this.LJFF;
                    if (sharePanelPreviewProgressBar != null) {
                        UtilityKotlinExtentionsKt.LJIL(sharePanelPreviewProgressBar);
                    }
                    HSImageView hSImageView = this.LIZLLL;
                    if (hSImageView != null) {
                        UtilityKotlinExtentionsKt.LJIJI(hSImageView);
                    }
                    ImageView imageView = this.LJIIIIZZ;
                    if (imageView != null) {
                        UtilityKotlinExtentionsKt.LJIJI(imageView);
                    }
                    View view2 = this.LJ;
                    if (view2 != null) {
                        UtilityKotlinExtentionsKt.LJIJI(view2);
                    }
                    LIZJ(false);
                    return;
                }
                return;
            }
            HSImageView hSImageView2 = this.LIZLLL;
            if (hSImageView2 != null) {
                UtilityKotlinExtentionsKt.LJIL(hSImageView2);
            }
            ImageView imageView2 = this.LJIIIIZZ;
            if (imageView2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(imageView2);
            }
            SimpleMediaView simpleMediaView2 = this.LIZJ;
            if (simpleMediaView2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(simpleMediaView2);
            }
            View view3 = this.LJ;
            if (view3 != null) {
                UtilityKotlinExtentionsKt.LJIJI(view3);
            }
            SharePanelPreviewProgressBar sharePanelPreviewProgressBar2 = this.LJFF;
            if (sharePanelPreviewProgressBar2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(sharePanelPreviewProgressBar2);
            }
            LIZJ(false);
            return;
        }
        HSImageView hSImageView3 = this.LIZLLL;
        if (hSImageView3 != null) {
            UtilityKotlinExtentionsKt.LJIL(hSImageView3);
        }
        ImageView imageView3 = this.LJIIIIZZ;
        if (imageView3 != null) {
            UtilityKotlinExtentionsKt.LJIL(imageView3);
        }
        SimpleMediaView simpleMediaView3 = this.LIZJ;
        if (simpleMediaView3 != null) {
            UtilityKotlinExtentionsKt.LJIJI(simpleMediaView3);
        }
        View view4 = this.LJ;
        if (view4 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view4);
        }
        SharePanelPreviewProgressBar sharePanelPreviewProgressBar3 = this.LJFF;
        if (sharePanelPreviewProgressBar3 != null) {
            UtilityKotlinExtentionsKt.LJIJI(sharePanelPreviewProgressBar3);
        }
        LIZJ(false);
    }
}
