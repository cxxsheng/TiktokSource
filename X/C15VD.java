package X;

import Y.ACListenerS43S0100000_6;
import Y.ATListenerS647S0100000_42;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.ECStatusView;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoView;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.Error;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15VD, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15VD extends TransitionViewHolder implements InterfaceC20268814Cl, C0DS2 {
    public final ECVideoView a;
    public ECVideoView b;
    public ECVideoPlayer c;
    public final TextView d;
    public final TextView e;
    public final SeekBar f;
    public final ImageView g;
    public final ImageView h;
    public final View i;
    public final ECStatusView j;
    public boolean k;

    @Override // X.InterfaceC20268814Cl
    public final void onError(Error error) {
    }

    @Override // X.InterfaceC20268814Cl
    public final void onIdle() {
    }

    @Override // X.InterfaceC20268814Cl
    public final void onRelease() {
    }

    @Override // X.InterfaceC20268814Cl
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC20268814Cl
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC20268814Cl
    public final void onBuffering() {
        this.j.showLoading();
    }

    @Override // X.InterfaceC20268814Cl
    public final void onPaused() {
        this.h.setVisibility(0);
    }

    @Override // X.InterfaceC20268814Cl
    public final void onPlayCompleted() {
        this.h.setVisibility(0);
    }

    @Override // X.InterfaceC20268814Cl
    public final void onPreparing() {
        this.j.showLoading();
    }

    @Override // X.C0DS2
    public final void onViewAttachedToWindow() {
        ECVideoPlayer eCVideoPlayer = this.c;
        if (eCVideoPlayer != null) {
            eCVideoPlayer.LJIIJJI();
        }
    }

    @Override // X.C0DS2
    public final void onViewDetachedFromWindow() {
        ECVideoPlayer eCVideoPlayer = this.c;
        if (eCVideoPlayer != null) {
            eCVideoPlayer.LJIIJ();
        }
    }

    @Override // X.C0DS2
    public final void LJJJ() {
        ECVideoView eCVideoView;
        this.a.LIZIZ();
        ECVideoPlayer eCVideoPlayer = this.c;
        if (eCVideoPlayer != null && (eCVideoView = this.b) != null) {
            eCVideoView.setPlayer(eCVideoPlayer);
        }
        ECVideoPlayer eCVideoPlayer2 = this.c;
        if (eCVideoPlayer2 != null) {
            eCVideoPlayer2.LJIILIIL(this);
        }
        this.c = null;
    }

    @Override // X.InterfaceC20268814Cl
    public final void onPlaying() {
        TextView textView = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" / ");
        ECVideoPlayer eCVideoPlayer = this.c;
        int duration = 0;
        if (eCVideoPlayer != null) {
            TTVideoEngine tTVideoEngine = eCVideoPlayer.b;
            if (tTVideoEngine != null) {
                duration = tTVideoEngine.getDuration();
            }
            duration /= 1000;
        }
        sb.append(C347140DcT.LIZIZ(duration));
        textView.setText(StringBuilderCache.release(sb));
        this.h.setVisibility(8);
        this.j.reset();
    }

    @Override // X.C0DS2
    public final void d2(C15U7 galleryECVideoViewModel) {
        ECVideoPlayer player;
        boolean z;
        Intrinsics.checkNotNullParameter(galleryECVideoViewModel, "galleryECVideoViewModel");
        LJJJ();
        ECVideoView eCVideoView = galleryECVideoViewModel.LIZLLL;
        this.b = eCVideoView;
        if (eCVideoView != null) {
            player = eCVideoView.getPlayer();
        } else {
            player = null;
        }
        this.c = player;
        ECVideoView eCVideoView2 = this.b;
        if (eCVideoView2 != null) {
            eCVideoView2.LIZIZ();
        }
        ECVideoPlayer eCVideoPlayer = this.c;
        if (eCVideoPlayer != null) {
            this.a.setPlayer(eCVideoPlayer);
        }
        ECVideoPlayer eCVideoPlayer2 = this.c;
        if (eCVideoPlayer2 != null) {
            eCVideoPlayer2.LIZ(this);
        }
        ImageView imageView = this.g;
        ECVideoPlayer eCVideoPlayer3 = this.c;
        if (eCVideoPlayer3 != null && !eCVideoPlayer3.k) {
            z = true;
        } else {
            z = false;
        }
        imageView.setSelected(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15VD(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.had);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ECVideoView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2om_res_0x7f0aba5a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2ol_res_0x7f0aba59);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.s9g);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        SeekBar seekBar = (SeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.f = seekBar;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mk__res_0x7f0a54ef);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.g = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.g1z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rmz);
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        ECStatusView eCStatusView = (ECStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mf2);
        this.j = eCStatusView;
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = new SeekBar.OnSeekBarChangeListener() { // from class: X.15VG
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar2) {
                ECVideoPlayer eCVideoPlayer;
                C15VD c15vd = this.a;
                c15vd.k = true;
                ECVideoPlayer eCVideoPlayer2 = c15vd.c;
                if (eCVideoPlayer2 != null && eCVideoPlayer2.h.LIZLLL == 0 && (eCVideoPlayer = this.a.c) != null) {
                    eCVideoPlayer.LJIIJJI();
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar2) {
                String strLIZIZ;
                int progress;
                ECVideoPlayer eCVideoPlayer = this.a.c;
                if (eCVideoPlayer != null) {
                    if (seekBar2 != null) {
                        progress = seekBar2.getProgress();
                    } else {
                        progress = 0;
                    }
                    eCVideoPlayer.LJIILJJIL(progress);
                }
                TextView textView = this.a.d;
                if (seekBar2 != null) {
                    strLIZIZ = C347140DcT.LIZIZ(seekBar2.getProgress() / 1000);
                } else {
                    strLIZIZ = null;
                }
                textView.setText(strLIZIZ);
                this.a.k = false;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar2, int i, boolean z) {
                if (z) {
                    this.a.f.setProgress(i);
                    this.a.d.setText(C347140DcT.LIZIZ(i / 1000));
                }
            }
        };
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        eCStatusView.setEmptyViewAndErrorView(context, null, null);
        getTransitionLayout().addTransitionListener(new TransitionListener() { // from class: X.15VH
            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
            public final void onTransitionChanged(int i, float f) {
            }

            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
            public final void onTransitionBegin(int i) {
                this.a.f.setVisibility(4);
                this.a.g.setVisibility(4);
                this.a.e.setVisibility(4);
                this.a.d.setVisibility(4);
            }

            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
            public final void onTransitionEnd(int i) {
                this.a.f.setVisibility(0);
                this.a.g.setVisibility(0);
                this.a.e.setVisibility(0);
                this.a.d.setVisibility(0);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS43S0100000_6(this, 311));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(seekBar, new ATListenerS647S0100000_42(this, 1));
        seekBar.setOnSeekBarChangeListener(onSeekBarChangeListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, new ACListenerS43S0100000_6(this, 312));
    }

    @Override // X.InterfaceC20268814Cl
    public final void onProgressUpdate(int i, int i2) {
        if (!this.k) {
            this.f.setProgress(i);
            this.f.setMax(i2);
            this.d.setText(C347140DcT.LIZIZ(i / 1000));
        }
    }
}
