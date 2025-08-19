package X;

import Y.ACListenerS53S0100000_16;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.minigame.merge.miniapp.component.nativeview.api.VideoModelWrap;
import com.minigame.merge.miniapp.util.VideoUtils;
import com.minigame.merge.miniapp.video.plugin.feature.toolbar.VideoSpeedControlPanel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import t.TimonTransmit;

/* renamed from: X.1CBw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2230571CBw extends C1CAT implements InterfaceC1234320i7H, C1CAX {
    public boolean b;
    public Boolean c;
    public ViewOnClickListenerC2230591CBy d;
    public ViewOnClickListenerC2230601CBz e;
    public C1CC2 f;
    public ViewOnClickListenerC2230581CBx g;
    public final HandlerC1234310i7G h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public VideoSpeedControlPanel f4625m;
    public VideoModelWrap n;
    public boolean o;
    public int p;

    @Override // X.C1CAT
    public final int LJ() {
        return 201;
    }

    @Override // X.C1CAX
    public final void onDoubleTap() {
    }

    @Override // X.C1CAX
    public final void onActionDown() {
        this.c = null;
        LJIIJ();
    }

    public final void LJIIJ() {
        HandlerC1234310i7G handlerC1234310i7G = this.h;
        if (handlerC1234310i7G != null) {
            QmiHandler.removeMessages2(handlerC1234310i7G, 1001);
        }
    }

    public C2230571CBw() {
        HandlerC1234310i7G handlerC1234310i7G = new HandlerC1234310i7G(this);
        QmiHandler.setName2(handlerC1234310i7G, "ToolbarPlugin_<init>_mHandler");
        this.h = handlerC1234310i7G;
        this.i = false;
        this.j = false;
        this.k = false;
        this.l = false;
    }

    public final void LJIIIZ() {
        if (this.j) {
            HandlerC1234310i7G handlerC1234310i7G = this.h;
            if (handlerC1234310i7G != null) {
                QmiHandler.removeMessages2(handlerC1234310i7G, 1001);
                this.h.sendMessageDelayed(this.h.obtainMessage(1001), PageSessionHandleDelay.DEFAULT);
                return;
            }
            return;
        }
        LJIIJ();
    }

    public final void LJIIL() {
        if (LIZLLL() != null) {
            TimonTransmit.android_view_View_post(LIZLLL(), new Runnable() { // from class: X.1CC0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    boolean z2;
                    boolean z3;
                    boolean z4;
                    VideoModelWrap videoModelWrap;
                    int i;
                    int i2;
                    int i3;
                    int i4;
                    int i5;
                    C2230571CBw c2230571CBw = this.a;
                    if (c2230571CBw.d != null && c2230571CBw.e != null && c2230571CBw.g != null && c2230571CBw.f != null) {
                        boolean z5 = true;
                        if (c2230571CBw.i && !c2230571CBw.f4625m.e) {
                            z = true;
                        } else {
                            z = false;
                        }
                        VideoModelWrap videoModelWrap2 = c2230571CBw.n;
                        if (videoModelWrap2 != null) {
                            if (z && videoModelWrap2.controls) {
                                z = true;
                            } else {
                                z = false;
                            }
                            VideoSpeedControlPanel videoSpeedControlPanel = c2230571CBw.f4625m;
                            if (videoSpeedControlPanel.e && !videoModelWrap2.controls) {
                                videoSpeedControlPanel.LIZ();
                            }
                            C2230571CBw c2230571CBw2 = this.a;
                            ViewOnClickListenerC2230601CBz viewOnClickListenerC2230601CBz = c2230571CBw2.e;
                            boolean zShouldShowCenterPlayBtn = c2230571CBw2.n.shouldShowCenterPlayBtn();
                            ImageView imageView = viewOnClickListenerC2230601CBz.c;
                            int i6 = 8;
                            if (zShouldShowCenterPlayBtn) {
                                i = 0;
                            } else {
                                i = 8;
                            }
                            C496360JRv.LJIJJ(imageView, i);
                            C2230571CBw c2230571CBw3 = this.a;
                            ViewOnClickListenerC2230581CBx viewOnClickListenerC2230581CBx = c2230571CBw3.g;
                            boolean zShouldShowBottomPlayBtn = c2230571CBw3.n.shouldShowBottomPlayBtn();
                            ImageView imageView2 = viewOnClickListenerC2230581CBx.i;
                            if (zShouldShowBottomPlayBtn) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            C496360JRv.LJIJJ(imageView2, i2);
                            View view = viewOnClickListenerC2230581CBx.k;
                            if (zShouldShowBottomPlayBtn) {
                                i3 = 8;
                            } else {
                                i3 = 0;
                            }
                            C496360JRv.LJIJJ(view, i3);
                            C2230571CBw c2230571CBw4 = this.a;
                            ViewOnClickListenerC2230581CBx viewOnClickListenerC2230581CBx2 = c2230571CBw4.g;
                            boolean zShouldShowFullScreenBtn = c2230571CBw4.n.shouldShowFullScreenBtn();
                            ImageView imageView3 = viewOnClickListenerC2230581CBx2.h;
                            if (zShouldShowFullScreenBtn) {
                                i4 = 0;
                            } else {
                                i4 = 8;
                            }
                            C496360JRv.LJIJJ(imageView3, i4);
                            View view2 = viewOnClickListenerC2230581CBx2.j;
                            if (zShouldShowFullScreenBtn) {
                                i5 = 8;
                            } else {
                                i5 = 0;
                            }
                            C496360JRv.LJIJJ(view2, i5);
                            C2230571CBw c2230571CBw5 = this.a;
                            c2230571CBw5.g.LJII(c2230571CBw5.n.shouldShowMuteBtn(), this.a.n.muted);
                            C2230571CBw c2230571CBw6 = this.a;
                            ViewOnClickListenerC2230581CBx viewOnClickListenerC2230581CBx3 = c2230571CBw6.g;
                            boolean zShouldShowSpeedControlBtn = c2230571CBw6.n.shouldShowSpeedControlBtn();
                            TextView textView = viewOnClickListenerC2230581CBx3.d;
                            if (zShouldShowSpeedControlBtn) {
                                i6 = 0;
                            }
                            textView.setVisibility(i6);
                        }
                        ViewOnClickListenerC2230591CBy viewOnClickListenerC2230591CBy = this.a.d;
                        if (z && viewOnClickListenerC2230591CBy.e) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        viewOnClickListenerC2230591CBy.LJ(z2);
                        C2230571CBw c2230571CBw7 = this.a;
                        ViewOnClickListenerC2230601CBz viewOnClickListenerC2230601CBz2 = c2230571CBw7.e;
                        if (c2230571CBw7.b && z) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        viewOnClickListenerC2230601CBz2.LJ(z3);
                        C2230571CBw c2230571CBw8 = this.a;
                        ViewOnClickListenerC2230581CBx viewOnClickListenerC2230581CBx4 = c2230571CBw8.g;
                        if (c2230571CBw8.b && z && !c2230571CBw8.LJFF()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        viewOnClickListenerC2230581CBx4.LJ(z4);
                        C2230571CBw c2230571CBw9 = this.a;
                        C1CC2 c1cc2 = c2230571CBw9.f;
                        if (c2230571CBw9.f4625m.e || !c2230571CBw9.b || c2230571CBw9.g.b || ((videoModelWrap = c2230571CBw9.n) != null && !videoModelWrap.controls)) {
                            z5 = false;
                        }
                        c1cc2.LJ(z5);
                    }
                }
            });
        }
    }

    public final void LJIILIIL() {
        int i;
        ViewOnClickListenerC2230601CBz viewOnClickListenerC2230601CBz = this.e;
        if (viewOnClickListenerC2230601CBz != null) {
            viewOnClickListenerC2230601CBz.LJI(this.j, this.k);
        }
        ViewOnClickListenerC2230581CBx viewOnClickListenerC2230581CBx = this.g;
        if (viewOnClickListenerC2230581CBx != null) {
            boolean z = this.j;
            boolean z2 = this.k;
            viewOnClickListenerC2230581CBx.n = z;
            ImageView imageView = viewOnClickListenerC2230581CBx.i;
            if (imageView != null) {
                if (z) {
                    i = R.drawable.__res_0x7f084845;
                } else if (z2) {
                    i = R.drawable.__res_0x7f084847;
                } else {
                    i = R.drawable.__res_0x7f084846;
                }
                imageView.setImageResource(i);
            }
        }
    }

    @Override // X.InterfaceC1234320i7H
    public final void handleMsg(Message message) {
        if (message.what == 1001) {
            LJIIJJI(false);
        }
    }

    @Override // X.C1CAX
    public final void onActionUpOrCancel(MotionEvent motionEvent) {
        Boolean bool = this.c;
        if (bool != null) {
            this.e.LJ(bool.booleanValue());
        }
        LJIIIZ();
    }

    public final void LJIIJJI(boolean z) {
        if (this.d != null && this.e != null && this.g != null && this.f != null) {
            if (this.l && z) {
                return;
            }
            this.i = z;
            LJIIJ();
            LJIIL();
            if (this.i) {
                LJIIIZ();
            }
        }
    }

    @Override // X.C1CAT, X.C1CAW
    public final boolean LIZ(C1CAU c1cau) {
        ProgressBar progressBar;
        int videoComponentPlayedProgressColor;
        ProgressBar progressBar2;
        ProgressBar progressBar3;
        int i;
        boolean z;
        ProgressBar progressBar4;
        if (c1cau != null) {
            int i2 = 0;
            AppBrandLogger.d("tmg_ToolbarPlugin", "handleVideoEvent ", Integer.valueOf(c1cau.getType()));
            Bundle args = c1cau.getArgs();
            int type = c1cau.getType();
            if (type != 111) {
                if (type != 113) {
                    if (type != 116) {
                        if (type != 120) {
                            if (type != 200) {
                                switch (type) {
                                    case 100:
                                        this.l = true;
                                        LJIIJJI(false);
                                        break;
                                    case 101:
                                        LJIIJJI(false);
                                        ViewOnClickListenerC2230601CBz viewOnClickListenerC2230601CBz = this.e;
                                        if (viewOnClickListenerC2230601CBz != null) {
                                            viewOnClickListenerC2230601CBz.LJI(false, false);
                                        }
                                        ViewOnClickListenerC2230581CBx viewOnClickListenerC2230581CBx = this.g;
                                        if (viewOnClickListenerC2230581CBx != null) {
                                            viewOnClickListenerC2230581CBx.LJI();
                                        }
                                        C1CC2 c1cc2 = this.f;
                                        if (c1cc2 != null && (progressBar2 = c1cc2.c) != null) {
                                            progressBar2.setProgress(0);
                                            c1cc2.c.setSecondaryProgress(0);
                                        }
                                        this.j = false;
                                        break;
                                    case 102:
                                        this.j = false;
                                        this.k = true;
                                        LJIIJ();
                                        LJIIJJI(true);
                                        LJIILIIL();
                                        if (c1cau.getArgs() != null) {
                                            i2 = c1cau.getArgs().getInt("duration");
                                        }
                                        ViewOnClickListenerC2230581CBx viewOnClickListenerC2230581CBx2 = this.g;
                                        if (viewOnClickListenerC2230581CBx2 != null) {
                                            viewOnClickListenerC2230581CBx2.LJIIIZ(i2);
                                            viewOnClickListenerC2230581CBx2.LJIIIIZZ(i2);
                                            SeekBar seekBar = viewOnClickListenerC2230581CBx2.e;
                                            if (seekBar != null) {
                                                seekBar.setProgress(VideoUtils.LJ(i2, i2));
                                            }
                                        }
                                        C1CC2 c1cc22 = this.f;
                                        if (c1cc22 != null && (progressBar3 = c1cc22.c) != null) {
                                            c1cc22.d = i2;
                                            progressBar3.setProgress(VideoUtils.LJ(i2, i2));
                                            break;
                                        }
                                        break;
                                    case 103:
                                        this.b = true;
                                        this.j = true;
                                        this.k = false;
                                        LJIILIIL();
                                        LJIIL();
                                        LJIIIZ();
                                        break;
                                    case 104:
                                        this.j = false;
                                        this.k = false;
                                        LJIILIIL();
                                        LJIIJ();
                                        break;
                                    case 105:
                                        ViewOnClickListenerC2230601CBz viewOnClickListenerC2230601CBz2 = this.e;
                                        if (viewOnClickListenerC2230601CBz2 != null) {
                                            viewOnClickListenerC2230601CBz2.LJ(false);
                                            break;
                                        }
                                        break;
                                    case 106:
                                        ViewOnClickListenerC2230581CBx viewOnClickListenerC2230581CBx3 = this.g;
                                        if (viewOnClickListenerC2230581CBx3 != null) {
                                            int i3 = args.getInt("percent");
                                            SeekBar seekBar2 = viewOnClickListenerC2230581CBx3.e;
                                            if (seekBar2 != null) {
                                                seekBar2.setSecondaryProgress(i3);
                                            }
                                        }
                                        C1CC2 c1cc23 = this.f;
                                        if (c1cc23 != null) {
                                            int i4 = args.getInt("percent");
                                            ProgressBar progressBar5 = c1cc23.c;
                                            if (progressBar5 != null) {
                                                progressBar5.setSecondaryProgress(i4);
                                                break;
                                            }
                                        }
                                        break;
                                    case 107:
                                        ViewOnClickListenerC2230601CBz viewOnClickListenerC2230601CBz3 = this.e;
                                        if (viewOnClickListenerC2230601CBz3 != null) {
                                            viewOnClickListenerC2230601CBz3.LJ(!this.f4625m.e);
                                            break;
                                        }
                                        break;
                                    case 108:
                                        this.l = false;
                                        if (c1cau.getArgs() != null) {
                                            i2 = c1cau.getArgs().getInt("duration");
                                        }
                                        ViewOnClickListenerC2230581CBx viewOnClickListenerC2230581CBx4 = this.g;
                                        if (viewOnClickListenerC2230581CBx4 != null) {
                                            viewOnClickListenerC2230581CBx4.LJIIIZ(i2);
                                        }
                                        LJIIJJI(true);
                                        break;
                                    default:
                                        switch (type) {
                                            case 202:
                                                this.o = args.getBoolean("fullscreen");
                                                this.p = args.getInt("orientation");
                                                ViewOnClickListenerC2230591CBy viewOnClickListenerC2230591CBy = this.d;
                                                if (viewOnClickListenerC2230591CBy != null) {
                                                    boolean z2 = this.o;
                                                    viewOnClickListenerC2230591CBy.e = z2;
                                                    if (z2) {
                                                        C496360JRv.LJIJJ(viewOnClickListenerC2230591CBy.c, 0);
                                                    } else {
                                                        C496360JRv.LJIJJ(viewOnClickListenerC2230591CBy.c, 4);
                                                    }
                                                    this.d.LJ(this.o);
                                                }
                                                ViewOnClickListenerC2230601CBz viewOnClickListenerC2230601CBz4 = this.e;
                                                if (viewOnClickListenerC2230601CBz4 != null && viewOnClickListenerC2230601CBz4.g != (z = this.o)) {
                                                    viewOnClickListenerC2230601CBz4.g = z;
                                                    viewOnClickListenerC2230601CBz4.LJI(viewOnClickListenerC2230601CBz4.e, viewOnClickListenerC2230601CBz4.f);
                                                }
                                                ViewOnClickListenerC2230581CBx viewOnClickListenerC2230581CBx5 = this.g;
                                                if (viewOnClickListenerC2230581CBx5 != null) {
                                                    boolean z3 = this.o;
                                                    viewOnClickListenerC2230581CBx5.o = z3;
                                                    ImageView imageView = viewOnClickListenerC2230581CBx5.h;
                                                    if (imageView != null) {
                                                        if (z3) {
                                                            i = R.drawable.__res_0x7f084849;
                                                        } else {
                                                            i = R.drawable.__res_0x7f084848;
                                                        }
                                                        imageView.setImageResource(i);
                                                    }
                                                }
                                                VideoSpeedControlPanel videoSpeedControlPanel = this.f4625m;
                                                if (videoSpeedControlPanel != null) {
                                                    videoSpeedControlPanel.LIZ();
                                                    break;
                                                }
                                                break;
                                            case 203:
                                                this.n = (VideoModelWrap) args.getSerializable("showState");
                                                LJIIL();
                                                break;
                                            case 204:
                                                this.b = false;
                                                this.k = false;
                                                ViewOnClickListenerC2230601CBz viewOnClickListenerC2230601CBz5 = this.e;
                                                if (viewOnClickListenerC2230601CBz5 != null) {
                                                    viewOnClickListenerC2230601CBz5.LJI(false, false);
                                                }
                                                ViewOnClickListenerC2230581CBx viewOnClickListenerC2230581CBx6 = this.g;
                                                if (viewOnClickListenerC2230581CBx6 != null) {
                                                    viewOnClickListenerC2230581CBx6.LJI();
                                                }
                                                C1CC2 c1cc24 = this.f;
                                                if (c1cc24 != null && (progressBar4 = c1cc24.c) != null) {
                                                    progressBar4.setProgress(0);
                                                    c1cc24.c.setSecondaryProgress(0);
                                                }
                                                LJIIJJI(false);
                                                break;
                                        }
                                }
                            } else if (this.d == null || this.e == null || this.g == null || this.f == null) {
                                LIZLLL().getGestureCallbacks().add(this);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZLLL(), new ACListenerS53S0100000_16(this, BalanceExecutionNormalLow.ID));
                                if (this.e == null) {
                                    ViewOnClickListenerC2230601CBz viewOnClickListenerC2230601CBz6 = new ViewOnClickListenerC2230601CBz();
                                    this.e = viewOnClickListenerC2230601CBz6;
                                    viewOnClickListenerC2230601CBz6.LIZLLL(LIZIZ(), LIZLLL());
                                    this.e.d = new C1CC4(this);
                                }
                                if (this.d == null) {
                                    ViewOnClickListenerC2230591CBy viewOnClickListenerC2230591CBy2 = new ViewOnClickListenerC2230591CBy();
                                    this.d = viewOnClickListenerC2230591CBy2;
                                    viewOnClickListenerC2230591CBy2.LIZLLL(LIZIZ(), LIZLLL());
                                    this.d.d = new C1CC5(this);
                                }
                                int videoComponentPlayedProgressColor2 = -44205;
                                if (this.g == null) {
                                    ViewOnClickListenerC2230581CBx viewOnClickListenerC2230581CBx7 = new ViewOnClickListenerC2230581CBx();
                                    this.g = viewOnClickListenerC2230581CBx7;
                                    viewOnClickListenerC2230581CBx7.LIZLLL(LIZIZ(), LIZLLL());
                                    BdpCustomUiConfig hostCustomUiConfig = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).getHostCustomUiConfig();
                                    if (hostCustomUiConfig != null) {
                                        videoComponentPlayedProgressColor = hostCustomUiConfig.getBdpCustomColorConfig().getVideoComponentPlayedProgressColor();
                                    } else {
                                        videoComponentPlayedProgressColor = -44205;
                                    }
                                    Drawable drawableFindDrawableByLayerId = ((LayerDrawable) this.g.e.getProgressDrawable()).findDrawableByLayerId(android.R.id.progress);
                                    if (drawableFindDrawableByLayerId != null) {
                                        drawableFindDrawableByLayerId.setColorFilter(videoComponentPlayedProgressColor, PorterDuff.Mode.SRC);
                                    }
                                    this.g.f4626m = new C1CC6(this);
                                }
                                if (this.f == null) {
                                    C1CC2 c1cc25 = new C1CC2();
                                    this.f = c1cc25;
                                    c1cc25.LIZLLL(LIZIZ(), LIZLLL());
                                    BdpCustomUiConfig hostCustomUiConfig2 = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).getHostCustomUiConfig();
                                    if (hostCustomUiConfig2 != null) {
                                        videoComponentPlayedProgressColor2 = hostCustomUiConfig2.getBdpCustomColorConfig().getVideoComponentPlayedProgressColor();
                                    }
                                    Drawable drawableFindDrawableByLayerId2 = ((LayerDrawable) this.f.c.getProgressDrawable()).findDrawableByLayerId(android.R.id.progress);
                                    if (drawableFindDrawableByLayerId2 != null) {
                                        drawableFindDrawableByLayerId2.setColorFilter(videoComponentPlayedProgressColor2, PorterDuff.Mode.SRC);
                                    }
                                }
                                if (this.f4625m == null) {
                                    VideoSpeedControlPanel videoSpeedControlPanel2 = new VideoSpeedControlPanel(LIZIZ());
                                    this.f4625m = videoSpeedControlPanel2;
                                    videoSpeedControlPanel2.setOnDismissListener(new InterfaceC1218960hiV() { // from class: X.1CC3
                                        @Override // X.InterfaceC1218960hiV
                                        public final void LIZ() {
                                            this.a.LJIIJJI(true);
                                        }
                                    });
                                    this.f4625m.setOnSpeedSelectListener(new C1218990hiY(this));
                                    this.f4625m.setSpeed(1.0f);
                                    LIZLLL().addView(this.f4625m, new ViewGroup.LayoutParams(-1, -1));
                                }
                                LJIIJJI(false);
                                return true;
                            }
                        } else {
                            float f = args.getFloat("speed", 1.0f);
                            if (this.f4625m.getSpeed() != f) {
                                this.f4625m.setSpeed(f);
                            }
                        }
                    } else if (args.containsKey("position") && "seekGesture".equals(args.getString("seekFrom", null))) {
                        int i5 = args.getInt("position");
                        ViewOnClickListenerC2230581CBx viewOnClickListenerC2230581CBx8 = this.g;
                        viewOnClickListenerC2230581CBx8.e.setProgress(VideoUtils.LJ(i5, viewOnClickListenerC2230581CBx8.p));
                        C1CC2 c1cc26 = this.f;
                        ProgressBar progressBar6 = c1cc26.c;
                        if (progressBar6 != null) {
                            progressBar6.setProgress(VideoUtils.LJ(i5, c1cc26.d));
                        }
                    }
                } else {
                    ViewOnClickListenerC2230601CBz viewOnClickListenerC2230601CBz7 = this.e;
                    if (viewOnClickListenerC2230601CBz7 != null) {
                        viewOnClickListenerC2230601CBz7.LJI(false, false);
                    }
                    ViewOnClickListenerC2230581CBx viewOnClickListenerC2230581CBx9 = this.g;
                    if (viewOnClickListenerC2230581CBx9 != null) {
                        viewOnClickListenerC2230581CBx9.LJI();
                    }
                    C1CC2 c1cc27 = this.f;
                    if (c1cc27 != null && (progressBar = c1cc27.c) != null) {
                        progressBar.setProgress(0);
                        c1cc27.c.setSecondaryProgress(0);
                    }
                    this.l = false;
                    this.j = false;
                    LJIIJJI(true);
                }
            } else {
                ViewOnClickListenerC2230581CBx viewOnClickListenerC2230581CBx10 = this.g;
                if (viewOnClickListenerC2230581CBx10 != null) {
                    int i6 = args.getInt("position");
                    int i7 = args.getInt("duration");
                    viewOnClickListenerC2230581CBx10.LJIIIZ(i7);
                    viewOnClickListenerC2230581CBx10.LJIIIIZZ(i6);
                    SeekBar seekBar3 = viewOnClickListenerC2230581CBx10.e;
                    if (seekBar3 != null) {
                        seekBar3.setProgress(VideoUtils.LJ(i6, i7));
                    }
                }
                C1CC2 c1cc28 = this.f;
                if (c1cc28 != null) {
                    int i8 = args.getInt("position");
                    int i9 = args.getInt("duration");
                    ProgressBar progressBar7 = c1cc28.c;
                    if (progressBar7 != null) {
                        c1cc28.d = i9;
                        progressBar7.setProgress(VideoUtils.LJ(i8, i9));
                    }
                }
            }
        }
        return super.LIZ(c1cau);
    }

    @Override // X.C1CAX
    public final void onScroll(Integer num, MotionEvent motionEvent, MotionEvent motionEvent2) {
        VideoModelWrap videoModelWrap;
        VideoSpeedControlPanel videoSpeedControlPanel = this.f4625m;
        if (videoSpeedControlPanel != null && videoSpeedControlPanel.e) {
            videoSpeedControlPanel.LIZ();
            return;
        }
        if (num == null || 1 != num.intValue() || (videoModelWrap = this.n) == null || !videoModelWrap.enableProgressGesture) {
            return;
        }
        this.c = Boolean.valueOf(this.e.b);
        this.e.LJ(false);
    }
}
