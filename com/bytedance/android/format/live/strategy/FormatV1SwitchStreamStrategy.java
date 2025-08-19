package com.bytedance.android.format.live.strategy;

import X.C2277931DzA;
import X.InterfaceC1162704Zy;
import X.InterfaceC1322440kPP;
import X.InterfaceC1662260tFV;
import X.InterfaceC20180213qv;
import android.util.Pair;
import com.bytedance.android.format.live.model.FormatLiveErrorStatus;
import com.bytedance.android.format.live.rips.api.IFormatLiveVideoApi;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveMessageServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class FormatV1SwitchStreamStrategy implements InterfaceC1322440kPP {
    public final FormatLiveServiceLogic LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC1322440kPP
    public final void LIZ() {
    }

    @Override // X.InterfaceC1322440kPP
    public final void LIZJ(InterfaceC1662260tFV interfaceC1662260tFV, FormatLiveMessageServiceLogic formatLiveMessageServiceLogic) {
    }

    @Override // X.InterfaceC1322440kPP
    public final void LIZLLL(FormatLiveMessageServiceLogic formatLiveMessageServiceLogic) {
    }

    public FormatV1SwitchStreamStrategy(FormatLiveServiceLogic liveServiceLogic) {
        Intrinsics.checkNotNullParameter(liveServiceLogic, "liveServiceLogic");
        this.LIZ = liveServiceLogic;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 65));
    }

    public final Pair<Long, Integer> LJ(InterfaceC1662260tFV interfaceC1662260tFV) {
        long currentPosition;
        long jLongValue;
        List<FormatLiveRoom.TimelineEvent> playTimeLine;
        long timeStamp;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        FormatLiveRoom value;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl12;
        FormatLiveRoom value2;
        Map<String, String> extra;
        String str;
        Long longOrNull;
        InterfaceC20180213qv videoInfoProvider;
        if (interfaceC1662260tFV != null && (videoInfoProvider = interfaceC1662260tFV.getVideoInfoProvider()) != null) {
            currentPosition = videoInfoProvider.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        C2277931DzA c2277931DzA = (C2277931DzA) this.LIZIZ.getValue();
        if (c2277931DzA != null && (interfaceC1162704ZyPl12 = c2277931DzA.pl1()) != null && (value2 = interfaceC1162704ZyPl12.getValue()) != null && (extra = value2.getExtra()) != null && (str = extra.get("prepare_interval_ms")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        C2277931DzA c2277931DzA2 = (C2277931DzA) this.LIZIZ.getValue();
        if (c2277931DzA2 != null && (interfaceC1162704ZyPl1 = c2277931DzA2.pl1()) != null && (value = interfaceC1162704ZyPl1.getValue()) != null) {
            playTimeLine = value.getPlayTimeLine();
        } else {
            playTimeLine = null;
        }
        if (playTimeLine != null && (!playTimeLine.isEmpty())) {
            timeStamp = playTimeLine.get(0).getTimeStamp();
        } else {
            timeStamp = currentPosition + jLongValue;
            if (playTimeLine != null) {
            }
            return new Pair<>(Long.valueOf(timeStamp), 0);
        }
        int i = 0;
        for (Object obj : playTimeLine) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            FormatLiveRoom.TimelineEvent timelineEvent = (FormatLiveRoom.TimelineEvent) obj;
            if (timelineEvent.getEventType() == FormatLiveRoom.TimeLineEventType.SpeakEnd.getType() && currentPosition + jLongValue <= timelineEvent.getTimeStamp()) {
                return new Pair<>(Long.valueOf(timelineEvent.getTimeStamp()), Integer.valueOf(i));
            }
            i = i2;
        }
        return new Pair<>(Long.valueOf(timeStamp), 0);
    }

    @Override // X.InterfaceC1322440kPP
    public final void LIZIZ(InterfaceC1662260tFV interfaceC1662260tFV, final FormatLiveMessageServiceLogic formatLiveMessageServiceLogic, final IFormatLiveVideoApi iFormatLiveVideoApi, final Function1<? super Long, Unit> switchCallback) {
        Intrinsics.checkNotNullParameter(switchCallback, "switchCallback");
        final Long l = (Long) LJ(interfaceC1662260tFV).first;
        Integer num = (Integer) LJ(interfaceC1662260tFV).second;
        TransmitHandler transmitHandler = FormatUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("首帧拉取完毕，切换流的时间点为");
        sb.append(l);
        sb.append(", index为");
        sb.append(num);
        FormatUtil.LJIIZILJ(StringBuilderCache.release(sb));
        if (formatLiveMessageServiceLogic != null) {
            Intrinsics.checkNotNull(num);
            formatLiveMessageServiceLogic.LJJ(num.intValue());
        }
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.LJIIIZ(new IPlayListener() { // from class: X.0kPO
                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                    IPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                    IPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onBuffering(String str, boolean z) {
                    IPlayListener.CC.$default$onBuffering(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onBuffering(boolean z) {
                    IPlayListener.CC.$default$onBuffering(this, z);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                    IPlayListener.CC.$default$onCompleteLoaded(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                    IPlayListener.CC.$default$onDecoderBuffering(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onDecoderBuffering(boolean z) {
                    IPlayListener.CC.$default$onDecoderBuffering(this, z);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPausePlay(String str) {
                    IPlayListener.CC.$default$onPausePlay(this, str);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayCompleted(String str) {
                    IPlayListener.CC.$default$onPlayCompleted(this, str);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayCompleted(String str, int i) {
                    IPlayListener.CC.$default$onPlayCompleted(this, str, i);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                    IPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                    IPlayListener.CC.$default$onPlayFailed(this, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                    IPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayPause(String str) {
                    IPlayListener.CC.$default$onPlayPause(this, str);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayPrepare(String str) {
                    IPlayListener.CC.$default$onPlayPrepare(this, str);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayProgressChange(float f) {
                    IPlayListener.CC.$default$onPlayProgressChange(this, f);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayRelease(String str) {
                    IPlayListener.CC.$default$onPlayRelease(this, str);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayStop(String str) {
                    IPlayListener.CC.$default$onPlayStop(this, str);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                    IPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                    IPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlaying(String str) {
                    IPlayListener.CC.$default$onPlaying(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
                public final /* synthetic */ void onPreRenderReady(String str) {
                    OnPreRenderListener.CC.$default$onPreRenderReady(this, str);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPreparePlay(String str) {
                    IPlayListener.CC.$default$onPreparePlay(this, str);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                    IPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                    IPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                    IPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                    IPlayListener.CC.$default$onRenderReady(this, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onResumePlay(String str) {
                    IPlayListener.CC.$default$onResumePlay(this, str);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                    IPlayListener.CC.$default$onRetryOnError(this, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                    IPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                    IPlayListener.CC.$default$onSeekEnd(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                    IPlayListener.CC.$default$onSeekStart(this, str, i, f);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                    IPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                    IPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final void onPlayProgressChange(String str, long j, long j2) {
                    boolean zIsSwitched;
                    FormatLiveErrorStatus value;
                    InterfaceC1162204Zt<FormatLiveErrorStatus> interfaceC1162204ZtIl1;
                    IPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
                    IFormatLiveVideoApi iFormatLiveVideoApi2 = iFormatLiveVideoApi;
                    if (iFormatLiveVideoApi2 != null) {
                        zIsSwitched = iFormatLiveVideoApi2.isSwitched();
                    } else {
                        zIsSwitched = false;
                    }
                    if (j >= l.longValue()) {
                        C2277931DzA c2277931DzA = (C2277931DzA) this.LIZIZ.getValue();
                        if (c2277931DzA != null && (interfaceC1162204ZtIl1 = c2277931DzA.il1()) != null) {
                            value = interfaceC1162204ZtIl1.getValue();
                        } else {
                            value = null;
                        }
                        if (value == FormatLiveErrorStatus.NORMAL && !zIsSwitched) {
                            switchCallback.invoke(Long.valueOf(j));
                            FormatLiveMessageServiceLogic formatLiveMessageServiceLogic2 = formatLiveMessageServiceLogic;
                            if (formatLiveMessageServiceLogic2 != null) {
                                formatLiveMessageServiceLogic2.LJJI();
                            }
                        }
                    }
                }
            });
        }
    }
}
