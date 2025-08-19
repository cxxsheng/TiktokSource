package X;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.guestmode.uiwidget.player.BasicFuncPlayerImpl;
import com.ss.android.ugc.aweme.compliance.business.guestmode.uiwidget.widget.Utils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRiskModel;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ui.RoundImageView;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0k9C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1312390k9C implements C0M44, OnUIPlayListener {
    public final List<C0M49> a;
    public final View b;
    public Aweme c;
    public final C1312100k8j d;
    public final C1312400k9D e;
    public final List<OnUIPlayListener> f;

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
        OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
        OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(String str, boolean z) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(boolean z) {
        OnUIPlayListener.CC.$default$onBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
        OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(boolean z) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
        OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
        OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPause(String str) {
        OnUIPlayListener.CC.$default$onPlayPause(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPrepare(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPrepared(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(float f) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayRelease(String str) {
        OnUIPlayListener.CC.$default$onPlayRelease(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, boolean z) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlaying(String str) {
        OnUIPlayListener.CC.$default$onPlaying(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreRenderSessionMissed(String str) {
        OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreparePlay(String str) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
        OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSeekStart(String str, int i, float f) {
        OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSpeedChanged(String str, float f) {
        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    @Override // X.C0M44
    public final Aweme getAweme() {
        return this.c;
    }

    @Override // X.C0M44
    public final int LJ() {
        return this.d.j.e;
    }

    @Override // X.C0M44
    public final void stopPlay() {
        C1312100k8j c1312100k8j = this.d;
        if (c1312100k8j != null) {
            C1311810k8G c1311810k8G = c1312100k8j.j;
            c1311810k8G.d = null;
            c1311810k8G.b.LIZIZ().stop();
            c1311810k8G.e = 0;
        }
    }

    @Override // X.C0M44
    public final void LIZIZ() {
        C1312100k8j c1312100k8j = this.d;
        if (c1312100k8j != null) {
            C1311810k8G c1311810k8G = c1312100k8j.j;
            c1311810k8G.b.LIZIZ().resume();
            ISimPlayer.IVideoInfoProvider videoInfoProvider = c1311810k8G.b.LIZIZ().getVideoInfoProvider();
            if (videoInfoProvider != null) {
                videoInfoProvider.LIZIZ(300);
            }
            c1311810k8G.e = 2;
        }
    }

    @Override // X.C0M44
    public final void pausePlay() {
        C1312100k8j c1312100k8j = this.d;
        if (c1312100k8j != null) {
            C1311810k8G c1311810k8G = c1312100k8j.j;
            c1311810k8G.b.LIZIZ().pause();
            ISimPlayer.IVideoInfoProvider videoInfoProvider = c1311810k8G.b.LIZIZ().getVideoInfoProvider();
            if (videoInfoProvider != null) {
                videoInfoProvider.stopSamplePlayProgress();
            }
            c1311810k8G.e = 3;
        }
    }

    @Override // X.C0M44
    public final void LIZ() {
        Integer numValueOf;
        int width;
        int height;
        FrameLayout.LayoutParams layoutParams;
        WindowManager windowManager;
        Display defaultDisplay;
        Display display;
        C1312100k8j c1312100k8j = this.d;
        if (c1312100k8j != null) {
            Video video = c1312100k8j.LJ().getVideo();
            c1312100k8j.l = video;
            if (video != null) {
                Integer numValueOf2 = Integer.valueOf(video.getWidth());
                Video video2 = c1312100k8j.l;
                if (video2 != null) {
                    numValueOf = Integer.valueOf(video2.getHeight());
                } else {
                    numValueOf = null;
                }
                if (numValueOf2 != null && numValueOf != null) {
                    float fIntValue = numValueOf.intValue() / numValueOf2.intValue();
                    ViewGroup viewGroup = c1312100k8j.a;
                    if (viewGroup.getWidth() == 0) {
                        DisplayMetrics displayMetrics = new DisplayMetrics();
                        if (Build.VERSION.SDK_INT >= 30) {
                            FragmentActivity activity = c1312100k8j.b.getActivity();
                            if (activity != null && (display = activity.getDisplay()) != null) {
                                display.getRealMetrics(displayMetrics);
                            }
                        } else {
                            FragmentActivity activity2 = c1312100k8j.b.getActivity();
                            if (activity2 != null && (windowManager = activity2.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                                defaultDisplay.getRealMetrics(displayMetrics);
                            }
                        }
                        float f = displayMetrics.density;
                        width = displayMetrics.widthPixels;
                        height = displayMetrics.heightPixels - ((int) ((58 * f) + 0.5f));
                    } else {
                        width = viewGroup.getWidth();
                        height = viewGroup.getHeight();
                    }
                    if (width != 0 && height != 0) {
                        float f2 = width;
                        float fIntValue2 = numValueOf.intValue() * f2;
                        float fIntValue3 = numValueOf2.intValue();
                        float f3 = height;
                        if (1 - 0.2d < fIntValue2 / (fIntValue3 * f3)) {
                            layoutParams = new FrameLayout.LayoutParams((int) (f3 / fIntValue), height);
                        } else {
                            layoutParams = new FrameLayout.LayoutParams(width, (int) (f2 * fIntValue));
                        }
                        layoutParams.gravity = 17;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1312100k8j.a, R.id._4jj_res_0x7f0ac62a), layoutParams);
                    }
                }
            }
            C1311810k8G c1311810k8G = c1312100k8j.j;
            c1311810k8G.d = c1312100k8j;
            Aweme aweme = c1312100k8j.LJ();
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            if (aweme.getTakeDownReason() != 6 && aweme.getVideo() != null) {
                BasicFuncPlayerImpl basicFuncPlayerImpl = c1311810k8G.b;
                boolean zIsNeedSetCookie = false;
                basicFuncPlayerImpl.LIZIZ().setSurface(c1311810k8G.c.getSurface(), false);
                basicFuncPlayerImpl.LIZ();
                BasicFuncPlayerImpl basicFuncPlayerImpl2 = c1311810k8G.b;
                basicFuncPlayerImpl2.b = c1311810k8G;
                c1311810k8G.f = true;
                C20073313Zg c20073313Zg = new C20073313Zg();
                SimVideo simVideoLJIIIZ = C20055213Sh.LJIIIZ(aweme.getVideo());
                PlayRequest playRequest = c20073313Zg.LIZ;
                playRequest.LIZJ = simVideoLJIIIZ;
                playRequest.setInitialStartTimeMs((int) 0);
                c20073313Zg.LIZ.setLoop(true);
                c20073313Zg.LIZ.LJIIIZ = true;
                c20073313Zg.LJFF("basic_func_video");
                Video video3 = aweme.getVideo();
                if (video3 != null) {
                    zIsNeedSetCookie = video3.isNeedSetCookie();
                }
                c20073313Zg.LIZ.setNeedCookie(zIsNeedSetCookie);
                c20073313Zg.LJ("basic_func_video");
                PlayRequest playRequest2 = c20073313Zg.LIZ();
                Intrinsics.checkNotNullParameter(playRequest2, "playRequest");
                basicFuncPlayerImpl2.LIZIZ().prepare(playRequest2);
                basicFuncPlayerImpl2.LIZ();
                ISimPlayer.IVideoInfoProvider videoInfoProvider = c1311810k8G.b.LIZIZ().getVideoInfoProvider();
                if (videoInfoProvider != null) {
                    videoInfoProvider.LIZIZ(300);
                }
                c1311810k8G.e = 2;
                return;
            }
            DmtToast.makeNeutralToast(applicationContext, R.string.__res_0x7f11b77c).show();
        }
    }

    @Override // X.C0M44
    public final void LJI() {
        long j;
        TreeSet<AbstractC1681620tkj> drawers;
        long jIntValue;
        Integer num;
        TextView textView;
        TextView textView2;
        ViewGroup.LayoutParams layoutParams;
        LinearLayout linearLayout;
        C1312400k9D c1312400k9D = this.e;
        C0L5V c0l5v = c1312400k9D.i;
        if (c0l5v != null) {
            if (!c1312400k9D.f3153m) {
                c1312400k9D.l = c0l5v.LIZ;
                c1312400k9D.o = c0l5v.LIZIZ;
                LinearLayout linearLayout2 = c0l5v.LIZJ;
                LinearLayout linearLayout3 = null;
                if (linearLayout2 != null) {
                    textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.fg3);
                } else {
                    textView = null;
                }
                c1312400k9D.p = textView;
                C0L5V c0l5v2 = c1312400k9D.i;
                if (c0l5v2 != null && (linearLayout = c0l5v2.LIZJ) != null) {
                    textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._03b_res_0x7f0ab017);
                } else {
                    textView2 = null;
                }
                c1312400k9D.q = textView2;
                C0L5V c0l5v3 = c1312400k9D.i;
                if (c0l5v3 != null) {
                    linearLayout3 = c0l5v3.LIZJ;
                }
                c1312400k9D.r = linearLayout3;
                RoundImageView roundImageView = c1312400k9D.o;
                if (roundImageView != null && (layoutParams = roundImageView.getLayoutParams()) != null) {
                    layoutParams.width = 270;
                    layoutParams.height = 426;
                }
                LinearLayout linearLayout4 = c1312400k9D.r;
                if (linearLayout4 != null) {
                    C1214150hak.LJFF(linearLayout4, 267);
                }
                TextView textView3 = c1312400k9D.q;
                if (textView3 != null) {
                    textView3.setTextSize(16.0f);
                }
                TextView textView4 = c1312400k9D.p;
                if (textView4 != null) {
                    textView4.setTextSize(16.0f);
                }
                c1312400k9D.f3153m = true;
            }
            CustomizedUISeekBar customizedUISeekBar = c1312400k9D.l;
            if (customizedUISeekBar != null) {
                customizedUISeekBar.setProgress(0);
            }
            CustomizedUISeekBar customizedUISeekBar2 = c1312400k9D.l;
            if (customizedUISeekBar2 != null) {
                customizedUISeekBar2.setOnSeekBarChangeListener((AbstractC1681660tkn) c1312400k9D.u);
            }
            CustomizedUISeekBar customizedUISeekBar3 = c1312400k9D.l;
            if (customizedUISeekBar3 != null) {
                VideoControl videoControl = c1312400k9D.LJ().getVideoControl();
                if (videoControl != null && videoControl.showProgressBar != 0) {
                    customizedUISeekBar3.setVisibility(0);
                } else {
                    customizedUISeekBar3.setVisibility(8);
                }
                Aweme awemeLJ = c1312400k9D.LJ();
                if (awemeLJ != null && (num = awemeLJ.duration) != null) {
                    jIntValue = num.intValue();
                } else {
                    jIntValue = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
                }
                c1312400k9D.n = jIntValue;
                customizedUISeekBar3.setMax((int) jIntValue);
            }
            CustomizedUISeekBar customizedUISeekBar4 = c1312400k9D.l;
            if (customizedUISeekBar4 != null && (drawers = customizedUISeekBar4.getDrawers()) != null) {
                Iterator<AbstractC1681620tkj> it = drawers.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(c1312400k9D.LJ());
                }
            }
            long j2 = c1312400k9D.n;
            long j3 = 0;
            if (j2 < 0) {
                j = 0;
            } else {
                j = j2 / 1000;
            }
            long j4 = 60;
            long j5 = j / j4;
            if (j2 >= 0) {
                j3 = j2 / 1000;
            }
            long j6 = j3 % j4;
            TextView textView5 = c1312400k9D.q;
            if (textView5 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C1312400k9D.LJIIJJI(j5));
                sb.append(':');
                sb.append(C1312400k9D.LJIIJJI(j6));
                textView5.setText(StringBuilderCache.release(sb));
            }
        }
    }

    public final View LJII(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C0M44
    public final void seek(float f) {
        C1312100k8j c1312100k8j = this.d;
        if (c1312100k8j != null) {
            c1312100k8j.j.b.LIZIZ().seek(f);
        }
    }

    @Override // X.C0M44
    public final Observable<C1399070mP0> LIZJ(float f) {
        Callable<C1399070mP0> callableLJ;
        ISimPlayer.IVideoInfoProvider videoInfoProvider = this.d.j.b.LIZIZ().getVideoInfoProvider();
        if (videoInfoProvider != null) {
            callableLJ = videoInfoProvider.LJ(f);
        } else {
            callableLJ = null;
        }
        return Observable.fromCallable(callableLJ);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        Iterator<OnUIPlayListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onPausePlay(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        Iterator<OnUIPlayListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onResumePlay(str);
        }
    }

    @Override // X.C0M44
    public final void LJFF(C0M4A params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.c = params.LIZ;
        C1312100k8j c1312100k8j = this.d;
        C1312400k9D listener = this.e;
        c1312100k8j.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) c1312100k8j.i).contains(listener)) {
            ((ArrayList) c1312100k8j.i).add(listener);
        }
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((C0M49) it.next()).LIZ(params);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        Iterator<OnUIPlayListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onRenderFirstFrame(str, playerFirstFrameEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekEnd(String str, boolean z) {
        Iterator<OnUIPlayListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onSeekEnd(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        Iterator<OnUIPlayListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onPlayProgressChange(str, j, j2);
        }
    }

    public C1312390k9C(Context context, final Fragment fragment, View view, C0L5V c0l5v) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(view, "view");
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.f = new ArrayList();
        this.b = view;
        C1312100k8j c1312100k8j = new C1312100k8j(fragment, LJII(R.id.zho));
        this.d = c1312100k8j;
        if (!((ArrayList) c1312100k8j.i).contains(this)) {
            ((ArrayList) c1312100k8j.i).add(this);
        }
        C1312400k9D c1312400k9D = new C1312400k9D(c0l5v, this, view, fragment);
        this.e = c1312400k9D;
        arrayList.add(new ViewOnTouchListenerC21603019Zp(fragment, LJII(R.id.be5)));
        arrayList.add(new C1312510k9O(fragment, LJII(R.id.f6p)));
        arrayList.add(new C1312430k9G(fragment, LJII(R.id.comment_layout)));
        arrayList.add(new C1312450k9I(fragment, LJII(R.id.d6d)));
        final View viewLJII = LJII(R.id.w6m);
        arrayList.add(new AbstractC1312530k9Q(fragment, viewLJII) { // from class: X.0k9L
            public String i;

            @Override // X.AbstractC1312530k9Q
            public final void LIZIZ() {
            }

            @Override // X.AbstractC1312530k9Q
            public final void LIZJ() {
            }

            @Override // X.AbstractC1312530k9Q
            public final void LJI(Fragment fragment2) {
                Intrinsics.checkNotNullParameter(fragment2, "fragment");
            }

            @Override // X.AbstractC1312530k9Q
            public final void LJIIJ() {
            }

            @Override // X.AbstractC1312530k9Q
            public final void LJII() {
                long shareCount;
                String string;
                AwemeStatistics statistics;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.x37);
                TransmitHandler transmitHandler = Utils.LIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Utils.LIZIZ(this.c));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.x1__res_0x7f0a9cee), Utils.LIZIZ(this.c));
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.x37), ViewOnTouchListenerC1006003pn.a);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.x1__res_0x7f0a9cee).setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.x1__res_0x7f0a9cee).setVisibility(0);
                Aweme awemeLJ = LJ();
                if (awemeLJ != null && (statistics = awemeLJ.getStatistics()) != null) {
                    shareCount = statistics.getShareCount();
                } else {
                    shareCount = 0;
                }
                Aweme awemeLJ2 = LJ();
                FragmentActivity fragmentActivity = this.c;
                if (fragmentActivity != null && fragmentActivity.getString(R.string.__res_0x7f117ff1) != null) {
                    string = this.c.getString(R.string.__res_0x7f117ff1);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                } else {
                    string = "分享";
                }
                this.i = Utils.LIZ(awemeLJ2, shareCount, string);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.x1__res_0x7f0a9cee)).setText(this.i);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment, viewLJII);
                Intrinsics.checkNotNullParameter(viewLJII, "view");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                this.i = "";
            }
        });
        arrayList.add(new C1312720k9j(fragment, LJII(R.id._4ld_res_0x7f0ac674)));
        final View viewLJII2 = LJII(R.id.mb8);
        arrayList.add(new AbstractC1312530k9Q(fragment, viewLJII2) { // from class: X.0k9V
            public TextView i;

            @Override // X.AbstractC1312530k9Q
            public final void LIZIZ() {
            }

            @Override // X.AbstractC1312530k9Q
            public final void LIZJ() {
            }

            @Override // X.AbstractC1312530k9Q
            public final void LJI(Fragment fragment2) {
                Intrinsics.checkNotNullParameter(fragment2, "fragment");
            }

            @Override // X.AbstractC1312530k9Q
            public final void LJIIJ() {
            }

            @Override // X.AbstractC1312530k9Q
            public final void LJII() {
                User author;
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.title);
                this.i = textView;
                if (textView != null) {
                    TransmitHandler transmitHandler = Utils.LIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, Utils.LIZIZ(this.c));
                }
                Aweme awemeLJ = LJ();
                if (awemeLJ != null) {
                    awemeLJ.isAd();
                }
                TextView view2 = this.i;
                Intrinsics.checkNotNull(view2);
                Intrinsics.checkNotNullParameter(view2, "view");
                Aweme awemeLJ2 = LJ();
                if (awemeLJ2 != null) {
                    author = awemeLJ2.getAuthor();
                } else {
                    author = null;
                }
                if (author != null) {
                    String strLIZIZ = UserNameUtils.LIZIZ(author, "");
                    TextView textView2 = this.i;
                    if (textView2 != null) {
                        textView2.setText(this.c.getString(R.string.__res_0x7f113036, strLIZIZ));
                    }
                } else {
                    TextView textView3 = this.i;
                    if (textView3 != null) {
                        textView3.setText(this.c.getString(R.string.__res_0x7f113036, ""));
                    }
                }
                if (LJ() != null && ((!LJ().isCanPlay() || LJ().isDelete()) && !C2026907q4.LIZIZ(LJ()))) {
                    TextView textView4 = this.i;
                    if (textView4 != null) {
                        textView4.setVisibility(4);
                        return;
                    }
                    return;
                }
                TextView textView5 = this.i;
                if (textView5 == null) {
                    return;
                }
                textView5.setVisibility(0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment, viewLJII2);
                Intrinsics.checkNotNullParameter(viewLJII2, "view");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }
        });
        arrayList.add(new C1312670k9e(fragment, LJII(R.id.lah)));
        arrayList.add(new C1312620k9Z(fragment, LJII(R.id.od9)));
        final View viewLJII3 = LJII(R.id.ijz);
        arrayList.add(new AbstractC1312530k9Q(fragment, viewLJII3) { // from class: X.0Vrg
            @Override // X.AbstractC1312530k9Q
            public final void LIZIZ() {
            }

            @Override // X.AbstractC1312530k9Q
            public final void LIZJ() {
            }

            @Override // X.AbstractC1312530k9Q
            public final void LJI(Fragment fragment2) {
                Intrinsics.checkNotNullParameter(fragment2, "fragment");
            }

            @Override // X.AbstractC1312530k9Q
            public final void LJIIJ() {
            }

            @Override // X.AbstractC1312530k9Q
            public final void LJII() {
                String content;
                AwemeRiskModel awemeRiskModel;
                LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ijz);
                if (linearLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, null);
                    linearLayout.setClickable(false);
                    C815150Vra.LJ(linearLayout);
                    if (!LJ().isAd() && C21629519e6.LJJLL(LJ()) && !C21629519e6.LJJLJLI(LJ()) && !C21621719cq.LJJI(LJ())) {
                        AwemeRiskModel awemeRiskModel2 = LJ().getAwemeRiskModel();
                        if (awemeRiskModel2 != null) {
                            content = awemeRiskModel2.getContent();
                        } else {
                            content = null;
                        }
                        if (TextUtils.isEmpty(content)) {
                            linearLayout.setVisibility(8);
                        } else {
                            linearLayout.setVisibility(0);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._269_res_0x7f0abd47);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            if (textView != null) {
                                textView.setText(content);
                                textView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(linearLayout.getResources(), R.color.SDQuaternary));
                            }
                            linearLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(linearLayout.getResources(), R.color.SDQuaternary));
                        }
                        Aweme awemeLJ = LJ();
                        if (awemeLJ != null) {
                            awemeRiskModel = awemeLJ.getAwemeRiskModel();
                        } else {
                            awemeRiskModel = null;
                        }
                        C815150Vra.LIZ(awemeRiskModel, linearLayout);
                    } else {
                        linearLayout.setVisibility(8);
                    }
                    if (linearLayout.getParent() instanceof LinearLayout) {
                        Object parent = linearLayout.getParent();
                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.widget.LinearLayout");
                        ((View) parent).setClickable(false);
                        Object parent2 = linearLayout.getParent();
                        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.widget.LinearLayout");
                        ((View) parent2).setBackground(null);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment, viewLJII3);
                Intrinsics.checkNotNullParameter(viewLJII3, "view");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }
        });
        arrayList.add(c1312100k8j);
        arrayList.add(c1312400k9D);
    }
}
