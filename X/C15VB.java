package X;

import Y.ACListenerS44S0100000_7;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.widget.ECStatusView;
import com.bytedance.android.ec.model.response.ECCommentVideo;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.shopping.api.video.ECPlayItem;
import com.bytedance.android.shopping.api.video.ECPlayerOptions;
import com.bytedance.android.shopping.api.video.ECVideoModel;
import com.bytedance.android.shopping.api.video.ECVideoModelBuilder;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import com.bytedance.android.shopping.api.video.IECPlayListener;
import com.bytedance.android.shopping.api.video.IECVideoPlayer;
import com.bytedance.android.shopping.api.video.IECVideoView;
import com.bytedance.android.shopping.api.video.PlayItemBuilder;
import com.bytedance.android.shopping.api.video.ScaleType;
import com.bytedance.android.shopping.api.video.VideoModelConvertor;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15VB, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15VB extends TransitionViewHolder implements InterfaceC346760Dbr, InterfaceC346820Dbx {
    public final boolean a;
    public final String b;
    public C15UE c;
    public final ECVideoPlayerView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final SeekBar h;
    public final ImageView i;
    public final View j;
    public final ECStatusView k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4186m;
    public boolean n;
    public boolean o;
    public boolean p;
    public InterfaceC346790Dbu q;
    public final C15VM r;

    @Override // X.InterfaceC346760Dbr
    public final void R() {
        pause();
    }

    @Override // X.InterfaceC346760Dbr
    public final void E() {
        if (this.p) {
            return;
        }
        this.p = true;
        this.f4186m = true ^ this.d.isPaused();
        pause();
    }

    @Override // X.InterfaceC346760Dbr
    public final void onViewSelected() {
        if (this.o) {
            this.d.resume();
            this.i.setVisibility(8);
        } else {
            this.d.play();
            this.i.setVisibility(8);
        }
    }

    public final void pause() {
        if (!this.d.isPaused()) {
            this.d.pause();
            this.i.setVisibility(0);
        }
    }

    @Override // X.InterfaceC346760Dbr
    public final void LJJJ() {
        if (!this.o) {
            this.d.stop();
            this.d.release();
            return;
        }
        IECVideoPlayer iECVideoPlayer = C15V5.LIZ;
        ECVideoPlayerView eCVideoPlayerView = C15V5.LIZLLL;
        if (iECVideoPlayer != null && eCVideoPlayerView != null) {
            eCVideoPlayerView.bindExternalPlayer(iECVideoPlayer);
            iECVideoPlayer.loop(false);
        }
        C15V5.LIZ = null;
        C15V5.LIZIZ = null;
        C15V5.LIZLLL = null;
        C15V5.LIZJ = null;
    }

    @Override // X.InterfaceC346760Dbr
    public final void w() {
        if (this.p && this.f4186m) {
            if (this.o) {
                this.d.resume();
                this.i.setVisibility(8);
            } else {
                this.d.play();
                this.i.setVisibility(8);
            }
        }
        this.p = false;
    }

    @Override // X.InterfaceC346760Dbr
    public final void b0(InterfaceC346790Dbu listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.q = listener;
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

    @Override // X.InterfaceC346760Dbr
    public final void LLJZIJLIL(C15UE galleryMediaModel) {
        ECCommentVideo eCCommentVideo;
        String str;
        String videoId;
        int iIntValue;
        ECPlayerOptions eCPlayerOptions;
        int iIntValue2;
        ECVideoModel eCVideoModelBuild;
        IECVideoPlayer iECVideoPlayer;
        C15U7 c15u7;
        Intrinsics.checkNotNullParameter(galleryMediaModel, "galleryMediaModel");
        if ((galleryMediaModel instanceof C15U7) && (c15u7 = (C15U7) galleryMediaModel) != null) {
            eCCommentVideo = c15u7.LIZJ;
        } else {
            eCCommentVideo = null;
        }
        C15UZ c15uz = galleryMediaModel.LIZ;
        if (c15uz != null) {
            str = c15uz.LJFF;
        } else {
            str = null;
        }
        if (eCCommentVideo != null) {
            videoId = eCCommentVideo.getVideoId();
        } else {
            videoId = null;
        }
        if (str != null && videoId != null && this.d.obtainPlayer() == null) {
            ECALogService eCALogService = ECALogService.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getExternalPlayer, ");
            sb.append(str);
            sb.append(", ");
            sb.append(C15V5.LIZIZ);
            sb.append(", ");
            sb.append(videoId);
            sb.append(", ");
            sb.append(C15V5.LIZJ);
            eCALogService.logINFO("CommentVideoPlayerHelper", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(str, C15V5.LIZIZ) && Intrinsics.areEqual(C15V5.LIZJ, videoId) && (iECVideoPlayer = C15V5.LIZ) != null) {
                this.d.bindExternalPlayer(iECVideoPlayer);
                this.o = true;
                eCALogService.logINFO(this.b, "ensureUseSharedPlayer, use share player");
            } else {
                this.d.ensurePlayerReady();
                eCALogService.logINFO(this.b, "ensureUseSharedPlayer, init player");
            }
        }
        if (!this.n) {
            this.d.registerPlayerListener(this.r);
            this.n = true;
        }
        this.c = galleryMediaModel;
        Integer width = galleryMediaModel.getWidth();
        int iIntValue3 = 0;
        if (width != null) {
            iIntValue = width.intValue();
        } else {
            iIntValue = 0;
        }
        Integer height = galleryMediaModel.getHeight();
        if (height != null) {
            iIntValue3 = height.intValue();
        }
        if (iIntValue > iIntValue3) {
            IECVideoView.DefaultImpls.setScaleType$default(this.d, ScaleType.FIT_CENTER, null, 2, null);
        } else {
            IECVideoView.DefaultImpls.setScaleType$default(this.d, ScaleType.CENTER_CROP, null, 2, null);
        }
        if (!this.o) {
            if (ECSettingKeys.getCOMMENT_ADD_COOKIE()) {
                eCPlayerOptions = new ECPlayerOptions(false, !this.a, 0, 0, 0, false, true, false, null, 445, null);
            } else {
                eCPlayerOptions = new ECPlayerOptions(false, !this.a, 0, 0, 0, false, false, false, null, 509, null);
            }
            if (eCCommentVideo != null) {
                VideoModelConvertor.INSTANCE.getClass();
                eCVideoModelBuild = VideoModelConvertor.LIZIZ(eCCommentVideo, eCPlayerOptions, null, null);
            } else {
                PlayItemBuilder playItemBuilder = new PlayItemBuilder();
                String vid = galleryMediaModel.getVid();
                String str2 = "";
                if (vid == null) {
                    vid = "";
                }
                playItemBuilder.setVideoKey(vid);
                String vid2 = galleryMediaModel.getVid();
                if (vid2 == null) {
                    vid2 = "";
                }
                playItemBuilder.setKey(vid2);
                String url = galleryMediaModel.getUrl();
                if (url == null) {
                    url = "";
                }
                playItemBuilder.addUrl(url);
                String backupUrl = galleryMediaModel.getBackupUrl();
                if (backupUrl == null) {
                    backupUrl = "";
                }
                playItemBuilder.addUrl(backupUrl);
                ECPlayItem eCPlayItemBuild = playItemBuilder.build();
                if (eCPlayItemBuild == null) {
                    return;
                }
                ECVideoModelBuilder eCVideoModelBuilder = new ECVideoModelBuilder();
                eCVideoModelBuilder.addPlayItem(eCPlayItemBuild);
                Integer height2 = galleryMediaModel.getHeight();
                int iIntValue4 = -1;
                if (height2 != null) {
                    iIntValue2 = height2.intValue();
                } else {
                    iIntValue2 = -1;
                }
                Integer width2 = galleryMediaModel.getWidth();
                if (width2 != null) {
                    iIntValue4 = width2.intValue();
                }
                eCVideoModelBuilder.setVideoSize(iIntValue2, iIntValue4);
                String vid3 = galleryMediaModel.getVid();
                if (vid3 != null) {
                    str2 = vid3;
                }
                eCVideoModelBuilder.setVid(str2);
                eCVideoModelBuilder.setPlayerOptions(eCPlayerOptions);
                eCVideoModelBuild = eCVideoModelBuilder.build();
            }
            if (eCVideoModelBuild == null) {
                return;
            }
            this.d.bindVideoModel(eCVideoModelBuild);
            return;
        }
        this.d.loop(!this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.15VM] */
    public C15VB(final View itemView, boolean z) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DJJ, CommentGalleryVideoVHNew[");
        sb.append(hashCode());
        sb.append(']');
        this.b = StringBuilderCache.release(sb);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gzq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (ECVideoPlayerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jqg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.e = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jqe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.f = textView2;
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gys);
        this.g = textView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jqb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        SeekBar seekBar = (SeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.h = seekBar;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jp9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.i = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jqd);
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        ECStatusView eCStatusView = (ECStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jqa);
        this.k = eCStatusView;
        if (z) {
            C048J.LIZJ(textView, 600);
            C048J.LIZJ(textView2, 600);
            if (textView3 != null) {
                C048J.LIZJ(textView3, 100);
            }
        }
        this.r = new IECPlayListener() { // from class: X.15VM
            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            @Deprecated(message = "")
            public final void onBuffering(boolean z2) {
                IECPlayListener.DefaultImpls.onBuffering(this, z2);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            @Deprecated(message = "")
            public final void onDecoderBuffering(boolean z2) {
                IECPlayListener.DefaultImpls.onDecoderBuffering(this, z2);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPausePlay(String str) {
                IECPlayListener.DefaultImpls.onPausePlay(this, str);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPlayCompletedFirstTime(String str) {
                IECPlayListener.DefaultImpls.onPlayCompletedFirstTime(this, str);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            @Deprecated(message = "")
            public final void onPlayFailed(Integer num) {
                IECPlayListener.DefaultImpls.onPlayFailed(this, num);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPlayPrepare(String str) {
                IECPlayListener.DefaultImpls.onPlayPrepare(this, str);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            @Deprecated(message = "")
            public final void onPlayProgressChange(float f) {
                IECPlayListener.DefaultImpls.onPlayProgressChange(this, f);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPlayRelease(String str) {
                IECPlayListener.DefaultImpls.onPlayRelease(this, str);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPreparePlay(String str) {
                IECPlayListener.DefaultImpls.onPreparePlay(this, str);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            @Deprecated(message = "")
            public final void onRenderFirstFrameFromResume(String str) {
                IECPlayListener.DefaultImpls.onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            @Deprecated(message = "")
            public final void onRenderReady(String str) {
                IECPlayListener.DefaultImpls.onRenderReady(this, str);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onResumePlay(String str) {
                IECPlayListener.DefaultImpls.onResumePlay(this, str);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            @Deprecated(message = "")
            public final void onRetryOnError(Integer num) {
                IECPlayListener.DefaultImpls.onRetryOnError(this, num);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPlayPause(String str) {
                this.a.i.setVisibility(0);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPlayStop(String str) {
                this.a.i.setVisibility(0);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPlaying(String str) {
                this.a.i.setVisibility(8);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPlayCompleted(String str) {
                this.a.h.setProgress(ScreenUtils.getScreenWidth(itemView.getContext()) - C357840Dtj.LIZIZ(5));
                this.a.h.setMax(ScreenUtils.getScreenWidth(itemView.getContext()));
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onRenderFirstFrame(String str) {
                C15VB c15vb = this.a;
                if (c15vb.a) {
                    c15vb.f.setText(String.valueOf(C347140DcT.LIZJ(c15vb.d.getDuration() / 1000)));
                } else {
                    TextView textView4 = c15vb.f;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" / ");
                    sb2.append(C347140DcT.LIZJ(this.a.d.getDuration() / 1000));
                    textView4.setText(StringBuilderCache.release(sb2));
                }
                this.a.i.setVisibility(8);
                this.a.k.reset();
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onBufferedTimeMs(String str, long j) {
                IECPlayListener.DefaultImpls.onBufferedTimeMs(this, str, j);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onCompleteLoaded(String str, boolean z2) {
                IECPlayListener.DefaultImpls.onCompleteLoaded(this, str, z2);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPlayCompleted(String str, int i) {
                IECPlayListener.DefaultImpls.onPlayCompleted(this, str, i);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPlayStop(String str, JSONObject jSONObject) {
                IECPlayListener.DefaultImpls.onPlayStop(this, str, jSONObject);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onSeekEnd(String str, boolean z2) {
                IECPlayListener.DefaultImpls.onSeekEnd(this, str, z2);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onDecoderBuffering(String str, boolean z2) {
                IECPlayListener.DefaultImpls.onDecoderBuffering(this, str, z2);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPlayFailed(String str, Integer num) {
                this.a.k.reset();
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onRetryOnError(String str, Integer num) {
                IECPlayListener.DefaultImpls.onRetryOnError(this, str, num);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onBuffering(String str, boolean z2) {
                C15VB c15vb = this.a;
                if (z2) {
                    c15vb.k.showLoading();
                } else {
                    c15vb.k.reset();
                }
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onBufferedPercent(String str, long j, int i) {
                IECPlayListener.DefaultImpls.onBufferedPercent(this, str, j, i);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                IECPlayListener.DefaultImpls.onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onSeekStart(String str, int i, float f) {
                IECPlayListener.DefaultImpls.onSeekStart(this, str, i, f);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onVideoBitrateChanged(String str, String str2, int i) {
                IECPlayListener.DefaultImpls.onVideoBitrateChanged(this, str, str2, i);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onVideoSizeChanged(String str, int i, int i2) {
                IECPlayListener.DefaultImpls.onVideoSizeChanged(this, str, i, i2);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPlayProgressChange(String str, long j, long j2) {
                C15VB c15vb = this.a;
                if (!c15vb.l) {
                    c15vb.h.setProgress((int) j);
                    this.a.h.setMax((int) j2);
                }
            }
        };
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = new SeekBar.OnSeekBarChangeListener() { // from class: X.15VE
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar2) {
                TextView textView4;
                C15VB c15vb = this.a;
                c15vb.l = true;
                if (c15vb.d.isIdle()) {
                    C15VB c15vb2 = this.a;
                    c15vb2.d.play();
                    c15vb2.i.setVisibility(8);
                }
                this.a.e.setVisibility(0);
                this.a.f.setVisibility(0);
                C15VB c15vb3 = this.a;
                if (c15vb3.a && (textView4 = c15vb3.g) != null) {
                    textView4.setVisibility(0);
                }
                InterfaceC346790Dbu interfaceC346790Dbu = this.a.q;
                if (interfaceC346790Dbu != null) {
                    interfaceC346790Dbu.startTrackingTouch();
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar2) {
                String strLIZIZ;
                TextView textView4;
                if (seekBar2 != null) {
                    try {
                        this.a.d.seekTo((seekBar2.getProgress() * 100) / seekBar2.getMax());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.commentgallery.v.CommentGalleryVideoVHNew$onSeekBarChangedListener$1", "ostotra8to", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                    }
                }
                TextView textView5 = this.a.e;
                if (seekBar2 != null) {
                    strLIZIZ = C347140DcT.LIZIZ(seekBar2.getProgress() / 1000);
                } else {
                    strLIZIZ = null;
                }
                textView5.setText(strLIZIZ);
                C15VB c15vb = this.a;
                c15vb.l = false;
                c15vb.e.setVisibility(4);
                this.a.f.setVisibility(4);
                C15VB c15vb2 = this.a;
                if (c15vb2.a && (textView4 = c15vb2.g) != null) {
                    textView4.setVisibility(4);
                }
                InterfaceC346790Dbu interfaceC346790Dbu = this.a.q;
                if (interfaceC346790Dbu != null) {
                    interfaceC346790Dbu.stopTrackingTouch();
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar2, int i, boolean z2) {
                if (z2) {
                    this.a.h.setProgress(i);
                    this.a.e.setText(C347140DcT.LIZIZ(i / 1000));
                }
            }
        };
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        eCStatusView.setEmptyViewAndErrorView(context, null, null);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(seekBar, new View.OnTouchListener() { // from class: X.0hrl
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                view.getParent().getParent().requestDisallowInterceptTouchEvent(true);
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return false;
            }
        });
        seekBar.setOnSeekBarChangeListener(onSeekBarChangeListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new ACListenerS44S0100000_7(this, 27));
        getTransitionLayout().setSingleTagDismissEnabled(false);
        getTransitionLayout().setDragTransitionEnabled(false);
    }
}
