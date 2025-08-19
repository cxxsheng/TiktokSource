package com.bytedance.android.gamecp_business_impl.service.strategy.card;

import X.C0BT1;
import X.C0L54;
import X.C0W3M;
import X.C0W3N;
import X.C1074380dxJ;
import X.C1076400e0Z;
import X.C1312000k8Z;
import X.C1678090tf2;
import X.C1690670tzK;
import X.C19710311xK;
import X.C20055313Si;
import X.C20121713hU;
import X.C20121913hW;
import X.C20232213zJ;
import X.C20233013zR;
import X.C2031607qp;
import X.C405370FoC;
import X.C709902j8;
import X.C817240Vux;
import X.InterfaceC1310080k5T;
import X.InterfaceC1341470ku6;
import X.InterfaceC1678100tf3;
import X.InterfaceC19710211xJ;
import X.InterfaceC20091213cZ;
import X.InterfaceC20176913qO;
import X.InterfaceC20233313zU;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ComponentActivity;
import androidx.core.util.Pair;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GameStrategyVideoViewHolder;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController;
import com.bytedance.android.gamecp.host_api.strategy.card.AwemeAction$ActionResult;
import com.bytedance.android.gamecp.host_api.strategy.card.AwemeAction$ActionType;
import com.bytedance.android.gamecp.host_api.strategy.card.IAwemeCard;
import com.bytedance.android.gamecp_business_impl.service.strategy.card.AwemeCardImpl;
import com.bytedance.android.gamecp_business_impl.service.strategy.fragment.StrategyDialogActivity;
import com.bytedance.android.gamecp_business_impl.service.strategy.fragment.StrategyDialogFragment;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.watson.assist.utils.DebugLog;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.DashVideoInfo;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.metrics.LikeVideoEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayFinishEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayTimeEvent;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.simkit.model.builder.DashItemBuilder;
import com.ss.android.ugc.aweme.simkit.model.builder.PlayerOptionsBuilder;
import com.ss.android.ugc.aweme.simkit.model.builder.SimDataBuilder;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.MediaType;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import com.ss.ugc.aweme.ImageUrlStruct;
import io.reactivex.disposables.CompositeDisposable;
import java.io.Serializable;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class AwemeCardImpl implements IAwemeCard, InterfaceC20091213cZ, C0W3M, InterfaceC1341470ku6 {
    public VideoSurfaceHolderImpl A;
    public C1678090tf2 B;
    public C0W3N D;
    public CollectActionPresenter E;
    public InterfaceC1678100tf3 F;
    public boolean G;

    /* renamed from: J, reason: collision with root package name */
    public HashMap<String, String> f5529J;
    public HashMap<String, String> K;
    public View a;
    public SimpleDraweeView b;
    public View c;
    public SimpleDraweeView d;
    public FrameLayout e;
    public CardView f;
    public ConstraintLayout g;
    public TextView h;
    public ProgressBar i;
    public FrameLayout j;
    public CommonHorizonView k;
    public ConstraintLayout l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f5530m;
    public boolean n;
    public long o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public Context f5531t;
    public Aweme u;
    public C1690670tzK w;
    public C20232213zJ x;
    public C20233013zR y;
    public ISimPlayer z;
    public IAwemeCard.CardType v = IAwemeCard.CardType.UNDEFINED;
    public final CompositeDisposable C = new CompositeDisposable();
    public final EnumMap<AwemeAction$ActionType, Function1<AwemeAction$ActionResult, Unit>> H = new EnumMap<>(AwemeAction$ActionType.class);
    public String I = "";
    public Long L = 0L;
    public final Lazy M = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(10));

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

    public final boolean LJIIZILJ() {
        return ((Boolean) this.M.getValue()).booleanValue();
    }

    public final HashMap<String, String> LJIILL() {
        if (!this.G) {
            return this.f5529J;
        }
        HashMap<String, String> map = new HashMap<>();
        HashMap<String, String> map2 = this.f5529J;
        if (map2 != null) {
            map.putAll(map2);
        }
        HashMap<String, String> map3 = this.K;
        if (map3 == null) {
            return map;
        }
        map.putAll(map3);
        return map;
    }

    @Override // X.InterfaceC20091213cZ
    public final FrameLayout getPlayViewContainer() {
        View view = this.c;
        Intrinsics.checkNotNull(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iu8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC20233313zU
    public final void LIZIZ() {
        String nickname;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = this.u;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append("  replacePlayer");
        DebugLog.LIZLLL("AwemeCard", StringBuilderCache.release(sb));
        C20232213zJ c20232213zJ = this.x;
        if (c20232213zJ != null) {
            C1690670tzK c1690670tzKLIZ = c20232213zJ.LIZ();
            C20232213zJ c20232213zJ2 = this.x;
            if (c20232213zJ2 != null) {
                c20232213zJ2.LIZIZ(this.w);
            }
            this.w = c1690670tzKLIZ;
            this.z = c1690670tzKLIZ.LLIIJLIL();
        }
    }

    public final float LJIILIIL() {
        Resources resources;
        Configuration configuration;
        Context context = this.f5531t;
        if (context != null && (resources = context.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 2) {
            return UIUtils.dip2Px(this.f5531t, 339.0f);
        }
        return RangesKt___RangesKt.coerceAtMost(C0BT1.LIZ(), (int) UIUtils.dip2Px(this.f5531t, 460.0f)) - UIUtils.dip2Px(this.f5531t, 36.0f);
    }

    @Override // X.InterfaceC20233313zU
    public final String getAid() {
        String nickname;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = this.u;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append("  getAid");
        DebugLog.LIZLLL("AwemeCard", StringBuilderCache.release(sb));
        Aweme aweme2 = this.u;
        if (aweme2 == null) {
            return null;
        }
        return aweme2.getAid();
    }

    @Override // X.InterfaceC20233313zU
    public final void mute() {
        String nickname;
        ISimPlayer.IConfigSetter configSetter;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = this.u;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append("  mute");
        DebugLog.LIZLLL("AwemeCard", StringBuilderCache.release(sb));
        ISimPlayer iSimPlayer = this.z;
        if (iSimPlayer != null && (configSetter = iSimPlayer.getConfigSetter()) != null) {
            configSetter.mute();
        }
        Function1<AwemeAction$ActionResult, Unit> function1 = this.H.get(AwemeAction$ActionType.ACTION_MUTE);
        if (function1 != null) {
            function1.invoke(AwemeAction$ActionResult.SUCCESS);
        }
    }

    @Override // X.InterfaceC20233313zU
    public final void release() {
        String nickname;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = this.u;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append("  release");
        DebugLog.LIZLLL("AwemeCard", StringBuilderCache.release(sb));
        C20232213zJ c20232213zJ = this.x;
        if (c20232213zJ != null) {
            c20232213zJ.LIZIZ(this.w);
        }
        this.z = null;
        this.w = null;
        CommonHorizonView commonHorizonView = this.k;
        if (commonHorizonView != null) {
            commonHorizonView.stopLoop();
        }
        CommonHorizonView commonHorizonView2 = this.k;
        if (commonHorizonView2 != null) {
            commonHorizonView2.unbind();
        }
        this.q = false;
        this.k = null;
        C0W3N c0w3n = this.D;
        if (c0w3n != null) {
            c0w3n.unBindView();
        }
        C0W3N c0w3n2 = this.D;
        if (c0w3n2 != null) {
            c0w3n2.unBindModel();
        }
        CollectActionPresenter collectActionPresenter = this.E;
        if (collectActionPresenter != null) {
            collectActionPresenter.unBindView();
        }
        CollectActionPresenter collectActionPresenter2 = this.E;
        if (collectActionPresenter2 != null) {
            collectActionPresenter2.unBindModel();
        }
        if (!this.C.isDisposed()) {
            this.C.dispose();
        }
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // X.InterfaceC20233313zU
    public final void reset() {
        String nickname;
        long watchedDuration;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = this.u;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append("  reset");
        DebugLog.LIZLLL("AwemeCard", StringBuilderCache.release(sb));
        C1690670tzK c1690670tzK = this.w;
        if (c1690670tzK != null) {
            watchedDuration = c1690670tzK.getWatchedDuration();
        } else {
            watchedDuration = 0;
        }
        this.o = watchedDuration;
        C20232213zJ c20232213zJ = this.x;
        if (c20232213zJ != null) {
            c20232213zJ.LIZIZ(this.w);
        }
        this.z = null;
        this.w = null;
        CommonHorizonView commonHorizonView = this.k;
        if (commonHorizonView != null) {
            commonHorizonView.stopLoop();
        }
        CommonHorizonView commonHorizonView2 = this.k;
        if (commonHorizonView2 != null) {
            commonHorizonView2.unbind();
        }
        this.q = false;
        ProgressBar progressBar = this.i;
        if (progressBar != null) {
            progressBar.setProgress(0);
        }
        TextView textView = this.h;
        if (textView != null) {
            textView.setText("0:00");
        }
        this.H.clear();
    }

    @Override // X.InterfaceC20233313zU
    public final void unMute() {
        String nickname;
        ISimPlayer.IConfigSetter configSetter;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = this.u;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append("  unMute");
        DebugLog.LIZLLL("AwemeCard", StringBuilderCache.release(sb));
        ISimPlayer iSimPlayer = this.z;
        if (iSimPlayer != null && (configSetter = iSimPlayer.getConfigSetter()) != null) {
            configSetter.unmute();
        }
        Function1<AwemeAction$ActionResult, Unit> function1 = this.H.get(AwemeAction$ActionType.ACTION_MUTE);
        if (function1 != null) {
            function1.invoke(AwemeAction$ActionResult.SUCCESS);
        }
    }

    @Override // X.InterfaceC20233313zU
    public final void stop() {
        String nickname;
        InterfaceC20233313zU interfaceC20233313zU;
        String nickname2;
        long watchedDuration;
        User author;
        ISimPlayer.IPlayState playState;
        User author2;
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = this.u;
        Long lValueOf = null;
        if (aweme != null && (author2 = aweme.getAuthor()) != null) {
            nickname = author2.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append("  stop");
        DebugLog.LIZLLL("AwemeCard", StringBuilderCache.release(sb));
        ISimPlayer iSimPlayer = this.z;
        if (iSimPlayer != null && (playState = iSimPlayer.getPlayState()) != null && playState.getState() == 5) {
            return;
        }
        ISimPlayer iSimPlayer2 = this.z;
        if (iSimPlayer2 != null) {
            iSimPlayer2.pause();
        }
        C20233013zR c20233013zR = this.y;
        if (c20233013zR != null) {
            interfaceC20233313zU = c20233013zR.LIZLLL;
        } else {
            interfaceC20233313zU = null;
        }
        if (!Intrinsics.areEqual(interfaceC20233313zU, this)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onPlayStop ");
            Aweme aweme2 = this.u;
            if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
                nickname2 = author.getNickname();
            } else {
                nickname2 = null;
            }
            sb2.append(nickname2);
            sb2.append("  watchedDuration = ");
            C1690670tzK c1690670tzK = this.w;
            if (c1690670tzK != null) {
                lValueOf = Long.valueOf(c1690670tzK.getWatchedDuration());
            }
            sb2.append(lValueOf);
            sb2.append(" mPlayDuration = ");
            sb2.append(this.o);
            DebugLog.LIZLLL("AwemeCard", StringBuilderCache.release(sb2));
            InterfaceC1678100tf3 interfaceC1678100tf3 = this.F;
            if (interfaceC1678100tf3 != null) {
                C1690670tzK c1690670tzK2 = this.w;
                if (c1690670tzK2 != null) {
                    watchedDuration = c1690670tzK2.getWatchedDuration();
                } else {
                    watchedDuration = this.o;
                }
                interfaceC1678100tf3.u1(watchedDuration, this.n);
            }
        }
    }

    @Override // X.InterfaceC20233313zU
    public final void play() {
        String nickname;
        String str;
        ISimPlayer.IPlayState playState;
        Integer numValueOf;
        VideoSurfaceHolderImpl videoSurfaceHolderImpl;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        MediaType mediaType;
        boolean z;
        List<String> urlList;
        String urlKey;
        DashVideoInfo dashVideoInfo;
        ISimPlayer iSimPlayer;
        SimVideoUrlModel simVideoUrlModel;
        VideoUrlModel playAddr;
        List<BitRate> bitRate;
        int i;
        VideoUrlModel playAddr2;
        VideoUrlModel playAddr3;
        String str2;
        C1690670tzK c1690670tzK;
        ISimPlayer iSimPlayerLLIIJLIL;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = this.u;
        String ratio = null;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append("  play");
        DebugLog.LIZLLL("AwemeCard", StringBuilderCache.release(sb));
        this.n = false;
        Aweme aweme2 = this.u;
        if (aweme2 != null) {
            C20232213zJ c20232213zJ = this.x;
            if (c20232213zJ != null) {
                str = c20232213zJ.LIZIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, aweme2.getAid())) {
                C20232213zJ c20232213zJ2 = this.x;
                if (c20232213zJ2 != null) {
                    str2 = c20232213zJ2.LIZJ;
                } else {
                    str2 = null;
                }
                if (Intrinsics.areEqual(str2, aweme2.getMixId())) {
                    C20232213zJ c20232213zJ3 = this.x;
                    if (c20232213zJ3 != null && c20232213zJ3.LIZLLL != null) {
                        if (c20232213zJ3 != null) {
                            c20232213zJ3.LIZIZ(this.w);
                        }
                        C20232213zJ c20232213zJ4 = this.x;
                        if (c20232213zJ4 != null) {
                            c1690670tzK = c20232213zJ4.LIZLLL;
                        } else {
                            c1690670tzK = null;
                        }
                        this.w = c1690670tzK;
                        if (c1690670tzK != null) {
                            iSimPlayerLLIIJLIL = c1690670tzK.LLIIJLIL();
                        } else {
                            iSimPlayerLLIIJLIL = null;
                        }
                        this.z = iSimPlayerLLIIJLIL;
                    }
                    C20232213zJ c20232213zJ5 = this.x;
                    if (c20232213zJ5 != null) {
                        C1690670tzK c1690670tzK2 = c20232213zJ5.LIZLLL;
                        if (c1690670tzK2 != null) {
                            c20232213zJ5.LIZ.offerLast(c1690670tzK2);
                        }
                        c20232213zJ5.LIZIZ = null;
                        c20232213zJ5.LIZJ = null;
                        c20232213zJ5.LIZLLL = null;
                    }
                }
            }
            ISimPlayer iSimPlayer2 = this.z;
            if (iSimPlayer2 != null && (playState = iSimPlayer2.getPlayState()) != null && (numValueOf = Integer.valueOf(playState.getState())) != null) {
                if (numValueOf.intValue() == 0) {
                    if (this.v == IAwemeCard.CardType.VIDEO) {
                        mediaType = MediaType.VIDEO;
                    } else {
                        mediaType = MediaType.AUDIO;
                    }
                    ISimPlayer iSimPlayer3 = this.z;
                    if (iSimPlayer3 != null) {
                        C20233013zR c20233013zR = this.y;
                        if (c20233013zR != null && c20233013zR.isMute()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
                        SimDataBuilder simDataBuilder = new SimDataBuilder();
                        simDataBuilder.setSourceID(aweme2.getAid());
                        C20121713hU c20121713hUCreatePlayItem = simDataBuilder.createPlayItem();
                        Video video = aweme2.getVideo();
                        if (video != null && (playAddr3 = video.getPlayAddr()) != null) {
                            urlList = playAddr3.getUrlList();
                        } else {
                            urlList = null;
                        }
                        c20121713hUCreatePlayItem.LIZLLL = urlList;
                        Video video2 = aweme2.getVideo();
                        if (video2 != null && (playAddr2 = video2.getPlayAddr()) != null) {
                            urlKey = playAddr2.getUrlKey();
                        } else {
                            urlKey = null;
                        }
                        c20121713hUCreatePlayItem.LIZIZ = urlKey;
                        c20121713hUCreatePlayItem.LIZJ = 0;
                        PlayerOptionsBuilder playerOptionsBuilderPlayerOptions = c20121713hUCreatePlayItem.LIZ().playerOptions();
                        playerOptionsBuilderPlayerOptions.setMediaType(mediaType);
                        playerOptionsBuilderPlayerOptions.setMute(z);
                        SimDataBuilder upToBuilder = playerOptionsBuilderPlayerOptions.setUpToBuilder();
                        DashItemBuilder dashItemBuilderCreateDashItem = upToBuilder.createDashItem();
                        Video video3 = aweme2.getVideo();
                        if (video3 != null) {
                            dashVideoInfo = video3.getDashVideoInfo();
                        } else {
                            dashVideoInfo = null;
                        }
                        dashItemBuilderCreateDashItem.setDashVideoInfo(C20055313Si.LIZ(dashVideoInfo));
                        dashItemBuilderCreateDashItem.setUpToBuilder();
                        Video video4 = aweme2.getVideo();
                        if (video4 != null && (bitRate = video4.getBitRate()) != null) {
                            for (BitRate bitRate2 : bitRate) {
                                C20121713hU c20121713hUCreatePlayItem2 = upToBuilder.createPlayItem();
                                if (bitRate2.isBytevc1() == 1) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                c20121713hUCreatePlayItem2.LIZJ = i;
                                c20121713hUCreatePlayItem2.LJ = bitRate2.getSize();
                                c20121713hUCreatePlayItem2.LIZIZ = bitRate2.getUrlKey();
                                c20121713hUCreatePlayItem2.LIZLLL = bitRate2.urlList();
                                C20121913hW c20121913hW = new C20121913hW(c20121713hUCreatePlayItem2);
                                c20121913hW.LIZ = bitRate2.getBitRate();
                                c20121913hW.LIZIZ = bitRate2.getGearName();
                                c20121913hW.LIZJ = bitRate2.getQualityType();
                                c20121713hUCreatePlayItem2.LJFF = c20121913hW;
                                c20121713hUCreatePlayItem2.LIZ();
                            }
                        }
                        Intrinsics.checkNotNull(upToBuilder);
                        PlayRequest playRequestBuildPlayRequest = upToBuilder.toBuild().buildPlayRequest();
                        playRequestBuildPlayRequest.getClass();
                        playRequestBuildPlayRequest.LJIIZILJ = "gamecp_strategy";
                        iSimPlayer3.prepare(playRequestBuildPlayRequest);
                        InterfaceC1310080k5T legacy = iSimPlayer3.getLegacy();
                        if (legacy != null && (simVideoUrlModel = ((C1312000k8Z) legacy).LIZ.LIZLLL) != null) {
                            Video video5 = aweme2.getVideo();
                            if (video5 != null && (playAddr = video5.getPlayAddr()) != null) {
                                ratio = playAddr.getRatio();
                            }
                            simVideoUrlModel.setRatio(ratio);
                        }
                        ISimPlayer iSimPlayer4 = this.z;
                        if (iSimPlayer4 != null) {
                            iSimPlayer4.setOnUIPlayListener(this.B);
                        }
                        VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = this.A;
                        if (videoSurfaceHolderImpl2 != null && (iSimPlayer = this.z) != null) {
                            iSimPlayer.setSurface(videoSurfaceHolderImpl2.getSurface());
                        }
                        ISimPlayer.IVideoInfoProvider videoInfoProvider2 = iSimPlayer3.getVideoInfoProvider();
                        if (videoInfoProvider2 != null) {
                            videoInfoProvider2.startSamplePlayProgress();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (numValueOf.intValue() == 5 && (videoSurfaceHolderImpl = this.A) != null) {
                    ISimPlayer iSimPlayer5 = this.z;
                    if (iSimPlayer5 != null) {
                        iSimPlayer5.setOnUIPlayListener(this.B);
                    }
                    ISimPlayer iSimPlayer6 = this.z;
                    if (iSimPlayer6 != null) {
                        iSimPlayer6.setSurface(videoSurfaceHolderImpl.getSurface());
                    }
                    ISimPlayer iSimPlayer7 = this.z;
                    if (iSimPlayer7 != null) {
                        iSimPlayer7.resume();
                    }
                    ISimPlayer iSimPlayer8 = this.z;
                    if (iSimPlayer8 != null && (videoInfoProvider = iSimPlayer8.getVideoInfoProvider()) != null) {
                        videoInfoProvider.startSamplePlayProgress();
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.card.IAwemeCard
    public final void LJIIJ(GameStrategyVideoViewHolder listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.F = listener;
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.card.IAwemeCard
    public final Long getJumpUri(InterfaceC19710211xJ aweme) {
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Aweme aweme3 = this.u;
        if (aweme3 != null) {
            return aweme3.authorUserId;
        }
        C405370FoC c405370FoC = (C405370FoC) ModelUtilsKt.LIZ(C405370FoC.class, aweme);
        if (c405370FoC == null || (aweme2 = c405370FoC.LIZ) == null) {
            return null;
        }
        return aweme2.authorUserId;
    }

    public final String LJIILJJIL(long j) {
        String strValueOf;
        if (j <= 0) {
            return "0:00";
        }
        long j2 = 60;
        long j3 = j / j2;
        long j4 = j - (j2 * j3);
        if (j4 < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(j4);
            strValueOf = StringBuilderCache.release(sb);
        } else {
            strValueOf = String.valueOf(j4);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(j3);
        sb2.append(':');
        sb2.append(strValueOf);
        return StringBuilderCache.release(sb2);
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectFailed(Exception exc) {
        String message;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCollectFailed  ");
        if (exc != null) {
            message = exc.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        GameCPLogger.LIZIZ("AwemeCard", StringBuilderCache.release(sb));
        Function1<AwemeAction$ActionResult, Unit> function1 = this.H.get(AwemeAction$ActionType.ACTION_COLLECT);
        if (function1 != null) {
            function1.invoke(AwemeAction$ActionResult.FAILED);
        }
    }

    @Override // X.C0W3M
    public final void onItemDiggFailed(Exception exc) {
        String message;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onItemDiggFailed  ");
        if (exc != null) {
            message = exc.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        GameCPLogger.LIZIZ("AwemeCard", StringBuilderCache.release(sb));
        Function1<AwemeAction$ActionResult, Unit> function1 = this.H.get(AwemeAction$ActionType.ACTION_DIGG);
        if (function1 != null) {
            function1.invoke(AwemeAction$ActionResult.FAILED);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.card.IAwemeCard
    public final void LIZJ(boolean z) {
        String nickname;
        Context context;
        String aid;
        int i;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        MixStruct mixInfo2;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = this.u;
        String mixId = null;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append("  enterDetail ");
        DebugLog.LIZLLL("AwemeCard", StringBuilderCache.release(sb));
        C20233013zR c20233013zR = this.y;
        if (c20233013zR != null && (context = this.f5531t) != null) {
            Aweme aweme2 = this.u;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            C1690670tzK c1690670tzK = this.w;
            Boolean boolValueOf = Boolean.valueOf(z);
            Aweme aweme3 = this.u;
            if (aweme3 != null) {
                mixId = aweme3.getMixId();
            }
            Aweme aweme4 = this.u;
            int i2 = 0;
            if (aweme4 != null && (mixInfo2 = aweme4.getMixInfo()) != null) {
                i = mixInfo2.mixType;
            } else {
                i = 0;
            }
            Aweme aweme5 = this.u;
            if (aweme5 != null && (mixInfo = aweme5.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null) {
                i2 = (int) mixStatisStruct.currentEpisode;
            }
            C20233013zR.LJIIIIZZ(c20233013zR, context, aid, this, c1690670tzK, boolValueOf, false, mixId, i, Integer.valueOf(i2), this.G, LJIILL(), 32);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    @Override // com.bytedance.android.gamecp.host_api.strategy.card.IAwemeCard
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(boolean r5) {
        /*
            r4 = this;
            r3 = 0
            if (r5 == 0) goto L59
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.u
            r2 = 0
            if (r0 == 0) goto L59
            java.lang.String r0 = r0.getMixId()
            r1 = 1
            if (r0 == 0) goto L59
            int r0 = r0.length()
            if (r0 == 0) goto L59
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.u
            if (r0 == 0) goto L1d
            java.lang.String r2 = r0.getMixId()
        L1d:
            java.lang.String r0 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L59
        L25:
            r4.G = r1
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r4.K = r2
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.u
            if (r0 == 0) goto L3a
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r0.getMixInfo()
            if (r0 == 0) goto L3a
            int r3 = r0.mixType
        L3a:
            java.lang.String r1 = java.lang.String.valueOf(r3)
            java.lang.String r0 = "mix_type"
            r2.put(r0, r1)
            java.util.HashMap<java.lang.String, java.lang.String> r2 = r4.K
            if (r2 == 0) goto L58
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.u
            if (r0 == 0) goto L51
            java.lang.String r1 = r0.getMixId()
            if (r1 != 0) goto L53
        L51:
            java.lang.String r1 = ""
        L53:
            java.lang.String r0 = "playlist_id"
            r2.put(r0, r1)
        L58:
            return
        L59:
            r1 = 0
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp_business_impl.service.strategy.card.AwemeCardImpl.LJIIIZ(boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0tf2, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener] */
    public final void LJIILLIIL(final Aweme aweme) {
        String nickname;
        C1690670tzK c1690670tzKLIZ;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme2 = this.u;
        ISimPlayer iSimPlayerLLIIJLIL = null;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append("  initVideo");
        DebugLog.LIZLLL("AwemeCard", StringBuilderCache.release(sb));
        C20232213zJ c20232213zJ = this.x;
        if (c20232213zJ != null) {
            c20232213zJ.LIZIZ(this.w);
        }
        C20232213zJ c20232213zJ2 = this.x;
        if (c20232213zJ2 != null) {
            c1690670tzKLIZ = c20232213zJ2.LIZ();
        } else {
            c1690670tzKLIZ = null;
        }
        this.w = c1690670tzKLIZ;
        if (c1690670tzKLIZ != null) {
            iSimPlayerLLIIJLIL = c1690670tzKLIZ.LLIIJLIL();
        }
        this.z = iSimPlayerLLIIJLIL;
        final VideoSurfaceHolderImpl videoSurfaceHolderImplLJIIJ = VideoSurfaceHolderImpl.LJIIJ(this.e, false);
        this.A = videoSurfaceHolderImplLJIIJ;
        videoSurfaceHolderImplLJIIJ.LJ(new InterfaceC20176913qO() { // from class: X.0tf4
            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
                ISimPlayer iSimPlayer = this.a.z;
                if (iSimPlayer != null) {
                    iSimPlayer.setSurface(videoSurfaceHolderImplLJIIJ.getSurface());
                }
                this.a.getClass();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }
        });
        ?? r1 = new OnUIPlayListener() { // from class: X.0tf2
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
            public final /* synthetic */ void onPausePlay(String str) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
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
            public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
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
            public final /* synthetic */ void onResumePlay(String str) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str);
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
            public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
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

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str) {
                String nickname2;
                User author2;
                StringBuilder sb2 = StringBuilderCache.get();
                Aweme aweme3 = this.a.u;
                String requestId = null;
                if (aweme3 != null && (author2 = aweme3.getAuthor()) != null) {
                    nickname2 = author2.getNickname();
                } else {
                    nickname2 = null;
                }
                sb2.append(nickname2);
                sb2.append("  onPlayCompleted");
                DebugLog.LIZLLL("AwemeCard", StringBuilderCache.release(sb2));
                AwemeCardImpl awemeCardImpl = this.a;
                if (awemeCardImpl.v == IAwemeCard.CardType.VIDEO) {
                    awemeCardImpl.n = true;
                }
                VideoPlayFinishEvent videoPlayFinishEvent = new VideoPlayFinishEvent();
                videoPlayFinishEvent.LJJJJJ(this.a.u);
                AwemeCardImpl awemeCardImpl2 = this.a;
                String str2 = awemeCardImpl2.I;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                videoPlayFinishEvent.LIZJ = str2;
                Aweme aweme4 = awemeCardImpl2.u;
                if (aweme4 != null) {
                    requestId = aweme4.getRequestId();
                }
                videoPlayFinishEvent.LJLJJLL = requestId;
                AwemeCardImpl awemeCardImpl3 = this.a;
                if (awemeCardImpl3.G) {
                    String str4 = awemeCardImpl3.I;
                    if (str4 != null) {
                        str3 = str4;
                    }
                    videoPlayFinishEvent.LJJLIIIIJ = str3;
                }
                videoPlayFinishEvent.appendExtraParams(awemeCardImpl3.LJIILL());
                videoPlayFinishEvent.post();
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str) {
                String nickname2;
                SimpleDraweeView simpleDraweeView;
                User author2;
                StringBuilder sb2 = StringBuilderCache.get();
                Aweme aweme3 = this.a.u;
                if (aweme3 != null && (author2 = aweme3.getAuthor()) != null) {
                    nickname2 = author2.getNickname();
                } else {
                    nickname2 = null;
                }
                sb2.append(nickname2);
                sb2.append("  onPlayStop");
                DebugLog.LIZLLL("AwemeCard", StringBuilderCache.release(sb2));
                OnUIPlayListener.CC.$default$onPlayStop(this, str);
                AwemeCardImpl awemeCardImpl = this.a;
                if (awemeCardImpl.v == IAwemeCard.CardType.IMAGE_TEXT) {
                    CommonHorizonView commonHorizonView = awemeCardImpl.k;
                    if (commonHorizonView != null) {
                        commonHorizonView.pauseLoop();
                    }
                    if (!this.a.LJIIZILJ() && (simpleDraweeView = this.a.d) != null) {
                        simpleDraweeView.setVisibility(0);
                        return;
                    }
                    return;
                }
                SimpleDraweeView simpleDraweeView2 = awemeCardImpl.d;
                if (simpleDraweeView2 == null) {
                    return;
                }
                simpleDraweeView2.setVisibility(0);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPause(String str) {
                String nickname2;
                long watchedDuration;
                String str2;
                SimpleDraweeView simpleDraweeView;
                User author2;
                StringBuilder sb2 = StringBuilderCache.get();
                Aweme aweme3 = this.a.u;
                if (aweme3 != null && (author2 = aweme3.getAuthor()) != null) {
                    nickname2 = author2.getNickname();
                } else {
                    nickname2 = null;
                }
                sb2.append(nickname2);
                sb2.append("  onPlayPause");
                DebugLog.LIZLLL("AwemeCard", StringBuilderCache.release(sb2));
                OnUIPlayListener.CC.$default$onPlayPause(this, str);
                AwemeCardImpl awemeCardImpl = this.a;
                if (awemeCardImpl.v == IAwemeCard.CardType.IMAGE_TEXT) {
                    CommonHorizonView commonHorizonView = awemeCardImpl.k;
                    if (commonHorizonView != null) {
                        commonHorizonView.pauseLoop();
                    }
                    if (!this.a.LJIIZILJ() && (simpleDraweeView = this.a.d) != null) {
                        simpleDraweeView.setVisibility(0);
                    }
                } else {
                    SimpleDraweeView simpleDraweeView2 = awemeCardImpl.d;
                    if (simpleDraweeView2 != null) {
                        simpleDraweeView2.setVisibility(0);
                    }
                }
                C1690670tzK c1690670tzK = this.a.w;
                long jLongValue = 0;
                if (c1690670tzK != null) {
                    watchedDuration = c1690670tzK.getWatchedDuration();
                } else {
                    watchedDuration = 0;
                }
                VideoPlayTimeEvent videoPlayTimeEvent = new VideoPlayTimeEvent();
                videoPlayTimeEvent.LJJJJL(this.a.u);
                Long l = this.a.L;
                if (l != null) {
                    jLongValue = l.longValue();
                }
                videoPlayTimeEvent.LJJJLIIL = watchedDuration - jLongValue;
                AwemeCardImpl awemeCardImpl2 = this.a;
                String str3 = awemeCardImpl2.I;
                if (str3 == null) {
                    str2 = "";
                } else {
                    str2 = str3;
                }
                videoPlayTimeEvent.LIZJ = str2;
                if (awemeCardImpl2.G) {
                    if (str3 == null) {
                        str3 = "";
                    }
                    videoPlayTimeEvent.LJJLIIJ = str3;
                }
                videoPlayTimeEvent.appendExtraParams(awemeCardImpl2.LJIILL());
                videoPlayTimeEvent.post();
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str) {
                String nickname2;
                String aid;
                SimpleDraweeView simpleDraweeView;
                long watchedDuration;
                String str2;
                User author2;
                InterfaceC1310080k5T legacy;
                SimVideoUrlModel simVideoUrlModel;
                String ratio;
                VideoUrlModel playAddr;
                User author3;
                StringBuilder sb2 = StringBuilderCache.get();
                Aweme aweme3 = this.a.u;
                String nickname3 = null;
                if (aweme3 != null && (author3 = aweme3.getAuthor()) != null) {
                    nickname2 = author3.getNickname();
                } else {
                    nickname2 = null;
                }
                sb2.append(nickname2);
                sb2.append("  onPlaying  aid = ");
                Aweme aweme4 = this.a.u;
                if (aweme4 != null) {
                    aid = aweme4.getAid();
                } else {
                    aid = null;
                }
                sb2.append(aid);
                sb2.append(' ');
                DebugLog.LIZLLL("AwemeCard", StringBuilderCache.release(sb2));
                OnUIPlayListener.CC.$default$onPlaying(this, str);
                AwemeCardImpl awemeCardImpl = this.a;
                C20233013zR c20233013zR = awemeCardImpl.y;
                if (c20233013zR != null && c20233013zR.isMute()) {
                    awemeCardImpl.mute();
                } else {
                    awemeCardImpl.unMute();
                }
                AwemeCardImpl awemeCardImpl2 = this.a;
                IAwemeCard.CardType cardType = awemeCardImpl2.v;
                IAwemeCard.CardType cardType2 = IAwemeCard.CardType.IMAGE_TEXT;
                if ((cardType != cardType2 || !awemeCardImpl2.LJIIZILJ()) && (simpleDraweeView = this.a.d) != null) {
                    simpleDraweeView.setVisibility(8);
                }
                ISimPlayer iSimPlayer = this.a.z;
                if (iSimPlayer != null && (legacy = iSimPlayer.getLegacy()) != null && (simVideoUrlModel = ((C1312000k8Z) legacy).LIZ.LIZLLL) != null) {
                    Video video = aweme.getVideo();
                    if (video != null && (playAddr = video.getPlayAddr()) != null) {
                        ratio = playAddr.getRatio();
                    } else {
                        ratio = null;
                    }
                    simVideoUrlModel.setRatio(ratio);
                }
                AwemeCardImpl awemeCardImpl3 = this.a;
                C1690670tzK c1690670tzK = awemeCardImpl3.w;
                if (c1690670tzK != null) {
                    watchedDuration = c1690670tzK.getWatchedDuration();
                } else {
                    watchedDuration = 0;
                }
                awemeCardImpl3.L = Long.valueOf(watchedDuration);
                if (this.a.v == cardType2) {
                    CommonHorizonConfig.Builder builder = new CommonHorizonConfig.Builder();
                    builder.enterFrom(HorizonEnterFrom.GAME_PROMOTE);
                    builder.clipPlayDuration(2500L);
                    builder.scrollAnimationDuration(1000L);
                    builder.autoPlay(true);
                    builder.showInnerProgressBar(true);
                    builder.dragEnabled(true);
                    builder.showStickerTag(false);
                    builder.enableLoopPlay(true);
                    builder.scaleType(HorizonScaleType.FIT_CENTER);
                    builder.closeImgPreload(true);
                    CommonHorizonConfig commonHorizonConfigBuild = builder.build();
                    CommonHorizonView commonHorizonView = this.a.k;
                    if (commonHorizonView != null) {
                        commonHorizonView.setConfig(commonHorizonConfigBuild);
                    }
                    AwemeCardImpl awemeCardImpl4 = this.a;
                    if (!awemeCardImpl4.q) {
                        awemeCardImpl4.q = true;
                        CommonHorizonModel commonHorizonModel = new CommonHorizonModel(aweme, null, 6);
                        CommonHorizonView commonHorizonView2 = this.a.k;
                        if (commonHorizonView2 != null) {
                            commonHorizonView2.bind(commonHorizonModel);
                        }
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    Aweme aweme5 = this.a.u;
                    if (aweme5 != null && (author2 = aweme5.getAuthor()) != null) {
                        nickname3 = author2.getNickname();
                    }
                    sb3.append(nickname3);
                    sb3.append("  IMAGE_TEXT startLoop");
                    DebugLog.LIZLLL("AwemeCard", StringBuilderCache.release(sb3));
                    CommonHorizonView commonHorizonView3 = this.a.k;
                    if (commonHorizonView3 != null) {
                        commonHorizonView3.startLoop(false);
                    }
                }
                VideoPlayEvent videoPlayEvent = new VideoPlayEvent();
                videoPlayEvent.LJJJJJ(this.a.u);
                AwemeCardImpl awemeCardImpl5 = this.a;
                String str3 = awemeCardImpl5.I;
                if (str3 == null) {
                    str2 = "";
                } else {
                    str2 = str3;
                }
                videoPlayEvent.LIZJ = str2;
                if (awemeCardImpl5.G) {
                    if (str3 == null) {
                        str3 = "";
                    }
                    videoPlayEvent.LJJLIIIJJIZ = str3;
                }
                videoPlayEvent.appendExtraParams(awemeCardImpl5.LJIILL());
                videoPlayEvent.post();
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(String str, long j, long j2) {
                long watchedDuration;
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
                AwemeCardImpl awemeCardImpl = this.a;
                awemeCardImpl.getClass();
                long j3 = (j2 - j) / 1000;
                TextView textView = awemeCardImpl.h;
                if (textView != null) {
                    textView.setText(awemeCardImpl.LJIILJJIL(j3));
                }
                ProgressBar progressBar = awemeCardImpl.i;
                if (progressBar != null) {
                    progressBar.setProgress((int) ((j / j2) * 100));
                }
                AwemeCardImpl awemeCardImpl2 = this.a;
                InterfaceC1678100tf3 interfaceC1678100tf3 = awemeCardImpl2.F;
                if (interfaceC1678100tf3 != null) {
                    C1690670tzK c1690670tzK = awemeCardImpl2.w;
                    if (c1690670tzK != null) {
                        watchedDuration = c1690670tzK.getWatchedDuration();
                    } else {
                        watchedDuration = 0;
                    }
                    interfaceC1678100tf3.f(watchedDuration);
                }
            }
        };
        this.B = r1;
        ISimPlayer iSimPlayer = this.z;
        if (iSimPlayer != 0) {
            iSimPlayer.setOnUIPlayListener(r1);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCommentEvent(C2031607qp c2031607qp) {
        String aid;
        AwemeStatistics statistics;
        AwemeStatistics statistics2;
        if (c2031607qp != null) {
            Aweme aweme = this.u;
            Long lValueOf = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(aid, c2031607qp.LIZ)) {
                return;
            }
            Aweme aweme2 = this.u;
            if (aweme2 != null && (statistics2 = aweme2.getStatistics()) != null) {
                statistics2.setCommentCount(c2031607qp.LIZIZ);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCommentEvent： commentCount =  ");
            Aweme aweme3 = this.u;
            if (aweme3 != null && (statistics = aweme3.getStatistics()) != null) {
                lValueOf = Long.valueOf(statistics.getCommentCount());
            }
            sb.append(lValueOf);
            sb.append(' ');
            GameCPLogger.LIZIZ("AwemeCard", StringBuilderCache.release(sb));
            Function1<AwemeAction$ActionResult, Unit> function1 = this.H.get(AwemeAction$ActionType.ACTION_COMMENT);
            if (function1 != null) {
                function1.invoke(AwemeAction$ActionResult.SUCCESS);
            }
        }
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectSuccess(BaseResponse baseResponse) {
        boolean z;
        String authorUid;
        String groupIdForMob;
        AwemeStatistics statistics;
        Integer numValueOf;
        AwemeStatistics statistics2;
        AwemeStatistics statistics3;
        Aweme aweme = this.u;
        if (aweme != null && aweme.getCollectStatus() == 1) {
            z = true;
        } else {
            z = false;
        }
        Long lValueOf = null;
        if (z) {
            Aweme aweme2 = this.u;
            if (aweme2 != null) {
                aweme2.setCollectStatus(0);
            }
            Aweme aweme3 = this.u;
            if (aweme3 != null && (statistics3 = aweme3.getStatistics()) != null) {
                statistics3.setCollectCount(statistics3.getCollectCount() - 1);
            }
        } else {
            Aweme aweme4 = this.u;
            if (aweme4 != null) {
                aweme4.setCollectStatus(1);
            }
            Aweme aweme5 = this.u;
            if (aweme5 != null && (statistics = aweme5.getStatistics()) != null) {
                statistics.setCollectCount(statistics.getCollectCount() + 1);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.I);
            Aweme aweme6 = this.u;
            if (aweme6 != null) {
                authorUid = aweme6.getAuthorUid();
            } else {
                authorUid = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            Aweme aweme7 = this.u;
            if (aweme7 != null) {
                groupIdForMob = aweme7.getGroupIdForMob();
            } else {
                groupIdForMob = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", groupIdForMob);
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) LJIILL());
            if (this.G) {
                eventMapBuilderNewBuilder.appendParam("previous_page", this.I);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_video", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.gamecp_business_impl.service.strategy.card.AwemeCardImpl", "com.bytedance.android.gamecp_business_impl.service.strategy.card.AwemeCardImpl", "onCollectSuccess", "(Lcom/ss/android/ugc/aweme/base/api/BaseResponse;)V", "0");
        }
        StringBuilder sb = new StringBuilder("onCollectSuccess  state = ");
        Aweme aweme8 = this.u;
        if (aweme8 != null) {
            numValueOf = Integer.valueOf(aweme8.getCollectStatus());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("  num = ");
        Aweme aweme9 = this.u;
        if (aweme9 != null && (statistics2 = aweme9.getStatistics()) != null) {
            lValueOf = Long.valueOf(statistics2.getCollectCount());
        }
        sb.append(lValueOf);
        GameCPLogger.LIZIZ("AwemeCard", sb.toString());
        Function1<AwemeAction$ActionResult, Unit> function1 = this.H.get(AwemeAction$ActionType.ACTION_COLLECT);
        if (function1 != null) {
            function1.invoke(AwemeAction$ActionResult.SUCCESS);
        }
    }

    @Override // X.C0W3M
    public final void onItemDiggSuccess(Pair<String, Integer> pair) {
        AwemeStatistics statistics;
        Integer numValueOf;
        AwemeStatistics statistics2;
        String str;
        AwemeStatistics statistics3;
        GameCPLogger.LIZJ("AwemeCard", "onItemDiggSucess");
        if (pair != null) {
            if (C709902j8.LIZ(pair.second, 1)) {
                GameCPLogger.LIZJ("AwemeCard", "Digg SUCC");
                Aweme aweme = this.u;
                if (aweme != null) {
                    aweme.setUserDigg(1);
                }
                Aweme aweme2 = this.u;
                if (aweme2 != null && (statistics3 = aweme2.getStatistics()) != null) {
                    statistics3.setDiggCount(statistics3.getDiggCount() + 1);
                }
                LikeVideoEvent likeVideoEvent = new LikeVideoEvent();
                likeVideoEvent.LJJJJIZL(this.u);
                String str2 = this.I;
                if (str2 == null) {
                    str = "";
                } else {
                    str = str2;
                }
                likeVideoEvent.LIZJ = str;
                likeVideoEvent.LJJLIIIJ = "click_like";
                if (this.G) {
                    if (str2 == null) {
                        str2 = "";
                    }
                    likeVideoEvent.LJJL = str2;
                }
                likeVideoEvent.appendExtraParams(LJIILL());
                likeVideoEvent.post();
            } else {
                GameCPLogger.LIZJ("AwemeCard", "UNDigg SUCC");
                Aweme aweme3 = this.u;
                if (aweme3 != null) {
                    aweme3.setUserDigg(0);
                }
                Aweme aweme4 = this.u;
                if (aweme4 != null && (statistics = aweme4.getStatistics()) != null) {
                    statistics.setDiggCount(statistics.getDiggCount() - 1);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCollectSuccess  state = ");
            Aweme aweme5 = this.u;
            Long lValueOf = null;
            if (aweme5 != null) {
                numValueOf = Integer.valueOf(aweme5.getUserDigg());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append("  num = ");
            Aweme aweme6 = this.u;
            if (aweme6 != null && (statistics2 = aweme6.getStatistics()) != null) {
                lValueOf = Long.valueOf(statistics2.getDiggCount());
            }
            sb.append(lValueOf);
            GameCPLogger.LIZIZ("AwemeCard", StringBuilderCache.release(sb));
        }
        Function1<AwemeAction$ActionResult, Unit> function1 = this.H.get(AwemeAction$ActionType.ACTION_DIGG);
        if (function1 != null) {
            function1.invoke(AwemeAction$ActionResult.SUCCESS);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.card.IAwemeCard
    public final void LJ(AwemeAction$ActionType type) {
        String nickname;
        String nickname2;
        boolean z;
        String aid;
        User author;
        String nickname3;
        User author2;
        User author3;
        User author4;
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = this.u;
        String aid2 = null;
        if (aweme != null && (author4 = aweme.getAuthor()) != null) {
            nickname = author4.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append("  act ");
        sb.append(type.name());
        DebugLog.LIZLLL("AwemeCard", StringBuilderCache.release(sb));
        int i = C19710311xK.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        Aweme aweme2 = this.u;
                        if (aweme2 != null && (author3 = aweme2.getAuthor()) != null) {
                            aid2 = author3.getNickname();
                        }
                        sb2.append(aid2);
                        sb2.append("  unKnown Action ");
                        sb2.append(type.name());
                        DebugLog.LIZLLL("AwemeCard", StringBuilderCache.release(sb2));
                        return;
                    }
                    Context context = this.f5531t;
                    if (context != null && (context instanceof AppCompatActivity)) {
                        C1076400e0Z c1076400e0Z = StrategyDialogFragment.Companion;
                        Bundle bundle = new Bundle();
                        bundle.putSerializable("strategy_item_aweme_model", this.u);
                        c1076400e0Z.getClass();
                        StrategyDialogFragment strategyDialogFragment = new StrategyDialogFragment();
                        strategyDialogFragment.setArguments(bundle);
                        Context context2 = this.f5531t;
                        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                        strategyDialogFragment.show(((FragmentActivity) context2).getSupportFragmentManager(), "StrategyDialogFragment");
                        return;
                    }
                    Intent intent = new Intent(this.f5531t, (Class<?>) StrategyDialogActivity.class);
                    intent.putExtra("strategy_item_aweme_model", (Serializable) this.u);
                    intent.putExtra("strategy_action_type", "strategy_share");
                    View view = this.c;
                    if (view != null) {
                        view.getWindowSystemUiVisibility();
                        if ((view.getWindowSystemUiVisibility() & 8192) != 0) {
                            intent.putExtra("status_bar_is_light_mode", true);
                        } else {
                            intent.putExtra("status_bar_is_light_mode", false);
                        }
                    }
                    Context context3 = this.f5531t;
                    if (context3 == null) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context3, intent);
                    return;
                }
                Intent intent2 = new Intent(this.f5531t, (Class<?>) StrategyDialogActivity.class);
                intent2.putExtra("strategy_item_aweme_model", (Serializable) this.u);
                intent2.putExtra("strategy_action_type", "strategy_comment");
                intent2.putExtra("enter_from", this.I);
                intent2.putExtra("trace_map", LJIILL());
                intent2.putExtra("support_mix", this.G);
                View view2 = this.c;
                if (view2 != null) {
                    view2.getWindowSystemUiVisibility();
                    if ((view2.getWindowSystemUiVisibility() & 8192) != 0) {
                        intent2.putExtra("status_bar_is_light_mode", true);
                    } else {
                        intent2.putExtra("status_bar_is_light_mode", false);
                    }
                }
                Context context4 = this.f5531t;
                if (context4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context4, intent2);
                }
                EventBusWrapper.register(this);
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            Aweme aweme3 = this.u;
            if (aweme3 != null && (author2 = aweme3.getAuthor()) != null) {
                nickname3 = author2.getNickname();
            } else {
                nickname3 = null;
            }
            sb3.append(nickname3);
            sb3.append("  actCollect ");
            DebugLog.LIZLLL("AwemeCard", StringBuilderCache.release(sb3));
            Aweme aweme4 = this.u;
            if (aweme4 == null) {
                return;
            }
            int collectStatus = aweme4.getCollectStatus();
            CollectActionPresenter collectActionPresenter = this.E;
            if (collectActionPresenter == null) {
                return;
            }
            Object[] objArr = new Object[3];
            objArr[0] = 2;
            Aweme aweme5 = this.u;
            if (aweme5 != null) {
                aid2 = aweme5.getAid();
            }
            objArr[1] = aid2;
            objArr[2] = Integer.valueOf(1 - collectStatus);
            collectActionPresenter.sendRequest(objArr);
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        Aweme aweme6 = this.u;
        if (aweme6 != null && (author = aweme6.getAuthor()) != null) {
            nickname2 = author.getNickname();
        } else {
            nickname2 = null;
        }
        sb4.append(nickname2);
        sb4.append("  actDigg ");
        DebugLog.LIZLLL("AwemeCard", StringBuilderCache.release(sb4));
        Aweme aweme7 = this.u;
        if (aweme7 == null) {
            return;
        }
        int userDigg = 1 - aweme7.getUserDigg();
        C0W3N c0w3n = this.D;
        if (c0w3n != null && c0w3n.LJJJJL()) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            C0W3N c0w3n2 = this.D;
            Aweme aweme8 = this.u;
            if (aweme8 != null && (aid = aweme8.getAid()) != null) {
                str = aid;
            }
            C817240Vux.LIZ(c0w3n2, str, userDigg, false, null, "", 0, null, null, 448);
            return;
        }
        C0W3N c0w3n3 = this.D;
        if (c0w3n3 == null) {
            return;
        }
        Object[] objArr2 = new Object[4];
        Aweme aweme9 = this.u;
        if (aweme9 != null) {
            aid2 = aweme9.getAid();
        }
        objArr2[0] = aid2;
        objArr2[1] = Integer.valueOf(userDigg);
        objArr2[2] = "";
        objArr2[3] = 0;
        c0w3n3.sendRequest(objArr2);
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.card.IAwemeCard
    public final void LJIIJJI(String str, HashMap map) {
        this.f5529J = map;
        this.I = str;
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.card.IAwemeCard
    public final void LIZ(FrameLayout content, boolean z) {
        int i;
        SimpleDraweeView simpleDraweeView;
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            i = R.layout.__res_0x7f0d1f92;
        } else {
            i = R.layout.__res_0x7f0d1f91;
        }
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(content.getContext()), i, content, true);
        if (this.f5531t == null) {
            this.f5531t = content.getContext();
        }
        View view = this.a;
        if (view != null) {
            simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mma);
        } else {
            simpleDraweeView = null;
        }
        this.b = simpleDraweeView;
    }

    public final void LJIJ(float f, float f2) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        if (f > 0.0f && f2 > 0.0f) {
            CardView cardView = this.f;
            ViewGroup.LayoutParams layoutParams4 = null;
            if (cardView != null) {
                layoutParams = cardView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = (int) f;
                    layoutParams.height = (int) f2;
                }
            } else {
                layoutParams = null;
            }
            CardView cardView2 = this.f;
            if (cardView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cardView2, layoutParams);
            }
            FrameLayout frameLayout = this.e;
            if (frameLayout != null) {
                layoutParams2 = frameLayout.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = (int) f;
                    layoutParams2.height = (int) f2;
                }
            } else {
                layoutParams2 = null;
            }
            FrameLayout frameLayout2 = this.e;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams2);
            }
            FrameLayout frameLayout3 = this.j;
            if (frameLayout3 != null) {
                layoutParams3 = frameLayout3.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.width = (int) f;
                    layoutParams3.height = (int) f2;
                }
            } else {
                layoutParams3 = null;
            }
            FrameLayout frameLayout4 = this.j;
            if (frameLayout4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout4, layoutParams3);
            }
            SimpleDraweeView simpleDraweeView = this.d;
            if (simpleDraweeView != null && (layoutParams4 = simpleDraweeView.getLayoutParams()) != null) {
                layoutParams4.width = (int) f;
                layoutParams4.height = (int) f2;
            }
            SimpleDraweeView simpleDraweeView2 = this.d;
            if (simpleDraweeView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView2, layoutParams4);
            }
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.card.IAwemeCard
    public final void LIZLLL(FrameLayout content, boolean z) {
        int i;
        SimpleDraweeView simpleDraweeView;
        FrameLayout frameLayout;
        CardView cardView;
        ConstraintLayout constraintLayout;
        TextView textView;
        ProgressBar progressBar;
        ConstraintLayout constraintLayout2;
        TextView textView2;
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            i = R.layout.__res_0x7f0d1f94;
        } else {
            i = R.layout.__res_0x7f0d1f93;
        }
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(content.getContext()), i, content, true);
        if (this.f5531t == null) {
            this.f5531t = content.getContext();
        }
        View view = this.c;
        FrameLayout frameLayout2 = null;
        if (view != null) {
            simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mmb);
        } else {
            simpleDraweeView = null;
        }
        this.d = simpleDraweeView;
        View view2 = this.c;
        if (view2 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.iu8);
        } else {
            frameLayout = null;
        }
        this.e = frameLayout;
        View view3 = this.c;
        if (view3 != null) {
            cardView = (CardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.fk0);
        } else {
            cardView = null;
        }
        this.f = cardView;
        View view4 = this.c;
        if (view4 != null) {
            constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.dm3);
        } else {
            constraintLayout = null;
        }
        this.g = constraintLayout;
        View view5 = this.c;
        if (view5 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._1q3_res_0x7f0ab470);
        } else {
            textView = null;
        }
        this.h = textView;
        View view6 = this.c;
        if (view6 != null) {
            progressBar = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.s9b);
        } else {
            progressBar = null;
        }
        this.i = progressBar;
        View view7 = this.c;
        if (view7 != null) {
            constraintLayout2 = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.dm4);
        } else {
            constraintLayout2 = null;
        }
        this.l = constraintLayout2;
        View view8 = this.c;
        if (view8 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._1q2_res_0x7f0ab46f);
        } else {
            textView2 = null;
        }
        this.f5530m = textView2;
        View view9 = this.c;
        if (view9 != null) {
            frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.iu7);
        }
        this.j = frameLayout2;
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.card.IAwemeCard
    public final void LJIIIIZZ(AwemeAction$ActionType type, Function1<? super AwemeAction$ActionResult, Unit> callback) {
        String nickname;
        User author;
        User author2;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.H.put((EnumMap<AwemeAction$ActionType, Function1<AwemeAction$ActionResult, Unit>>) type, (AwemeAction$ActionType) callback);
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = this.u;
        String nickname2 = null;
        if (aweme != null && (author2 = aweme.getAuthor()) != null) {
            nickname = author2.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append("  registerAction ");
        sb.append(type.name());
        DebugLog.LIZLLL("AwemeCard", StringBuilderCache.release(sb));
        int i = C19710311xK.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4 && i != 5) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    Aweme aweme2 = this.u;
                    if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
                        nickname2 = author.getNickname();
                    }
                    sb2.append(nickname2);
                    sb2.append("  unKnown Action ");
                    sb2.append(type.name());
                    DebugLog.LIZLLL("AwemeCard", StringBuilderCache.release(sb2));
                    return;
                }
                return;
            }
            CollectActionPresenter collectActionPresenter = new CollectActionPresenter();
            collectActionPresenter.aweme = this.u;
            collectActionPresenter.setShowCollectToast(false);
            collectActionPresenter.setShowUnCollectToast(false);
            collectActionPresenter.LJJ(this);
            collectActionPresenter.setEnterFrom("enter_from_dialog");
            this.E = collectActionPresenter;
            return;
        }
        C0W3N c0w3n = new C0W3N();
        this.D = c0w3n;
        c0w3n.bindModel(new C1074380dxJ());
        C0W3N c0w3n2 = this.D;
        if (c0w3n2 == null) {
            return;
        }
        c0w3n2.LJJ(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.strategy.card.IAwemeCard
    public final void LJII(InterfaceC19710211xJ aweme, IAwemeCard.CardType cardType, IFeedPlayerController feedPlayerController) {
        final Aweme aweme2;
        int size;
        int width;
        int height;
        FragmentActivity fragmentActivity;
        ComponentActivity componentActivity;
        final View progressBar;
        List<ImageUrlStruct> list;
        int i;
        String uri;
        List<String> urlList;
        int iIntValue;
        int iIntValue2;
        UrlModel cover;
        Integer height2;
        UrlModel cover2;
        Integer width2;
        UrlModel cover3;
        UrlModel cover4;
        TextView textView;
        String uri2;
        List<String> urlList2;
        int iIntValue3;
        int iIntValue4;
        UrlModel avatarMedium;
        Integer height3;
        UrlModel avatarMedium2;
        Integer width3;
        UrlModel avatarMedium3;
        UrlModel avatarMedium4;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(feedPlayerController, "feedPlayerController");
        if (feedPlayerController instanceof C20233013zR) {
            C20233013zR c20233013zR = (C20233013zR) feedPlayerController;
            this.y = c20233013zR;
            this.x = c20233013zR.LIZ;
        }
        reset();
        this.v = cardType;
        C405370FoC c405370FoC = (C405370FoC) ModelUtilsKt.LIZ(C405370FoC.class, aweme);
        if (c405370FoC != null) {
            aweme2 = c405370FoC.LIZ;
        } else {
            aweme2 = null;
        }
        this.u = aweme2;
        if (aweme2 != null) {
            SimpleDraweeView simpleDraweeView = this.b;
            if (simpleDraweeView != null) {
                ImageModel imageModel = new ImageModel();
                User author = aweme2.getAuthor();
                if (author != null && (avatarMedium4 = author.getAvatarMedium()) != null) {
                    uri2 = avatarMedium4.getUri();
                } else {
                    uri2 = null;
                }
                imageModel.setUri(uri2);
                User author2 = aweme2.getAuthor();
                if (author2 != null && (avatarMedium3 = author2.getAvatarMedium()) != null) {
                    urlList2 = avatarMedium3.getUrlList();
                } else {
                    urlList2 = null;
                }
                imageModel.setUrls(urlList2);
                User author3 = aweme2.getAuthor();
                if (author3 != null && (avatarMedium2 = author3.getAvatarMedium()) != null && (width3 = avatarMedium2.getWidth()) != null) {
                    iIntValue3 = width3.intValue();
                } else {
                    iIntValue3 = 0;
                }
                imageModel.setWidth(iIntValue3);
                User author4 = aweme2.getAuthor();
                if (author4 != null && (avatarMedium = author4.getAvatarMedium()) != null && (height3 = avatarMedium.getHeight()) != null) {
                    iIntValue4 = height3.intValue();
                } else {
                    iIntValue4 = 0;
                }
                imageModel.setHeight(iIntValue4);
                C0L54.LIZ(simpleDraweeView, imageModel);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView, new ACListenerS16S0200000_2(aweme2, this, 47));
            }
            TextView textView2 = this.h;
            if (textView2 != null) {
                textView2.setText("");
            }
            Video video = aweme2.getVideo();
            if (video != null && video.getDuration() > 1000 && (textView = this.h) != null) {
                textView.setText(LJIILJJIL(video.getDuration() / 1000));
            }
            SimpleDraweeView simpleDraweeView2 = this.d;
            if (simpleDraweeView2 != null) {
                if (this.v != IAwemeCard.CardType.VIDEO && LJIIZILJ()) {
                    simpleDraweeView2.setVisibility(8);
                } else {
                    simpleDraweeView2.setVisibility(0);
                    ImageModel imageModel2 = new ImageModel();
                    Video video2 = aweme2.getVideo();
                    if (video2 != null && (cover4 = video2.getCover()) != null) {
                        uri = cover4.getUri();
                    } else {
                        uri = null;
                    }
                    imageModel2.setUri(uri);
                    Video video3 = aweme2.getVideo();
                    if (video3 != null && (cover3 = video3.getCover()) != null) {
                        urlList = cover3.getUrlList();
                    } else {
                        urlList = null;
                    }
                    imageModel2.setUrls(urlList);
                    Video video4 = aweme2.getVideo();
                    if (video4 != null && (cover2 = video4.getCover()) != null && (width2 = cover2.getWidth()) != null) {
                        iIntValue = width2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    imageModel2.setWidth(iIntValue);
                    Video video5 = aweme2.getVideo();
                    if (video5 != null && (cover = video5.getCover()) != null && (height2 = cover.getHeight()) != null) {
                        iIntValue2 = height2.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    imageModel2.setHeight(iIntValue2);
                    C0L54.LIZ(simpleDraweeView2, imageModel2);
                }
            }
            if (this.v == IAwemeCard.CardType.VIDEO) {
                ConstraintLayout constraintLayout = this.g;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(0);
                }
                FrameLayout frameLayout = this.j;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
                ConstraintLayout constraintLayout2 = this.l;
                if (constraintLayout2 != null) {
                    constraintLayout2.setVisibility(8);
                }
            } else {
                ConstraintLayout constraintLayout3 = this.g;
                if (constraintLayout3 != null) {
                    constraintLayout3.setVisibility(8);
                }
                FrameLayout frameLayout2 = this.j;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(0);
                }
                ConstraintLayout constraintLayout4 = this.l;
                if (constraintLayout4 != null) {
                    constraintLayout4.setVisibility(0);
                }
                List<ImageUrlStruct> list2 = aweme2.images;
                if (list2 != null) {
                    size = list2.size();
                } else {
                    size = 0;
                }
                this.r = size;
                TextView textView3 = this.f5530m;
                if (textView3 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("1/");
                    sb.append(this.r);
                    textView3.setText(StringBuilderCache.release(sb));
                }
            }
            Video video6 = aweme2.getVideo();
            if (video6 != null) {
                width = video6.getWidth();
            } else {
                width = 0;
            }
            Video video7 = aweme2.getVideo();
            if (video7 != null) {
                height = video7.getHeight();
            } else {
                height = 0;
            }
            if (width > 0 && height > 0) {
                if (height > width) {
                    float fDip2Px = UIUtils.dip2Px(this.f5531t, 432.0f);
                    LJIJ(fDip2Px / (height / width), fDip2Px);
                } else {
                    float f = height / width;
                    float fLJIILIIL = LJIILIIL();
                    LJIJ(fLJIILIIL, f * fLJIILIIL);
                }
            }
            if (this.v == IAwemeCard.CardType.IMAGE_TEXT && (list = aweme2.images) != null && !list.isEmpty()) {
                float f2 = 0.0f;
                boolean z = false;
                for (ImageUrlStruct imageUrlStruct : list) {
                    int i2 = imageUrlStruct.height;
                    if (i2 > 0 && (i = imageUrlStruct.width) > 0) {
                        float f3 = i2 / i;
                        if (f3 > 1.0d) {
                            z = true;
                        }
                        if (f3 > f2) {
                            f2 = f3;
                        }
                    }
                }
                if (f2 > 1.7777778f) {
                    f2 = 1.7777778f;
                }
                if (z) {
                    float fDip2Px2 = UIUtils.dip2Px(this.f5531t, 247.0f);
                    LJIJ(fDip2Px2, f2 * fDip2Px2);
                } else {
                    float fLJIILIIL2 = LJIILIIL();
                    LJIJ(fLJIILIIL2, f2 * fLJIILIIL2);
                }
            }
            if (this.v == IAwemeCard.CardType.VIDEO) {
                LJIILLIIL(aweme2);
            } else {
                LJIILLIIL(aweme2);
                FrameLayout frameLayout3 = this.j;
                if (frameLayout3 != null) {
                    CommonHorizonConfig.Builder builder = new CommonHorizonConfig.Builder();
                    builder.enterFrom(HorizonEnterFrom.GAME_PROMOTE);
                    builder.clipPlayDuration(2500L);
                    builder.scrollAnimationDuration(1000L);
                    builder.autoPlay(true);
                    builder.showInnerProgressBar(true);
                    builder.dragEnabled(true);
                    builder.showStickerTag(false);
                    builder.enableLoopPlay(true);
                    builder.scaleType(HorizonScaleType.FIT_CENTER);
                    builder.closeImgPreload(true);
                    CommonHorizonConfig commonHorizonConfigBuild = builder.build();
                    CommonHorizonParams commonHorizonParams = new CommonHorizonParams();
                    Activity activity = ViewUtils.getActivity(this.f5531t);
                    if (activity instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) activity;
                    } else {
                        fragmentActivity = null;
                    }
                    commonHorizonParams.LIZIZ = fragmentActivity;
                    Activity activity2 = ViewUtils.getActivity(this.f5531t);
                    if (activity2 instanceof FragmentActivity) {
                        componentActivity = (ComponentActivity) activity2;
                    } else {
                        componentActivity = null;
                    }
                    commonHorizonParams.setLifecycleOwner(componentActivity);
                    commonHorizonParams.setEventType("general_search");
                    commonHorizonConfigBuild.configProvider(AFLambdaS391S0000000_33.get$arr$(11));
                    commonHorizonParams.setConfig(commonHorizonConfigBuild);
                    frameLayout3.setVisibility(0);
                    if (!this.p) {
                        this.p = true;
                        this.k = new CommonHorizonView(frameLayout3, commonHorizonParams);
                    }
                    CommonHorizonView commonHorizonView = this.k;
                    if (commonHorizonView != null) {
                        commonHorizonView.setConfig(commonHorizonConfigBuild);
                    }
                    CommonHorizonView commonHorizonView2 = this.k;
                    if (commonHorizonView2 != null) {
                        commonHorizonView2.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0tf5
                            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                            public final void onPageScrollStateChanged(int i3) {
                            }

                            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                            public final void onPageScrolled(int i3, float f4, int i4) {
                            }

                            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                            public final void onPageSelected(int i3) {
                                int size2;
                                int i4 = this.a.s;
                                List<ImageUrlStruct> list3 = aweme2.images;
                                if (list3 != null) {
                                    size2 = list3.size();
                                } else {
                                    size2 = 0;
                                }
                                if (i4 == size2 - 1 && i3 == 0) {
                                    this.a.n = true;
                                }
                                AwemeCardImpl awemeCardImpl = this.a;
                                awemeCardImpl.s = i3;
                                TextView textView4 = awemeCardImpl.f5530m;
                                if (textView4 != null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(i3 + 1);
                                    sb2.append('/');
                                    sb2.append(this.a.r);
                                    textView4.setText(StringBuilderCache.release(sb2));
                                }
                            }
                        });
                    }
                    if (LJIIZILJ()) {
                        if (!this.q) {
                            this.q = true;
                            CommonHorizonModel commonHorizonModel = new CommonHorizonModel(aweme2, null, 6);
                            CommonHorizonView commonHorizonView3 = this.k;
                            if (commonHorizonView3 != null) {
                                commonHorizonView3.bind(commonHorizonModel);
                            }
                        }
                        CommonHorizonView commonHorizonView4 = this.k;
                        if (commonHorizonView4 != null && (progressBar = commonHorizonView4.getProgressBar()) != null) {
                            TimonTransmit.android_view_View_post(progressBar, new Runnable() { // from class: X.13zK
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    progressBar.requestLayout();
                                }
                            });
                        }
                    }
                }
            }
            CardView cardView = this.f;
            if (cardView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cardView, new ACListenerS40S0100000_2(this, 145));
            }
            CommonHorizonView commonHorizonView5 = this.k;
            if (commonHorizonView5 != null) {
                commonHorizonView5.D.LJIIJJI = new ACListenerS40S0100000_2(this, 146);
            }
        }
        EventBusWrapper.register(this);
    }
}
