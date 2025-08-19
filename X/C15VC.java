package X;

import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.CookieManager;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.widget.ECStatusView;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoView;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.Error;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15VC, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15VC extends TransitionViewHolder implements InterfaceC20268814Cl, InterfaceC346760Dbr, InterfaceC346820Dbx {
    public final String a;
    public final ECVideoView b;
    public C15UE c;
    public ECVideoPlayer d;
    public final TextView e;
    public final TextView f;
    public final SeekBar g;
    public final ImageView h;
    public final View i;
    public final ECStatusView j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC346790Dbu f4187m;

    @Override // X.InterfaceC346760Dbr
    public final void E() {
    }

    @Override // X.InterfaceC20268814Cl
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC346760Dbr
    public final void w() {
    }

    @Override // X.InterfaceC346760Dbr
    public final void R() {
        ECVideoPlayer eCVideoPlayer = this.d;
        if (eCVideoPlayer != null) {
            eCVideoPlayer.LJIIJ();
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onIdle() {
        ECLogService.INSTANCE.tag(this.a).i("onIdle");
    }

    @Override // X.InterfaceC20268814Cl
    public final void onRelease() {
        ECLogService.INSTANCE.tag(this.a).i("onRelease");
    }

    @Override // X.InterfaceC20268814Cl
    public final void onRenderStart() {
        ECLogService.INSTANCE.tag(this.a).i("onRenderStart");
    }

    @Override // X.InterfaceC20268814Cl
    public final void onBuffering() {
        this.j.showLoading();
        ECLogService.INSTANCE.tag(this.a).i("onBuffering");
    }

    @Override // X.InterfaceC20268814Cl
    public final void onPaused() {
        this.h.setVisibility(0);
        ECLogService.INSTANCE.tag(this.a).i("onPaused");
    }

    @Override // X.InterfaceC20268814Cl
    public final void onPlayCompleted() {
        this.h.setVisibility(0);
        ECLogService.INSTANCE.tag(this.a).i("onPlayCompleted");
    }

    @Override // X.InterfaceC20268814Cl
    public final void onPreparing() {
        this.j.showLoading();
        ECLogService.INSTANCE.tag(this.a).i("onPreparing");
    }

    @Override // X.InterfaceC346760Dbr
    public final void onViewSelected() {
        String url;
        ECVideoPlayer eCVideoPlayer;
        C15UE c15ue = this.c;
        if (c15ue != null && (url = c15ue.getUrl()) != null && (eCVideoPlayer = this.d) != null) {
            eCVideoPlayer.LJIIZILJ(url);
        }
        ECVideoPlayer eCVideoPlayer2 = this.d;
        if (eCVideoPlayer2 != null) {
            eCVideoPlayer2.LJIIJJI();
        }
    }

    @Override // X.InterfaceC346760Dbr
    public final void LJJJ() {
        ECLogService.INSTANCE.tag(this.a).i("onPlaying");
        this.b.LIZIZ();
        ECVideoPlayer eCVideoPlayer = this.d;
        if (eCVideoPlayer != null) {
            eCVideoPlayer.LJIILIIL(this);
        }
        ECVideoPlayer eCVideoPlayer2 = this.d;
        if (eCVideoPlayer2 != null) {
            eCVideoPlayer2.LJIJ();
        }
        ECVideoPlayer eCVideoPlayer3 = this.d;
        if (eCVideoPlayer3 != null) {
            eCVideoPlayer3.LJIIL();
        }
        this.d = null;
    }

    @Override // X.InterfaceC20268814Cl
    public final void onPlaying() {
        TextView textView = this.f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" / ");
        ECVideoPlayer eCVideoPlayer = this.d;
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
        ECLogService.INSTANCE.tag(this.a).i("onPlaying");
    }

    @Override // X.InterfaceC346760Dbr
    public final void b0(InterfaceC346790Dbu listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f4187m = listener;
    }

    @Override // X.InterfaceC20268814Cl
    public final void onError(Error error) {
        ECLogService.INSTANCE.tag(this.a).i("onError");
    }

    @Override // X.InterfaceC346820Dbx
    public final void onPageSelected(int i) {
        C15UZ c15uz;
        C15UE c15ue = this.c;
        if (c15ue != null && (c15uz = c15ue.LIZ) != null) {
            if (Intrinsics.areEqual(c15uz.LJ, "pic")) {
                c15uz.LJII = i;
            }
            C15UM c15um = C15UM.LIZ;
            Context context = this.itemView.getContext();
            c15um.getClass();
            C15UM.LJIIZILJ(context, c15uz);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15VC(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentGalleryVideoVH");
        sb.append(hashCode());
        this.a = StringBuilderCache.release(sb);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gzr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (ECVideoView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jqg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jqe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jqb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        SeekBar seekBar = (SeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.g = seekBar;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jp9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jqd);
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        ECStatusView eCStatusView = (ECStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jqa);
        this.j = eCStatusView;
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = new SeekBar.OnSeekBarChangeListener() { // from class: X.15VF
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar2) {
                ECVideoPlayer eCVideoPlayer;
                ECLogService.INSTANCE.tag(this.a.a).i("onStartTrackingTouch");
                C15VC c15vc = this.a;
                c15vc.k = true;
                ECVideoPlayer eCVideoPlayer2 = c15vc.d;
                if (eCVideoPlayer2 != null && eCVideoPlayer2.h.LIZLLL == 0 && (eCVideoPlayer = this.a.d) != null) {
                    eCVideoPlayer.LJIIJJI();
                }
                this.a.e.setVisibility(0);
                this.a.f.setVisibility(0);
                InterfaceC346790Dbu interfaceC346790Dbu = this.a.f4187m;
                if (interfaceC346790Dbu != null) {
                    interfaceC346790Dbu.startTrackingTouch();
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar2) {
                Integer numValueOf;
                int progress;
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag(this.a.a);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onStopTrackingTouch, ");
                String strLIZIZ = null;
                if (seekBar2 != null) {
                    numValueOf = Integer.valueOf(seekBar2.getProgress());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                eCLoggerTag.i(StringBuilderCache.release(sb2));
                ECVideoPlayer eCVideoPlayer = this.a.d;
                if (eCVideoPlayer != null) {
                    if (seekBar2 != null) {
                        progress = seekBar2.getProgress();
                    } else {
                        progress = 0;
                    }
                    eCVideoPlayer.LJIILJJIL(progress);
                }
                TextView textView = this.a.e;
                if (seekBar2 != null) {
                    strLIZIZ = C347140DcT.LIZIZ(seekBar2.getProgress() / 1000);
                }
                textView.setText(strLIZIZ);
                C15VC c15vc = this.a;
                c15vc.k = false;
                c15vc.e.setVisibility(4);
                this.a.f.setVisibility(4);
                InterfaceC346790Dbu interfaceC346790Dbu = this.a.f4187m;
                if (interfaceC346790Dbu != null) {
                    interfaceC346790Dbu.stopTrackingTouch();
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar2, int i, boolean z) {
                if (z) {
                    this.a.g.setProgress(i);
                    this.a.e.setText(C347140DcT.LIZIZ(i / 1000));
                }
            }
        };
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        eCStatusView.setEmptyViewAndErrorView(context, null, null);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(seekBar, new View.OnTouchListener() { // from class: X.0hrk
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                view.getParent().getParent().requestDisallowInterceptTouchEvent(true);
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return false;
            }
        });
        seekBar.setOnSeekBarChangeListener(onSeekBarChangeListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new ACListenerS43S0100000_6(this, 310));
        getTransitionLayout().setSingleTagDismissEnabled(false);
        getTransitionLayout().setDragTransitionEnabled(false);
    }

    @Override // X.InterfaceC346760Dbr
    public final void LLJZIJLIL(C15UE galleryMediaModel) {
        int iIntValue;
        int iIntValue2;
        String url;
        ECVideoPlayer eCVideoPlayer;
        TTVideoEngine tTVideoEngine;
        ECVideoPlayer eCVideoPlayer2;
        TTVideoEngine tTVideoEngine2;
        Intrinsics.checkNotNullParameter(galleryMediaModel, "galleryMediaModel");
        LJJJ();
        this.c = galleryMediaModel;
        ECVideoPlayer eCVideoPlayer3 = this.d;
        if (eCVideoPlayer3 != null) {
            eCVideoPlayer3.LIZ(this);
        }
        Integer width = galleryMediaModel.getWidth();
        if (width != null) {
            iIntValue = width.intValue();
        } else {
            iIntValue = 0;
        }
        Integer height = galleryMediaModel.getHeight();
        if (height != null) {
            iIntValue2 = height.intValue();
        } else {
            iIntValue2 = 0;
        }
        if (iIntValue > iIntValue2) {
            this.b.setScaleType(0);
        } else {
            this.b.setScaleType(1);
        }
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ECVideoPlayer eCVideoPlayer4 = new ECVideoPlayer(context, AVScene.CONTENT_COMMENT_GALLERY);
        this.d = eCVideoPlayer4;
        this.b.setPlayer(eCVideoPlayer4);
        if (ECSettingKeys.getCOMMENT_ADD_COOKIE() && !this.l) {
            this.l = true;
            CookieManager cookieManager = CookieManager.getInstance();
            C15UE c15ue = this.c;
            if (c15ue != null) {
                url = c15ue.getUrl();
            } else {
                url = null;
            }
            String cookie = cookieManager.getCookie(url);
            if (StringUtilsKt.isNonNullOrEmpty(cookie) && (eCVideoPlayer2 = this.d) != null && (tTVideoEngine2 = eCVideoPlayer2.b) != null) {
                tTVideoEngine2.setCustomHeader("Cookie", cookie);
            }
            String userToken = ((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).getIECHostUserService().getUserToken();
            if (userToken != null && (eCVideoPlayer = this.d) != null && (tTVideoEngine = eCVideoPlayer.b) != null) {
                tTVideoEngine.setCustomHeader("X-Tt-Token", userToken);
            }
        }
        ECVideoPlayer eCVideoPlayer5 = this.d;
        if (eCVideoPlayer5 != null) {
            eCVideoPlayer5.LIZ(this);
        }
        ECVideoPlayer eCVideoPlayer6 = this.d;
        if (eCVideoPlayer6 != null) {
            eCVideoPlayer6.LJIILL(true);
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onProgressUpdate(int i, int i2) {
        if (!this.k) {
            this.g.setProgress(i);
            this.g.setMax(i2);
        }
    }
}
