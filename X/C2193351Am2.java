package X;

import Y.ACListenerS26S0200000_13;
import Y.ACListenerS29S0300000_29;
import Y.ACListenerS41S0200000_29;
import Y.ACListenerS66S0100000_29;
import Y.AObjectS182S0100000_46;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.services.AwemeCommentCount;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.luckytimer.MusicLuckyTimerServiceWrapperImpl;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.idl.media.Video;
import com.ss.android.ugc.aweme.miniluna.idl.media.VideoPlayable;
import com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerFragment;
import com.ss.android.ugc.aweme.miniluna.share.sync.ShareCountService;
import com.ss.android.ugc.aweme.miniluna.util.state.playable.MediaCollectService;
import com.ss.android.ugc.aweme.miniluna.vip.ILunaPayService;
import com.ss.android.ugc.aweme.miniluna.vip.LunaCommercializationAB;
import com.ss.android.ugc.aweme.minilunaplayer.views.base.LunaCustomMarqueeView;
import com.ss.android.ugc.aweme.minilunaplayer.views.cover.CoverImageView;
import com.ss.android.ugc.aweme.minilunaplayer.views.infos.RightBottomContainerView;
import com.ss.android.ugc.aweme.minilunaplayer.views.infos.StatsView;
import com.ss.android.ugc.aweme.minilunaplayer.views.seek.SeekBar;
import com.ss.android.ugc.aweme.minilunaplayer.views.seek.SeekContainerView;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.ui.AsyncImageView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.1Am2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193351Am2 extends FrameLayout implements IMusicQueueListener, InterfaceC2199061AvF {
    public static final MiniLunaPage A;
    public InterfaceC2193541AmL a;
    public final ArrayList<Pair<String, InterfaceC1384620m1h>> b;
    public final AbstractC2193471AmE c;
    public volatile C2194521Anv d;
    public int e;
    public int f;
    public final boolean g;
    public final C299810BiK h;
    public final C1900450zRg i;
    public final SeekContainerView j;
    public final DuxImageView k;
    public final LunaCustomMarqueeView l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f4590m;
    public final StatsView n;
    public final RightBottomContainerView o;
    public final C2193391Am6 p;
    public C2193331Am0 q;
    public final TextView r;
    public final C2193361Am3 s;

    /* renamed from: t, reason: collision with root package name */
    public final DuxImageView f4591t;
    public final View u;
    public final C2193451AmC v;
    public final C2193571AmO w;
    public final Lazy x;
    public final MusicLuckyTimerServiceWrapperImpl y;
    public final Lazy z;

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlaylistChanged(InterfaceC2195061Aon interfaceC2195061Aon) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    public final C2194521Anv getMCurDataSource() {
        return this.d;
    }

    public final int getPageIndex() {
        return this.e;
    }

    static {
        MiniLunaSceneName.Companion.getClass();
        MiniLunaPage.Companion.getClass();
        A = MiniLunaPage.SUB_PLAY_PAGE;
    }

    private final AObjectS182S0100000_46 getCountObserver() {
        return (AObjectS182S0100000_46) this.z.getValue();
    }

    private final HandlerC564370Ly4 getMainHandler() {
        return (HandlerC564370Ly4) this.x.getValue();
    }

    private final MiniLunaPage getMiniPage() {
        MiniLunaPage miniLunaPageNL;
        InterfaceC2193541AmL interfaceC2193541AmL = this.a;
        if (interfaceC2193541AmL == null || (miniLunaPageNL = interfaceC2193541AmL.NL()) == null) {
            return A;
        }
        return miniLunaPageNL;
    }

    public final MiniLunaSceneName getMiniSceneName() {
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        C2192381AkT c2192381AkT = MiniLunaSceneName.Companion;
        C2194521Anv c2194521Anv = this.d;
        String sceneName = null;
        if ((c2194521Anv instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194521Anv) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null) {
            sceneName = lunaOriginData.getSceneName();
        }
        c2192381AkT.getClass();
        return C2192381AkT.LIZ(sceneName);
    }

    public final HashMap<String, String> LIZ() {
        Object lunaOriginData;
        String playableId;
        MDLunaDataSource mDLunaDataSource;
        C2194521Anv c2194521Anv = this.d;
        TrackPlayable trackPlayable = null;
        if ((c2194521Anv instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194521Anv) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        } else {
            lunaOriginData = null;
        }
        if (lunaOriginData instanceof TrackPlayable) {
            trackPlayable = (TrackPlayable) lunaOriginData;
        }
        Pair[] pairArr = new Pair[3];
        String strLJ = "";
        if (trackPlayable == null || (playableId = trackPlayable.getPlayableId()) == null) {
            playableId = "";
        }
        pairArr[0] = TuplesKt.to("group_id", playableId);
        if (trackPlayable != null) {
            strLJ = C2194531Anw.LJ(trackPlayable);
        }
        pairArr[1] = TuplesKt.to("group_type", strLJ);
        pairArr[2] = TuplesKt.to("type", "author_name");
        return MapsKt__MapsKt.hashMapOf(pairArr);
    }

    public final void LIZIZ() {
        PageContext pageContextLJIILIIL;
        ILunaPayService iLunaPayService = (ILunaPayService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ILunaPayService.class));
        if (iLunaPayService != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            boolean z = this.u.getTag() instanceof String;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            InterfaceC2193541AmL interfaceC2193541AmL = this.a;
            if (interfaceC2193541AmL != null && (pageContextLJIILIIL = interfaceC2193541AmL.LJIILIIL()) != null) {
                MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(pageContextLJIILIIL, DspType.MINI);
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                MiniLunaLoggerUtil.LIZ(eventMapBuilderNewBuilder, miniLunaCommonParamsLIZ);
            }
            Map mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNull(mapBuilder);
            mapBuilder.put("from_action", "VIP");
            Object tag = this.u.getTag();
            if (!(tag instanceof String) || tag == null) {
                tag = "";
            }
            mapBuilder.put("purchase_id", tag);
            iLunaPayService.LIZLLL(context, mapBuilder);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        MDLunaBasePlayerFragment mDLunaBasePlayerFragment;
        AbstractC2192671Akw abstractC2192671AkwNV;
        MutableLiveData<AwemeCommentCount> mutableLiveData;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2;
        C2194521Anv c2194521Anv;
        Iterator<Pair<String, InterfaceC1384620m1h>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().getSecond().onAttach();
        }
        if (this.e == -1 && this.f != 1 && (c2194521Anv = this.d) != null) {
            setDataSource(c2194521Anv);
        }
        C299810BiK seekBarListener = this.h;
        SeekContainerView seekContainerView = this.j;
        seekContainerView.getClass();
        Intrinsics.checkNotNullParameter(seekBarListener, "seekBarListener");
        SeekBar seekBar = seekContainerView.d;
        if (seekBar != null) {
            seekBar.LIZJ(seekBarListener);
        }
        C1900450zRg seekBarListener2 = this.i;
        SeekContainerView seekContainerView2 = this.j;
        seekContainerView2.getClass();
        Intrinsics.checkNotNullParameter(seekBarListener2, "seekBarListener");
        SeekBar seekBar2 = seekContainerView2.d;
        if (seekBar2 != null) {
            seekBar2.LIZJ(seekBarListener2);
        }
        MediaCollectService mediaCollectServiceLIZ = C2194091AnE.LIZ();
        if (mediaCollectServiceLIZ != null) {
            mediaCollectServiceLIZ.LIZ(this.v);
        }
        IAccountService iAccountService = AccountProxyService.get();
        if (iAccountService != null) {
            iAccountService.addLoginOrLogoutListener(this.w);
        }
        InterfaceC2193541AmL interfaceC2193541AmL = this.a;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL2 = interfaceC2193541AmL.LJLLLL()) != null) {
            abstractC2194381AnhLJLLLL2.addMusicQueueListener(this);
        }
        InterfaceC2193541AmL interfaceC2193541AmL2 = this.a;
        if (interfaceC2193541AmL2 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL2.LJLLLL()) != null) {
            abstractC2194381AnhLJLLLL.LJIJ(this);
        }
        InterfaceC2193541AmL interfaceC2193541AmL3 = this.a;
        if ((interfaceC2193541AmL3 instanceof MDLunaBasePlayerFragment) && (mDLunaBasePlayerFragment = (MDLunaBasePlayerFragment) interfaceC2193541AmL3) != null && (abstractC2192671AkwNV = mDLunaBasePlayerFragment.NV()) != null && (mutableLiveData = abstractC2192671AkwNV.x) != null) {
            mutableLiveData.observeForever(getCountObserver());
        }
        this.f = 2;
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        MDLunaBasePlayerFragment mDLunaBasePlayerFragment;
        AbstractC2192671Akw abstractC2192671AkwNV;
        MutableLiveData<AwemeCommentCount> mutableLiveData;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2;
        Iterator<Pair<String, InterfaceC1384620m1h>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().getSecond().onDetach();
        }
        C2193361Am3 c2193361Am3 = this.s;
        c2193361Am3.getClass();
        EventBus.getDefault().unregister(c2193361Am3);
        MDLunaDataSource mDLunaDataSource = c2193361Am3.LJI;
        NetMediaType netMediaTypeLIZ = null;
        if (mDLunaDataSource != null) {
            netMediaTypeLIZ = C2193521AmJ.LIZ(mDLunaDataSource);
        }
        ShareCountService shareCountServiceLIZ = C2194081AnD.LIZ(netMediaTypeLIZ);
        if (shareCountServiceLIZ != null) {
            shareCountServiceLIZ.LJ(c2193361Am3);
        }
        C299810BiK seekBarListener = this.h;
        SeekContainerView seekContainerView = this.j;
        seekContainerView.getClass();
        Intrinsics.checkNotNullParameter(seekBarListener, "seekBarListener");
        SeekBar seekBar = seekContainerView.d;
        if (seekBar != null) {
            seekBar.LJFF(seekBarListener);
        }
        C1900450zRg seekBarListener2 = this.i;
        SeekContainerView seekContainerView2 = this.j;
        seekContainerView2.getClass();
        Intrinsics.checkNotNullParameter(seekBarListener2, "seekBarListener");
        SeekBar seekBar2 = seekContainerView2.d;
        if (seekBar2 != null) {
            seekBar2.LJFF(seekBarListener2);
        }
        MediaCollectService mediaCollectServiceLIZ = C2194091AnE.LIZ();
        if (mediaCollectServiceLIZ != null) {
            mediaCollectServiceLIZ.LJ(this.v);
        }
        IAccountService iAccountService = AccountProxyService.get();
        if (iAccountService != null) {
            iAccountService.removeLoginOrLogoutListener(this.w);
        }
        InterfaceC2193541AmL interfaceC2193541AmL = this.a;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL2 = interfaceC2193541AmL.LJLLLL()) != null) {
            abstractC2194381AnhLJLLLL2.removeMusicQueueListener(this);
        }
        InterfaceC2193541AmL interfaceC2193541AmL2 = this.a;
        if (interfaceC2193541AmL2 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL2.LJLLLL()) != null) {
            abstractC2194381AnhLJLLLL.LJII(this);
        }
        InterfaceC2193541AmL interfaceC2193541AmL3 = this.a;
        if ((interfaceC2193541AmL3 instanceof MDLunaBasePlayerFragment) && (mDLunaBasePlayerFragment = (MDLunaBasePlayerFragment) interfaceC2193541AmL3) != null && (abstractC2192671AkwNV = mDLunaBasePlayerFragment.NV()) != null && (mutableLiveData = abstractC2192671AkwNV.x) != null) {
            mutableLiveData.removeObserver(getCountObserver());
        }
        this.f = 3;
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008d A[PHI: r0 r1
      0x008d: PHI (r0v29 java.lang.String) = (r0v13 java.lang.String), (r0v31 java.lang.String) binds: [B:30:0x008b, B:28:0x0087] A[DONT_GENERATE, DONT_INLINE]
      0x008d: PHI (r1v18 com.ss.android.ugc.aweme.miniluna.idl.vip.NetUpsellInfo) = 
      (r1v7 com.ss.android.ugc.aweme.miniluna.idl.vip.NetUpsellInfo)
      (r1v20 com.ss.android.ugc.aweme.miniluna.idl.vip.NetUpsellInfo)
     binds: [B:30:0x008b, B:28:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0093 A[PHI: r0
      0x0093: PHI (r0v28 java.lang.String) = (r0v13 java.lang.String), (r0v29 java.lang.String) binds: [B:30:0x008b, B:32:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2193351Am2.LIZLLL():void");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlayModeChanged(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        setLoopBtnStatus(playMode);
    }

    public final void setPosition(int i) {
        AbstractC2193471AmE abstractC2193471AmE = this.c;
        if (abstractC2193471AmE != null) {
            abstractC2193471AmE.f = i;
        }
        this.f = 1;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        Iterator<Pair<String, InterfaceC1384620m1h>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().getSecond().onConfigurationChanged(configuration);
        }
        super.onConfigurationChanged(configuration);
    }

    private final void setLoopBtnStatus(PlayMode playMode) {
        int i;
        int i2;
        int i3 = C1363530lTg.LIZ[playMode.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                i = R.drawable.__res_0x7f08449d;
                i2 = R.string.__res_0x7f11574d;
            } else {
                i = R.drawable.__res_0x7f08449f;
                i2 = R.string.__res_0x7f11574c;
            }
        } else {
            i = R.drawable.__res_0x7f08449e;
            i2 = R.string.__res_0x7f11574e;
        }
        DuxImageView duxImageView = this.f4591t;
        duxImageView.setImageResource(i);
        duxImageView.setContentDescription(duxImageView.getResources().getString(i2));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.MDLunaPlayerView", "com_ss_android_ugc_aweme_minilunaplayer_MDLunaPlayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setPageIndex(int i) {
        this.e = i;
        this.j.setPageIndex(i);
        if (i == 1) {
            this.s.LJFF(this.a);
        }
        Iterator<Pair<String, InterfaceC1384620m1h>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().getSecond().setPageIndex(i);
        }
    }

    public final void setPlayBtnStatusImmediately(PlaybackState playbackState) {
        int i;
        int i2;
        QmiHandler.removeMessages2(getMainHandler(), 1);
        if (playbackState.isPlayingState()) {
            i = R.drawable.__res_0x7f0844a0;
            i2 = R.string.__res_0x7f115742;
        } else {
            i = R.drawable.__res_0x7f0844a1;
            i2 = R.string.__res_0x7f115744;
        }
        DuxImageView duxImageView = this.k;
        if (duxImageView != null) {
            duxImageView.setImageResource(i);
            duxImageView.setContentDescription(duxImageView.getResources().getString(i2));
        }
    }

    public void setPlayPage(InterfaceC2193541AmL playPage) {
        Intrinsics.checkNotNullParameter(playPage, "playPage");
        this.a = playPage;
        this.j.setPlayPage(playPage);
        Iterator<Pair<String, InterfaceC1384620m1h>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().getSecond().LJIILIIL(playPage);
        }
    }

    private final void setPlayIcon(MDLunaDataSource mDLunaDataSource) {
        InterfaceC2193541AmL interfaceC2193541AmL;
        TrackPlayable trackPlayable;
        String playableId;
        String strLJ;
        String groupPaymentLevel;
        String requestId;
        PageContext pageContextLJIILIIL;
        if (C2193501AmH.LIZJ(mDLunaDataSource.getLunaOriginData()) && LunaCommercializationAB.LIZ()) {
            this.u.setVisibility(0);
            View view = this.u;
            String strLIZ = C500380Jd3.LIZ();
            strLIZ.toString();
            view.setTag(strLIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.u, new ACListenerS41S0200000_29(this, mDLunaDataSource, 23));
            if (this.e == 1 && (interfaceC2193541AmL = this.a) != null && interfaceC2193541AmL.oh()) {
                IPlayable lunaOriginData = mDLunaDataSource.getLunaOriginData();
                MiniLunaCommonParams miniLunaCommonParamsLIZ = null;
                if (lunaOriginData instanceof TrackPlayable) {
                    trackPlayable = (TrackPlayable) lunaOriginData;
                } else {
                    trackPlayable = null;
                }
                InterfaceC2193541AmL interfaceC2193541AmL2 = this.a;
                if (interfaceC2193541AmL2 != null && (pageContextLJIILIIL = interfaceC2193541AmL2.LJIILIIL()) != null) {
                    miniLunaCommonParamsLIZ = C2189291AfU.LIZ(pageContextLJIILIIL, DspType.MINI);
                }
                Pair[] pairArr = new Pair[6];
                String str = "";
                if (trackPlayable == null || (playableId = trackPlayable.getPlayableId()) == null) {
                    playableId = "";
                }
                pairArr[0] = TuplesKt.to("group_id", playableId);
                if (trackPlayable == null) {
                    strLJ = "";
                } else {
                    strLJ = C2194531Anw.LJ(trackPlayable);
                }
                pairArr[1] = TuplesKt.to("group_type", strLJ);
                if (trackPlayable == null || (groupPaymentLevel = trackPlayable.getGroupPaymentLevel()) == null) {
                    groupPaymentLevel = "";
                }
                pairArr[2] = TuplesKt.to("group_payment_level", groupPaymentLevel);
                Object tag = this.u.getTag();
                if (!(tag instanceof String) || tag == null) {
                    tag = "";
                }
                pairArr[3] = TuplesKt.to("purchase_id", tag);
                if (trackPlayable != null && (requestId = trackPlayable.getRequestId()) != null) {
                    str = requestId;
                }
                pairArr[4] = TuplesKt.to("request_id", str);
                pairArr[5] = TuplesKt.to("type", "VIP");
                MiniLunaLoggerUtil.LJJIIJZLJL(miniLunaCommonParamsLIZ, MapsKt__MapsKt.hashMapOf(pairArr));
                return;
            }
            return;
        }
        this.u.setVisibility(8);
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        PageContext pageContextLJIILIIL;
        String id;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        C2194581Ao1 current;
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        LIZJ(currentState, false);
        InterfaceC2193541AmL interfaceC2193541AmL = this.a;
        String sceneName = null;
        if (interfaceC2193541AmL != null) {
            pageContextLJIILIIL = interfaceC2193541AmL.LJIILIIL();
        } else {
            pageContextLJIILIIL = null;
        }
        MiniLunaSceneName miniLunaSceneName = C2189291AfU.LIZ(pageContextLJIILIIL, DspType.MINI).LIZIZ;
        if (miniLunaSceneName != null) {
            sceneName = miniLunaSceneName.getSceneName();
        }
        MiniLunaSceneName.Companion.getClass();
        if (Intrinsics.areEqual(sceneName, MiniLunaSceneName.EXCITATION.getSceneName())) {
            int i = C1363530lTg.LIZIZ[currentState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        InterfaceC2193541AmL interfaceC2193541AmL2 = this.a;
                        if (interfaceC2193541AmL2 == null || (abstractC2194381AnhLJLLLL = interfaceC2193541AmL2.LJLLLL()) == null || (current = abstractC2194381AnhLJLLLL.getCurrent()) == null || (id = current.getId()) == null) {
                            id = "";
                        }
                        GuideUseLunaUtils guideUseLunaUtils = GuideUseLunaUtils.LIZ;
                        C12X8 c12x8LIZLLL = C12XE.LIZLLL(GuideUseLunaScene.DOWNLOADER_CONTROLLER);
                        BaseLunaLaunchLogParams baseLunaLaunchLogParams = new BaseLunaLaunchLogParams();
                        HashMap map = new HashMap();
                        map.putAll((HashMap) baseLunaLaunchLogParams.LIZJ.getValue());
                        map.put("sub_scene_name", GuideUseLunaUtils.LJ(c12x8LIZLLL.LIZIZ));
                        map.put("gd_label", c12x8LIZLLL.LIZIZ);
                        map.put("scene_name", "aweme_direct_regular");
                        Uri.Builder builderBuildUpon = Uri.parse("luna://luna.com/playing").buildUpon();
                        Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
                        NetMediaType netMediaType = NetMediaType.TRACK;
                        String str = c12x8LIZLLL.LIZIZ;
                        guideUseLunaUtils.getClass();
                        GuideUseLunaUtils.LIZIZ(builderBuildUpon, id, null, netMediaType, str, map, null, null, null);
                        String string = builderBuildUpon.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        MusicLuckyTimerServiceWrapperImpl musicLuckyTimerServiceWrapperImpl = this.y;
                        musicLuckyTimerServiceWrapperImpl.getClass();
                        musicLuckyTimerServiceWrapperImpl.LIZ().LJI(string);
                        return;
                    }
                    return;
                }
                this.y.getClass();
                LuckyDogSDK.startTaskTimer("excitation_pendant");
                return;
            }
            this.y.getClass();
            LuckyDogSDK.stopTaskTimer("excitation_pendant");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0zRg] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1AmC] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1AmO] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.1Aly] */
    public C2193351Am2(Context context) throws Throwable {
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        PlayMode playMode;
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Integer numValueOf = null;
        ArrayList<Pair<String, InterfaceC1384620m1h>> arrayList = new ArrayList<>();
        this.b = arrayList;
        this.e = -1;
        this.g = true;
        this.v = new InterfaceC2193621AmT<C20300014Ol>() { // from class: X.1AmC
            @Override // X.InterfaceC2193621AmT
            public final void LIZJ(List<? extends Pair<String, ? extends C20300014Ol>> states) {
                Pair<String, ? extends C20300014Ol> next;
                C20300014Ol second;
                Intrinsics.checkNotNullParameter(states, "states");
                C2193351Am2 c2193351Am2 = this.LIZ;
                C2193331Am0 c2193331Am0 = c2193351Am2.q;
                if (c2193331Am0 != null) {
                    boolean z = c2193331Am0.LIZIZ;
                    int i = c2193331Am0.LIZJ;
                    String originalID = c2193331Am0.LJFF.getOriginalID();
                    Iterator<? extends Pair<String, ? extends C20300014Ol>> it = states.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(next.getFirst(), originalID)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Pair<String, ? extends C20300014Ol> pair = next;
                    if (pair != null && (second = pair.getSecond()) != null) {
                        if (second.LIZ != z || second.LIZIZ != i) {
                            c2193351Am2.LJ(c2193331Am0.LJFF, false);
                        }
                    }
                }
            }
        };
        this.w = new IAccountService.ILoginOrLogoutListener() { // from class: X.1AmO
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "MDLunaPlayerView";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                MediaCollectService mediaCollectServiceLIZ = C2194091AnE.LIZ();
                if (mediaCollectServiceLIZ != null) {
                    mediaCollectServiceLIZ.LIZ(this.a.v);
                }
            }
        };
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 616));
        Lazy<MusicLuckyTimerServiceWrapperImpl> lazy = MusicLuckyTimerServiceWrapperImpl.LIZIZ;
        this.y = C12Y4.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d242a, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tl7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SeekContainerView seekContainerView = (SeekContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.j = seekContainerView;
        seekContainerView.setVisibility(8);
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(seekContainerView, R.id.skm);
        this.k = duxImageView;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS66S0100000_29(this, 34));
        }
        this.h = new C299810BiK(this);
        this.i = new InterfaceC2200151Ax0(this) { // from class: X.0zRg
            public FrameLayout a;
            public TextView b;

            @Override // X.InterfaceC2200151Ax0
            public final void LIZ() {
            }

            @Override // X.InterfaceC2200151Ax0
            public final void LIZLLL(float f, long j, boolean z, C2200131Awy c2200131Awy) {
            }

            @Override // X.InterfaceC2200151Ax0
            public final void LJ(float f, float f2, long j) {
            }

            @Override // X.InterfaceC2200151Ax0
            public final void LJIIIIZZ(boolean z) {
            }

            @Override // X.InterfaceC2200151Ax0
            public final void LJIIIZ(float f) {
            }

            {
                Intrinsics.checkNotNullParameter(this, "parentView");
                this.a = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tl9);
            }

            @Override // X.InterfaceC2200151Ax0
            public final void LJII(float f, float f2, long j) {
                Context context2;
                long j2 = (long) (f2 * j);
                if (this.b == null) {
                    FrameLayout frameLayout = this.a;
                    if (frameLayout != null && (context2 = frameLayout.getContext()) != null) {
                        TextView textView = new TextView(context2);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.bottomMargin = C1900440zRf.LIZLLL(R.dimen.__res_0x7f070915);
                        layoutParams.gravity = 81;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
                        textView.setTextAppearance(context2, R.style.__res_0x7f12071c);
                        FrameLayout frameLayout2 = this.a;
                        if (frameLayout2 != null) {
                            frameLayout2.addView(textView);
                        }
                        this.b = textView;
                    } else {
                        return;
                    }
                }
                TextView textView2 = this.b;
                if (textView2 != null) {
                    String strLJIIJ = C1900440zRf.LJIIJ(j2);
                    String strLJIIJ2 = C1900440zRf.LJIIJ(j);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLJIIJ);
                    sb.append(" / ");
                    sb.append(strLJIIJ2);
                    SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(C1900440zRf.LIZ(R.color.white, null)), 0, strLJIIJ.length(), 33);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(C1900440zRf.LIZ(R.color.__res_0x7f0608f8, null)), strLJIIJ.length(), spannableString.length(), 33);
                    textView2.setText(spannableString);
                }
            }

            @Override // X.InterfaceC2200151Ax0
            public final void LJI(float f, float f2, long j, boolean z, C2200131Awy c2200131Awy) {
                TextView textView = this.b;
                if (textView != null) {
                    FrameLayout frameLayout = this.a;
                    if (frameLayout != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, textView);
                    }
                    this.b = null;
                }
            }
        };
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tk_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f4590m = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tml);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.l = (LunaCustomMarqueeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tmf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        StatsView statsView = (StatsView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.n = statsView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tl3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.u = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tl5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        RightBottomContainerView rightBottomContainerView = (RightBottomContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.o = rightBottomContainerView;
        rightBottomContainerView.setVisibility(8);
        statsView.setVisibility(8);
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(statsView, R.id.tlb), "findViewById(...)");
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(statsView, R.id.tk__res_0x7f0a80e2), "findViewById(...)");
        C2193391Am6 c2193391Am6 = new C2193391Am6();
        C2193481AmF c2193481AmF = new C2193481AmF(statsView, new InterfaceC2193321Alz() { // from class: X.1Aly
            /* JADX WARN: Removed duplicated region for block: B:55:0x010f  */
            /* JADX WARN: Removed duplicated region for block: B:58:0x0119  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x0130  */
            /* JADX WARN: Removed duplicated region for block: B:67:0x014f  */
            /* JADX WARN: Removed duplicated region for block: B:82:0x01b6  */
            @Override // X.InterfaceC2193321Alz
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable r26) {
                /*
                    Method dump skipped, instructions count: 539
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2193311Aly.LIZ(com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable):void");
            }
        });
        C2193651AmW listener = c2193391Am6.LIZLLL;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C2193581AmP c2193581AmP = c2193481AmF.LIZLLL;
        c2193581AmP.getClass();
        if (!c2193581AmP.LIZ.contains(listener)) {
            c2193581AmP.LIZ.add(listener);
        }
        c2193391Am6.LIZ = c2193481AmF;
        C2193751Amg c2193751Amg = new C2193751Amg(statsView);
        TextView textView = c2193751Amg.LIZ;
        if (textView != null) {
            textView.setText("");
        }
        TextView textView2 = c2193751Amg.LIZ;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        c2193391Am6.LIZIZ = c2193751Amg;
        this.p = c2193391Am6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(statsView, R.id.tld);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        final DuxImageView duxImageView2 = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(statsView, R.id.tlc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.r = textView3;
        final int i = R.string.__res_0x7f115c00;
        textView3.addTextChangedListener(new TextWatcher(duxImageView2, i) { // from class: X.0Lqd
            public final View a;
            public final int b;

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            {
                Intrinsics.checkNotNullParameter(duxImageView2, "target");
                this.a = duxImageView2;
                this.b = i;
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                Object objCreateFailure;
                Object obj = null;
                try {
                    Resources resources = this.a.getResources();
                    if (resources != null) {
                        objCreateFailure = resources.getString(this.b, charSequence);
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min7.mdl2", "otecha1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                String str = (String) obj;
                if (str != null) {
                    this.a.setContentDescription(str);
                }
            }
        });
        C2194521Anv c2194521Anv = this.d;
        if ((c2194521Anv instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194521Anv) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null) {
            numValueOf = Integer.valueOf(C2194531Anw.LIZLLL(lunaOriginData));
        }
        textView3.setText(String.valueOf(numValueOf));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView2, new ACListenerS41S0200000_29(duxImageView2, this, 24));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(statsView, R.id.tl__res_0x7f0a8109);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        final DuxImageView duxImageView3 = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(statsView, R.id.tl_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        final int i2 = R.string.__res_0x7f115c17;
        ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10).addTextChangedListener(new TextWatcher(duxImageView3, i2) { // from class: X.0Lqd
            public final View a;
            public final int b;

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i22, int i3, int i4) {
            }

            {
                Intrinsics.checkNotNullParameter(duxImageView3, "target");
                this.a = duxImageView3;
                this.b = i2;
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i22, int i3, int i4) {
                Object objCreateFailure;
                Object obj = null;
                try {
                    Resources resources = this.a.getResources();
                    if (resources != null) {
                        objCreateFailure = resources.getString(this.b, charSequence);
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min7.mdl2", "otecha1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                String str = (String) obj;
                if (str != null) {
                    this.a.setContentDescription(str);
                }
            }
        });
        this.s = new C2193361Am3(context, statsView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView3, new ACListenerS26S0200000_13(duxImageView3, this, 66));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rightBottomContainerView, R.id.tl2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        DuxImageView duxImageView4 = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        this.f4591t = duxImageView4;
        InterfaceC2193541AmL interfaceC2193541AmL = this.a;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null && (playMode = abstractC2194381AnhLJLLLL.getPlayMode()) != null) {
            setLoopBtnStatus(playMode);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView4, new ACListenerS29S0300000_29(context, this, duxImageView4, 4));
        String serverValue = NetMediaType.TRACK.getServerValue();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._45q_res_0x7f0ac9a9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tmi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        arrayList.add(new Pair<>(serverValue, new C2193341Am1((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, seekContainerView.getMSeekBar(), new ALambdaS877S0100000_46(this, 866), new ALambdaS877S0100000_46(this, 867), new ALambdaS877S0100000_46(this, 868))));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._45__res_0x7f0ac9bf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tmi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        arrayList.add(new Pair<>("LunaRecForwardingDataSource", new C2193241Alr((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15)));
        String serverValue2 = NetMediaType.UGC_VIDEO.getServerValue();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._47b_res_0x7f0ac9ee);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        final ViewStub viewStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        arrayList.add(new Pair<>(serverValue2, new C2193081Alb(viewStub) { // from class: X.1AmD
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewStub);
                Intrinsics.checkNotNullParameter(viewStub, "mVsVideoPlayer");
            }

            @Override // X.AbstractC2193471AmE, X.AbstractC1363300lTJ
            public final void LJIIZILJ(C2194521Anv c2194521Anv2) {
                IPlayable lunaOriginData2;
                String strFetchCoverUrl;
                MDLunaDataSource mDLunaDataSource2;
                IPlayable lunaOriginData3;
                VideoPlayable videoPlayable;
                Video video;
                MDLunaDataSource mDLunaDataSource3;
                super.LJIIZILJ(c2194521Anv2);
                RemoteImageView remoteImageView = this.f4592m;
                if (remoteImageView != null) {
                    C2194521Anv c2194521Anv3 = this.c;
                    if ((c2194521Anv3 instanceof MDLunaDataSource) && (mDLunaDataSource3 = (MDLunaDataSource) c2194521Anv3) != null) {
                        lunaOriginData2 = mDLunaDataSource3.getLunaOriginData();
                    } else {
                        lunaOriginData2 = null;
                    }
                    if (!(lunaOriginData2 instanceof VideoPlayable) || (videoPlayable = (VideoPlayable) lunaOriginData2) == null || (video = videoPlayable.getVideo()) == null || (strFetchCoverUrl = video.getImageUrl().getFormatUri(new C2370041HjL(video.getWidth(), video.getHeight()))) == null) {
                        C2194521Anv c2194521Anv4 = this.c;
                        if ((c2194521Anv4 instanceof MDLunaDataSource) && (mDLunaDataSource2 = (MDLunaDataSource) c2194521Anv4) != null && (lunaOriginData3 = mDLunaDataSource2.getLunaOriginData()) != null) {
                            strFetchCoverUrl = lunaOriginData3.fetchCoverUrl(null, null);
                        } else {
                            strFetchCoverUrl = null;
                        }
                    }
                    remoteImageView.setImageURI(Uri.parse(strFetchCoverUrl), (Object) null);
                }
            }

            @Override // X.AbstractC2193471AmE, X.AbstractC1363300lTJ
            public final void LJIJ(C2194521Anv c2194521Anv2) {
                IPlayable lunaOriginData2;
                MDLunaDataSource mDLunaDataSource2;
                IPlayable lunaOriginData3;
                VideoPlayable videoPlayable;
                Video video;
                String formatUri;
                MDLunaDataSource mDLunaDataSource3;
                super.LJIJ(c2194521Anv2);
                RemoteImageView remoteImageView = this.f4592m;
                if (remoteImageView != null) {
                    C2194521Anv c2194521Anv3 = this.c;
                    String strFetchCoverUrl = null;
                    if ((c2194521Anv3 instanceof MDLunaDataSource) && (mDLunaDataSource3 = (MDLunaDataSource) c2194521Anv3) != null) {
                        lunaOriginData2 = mDLunaDataSource3.getLunaOriginData();
                    } else {
                        lunaOriginData2 = null;
                    }
                    if ((lunaOriginData2 instanceof VideoPlayable) && (videoPlayable = (VideoPlayable) lunaOriginData2) != null && (video = videoPlayable.getVideo()) != null && (formatUri = video.getImageUrl().getFormatUri(new C2370041HjL(video.getWidth(), video.getHeight()))) != null) {
                        strFetchCoverUrl = formatUri;
                    } else {
                        C2194521Anv c2194521Anv4 = this.c;
                        if ((c2194521Anv4 instanceof MDLunaDataSource) && (mDLunaDataSource2 = (MDLunaDataSource) c2194521Anv4) != null && (lunaOriginData3 = mDLunaDataSource2.getLunaOriginData()) != null) {
                            strFetchCoverUrl = lunaOriginData3.fetchCoverUrl(null, null);
                        }
                    }
                    remoteImageView.setImageURI(strFetchCoverUrl);
                }
            }
        }));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 869));
    }

    public void setDataSource(C2194581Ao1 c2194581Ao1) {
        Pair<String, InterfaceC1384620m1h> next;
        InterfaceC1384620m1h second;
        C2193341Am1 c2193341Am1;
        CoverImageView coverImageView;
        C2194521Anv c2194521Anv;
        String str;
        String str2;
        IPlayable lunaOriginData;
        float f;
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData2;
        MDLunaDataSource mDLunaDataSource2;
        MDLunaDataSource mDLunaDataSource3;
        InterfaceC2193541AmL interfaceC2193541AmL;
        String str3;
        MiniLunaCommonParams miniLunaCommonParamsLIZ;
        PageContext pageContextLJIILIIL;
        String str4;
        String str5;
        String str6;
        String str7;
        String id;
        String id2;
        Pair<String, InterfaceC1384620m1h> next2;
        InterfaceC1384620m1h second2;
        Pair<String, InterfaceC1384620m1h> next3;
        C2193241Alr c2193241Alr;
        C2193341Am1 c2193341Am12;
        C2194521Anv c2194521Anv2;
        IPlayable lunaOriginData3;
        TrackPlayable trackPlayable;
        Track track;
        CoverImageView coverImageView2;
        MDLunaDataSource mDLunaDataSource4;
        MDLunaDataSource mDLunaDataSource5;
        Activity activity;
        ShareCountService shareCountServiceLIZ;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        PlayMode playMode;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2;
        PlaybackState playbackStateLIZ;
        this.n.setVisibility(0);
        this.o.setVisibility(0);
        this.j.setVisibility(0);
        this.j.setDataSource(c2194581Ao1);
        InterfaceC2193541AmL interfaceC2193541AmL2 = this.a;
        if (interfaceC2193541AmL2 != null && (abstractC2194381AnhLJLLLL2 = interfaceC2193541AmL2.LJLLLL()) != null && (playbackStateLIZ = abstractC2194381AnhLJLLLL2.LIZ()) != null) {
            LIZJ(playbackStateLIZ, true);
        }
        InterfaceC2193541AmL interfaceC2193541AmL3 = this.a;
        if (interfaceC2193541AmL3 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL3.LJLLLL()) != null && (playMode = abstractC2194381AnhLJLLLL.getPlayMode()) != null) {
            setLoopBtnStatus(playMode);
        }
        boolean z = c2194581Ao1 instanceof MDLunaDataSource;
        String strLIZ = null;
        InterfaceC1384620m1h second3 = null;
        strLIZ = null;
        strLIZ = null;
        if (z && (mDLunaDataSource5 = (MDLunaDataSource) c2194581Ao1) != null) {
            LJ(mDLunaDataSource5.getLunaOriginData(), true);
            C2193361Am3 c2193361Am3 = this.s;
            c2193361Am3.getClass();
            MDLunaDataSource mDLunaDataSource6 = c2193361Am3.LJI;
            if (mDLunaDataSource6 != null && (shareCountServiceLIZ = C2194081AnD.LIZ(C2193521AmJ.LIZ(mDLunaDataSource6))) != null) {
                shareCountServiceLIZ.LJ(c2193361Am3);
            }
            ShareCountService shareCountServiceLIZ2 = C2194081AnD.LIZ(C2193521AmJ.LIZ(mDLunaDataSource5));
            if (shareCountServiceLIZ2 != null) {
                shareCountServiceLIZ2.LIZ(c2193361Am3);
            }
            c2193361Am3.LJI(mDLunaDataSource5);
            Dialog dialog = c2193361Am3.LJFF;
            if (dialog != null) {
                Context context = c2193361Am3.LIZ;
                if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null && !activity.isFinishing()) {
                    dialog.dismiss();
                }
            }
            c2193361Am3.LJI = mDLunaDataSource5;
        }
        if (this.e != -1) {
            C2194521Anv c2194521Anv3 = this.d;
            if (c2194521Anv3 != null) {
                id = c2194521Anv3.getId();
            } else {
                id = null;
            }
            if (c2194581Ao1 != null) {
                id2 = c2194581Ao1.getId();
            } else {
                id2 = null;
            }
            if (Intrinsics.areEqual(id, id2)) {
                Iterator<Pair<String, InterfaceC1384620m1h>> it = this.b.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (next2.getSecond() instanceof C2193341Am1) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                Pair<String, InterfaceC1384620m1h> pair = next2;
                if (pair != null) {
                    second2 = pair.getSecond();
                } else {
                    second2 = null;
                }
                if ((second2 instanceof C2193341Am1) && (c2193341Am12 = (C2193341Am1) second2) != null && (c2194521Anv2 = c2193341Am12.c) != null) {
                    if ((c2194521Anv2 instanceof MDLunaDataSource) && (mDLunaDataSource4 = (MDLunaDataSource) c2194521Anv2) != null) {
                        lunaOriginData3 = mDLunaDataSource4.getLunaOriginData();
                    } else {
                        lunaOriginData3 = null;
                    }
                    if ((lunaOriginData3 instanceof TrackPlayable) && (trackPlayable = (TrackPlayable) lunaOriginData3) != null && (track = trackPlayable.getTrack()) != null && (coverImageView2 = c2193341Am12.k) != null) {
                        String coverUrl = C2194571Ao0.LJ(track.getAlbum().getUrlCover());
                        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
                        AsyncImageView asyncImageView = coverImageView2.a;
                        if (asyncImageView != null) {
                            asyncImageView.setImageURI(Uri.parse(coverUrl), (Object) null);
                        }
                    }
                }
                if (this.d instanceof C2194001An5) {
                    Iterator<Pair<String, InterfaceC1384620m1h>> it2 = this.b.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next3 = it2.next();
                            if (next3.getSecond() instanceof C2193241Alr) {
                                break;
                            }
                        } else {
                            next3 = null;
                            break;
                        }
                    }
                    Pair<String, InterfaceC1384620m1h> pair2 = next3;
                    if (pair2 != null) {
                        second3 = pair2.getSecond();
                    }
                    if ((second3 instanceof C2193241Alr) && (c2193241Alr = (C2193241Alr) second3) != null) {
                        c2193241Alr.LJIL();
                    }
                }
                if (this.d == null) {
                    setVisibility(4);
                    return;
                }
                return;
            }
        }
        if ((c2194581Ao1 instanceof C2194521Anv) && (c2194521Anv = (C2194521Anv) c2194581Ao1) != null) {
            setVisibility(0);
            this.d = c2194521Anv;
            Iterator<Pair<String, InterfaceC1384620m1h>> it3 = this.b.iterator();
            while (it3.hasNext()) {
                Pair<String, InterfaceC1384620m1h> next4 = it3.next();
                String first = next4.getFirst();
                InterfaceC1384620m1h second4 = next4.getSecond();
                C2194521Anv c2194521Anv4 = (C2194521Anv) c2194581Ao1;
                if (Intrinsics.areEqual(first, c2194521Anv4.LIZLLL) || (Intrinsics.areEqual(first, NetMediaType.UGC_VIDEO.getServerValue()) && Intrinsics.areEqual(c2194521Anv4.LIZLLL, NetMediaType.MV.getServerValue()))) {
                    second4.LIZIZ(c2194581Ao1);
                } else {
                    second4.hide();
                }
            }
            C2194521Anv c2194521Anv5 = this.d;
            if (c2194521Anv5 != null && (str7 = c2194521Anv5.LJIIL) != null) {
                this.f4590m.setText(str7);
            }
            C2194521Anv c2194521Anv6 = this.d;
            if (c2194521Anv6 != null && (str6 = c2194521Anv6.LJIIJJI) != null) {
                this.l.setText(str6);
            }
            C2194521Anv c2194521Anv7 = this.d;
            if (c2194521Anv7 != null) {
                str = c2194521Anv7.LIZLLL;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, NetMediaType.UGC_VIDEO.getServerValue())) {
                C2194521Anv c2194521Anv8 = this.d;
                if (c2194521Anv8 != null && (str5 = c2194521Anv8.LJII) != null) {
                    this.f4590m.setText(str5);
                }
                C2194521Anv c2194521Anv9 = this.d;
                if (c2194521Anv9 != null && (str4 = c2194521Anv9.LJIIIIZZ) != null) {
                    this.l.setText(str4);
                }
            }
            if (this.e == 1 && (interfaceC2193541AmL = this.a) != null && interfaceC2193541AmL.oh()) {
                C2194521Anv c2194521Anv10 = this.d;
                if (c2194521Anv10 != null) {
                    str3 = c2194521Anv10.LIZLLL;
                } else {
                    str3 = null;
                }
                if (Intrinsics.areEqual(str3, NetMediaType.TRACK.getServerValue())) {
                    InterfaceC2193541AmL interfaceC2193541AmL4 = this.a;
                    if (interfaceC2193541AmL4 != null && (pageContextLJIILIIL = interfaceC2193541AmL4.LJIILIIL()) != null) {
                        miniLunaCommonParamsLIZ = C2189291AfU.LIZ(pageContextLJIILIIL, DspType.MINI);
                    } else {
                        miniLunaCommonParamsLIZ = null;
                    }
                    MiniLunaLoggerUtil.LJJIIJZLJL(miniLunaCommonParamsLIZ, LIZ());
                }
            }
            C2194521Anv c2194521Anv11 = this.d;
            if (c2194521Anv11 != null) {
                str2 = c2194521Anv11.LIZLLL;
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str2, NetMediaType.TRACK.getServerValue())) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f4590m, new ACListenerS66S0100000_29(this, 35));
            }
            C2194521Anv c2194521Anv12 = this.d;
            if ((c2194521Anv12 instanceof MDLunaDataSource) && (mDLunaDataSource3 = (MDLunaDataSource) c2194521Anv12) != null) {
                setPlayIcon(mDLunaDataSource3);
            }
            RightBottomContainerView rightBottomContainerView = this.o;
            if (z && (mDLunaDataSource2 = (MDLunaDataSource) c2194581Ao1) != null) {
                lunaOriginData = mDLunaDataSource2.getLunaOriginData();
            } else {
                lunaOriginData = null;
            }
            if (lunaOriginData instanceof VideoPlayable) {
                f = 0.9f;
            } else {
                f = 0.5f;
            }
            rightBottomContainerView.setAlpha(f);
            TextView textView = this.r;
            C2194521Anv c2194521Anv13 = this.d;
            if ((c2194521Anv13 instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194521Anv13) != null && (lunaOriginData2 = mDLunaDataSource.getLunaOriginData()) != null) {
                strLIZ = C2193211Alo.LIZ(C2194531Anw.LIZLLL(lunaOriginData2));
            }
            textView.setText(strLIZ);
            return;
        }
        this.d = null;
        Iterator<Pair<String, InterfaceC1384620m1h>> it4 = this.b.iterator();
        while (true) {
            if (it4.hasNext()) {
                next = it4.next();
                if (next.getSecond() instanceof C2193341Am1) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Pair<String, InterfaceC1384620m1h> pair3 = next;
        if (pair3 != null) {
            second = pair3.getSecond();
        } else {
            second = null;
        }
        if ((second instanceof C2193341Am1) && (c2193341Am1 = (C2193341Am1) second) != null && (coverImageView = c2193341Am1.k) != null) {
            coverImageView.LIZ("", new C1AQK("", null));
        }
        setVisibility(4);
    }

    public final void LIZJ(PlaybackState playbackState, boolean z) {
        long j;
        int i = C1363530lTg.LIZIZ[playbackState.ordinal()];
        if (i != 2) {
            if (i != 3) {
                QmiHandler.removeMessages2(getMainHandler(), 1);
                HandlerC564370Ly4 mainHandler = getMainHandler();
                if (z) {
                    j = 1000;
                } else {
                    j = 0;
                }
                mainHandler.sendEmptyMessageDelayed(1, j);
                return;
            }
            return;
        }
        setPlayBtnStatusImmediately(playbackState);
    }

    public final void LJ(IPlayable iPlayable, boolean z) {
        float f;
        C20300014Ol c20300014OlLIZ = C2193501AmH.LIZ(iPlayable);
        boolean z2 = c20300014OlLIZ.LIZ;
        int i = c20300014OlLIZ.LIZIZ;
        if (C2194531Anw.LJIIZILJ(iPlayable)) {
            f = 0.2f;
        } else {
            f = 0.9f;
        }
        C2193331Am0 c2193331Am0 = new C2193331Am0(false, z2, i, f, !C2194531Anw.LJIIZILJ(iPlayable), iPlayable);
        this.p.LIZ(c2193331Am0, z);
        this.q = c2193331Am0;
    }
}
