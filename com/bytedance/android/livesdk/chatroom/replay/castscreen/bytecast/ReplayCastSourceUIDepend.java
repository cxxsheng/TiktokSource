package com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast;

import X.AnonymousClass0701;
import X.C075Q;
import X.C075S;
import X.C1637570sbg;
import X.C1696306dq;
import X.C1704406f9;
import X.C1724606iP;
import X.C1741306l6;
import X.C907870Zck;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1786006sJ;
import Y.AConsumerS91S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostLiveByteCast;
import com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager;
import com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastDanmakuSetting;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastLiveScreenMode;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastOptionResolutionStrategyInfo;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastPlayInfo;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastPlayState;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastResolutionInfo;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastGetPlayInfoCallback;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastLoadingView;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastMatchRoomLandScapeAnimCallback;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.api.ReplayCastInfoApi;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ShowExperienceInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.TTHelper;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS500S0200000_27;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class ReplayCastSourceUIDepend implements ILiveCastSourceUIDepend {
    public static final Map<Integer, Boolean> LJIIJ;
    public final WeakReference<Context> LIZ;
    public final WeakReference<DataCenter> LIZIZ;
    public final WeakReference<InterfaceC1786006sJ> LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(106));
    public final Episode LJ;
    public final InterfaceC1162704Zy<Episode> LJFF;
    public final long LJI;
    public final JSONObject LJII;
    public final int LJIIIIZZ;
    public final C075Q LJIIIZ;

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ void accessibilityAddContent(View view, String str, boolean z) {
        ILiveCastSourceUIDepend.CC.$default$accessibilityAddContent(this, view, str, z);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ boolean canLandscapeExpandControlView() {
        return ILiveCastSourceUIDepend.CC.$default$canLandscapeExpandControlView(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ void changeLiveFlow() {
        ILiveCastSourceUIDepend.CC.$default$changeLiveFlow(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ boolean customChangeEpisode() {
        return ILiveCastSourceUIDepend.CC.$default$customChangeEpisode(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ boolean customChangeResolution() {
        return ILiveCastSourceUIDepend.CC.$default$customChangeResolution(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ boolean enableHalfControlViewGesture() {
        return ILiveCastSourceUIDepend.CC.$default$enableHalfControlViewGesture(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ boolean enableLandscapeControlViewGesture() {
        return ILiveCastSourceUIDepend.CC.$default$enableLandscapeControlViewGesture(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final String getAlbumId() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ LiveCastDanmakuSetting getDanmakuSetting() {
        return ILiveCastSourceUIDepend.CC.$default$getDanmakuSetting(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ int getHalfControlStyle() {
        return ILiveCastSourceUIDepend.CC.$default$getHalfControlStyle(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final int getSceneId() {
        return 107;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ Long getSearchTimeoutPeriodWifiXsg() {
        return ILiveCastSourceUIDepend.CC.$default$getSearchTimeoutPeriodWifiXsg(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean isMatchRoom() {
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean isPaidRoom() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ boolean isReplayRoom() {
        return ILiveCastSourceUIDepend.CC.$default$isReplayRoom(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ Boolean isXsgDeviceShowNotBDLink() {
        return ILiveCastSourceUIDepend.CC.$default$isXsgDeviceShowNotBDLink(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ boolean needControlClickEventPassThrough() {
        return ILiveCastSourceUIDepend.CC.$default$needControlClickEventPassThrough(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ void onControlPageClose(Context context, boolean z, int i) {
        ILiveCastSourceUIDepend.CC.$default$onControlPageClose(this, context, z, i);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ boolean onKeyEvent(KeyEvent keyEvent) {
        return ILiveCastSourceUIDepend.CC.$default$onKeyEvent(this, keyEvent);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ void onPlayStatus(int i) {
        ILiveCastSourceUIDepend.CC.$default$onPlayStatus(this, i);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ boolean searchNeedStartControl() {
        return ILiveCastSourceUIDepend.CC.$default$searchNeedStartControl(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ void showCastControlView() {
        ILiveCastSourceUIDepend.CC.$default$showCastControlView(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ boolean showHalfControlBackIcon() {
        return ILiveCastSourceUIDepend.CC.$default$showHalfControlBackIcon(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ boolean showHalfPlayController() {
        return ILiveCastSourceUIDepend.CC.$default$showHalfPlayController(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ boolean showLandscapePlayController() {
        return ILiveCastSourceUIDepend.CC.$default$showLandscapePlayController(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ boolean showLandscapeSearchMaskBg() {
        return ILiveCastSourceUIDepend.CC.$default$showLandscapeSearchMaskBg(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ boolean supportChangeResolution() {
        return ILiveCastSourceUIDepend.CC.$default$supportChangeResolution(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ boolean supportEpisode() {
        return ILiveCastSourceUIDepend.CC.$default$supportEpisode(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ boolean supportFoldMode() {
        return ILiveCastSourceUIDepend.CC.$default$supportFoldMode(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final ILiveCastMatchRoomLandScapeAnimCallback getMatchRoomLandScapeAnimCallback() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final int getOnlySupportXsgConfig() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final Map<Integer, Object> getOptions() {
        return LJIIJ;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final String getVideoId() {
        return String.valueOf(this.LJI);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final Boolean isPad() {
        return Boolean.valueOf(PadConfigUtils.LIZJ());
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final void onExitCasting() {
        InterfaceC1786006sJ interfaceC1786006sJ = this.LIZJ.get();
        if (interfaceC1786006sJ != null) {
            interfaceC1786006sJ.LJ();
        }
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final Integer getControlViewParentHeight() {
        InterfaceC1786006sJ interfaceC1786006sJ = this.LIZJ.get();
        if (interfaceC1786006sJ != null) {
            return interfaceC1786006sJ.LJII();
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final Integer getControlViewParentWidth() {
        InterfaceC1786006sJ interfaceC1786006sJ = this.LIZJ.get();
        if (interfaceC1786006sJ != null) {
            return interfaceC1786006sJ.LJI();
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final LiveCastLiveScreenMode getLiveScreenMode() {
        InterfaceC1786006sJ interfaceC1786006sJ = this.LIZJ.get();
        if (interfaceC1786006sJ != null) {
            return interfaceC1786006sJ.LIZJ();
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final LiveCastOptionResolutionStrategyInfo getResolutionStrategyInfo() {
        LiveCastOptionResolutionStrategyInfo liveCastOptionResolutionStrategyInfo = new LiveCastOptionResolutionStrategyInfo(true, 8294400, "鲜时光专享", "享4K", "", "");
        LiveCastOptionResolutionStrategyInfo liveCastOptionResolutionStrategyInfoLiveClarityStrategy = AnonymousClass0701.LIZIZ().liveClarityStrategy();
        if (liveCastOptionResolutionStrategyInfoLiveClarityStrategy != null) {
            return liveCastOptionResolutionStrategyInfoLiveClarityStrategy;
        }
        return liveCastOptionResolutionStrategyInfo;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final Integer getSearchViewTargetHeight() {
        InterfaceC1786006sJ interfaceC1786006sJ = this.LIZJ.get();
        if (interfaceC1786006sJ != null) {
            return interfaceC1786006sJ.LIZIZ();
        }
        return null;
    }

    static {
        Boolean bool = Boolean.TRUE;
        LJIIJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(100002, bool), TuplesKt.to(100000, bool), TuplesKt.to(100003, Boolean.FALSE));
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final int getMaxRoomResolution() {
        int i;
        Lazy lazy = ReplayByteCastHelper.LIZ;
        Iterator it = ((ArrayList) ReplayByteCastHelper.LJ(this.LJ)).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            VideoInfo videoInfo = (VideoInfo) it.next();
            String strLIZIZ = TTHelper.LIZIZ(videoInfo.getValueStr(0), null);
            if (strLIZIZ != null && strLIZIZ.length() != 0 && (i = videoInfo.mVHeight * videoInfo.mVWidth) > i2) {
                i2 = i;
            }
        }
        return i2;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final String playerResolution() {
        TTVideoEngine videoEngine;
        Resolution currentResolution;
        VideoContext videoContext = VideoContext.getVideoContext(this.LIZ.get());
        if (videoContext != null && (videoEngine = videoContext.getVideoEngine()) != null && (currentResolution = videoEngine.getCurrentResolution()) != null) {
            return currentResolution.toString(VideoRef.TYPE_VIDEO);
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final String getUISettings() {
        Episode first;
        Pair<? extends Episode, String> pair;
        String str;
        Episode first2;
        Episode first3;
        Lazy lazy = ReplayByteCastHelper.LIZ;
        Episode episode = this.LJ;
        if (episode == null) {
            return null;
        }
        Long lValueOf = Long.valueOf(episode.getId());
        if (lValueOf.longValue() > 0) {
            long jLongValue = lValueOf.longValue();
            Pair<? extends Episode, String> pair2 = ReplayByteCastHelper.LIZIZ;
            if (pair2 != null && (first3 = pair2.getFirst()) != null && first3.getId() == jLongValue) {
                Pair<? extends Episode, String> pair3 = ReplayByteCastHelper.LIZIZ;
                if (pair3 == null) {
                    return null;
                }
                return pair3.getSecond();
            }
        }
        String str2 = episode.seasonId;
        if (str2 != null && str2.length() > 0) {
            Pair<? extends Episode, String> pair4 = ReplayByteCastHelper.LIZIZ;
            if (pair4 != null && (first2 = pair4.getFirst()) != null) {
                str = first2.seasonId;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, str2)) {
                Pair<? extends Episode, String> pair5 = ReplayByteCastHelper.LIZIZ;
                if (pair5 == null) {
                    return null;
                }
                return pair5.getSecond();
            }
        }
        Long lValueOf2 = Long.valueOf(episode.roomId);
        if (lValueOf2.longValue() <= 0) {
            return null;
        }
        long jLongValue2 = lValueOf2.longValue();
        Pair<? extends Episode, String> pair6 = ReplayByteCastHelper.LIZIZ;
        if (pair6 == null || (first = pair6.getFirst()) == null || first.roomId != jLongValue2 || (pair = ReplayByteCastHelper.LIZIZ) == null) {
            return null;
        }
        return pair.getSecond();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final void onChangeResolution(LiveCastResolutionInfo liveCastResolutionInfo) {
        if (liveCastResolutionInfo != null) {
            LiveCastResolutionInfo liveCastResolutionInfo2 = ReplayByteCastManager.LIZ;
            ReplayByteCastManager.LIZ = liveCastResolutionInfo;
        }
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final void LIZ(String toast) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        C1741306l6.LIZIZ(toast, 0);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final ILiveCastLoadingView getHostLoadingView(Context context) {
        if (context == null) {
            return null;
        }
        return new ReplayCastLoadingView(context);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final void appendLogExtra(JSONObject params) throws JSONException {
        Context context;
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator<String> itKeys = this.LJII.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            params.put(next, this.LJII.opt(next));
        }
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext != null && (context = iMiddleWareHostContext.context()) != null) {
            params.put("access", NetworkUtils.getNetworkAccessType(context));
        }
        String currentUserId = C1696306dq.LIZ().getCurrentUserId();
        currentUserId.toString();
        params.put("cast_user_id", currentUserId);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final void getPlayInfo(ILiveCastGetPlayInfoCallback callback) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        Episode episode;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.LIZIZ.get();
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) replayDataContextLIZIZ.L.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[40])) != null && (episode = (Episode) interfaceC1162304Zu.getValue()) != null) {
            long id = episode.getId();
            Lazy lazy = ReplayByteCastHelper.LIZ;
            if (id == ReplayByteCastHelper.LIZIZ(this.LJ)) {
                Lazy lazy2 = ReplayByteCastHelper.LIZ;
                if (ReplayByteCastHelper.LIZIZ(this.LJ) != 0) {
                    LIZIZ(callback);
                    return;
                }
            }
        }
        ReplayCastInfoApi replayCastInfoApi = (ReplayCastInfoApi) AnonymousClass0701.LJIILIIL().getService(ReplayCastInfoApi.class);
        if (replayCastInfoApi == null) {
            return;
        }
        Lazy lazy3 = ReplayByteCastHelper.LIZ;
        Observable<C941030aUE<C075S>> castScreenInfo = replayCastInfoApi.getCastScreenInfo(ReplayByteCastHelper.LIZIZ(this.LJ));
        if (castScreenInfo == null) {
            return;
        }
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Observable<R> observableCompose = castScreenInfo.compose(new C945080aal());
        if (observableCompose == 0) {
            return;
        }
        observableCompose.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS500S0200000_27(this, callback, 1), 149), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(callback, 263), 149));
    }

    public final void LIZIZ(ILiveCastGetPlayInfoCallback iLiveCastGetPlayInfoCallback) {
        VideoStateInquirer videoStateInquirer;
        long currentPosition;
        long duration;
        String title;
        String str;
        Episode value;
        LiveCastPlayState playState;
        Object next;
        TTVideoEngine videoEngine;
        Resolution currentResolution;
        String string;
        String resolution;
        VideoStateInquirer videoStateInquirer2;
        Lazy lazy = ReplayByteCastHelper.LIZ;
        VideoContext videoContext = VideoContext.getVideoContext(this.LIZ.get());
        Object obj = null;
        if (videoContext != null) {
            videoStateInquirer = videoContext.getVideoStateInquirer();
        } else {
            videoStateInquirer = null;
        }
        long j = 0;
        if (videoStateInquirer != null) {
            currentPosition = videoStateInquirer.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        VideoContext videoContext2 = VideoContext.getVideoContext(this.LIZ.get());
        if (videoContext2 != null && (videoStateInquirer2 = videoContext2.getVideoStateInquirer()) != null) {
            if (Math.abs(videoStateInquirer2.getDuration() - currentPosition) < 5000) {
                currentPosition = 0;
            }
            duration = videoStateInquirer2.getDuration();
        } else {
            duration = 0;
        }
        if (!ReplayByteCastManager.LIZIZ) {
            j = currentPosition;
        }
        LiveCastPlayInfo liveCastPlayInfo = new LiveCastPlayInfo();
        Episode episode = this.LJ;
        String str2 = "";
        if (episode == null) {
            title = "";
        } else {
            String str3 = episode.currentPeriod;
            title = episode.title;
            if (title == null) {
                str = "";
            } else {
                str = title;
            }
            if (episode.episodeMod.episodeType == 2) {
                Intrinsics.checkNotNullExpressionValue(title, "title");
            } else if (!TextUtils.isEmpty(str3)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(episode.showName);
                sb.append(' ');
                sb.append(str3);
                title = StringBuilderCache.release(sb);
            } else {
                title = str;
            }
        }
        liveCastPlayInfo.setTitle(title);
        liveCastPlayInfo.setStartPosition(Long.valueOf(j));
        liveCastPlayInfo.setDuration(duration);
        liveCastPlayInfo.setVideoId(String.valueOf(ReplayByteCastHelper.LIZIZ(this.LJ)));
        InterfaceC1162704Zy<Episode> interfaceC1162704Zy = this.LJFF;
        if (interfaceC1162704Zy != null) {
            value = interfaceC1162704Zy.getValue();
        } else {
            value = null;
        }
        for (VideoInfo videoInfo : CollectionsKt___CollectionsKt.reversed(ReplayByteCastHelper.LJ(value))) {
            String string2 = videoInfo.getResolution().toString(VideoRef.TYPE_VIDEO);
            String strLIZIZ = TTHelper.LIZIZ(videoInfo.getValueStr(0), null);
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                LiveCastResolutionInfo liveCastResolutionInfo = new LiveCastResolutionInfo();
                liveCastResolutionInfo.setUrl(strLIZIZ);
                Intrinsics.checkNotNull(string2);
                liveCastResolutionInfo.setResolution(string2);
                liveCastResolutionInfo.setResolutionText(string2);
                String name = C907870Zck.LIZIZ(string2).getName();
                if (name == null) {
                    name = "";
                }
                liveCastResolutionInfo.setShowResolution(name);
                liveCastResolutionInfo.setPixelCount(Long.valueOf(videoInfo.mVHeight * videoInfo.mVWidth));
                liveCastResolutionInfo.setVideoHeight(Integer.valueOf(videoInfo.mVHeight));
                liveCastResolutionInfo.setVideoWidth(Integer.valueOf(videoInfo.mVWidth));
                liveCastPlayInfo.addResolutionInfo(liveCastResolutionInfo);
            }
        }
        ILiveCastSourceUIManager iLiveCastSourceUIManager = (ILiveCastSourceUIManager) this.LIZLLL.getValue();
        if (iLiveCastSourceUIManager != null) {
            playState = iLiveCastSourceUIManager.getPlayState();
        } else {
            playState = null;
        }
        if (playState == LiveCastPlayState.COMPLETE) {
            liveCastPlayInfo.setAutoPlay(true);
        } else {
            liveCastPlayInfo.setAutoPlay(false);
        }
        if (liveCastPlayInfo.getResolutionInfoList().isEmpty()) {
            iLiveCastGetPlayInfoCallback.error(-1, "unknown");
            return;
        }
        Iterator<T> it = liveCastPlayInfo.getResolutionInfoList().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                String resolution2 = ((LiveCastResolutionInfo) next).getResolution();
                LiveCastResolutionInfo liveCastResolutionInfo2 = ReplayByteCastManager.LIZ;
                if (liveCastResolutionInfo2 != null) {
                    resolution = liveCastResolutionInfo2.getResolution();
                } else {
                    resolution = null;
                }
                if (Intrinsics.areEqual(resolution2, resolution)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        LiveCastResolutionInfo liveCastResolutionInfo3 = (LiveCastResolutionInfo) next;
        if (liveCastResolutionInfo3 != null) {
            liveCastPlayInfo.setTargetResolution(liveCastResolutionInfo3.getResolution());
            liveCastPlayInfo.setTargetResolutionText(liveCastResolutionInfo3.getResolution());
        }
        liveCastPlayInfo.getPlayConfig().setUiType(2);
        if (TextUtils.isEmpty(liveCastPlayInfo.getTargetResolution())) {
            VideoContext videoContext3 = VideoContext.getVideoContext(this.LIZ.get());
            if (videoContext3 != null && (videoEngine = videoContext3.getVideoEngine()) != null && (currentResolution = videoEngine.getCurrentResolution()) != null && (string = currentResolution.toString(VideoRef.TYPE_VIDEO)) != null) {
                str2 = string;
            }
            Iterator<T> it2 = liveCastPlayInfo.getResolutionInfoList().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (Intrinsics.areEqual(((LiveCastResolutionInfo) next2).getShowResolution(), str2)) {
                    obj = next2;
                    break;
                }
            }
            LiveCastResolutionInfo liveCastResolutionInfo4 = (LiveCastResolutionInfo) obj;
            if (liveCastResolutionInfo4 != null) {
                liveCastPlayInfo.setTargetResolution(liveCastResolutionInfo4.getResolution());
                liveCastPlayInfo.setTargetResolutionText(liveCastResolutionInfo4.getResolution());
            }
        }
        if (TextUtils.isEmpty(liveCastPlayInfo.getTargetResolution())) {
            liveCastPlayInfo.setTargetResolution(((LiveCastResolutionInfo) CollectionsKt___CollectionsKt.first((List) liveCastPlayInfo.getResolutionInfoList())).getResolution());
            liveCastPlayInfo.setTargetResolutionText(((LiveCastResolutionInfo) CollectionsKt___CollectionsKt.first((List) liveCastPlayInfo.getResolutionInfoList())).getResolution());
        }
        iLiveCastGetPlayInfoCallback.setPlayInfo(liveCastPlayInfo);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean useRouteOutCertIdToIntent(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        IMiddlewareHostLiveByteCast iMiddlewareHostLiveByteCast = (IMiddlewareHostLiveByteCast) this.LIZLLL.getValue();
        if (iMiddlewareHostLiveByteCast != null) {
            return iMiddlewareHostLiveByteCast.useRouteOutCertIdToIntentReplay("107", context, intent);
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean openWebPage(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        if (getLiveScreenMode() == LiveCastLiveScreenMode.FULL_SCREEN && !isPad().booleanValue()) {
            InterfaceC1162204Zt<String> interfaceC1162204ZtLJIL = AnonymousClass0701.LIZIZ().LJIL(this.LIZIZ.get());
            if (interfaceC1162204ZtLJIL != null) {
                interfaceC1162204ZtLJIL.setValue(url);
                return true;
            }
            return true;
        }
        Lazy lazy = ReplayByteCastHelper.LIZ;
        C1724606iP.LIZ().LLIIII(context, url);
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final void onDeviceSelected(boolean z, ILiveCastSourceUIDevice iLiveCastSourceUIDevice, ILiveCastSourceUIDevice newDevice) {
        Intrinsics.checkNotNullParameter(newDevice, "newDevice");
        InterfaceC1786006sJ interfaceC1786006sJ = this.LIZJ.get();
        if (interfaceC1786006sJ != null) {
            interfaceC1786006sJ.LIZ();
        }
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final void onOpenWebPageClick(String url, boolean z, int i) {
        InterfaceC1786006sJ interfaceC1786006sJ;
        Intrinsics.checkNotNullParameter(url, "url");
        if (!isPad().booleanValue() && (interfaceC1786006sJ = this.LIZJ.get()) != null) {
            interfaceC1786006sJ.LIZLLL(i, z);
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.075Q] */
    public ReplayCastSourceUIDepend(WeakReference weakReference, WeakReference weakReference2, WeakReference weakReference3) {
        Episode value;
        ShowExperienceInfo showExperienceInfo;
        InterfaceC1162704Zy<Episode> episode;
        this.LIZ = weakReference;
        this.LIZIZ = weakReference2;
        this.LIZJ = weakReference3;
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = (DataCenter) weakReference2.get();
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (episode = replayDataContextLIZIZ.getEpisode()) != null) {
            value = episode.getValue();
        } else {
            value = null;
        }
        this.LJ = value;
        ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ((DataCenter) weakReference2.get());
        this.LJFF = replayDataContextLIZIZ2 != null ? (InterfaceC1162704Zy) replayDataContextLIZIZ2.L.LIZ(replayDataContextLIZIZ2, ReplayDataContext.R[40]) : null;
        this.LJI = ReplayByteCastHelper.LIZIZ(value);
        Lazy lazy = ReplayByteCastEventHelper.LIZ;
        DataCenter dataCenter2 = (DataCenter) weakReference2.get();
        JSONObject jSONObject = new JSONObject();
        ReplayByteCastEventHelper.LIZ(dataCenter2, jSONObject);
        this.LJII = jSONObject;
        this.LJIIIIZZ = (ReplayByteCastManager.LIZLLL() || value == null || (showExperienceInfo = value.showExperienceInfo) == null || showExperienceInfo.xiGuaTvCastConfig != 1) ? 2 : 1;
        this.LJIIIZ = new ILiveCastMatchRoomLandScapeAnimCallback() { // from class: X.075Q
            @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastMatchRoomLandScapeAnimCallback
            public final void dismissDialog() {
                MatchRoomLandScapeAnimUtil.LIZ.LJI("ReplayCastSourceUIDepend");
                C07F3.LIZLLL().LJFF();
            }

            @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastMatchRoomLandScapeAnimCallback
            public final void showDialog(Integer num, Dialog dialog) {
                C06YM c06ymProvideVSPlayerViewControlService;
                InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
                if (interfaceC1669606YxLJ != null && (c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ.provideVSPlayerViewControlService(this.LIZ.LIZIZ.get())) != null) {
                    c06ymProvideVSPlayerViewControlService.setVisibilityStatus(false);
                }
                MatchRoomLandScapeAnimUtil.LIZ.getClass();
                MatchRoomLandScapeAnimUtil.LJIJI("ReplayCastSourceUIDepend", dialog, num);
                C07F3.LIZLLL().LIZ();
            }
        };
    }
}
