package com.bytedance.android.format.live.rips.video;

import X.C1681040tjn;
import X.C20121713hU;
import X.C2277141Dxt;
import X.C2277201Dxz;
import X.C2277441DyN;
import X.C2277461DyP;
import X.C2277911Dz8;
import X.C2277931DzA;
import X.C2278501E0f;
import X.C777140UTt;
import X.C959380axp;
import X.C960280azH;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1322440kPP;
import X.InterfaceC1343810kxs;
import X.InterfaceC1662260tFV;
import X.InterfaceC1664750tJW;
import X.InterfaceC1702306eo;
import X.InterfaceC1728110uxi;
import X.InterfaceC20076613aD;
import X.InterfaceC20091213cZ;
import Y.AUListenerS231S0100000_49;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.FormatLiveEvent$FormatCommonEvent;
import com.bytedance.android.format.live.model.FormatLiveErrorStatus;
import com.bytedance.android.format.live.rips.api.IFormatLiveLoadingApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveSubtitleApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveVideoApi;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveErrorLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveMessageServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.live.strategy.FormatV1SwitchStreamStrategy;
import com.bytedance.android.format.live.strategy.FormatV2SwitchStreamStrategy;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.FormatLivePlayType;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.simkit.model.builder.PlayerOptionsBuilder;
import com.ss.android.ugc.aweme.simkit.model.builder.SimDataBuilder;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.MediaType;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.function.BiConsumer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS441S0000000_28;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class FormatLiveVideoUI extends RipsUI<FormatLiveVideoLogic, C777140UTt> implements InterfaceC20091213cZ, IFormatLiveVideoApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C2278501E0f Companion;
    public FrameLayout container;
    public InterfaceC1322440kPP currentSwitchStrategy;
    public final ReadOnlyProperty errorLogic$delegate;
    public final ReadOnlyProperty formatLiveLoadingApi$delegate;
    public final ReadOnlyProperty formatLiveSubtitleApi$delegate;
    public final Lazy formatRoomContext$delegate;
    public boolean isEnterWithPlayer;
    public boolean isResume;
    public boolean isSwitched;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public final ReadOnlyProperty logServiceLogic$delegate;
    public final ReadOnlyProperty messageServiceLogic$delegate;
    public String playVideoUrl;
    public String playerKey;
    public HashMap<Integer, InterfaceC1322440kPP> switchStrategys;
    public FrameLayout videoContainer;
    public int videoHeight;
    public InterfaceC1662260tFV videoPlayer;
    public int videoWidth;
    public final ValueAnimator.AnimatorUpdateListener volumeChangeListener;

    public /* bridge */ /* synthetic */ InterfaceC20091213cZ getNextPlayerHost() {
        return null;
    }

    @Override // X.InterfaceC20091213cZ
    public /* bridge */ /* synthetic */ Surface getSurface() {
        return null;
    }

    public /* bridge */ /* synthetic */ boolean isUseSurfaceDirectly() {
        return false;
    }

    @Override // X.InterfaceC20091213cZ
    public boolean isUseTextureViewDirectly() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1248;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC20091213cZ
    public /* bridge */ /* synthetic */ boolean useForSharePlayer() {
        return false;
    }

    public final String getPlayerKey() {
        return this.playerKey;
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveVideoApi
    public boolean isSwitched() {
        return this.isSwitched;
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveVideoApi
    public void mute() {
        onPause();
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveVideoApi
    public void unMute() {
        onResume();
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveVideoApi
    public String getCurrentPlayerKey() {
        String str = this.playerKey;
        if (str == null) {
            return "";
        }
        return str;
    }

    public HashMap getParams() {
        return new HashMap();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    private final IFormatLiveLoadingApi getFormatLiveLoadingApi() {
        return (IFormatLiveLoadingApi) this.formatLiveLoadingApi$delegate.getValue(this, $$delegatedProperties[5]);
    }

    private final IFormatLiveSubtitleApi getFormatLiveSubtitleApi() {
        return (IFormatLiveSubtitleApi) this.formatLiveSubtitleApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    private final C2277931DzA getFormatRoomContext() {
        return (C2277931DzA) this.formatRoomContext$delegate.getValue();
    }

    private final FormatLiveLogServiceLogic getLogServiceLogic() {
        return (FormatLiveLogServiceLogic) this.logServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final FormatLiveErrorLogic getErrorLogic() {
        return (FormatLiveErrorLogic) this.errorLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final FormatLiveMessageServiceLogic getMessageServiceLogic() {
        return (FormatLiveMessageServiceLogic) this.messageServiceLogic$delegate.getValue(this, $$delegatedProperties[3]);
    }

    @Override // X.InterfaceC20091213cZ
    public FrameLayout getPlayViewContainer() {
        FrameLayout frameLayout = this.videoContainer;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoContainer");
            return null;
        }
        return frameLayout;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C777140UTt initialState() {
        return new C777140UTt(false);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onPause() {
        this.isResume = false;
        if (this.isSwitched) {
            return;
        }
        InterfaceC1662260tFV interfaceC1662260tFV = this.videoPlayer;
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.pause();
        }
        IFormatLiveSubtitleApi formatLiveSubtitleApi = getFormatLiveSubtitleApi();
        if (formatLiveSubtitleApi != null) {
            formatLiveSubtitleApi.pause();
        }
    }

    public final InterfaceC1322440kPP getSwitchStrategy() {
        Integer numValueOf;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        FormatLiveRoom value;
        if (this.currentSwitchStrategy == null) {
            HashMap<Integer, InterfaceC1322440kPP> map = this.switchStrategys;
            C2277931DzA formatRoomContext = getFormatRoomContext();
            if (formatRoomContext != null && (interfaceC1162704ZyPl1 = formatRoomContext.pl1()) != null && (value = interfaceC1162704ZyPl1.getValue()) != null) {
                numValueOf = Integer.valueOf(value.getPlayType());
            } else {
                numValueOf = null;
            }
            this.currentSwitchStrategy = map.get(numValueOf);
        }
        return this.currentSwitchStrategy;
    }

    public final void onFirstStreamRender() {
        InterfaceC1322440kPP switchStrategy;
        if (this.isResume) {
            onResume();
        }
        if (!this.isSwitched && (switchStrategy = getSwitchStrategy()) != null) {
            switchStrategy.LIZIZ(this.videoPlayer, getMessageServiceLogic(), this, new ALambdaS933S0100000_49(this, 69));
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.1E0f] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveVideoUI.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveVideoUI.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatLiveVideoUI.class, "errorLogic", "getErrorLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveErrorLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FormatLiveVideoUI.class, "messageServiceLogic", "getMessageServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveMessageServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(FormatLiveVideoUI.class, "formatLiveSubtitleApi", "getFormatLiveSubtitleApi()Lcom/bytedance/android/format/live/rips/api/IFormatLiveSubtitleApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(FormatLiveVideoUI.class, "formatLiveLoadingApi", "getFormatLiveLoadingApi()Lcom/bytedance/android/format/live/rips/api/IFormatLiveLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
        Companion = new Object() { // from class: X.1E0f
        };
    }

    private final void logSliceShow() {
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        FormatLiveRoom value;
        FormatLiveRoom.SliceItemInfo sliceItemInfo;
        FormatLiveLogServiceLogic logServiceLogic;
        String str;
        InterfaceC1162704Zy<C2277461DyP> interfaceC1162704ZyCl1;
        C2277461DyP value2;
        C2277931DzA formatRoomContext = getFormatRoomContext();
        Long lValueOf = null;
        if (formatRoomContext != null && (interfaceC1162704ZyPl1 = formatRoomContext.pl1()) != null && (value = interfaceC1162704ZyPl1.getValue()) != null && (sliceItemInfo = value.getSliceItemInfo()) != null && (logServiceLogic = getLogServiceLogic()) != null) {
            HashMap map = new HashMap();
            if (!sliceItemInfo.isScheduled()) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            map.put("is_scheduled", str);
            map.put("is_start", "0");
            C2277931DzA formatRoomContext2 = getFormatRoomContext();
            if (formatRoomContext2 != null && (interfaceC1162704ZyCl1 = formatRoomContext2.Cl1()) != null && (value2 = interfaceC1162704ZyCl1.getValue()) != null) {
                lValueOf = Long.valueOf(value2.LIZIZ());
            }
            map.put("commodity_id", String.valueOf(lValueOf));
            logServiceLogic.LJIIZILJ("avatar_live_slice_show", map);
        }
    }

    public final void mobScanFirstFrame() {
        String str;
        FormatLiveLogServiceLogic logServiceLogic;
        InterfaceC1702306eo<C2277911Dz8> interfaceC1702306eoLl1;
        C2277911Dz8 value;
        InterfaceC1702306eo<C2277911Dz8> interfaceC1702306eoLl12;
        C2277911Dz8 value2;
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext != null && (interfaceC1702306eoLl12 = formatRoomContext.Ll1()) != null && (value2 = interfaceC1702306eoLl12.getValue()) != null) {
            str = value2.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "scan") && (logServiceLogic = getLogServiceLogic()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C2277931DzA formatRoomContext2 = getFormatRoomContext();
            long jCurrentTimeMillis = 0;
            if (formatRoomContext2 != null && (interfaceC1702306eoLl1 = formatRoomContext2.Ll1()) != null && (value = interfaceC1702306eoLl1.getValue()) != null) {
                long j = value.LIZLLL;
                if (j > 0) {
                    jCurrentTimeMillis = System.currentTimeMillis() - j;
                }
            }
            linkedHashMap.put("video_render_duration", String.valueOf(jCurrentTimeMillis));
            logServiceLogic.LJIJ("format_live_tech_enter_room_first_frame", linkedHashMap);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        InterfaceC1664750tJW configSetter;
        EventBusWrapper.unregister(this);
        InterfaceC1662260tFV interfaceC1662260tFV = this.videoPlayer;
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.LJIIIZ(null);
        }
        InterfaceC1662260tFV interfaceC1662260tFV2 = this.videoPlayer;
        if (interfaceC1662260tFV2 != null && (configSetter = interfaceC1662260tFV2.getConfigSetter()) != null) {
            configSetter.setVolume(1.0f, 1.0f);
        }
        if (this.isEnterWithPlayer) {
            C1681040tjn c1681040tjn = FormatLiveVideoLogic.Companion;
            InterfaceC1662260tFV interfaceC1662260tFV3 = this.videoPlayer;
            c1681040tjn.getClass();
            FormatLiveVideoLogic.innerPlayer = interfaceC1662260tFV3;
            if (interfaceC1662260tFV3 != null) {
                interfaceC1662260tFV3.pause();
            }
        } else {
            FormatLiveVideoLogic.Companion.getClass();
            FormatLiveVideoLogic.innerPlayer = null;
            String str = this.playerKey;
            if (str == null) {
                str = "";
            }
            C1681040tjn.LIZJ(str);
        }
        this.videoPlayer = null;
        InterfaceC1322440kPP switchStrategy = getSwitchStrategy();
        if (switchStrategy != null) {
            switchStrategy.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        FormatLiveErrorStatus value;
        InterfaceC1343810kxs playState;
        InterfaceC1162204Zt<FormatLiveErrorStatus> interfaceC1162204ZtIl1;
        this.isResume = true;
        if (this.isSwitched) {
            return;
        }
        C2277931DzA formatRoomContext = getFormatRoomContext();
        Integer numValueOf = null;
        if (formatRoomContext != null && (interfaceC1162204ZtIl1 = formatRoomContext.il1()) != null) {
            value = interfaceC1162204ZtIl1.getValue();
        } else {
            value = null;
        }
        if (value == FormatLiveErrorStatus.NORMAL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onResume: videoPlayer ");
            InterfaceC1662260tFV interfaceC1662260tFV = this.videoPlayer;
            if (interfaceC1662260tFV != null && (playState = interfaceC1662260tFV.getPlayState()) != null) {
                numValueOf = Integer.valueOf(playState.getState());
            }
            sb.append(numValueOf);
            ALogger.i("FormatLiveVideoUI", StringBuilderCache.release(sb));
            InterfaceC1662260tFV interfaceC1662260tFV2 = this.videoPlayer;
            if (interfaceC1662260tFV2 != null) {
                interfaceC1662260tFV2.resume();
            }
            IFormatLiveSubtitleApi formatLiveSubtitleApi = getFormatLiveSubtitleApi();
            if (formatLiveSubtitleApi != null) {
                formatLiveSubtitleApi.resume();
            }
        }
    }

    public final void init() {
        String value;
        boolean z;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        InterfaceC1702306eo<String> interfaceC1702306eoQl1;
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext == null || (interfaceC1702306eoQl1 = formatRoomContext.ql1()) == null || (value = interfaceC1702306eoQl1.getValue()) == null) {
            value = "";
        }
        if (value.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.isEnterWithPlayer = z;
        C2277931DzA formatRoomContext2 = getFormatRoomContext();
        if (formatRoomContext2 != null && (interfaceC1162204ZtQl1 = formatRoomContext2.Ql1()) != null) {
            interfaceC1162204ZtQl1.setValue(Boolean.valueOf(this.isEnterWithPlayer));
        }
        if (this.isEnterWithPlayer) {
            initPlayer(false);
        } else {
            FormatLiveVideoLogic.Companion.getClass();
            HashMap<String, InterfaceC1662260tFV> map = FormatLiveVideoLogic.playerPool;
            final AFLambdaS441S0000000_28 aFLambdaS441S0000000_28 = AFLambdaS441S0000000_28.get$arr$(0);
            map.forEach(new BiConsumer(aFLambdaS441S0000000_28) { // from class: X.1E0Q
                public final /* synthetic */ Function2 LIZ;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS441S0000000_28, "function");
                    this.LIZ = aFLambdaS441S0000000_28;
                }

                @Override // java.util.function.BiConsumer
                public final /* synthetic */ void accept(Object obj, Object obj2) {
                    this.LIZ.invoke(obj, obj2);
                }
            });
        }
        HashMap<Integer, InterfaceC1322440kPP> map2 = this.switchStrategys;
        map2.put(Integer.valueOf(FormatLivePlayType.V1.getType()), new FormatV1SwitchStreamStrategy(getLiveServiceLogic()));
        map2.put(Integer.valueOf(FormatLivePlayType.V2.getType()), new FormatV2SwitchStreamStrategy(getLiveServiceLogic()));
    }

    public final void setPlayerKey(String str) {
        this.playerKey = str;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C2277141Dxt event) {
        Intrinsics.checkNotNullParameter(event, "event");
        onFirstStreamRender();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C2277201Dxz event) {
        Intrinsics.checkNotNullParameter(event, "event");
        onPlayInfoUpdated(event.LIZ);
    }

    private final InterfaceC20076613aD getPlayRequest(String str) {
        if (str.length() == 0) {
            return null;
        }
        SimDataBuilder simDataBuilder = new SimDataBuilder();
        simDataBuilder.setSourceID(str);
        C20121713hU c20121713hUCreatePlayItem = simDataBuilder.createPlayItem();
        c20121713hUCreatePlayItem.LIZIZ(str);
        PlayerOptionsBuilder playerOptionsBuilderPlayerOptions = c20121713hUCreatePlayItem.LIZ().playerOptions();
        playerOptionsBuilderPlayerOptions.setMediaType(MediaType.VIDEO);
        playerOptionsBuilderPlayerOptions.setLoop(true);
        return playerOptionsBuilderPlayerOptions.setUpToBuilder().toBuild().buildIPlayRequest();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C960280azH event) {
        InterfaceC1664750tJW configSetter;
        InterfaceC1664750tJW configSetter2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.isSwitched) {
            return;
        }
        if (event.LIZ) {
            ALogger.i("FormatLiveVideoUI", "onFormatLiveExplainSEIEvent start");
            InterfaceC1662260tFV interfaceC1662260tFV = this.videoPlayer;
            if (interfaceC1662260tFV != null && (configSetter2 = interfaceC1662260tFV.getConfigSetter()) != null) {
                configSetter2.setVolume(0.0f, 0.0f);
                return;
            }
            return;
        }
        ALogger.i("FormatLiveVideoUI", "onFormatLiveExplainSEIEvent end");
        InterfaceC1662260tFV interfaceC1662260tFV2 = this.videoPlayer;
        if (interfaceC1662260tFV2 == null || (configSetter = interfaceC1662260tFV2.getConfigSetter()) == null) {
            return;
        }
        configSetter.setVolume(1.0f, 1.0f);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Bundle bundle;
        InterfaceC1702306eo<Bundle> interfaceC1702306eoLl1;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.container = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.jhn);
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext == null || (interfaceC1702306eoLl1 = formatRoomContext.ll1()) == null || (bundle = interfaceC1702306eoLl1.getValue()) == null) {
            bundle = new Bundle();
        }
        initParams(bundle);
        init();
    }

    public final void initParams(Bundle extraParam) {
        int iIntValue;
        int iIntValue2;
        Integer intOrNull;
        Integer intOrNull2;
        C2277931DzA formatRoomContext;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1702306eo<String> interfaceC1702306eoQl1;
        Intrinsics.checkNotNullParameter(extraParam, "extraParam");
        String string = extraParam.getString("player_key");
        if (string == null) {
            string = "";
        }
        this.playerKey = string;
        C2277931DzA formatRoomContext2 = getFormatRoomContext();
        if (formatRoomContext2 != null && (interfaceC1702306eoQl1 = formatRoomContext2.ql1()) != null) {
            interfaceC1702306eoQl1.LIZLLL(string);
        }
        String string2 = extraParam.getString("video_url");
        this.playVideoUrl = string2;
        if (string2 != null && (formatRoomContext = getFormatRoomContext()) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) formatRoomContext.x1.LIZ(formatRoomContext, C2277931DzA.L1[60])) != null) {
            interfaceC1162304Zu.setValue(string2);
        }
        String string3 = extraParam.getString("video_width");
        if (string3 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(string3)) != null) {
            iIntValue = intOrNull2.intValue();
        } else {
            iIntValue = 9;
        }
        this.videoWidth = iIntValue;
        String string4 = extraParam.getString("video_height");
        if (string4 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string4)) != null) {
            iIntValue2 = intOrNull.intValue();
        } else {
            iIntValue2 = 16;
        }
        this.videoHeight = iIntValue2;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C2277441DyN event) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        InterfaceC1662260tFV interfaceC1662260tFVLIZIZ;
        InterfaceC1702306eo<String> interfaceC1702306eoQl1;
        Intrinsics.checkNotNullParameter(event, "event");
        onDestroy();
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext != null && (interfaceC1162204ZtQl1 = formatRoomContext.Ql1()) != null && interfaceC1162204ZtQl1.getValue().booleanValue()) {
            FormatLiveVideoLogic.Companion.getClass();
            String str = FormatLiveVideoLogic.curSelectedPlayKey;
            C2277931DzA formatRoomContext2 = getFormatRoomContext();
            String value = null;
            if (formatRoomContext2 != null && (interfaceC1702306eoQl1 = formatRoomContext2.ql1()) != null) {
                value = interfaceC1702306eoQl1.getValue();
            }
            if (!Intrinsics.areEqual(str, value)) {
                String str2 = FormatLiveVideoLogic.curSelectedPlayKey;
                if (str2.length() > 0 && (interfaceC1662260tFVLIZIZ = C1681040tjn.LIZIZ(str2)) != null) {
                    interfaceC1662260tFVLIZIZ.resume();
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveVideoUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.liveServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatLiveServiceLogic.class, null);
        this.formatRoomContext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 61));
        this.logServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveLogServiceLogic.class, null);
        this.errorLogic$delegate = getInjectionAware().LJI(this, FormatLiveErrorLogic.class, null);
        this.messageServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveMessageServiceLogic.class, null);
        this.formatLiveSubtitleApi$delegate = getInjectionAware().LJI(this, IFormatLiveSubtitleApi.class, null);
        this.formatLiveLoadingApi$delegate = getInjectionAware().LJI(this, IFormatLiveLoadingApi.class, null);
        this.videoWidth = 9;
        this.videoHeight = 16;
        this.switchStrategys = new HashMap<>();
        this.volumeChangeListener = new AUListenerS231S0100000_49(this, 3);
    }

    private final void initPlayer(boolean z) {
        boolean zBooleanValue;
        String str;
        Context context;
        InterfaceC1662260tFV interfaceC1662260tFV;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) formatRoomContext.v1.LIZ(formatRoomContext, C2277931DzA.L1[59])) != null) {
            zBooleanValue = ((Boolean) interfaceC1162304Zu2.getValue()).booleanValue();
        } else {
            zBooleanValue = false;
        }
        C2277931DzA formatRoomContext2 = getFormatRoomContext();
        String str2 = "";
        if (formatRoomContext2 == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) formatRoomContext2.x1.LIZ(formatRoomContext2, C2277931DzA.L1[60])) == null || (str = (String) interfaceC1162304Zu.getValue()) == null) {
            str = "";
        }
        C1681040tjn c1681040tjn = FormatLiveVideoLogic.Companion;
        FrameLayout frameLayout = this.container;
        if (frameLayout != null) {
            context = frameLayout.getContext();
        } else {
            context = null;
        }
        FrameLayout frameLayout2 = this.container;
        int i = this.videoWidth;
        int i2 = this.videoHeight;
        c1681040tjn.getClass();
        this.videoContainer = C1681040tjn.LIZ(context, frameLayout2, i, i2, 0);
        String str3 = this.playerKey;
        if (str3 != null) {
            str2 = str3;
        }
        InterfaceC1662260tFV interfaceC1662260tFVLIZIZ = C1681040tjn.LIZIZ(str2);
        this.videoPlayer = interfaceC1662260tFVLIZIZ;
        if (interfaceC1662260tFVLIZIZ != null) {
            interfaceC1662260tFVLIZIZ.LJ(this);
        }
        if ((zBooleanValue || z) && (interfaceC1662260tFV = this.videoPlayer) != null) {
            interfaceC1662260tFV.LIZ(getPlayRequest(str));
        }
        InterfaceC1662260tFV interfaceC1662260tFV2 = this.videoPlayer;
        if (interfaceC1662260tFV2 != null) {
            interfaceC1662260tFV2.LJIIIZ(new IPlayListener() { // from class: X.0kPN
                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onBufferedPercent(String str4, long j, int i3) {
                    IPlayListener.CC.$default$onBufferedPercent(this, str4, j, i3);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onBufferedTimeMs(String str4, long j) {
                    IPlayListener.CC.$default$onBufferedTimeMs(this, str4, j);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onBuffering(String str4, boolean z2) {
                    IPlayListener.CC.$default$onBuffering(this, str4, z2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onBuffering(boolean z2) {
                    IPlayListener.CC.$default$onBuffering(this, z2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onCompleteLoaded(String str4, boolean z2) {
                    IPlayListener.CC.$default$onCompleteLoaded(this, str4, z2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onDecoderBuffering(String str4, boolean z2) {
                    IPlayListener.CC.$default$onDecoderBuffering(this, str4, z2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onDecoderBuffering(boolean z2) {
                    IPlayListener.CC.$default$onDecoderBuffering(this, z2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPausePlay(String str4) {
                    IPlayListener.CC.$default$onPausePlay(this, str4);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayCompleted(String str4, int i3) {
                    IPlayListener.CC.$default$onPlayCompleted(this, str4, i3);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayCompletedFirstTime(String str4) {
                    IPlayListener.CC.$default$onPlayCompletedFirstTime(this, str4);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                    IPlayListener.CC.$default$onPlayFailed(this, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayFailed(String str4, MediaError mediaError) {
                    IPlayListener.CC.$default$onPlayFailed(this, str4, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayPause(String str4) {
                    IPlayListener.CC.$default$onPlayPause(this, str4);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayPrepare(String str4) {
                    IPlayListener.CC.$default$onPlayPrepare(this, str4);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayProgressChange(float f) {
                    IPlayListener.CC.$default$onPlayProgressChange(this, f);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayProgressChange(String str4, long j, long j2) {
                    IPlayListener.CC.$default$onPlayProgressChange(this, str4, j, j2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayRelease(String str4) {
                    IPlayListener.CC.$default$onPlayRelease(this, str4);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayStop(String str4) {
                    IPlayListener.CC.$default$onPlayStop(this, str4);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlayStop(String str4, JSONObject jSONObject) {
                    IPlayListener.CC.$default$onPlayStop(this, str4, jSONObject);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str4, int i3, JSONObject jSONObject) {
                    IPlayListener.CC.$default$onPlayerInternalEvent(this, str4, i3, jSONObject);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlaying(String str4) {
                    IPlayListener.CC.$default$onPlaying(this, str4);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
                public final /* synthetic */ void onPreRenderReady(String str4) {
                    OnPreRenderListener.CC.$default$onPreRenderReady(this, str4);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPreparePlay(String str4) {
                    IPlayListener.CC.$default$onPreparePlay(this, str4);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                    IPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onRenderFirstFrameFromResume(String str4) {
                    IPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str4);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                    IPlayListener.CC.$default$onRenderReady(this, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onResumePlay(String str4) {
                    IPlayListener.CC.$default$onResumePlay(this, str4);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                    IPlayListener.CC.$default$onRetryOnError(this, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onRetryOnError(String str4, MediaError mediaError) {
                    IPlayListener.CC.$default$onRetryOnError(this, str4, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onSeekEnd(String str4, boolean z2) {
                    IPlayListener.CC.$default$onSeekEnd(this, str4, z2);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onSeekStart(String str4, int i3, float f) {
                    IPlayListener.CC.$default$onSeekStart(this, str4, i3, f);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onVideoBitrateChanged(String str4, IResolution iResolution, int i3) {
                    IPlayListener.CC.$default$onVideoBitrateChanged(this, str4, iResolution, i3);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onVideoSizeChanged(String str4, int i3, int i4) {
                    IPlayListener.CC.$default$onVideoSizeChanged(this, str4, i3, i4);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final void onPlayCompleted(String str4) {
                    IPlayListener.CC.$default$onPlayCompleted(this, str4);
                    InterfaceC1322440kPP switchStrategy = this.a.getSwitchStrategy();
                    if (switchStrategy != null) {
                        switchStrategy.LIZLLL(this.a.getMessageServiceLogic());
                    }
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final void onRenderFirstFrame(String str4, PlayerFirstFrameEvent playerFirstFrameEvent) {
                    IPlayListener.CC.$default$onRenderFirstFrame(this, str4, playerFirstFrameEvent);
                    this.a.mobScanFirstFrame();
                    FormatLiveErrorLogic errorLogic = this.a.getErrorLogic();
                    if (errorLogic != null) {
                        errorLogic.LJIJ(FormatLiveErrorStatus.NORMAL);
                    }
                }
            });
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C959380axp event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.isSwitched) {
            return;
        }
        if (event.LIZ) {
            ALogger.i("FormatLiveVideoUI", "onFormatLiveExplainSEIEvent start");
            TransmitHandler transmitHandler = FormatUtil.LIZ;
            FormatUtil.LJIJI(1.0f, 0.3f, this.volumeChangeListener);
        } else {
            ALogger.i("FormatLiveVideoUI", "onFormatLiveExplainSEIEvent end");
            TransmitHandler transmitHandler2 = FormatUtil.LIZ;
            FormatUtil.LJIJI(0.3f, 1.0f, this.volumeChangeListener);
        }
    }

    public final void onPlayInfoUpdated(FormatLivePlayInfo info) {
        String value;
        int videoWidth;
        int videoHeight;
        C2277931DzA formatRoomContext;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C2277931DzA formatRoomContext2;
        InterfaceC1702306eo<String> interfaceC1702306eoQl1;
        InterfaceC1702306eo<String> interfaceC1702306eoZl1;
        Intrinsics.checkNotNullParameter(info, "info");
        if (!this.isEnterWithPlayer) {
            FormatUtil.LJIIZILJ("房间信息请求成功，创建外流播放器");
            FormatLivePlayInfo.VideoItem videoItem = info.getVideoItem();
            if (videoItem != null) {
                C1681040tjn c1681040tjn = FormatLiveVideoLogic.Companion;
                C2277931DzA formatRoomContext3 = getFormatRoomContext();
                if (formatRoomContext3 == null || (interfaceC1702306eoZl1 = formatRoomContext3.zl1()) == null || (value = interfaceC1702306eoZl1.getValue()) == null) {
                    value = "";
                }
                c1681040tjn.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(UUID.randomUUID());
                sb.append('-');
                sb.append(value);
                String strRelease = StringBuilderCache.release(sb);
                this.playerKey = strRelease;
                if (strRelease != null && (formatRoomContext2 = getFormatRoomContext()) != null && (interfaceC1702306eoQl1 = formatRoomContext2.ql1()) != null) {
                    interfaceC1702306eoQl1.LIZLLL(strRelease);
                }
                String videoUrl = videoItem.getVideoUrl();
                this.playVideoUrl = videoUrl;
                if (videoUrl != null && (formatRoomContext = getFormatRoomContext()) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) formatRoomContext.x1.LIZ(formatRoomContext, C2277931DzA.L1[60])) != null) {
                    interfaceC1162304Zu.setValue(videoUrl);
                }
                if (videoItem.getVideoWidth() > 0) {
                    videoWidth = videoItem.getVideoWidth();
                } else {
                    videoWidth = 9;
                }
                this.videoWidth = videoWidth;
                if (videoItem.getVideoHeight() > 0) {
                    videoHeight = videoItem.getVideoHeight();
                } else {
                    videoHeight = 16;
                }
                this.videoHeight = videoHeight;
                initPlayer(true);
            }
        }
        InterfaceC1322440kPP switchStrategy = getSwitchStrategy();
        if (switchStrategy != null) {
            switchStrategy.LIZJ(this.videoPlayer, getMessageServiceLogic());
        }
    }

    public final void switchStream(long j) {
        InterfaceC1702306eo<String> interfaceC1702306eoQl1;
        String value;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoRl1;
        InterfaceC1664750tJW configSetter;
        TransmitHandler transmitHandler = FormatUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("准备开始切流, 实际切流时间点为 ");
        sb.append(j);
        FormatUtil.LJIIZILJ(StringBuilderCache.release(sb));
        FrameLayout frameLayout = this.container;
        if (frameLayout != null && ViewExtensionsKt.isVisibile(frameLayout)) {
            onPause();
            InterfaceC1662260tFV interfaceC1662260tFV = this.videoPlayer;
            if (interfaceC1662260tFV != null && (configSetter = interfaceC1662260tFV.getConfigSetter()) != null) {
                configSetter.setVolume(1.0f, 1.0f);
            }
            IFormatLiveSubtitleApi formatLiveSubtitleApi = getFormatLiveSubtitleApi();
            if (formatLiveSubtitleApi != null) {
                formatLiveSubtitleApi.pause();
            }
            IFormatLiveSubtitleApi formatLiveSubtitleApi2 = getFormatLiveSubtitleApi();
            String str = "";
            if (formatLiveSubtitleApi2 != null) {
                formatLiveSubtitleApi2.updateSubtitle("");
            }
            FrameLayout frameLayout2 = this.container;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
            C2277931DzA formatRoomContext = getFormatRoomContext();
            if (formatRoomContext != null && (interfaceC1702306eoRl1 = formatRoomContext.rl1()) != null) {
                interfaceC1702306eoRl1.LIZLLL(Boolean.TRUE);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("switchStream: ");
            sb2.append(j);
            ALogger.i("FormatLiveVideoUI", StringBuilderCache.release(sb2));
            this.isSwitched = true;
            if (!this.isEnterWithPlayer) {
                C1681040tjn c1681040tjn = FormatLiveVideoLogic.Companion;
                C2277931DzA formatRoomContext2 = getFormatRoomContext();
                if (formatRoomContext2 != null && (interfaceC1702306eoQl1 = formatRoomContext2.ql1()) != null && (value = interfaceC1702306eoQl1.getValue()) != null) {
                    str = value;
                }
                c1681040tjn.getClass();
                C1681040tjn.LIZJ(str);
                this.videoPlayer = null;
            }
            EventBusWrapper.post(new FormatLiveEvent$FormatCommonEvent(FormatLiveEvent$FormatCommonEvent.CODE.SWITCH_STREAM));
            InterfaceC1322440kPP switchStrategy = getSwitchStrategy();
            if (switchStrategy != null) {
                switchStrategy.LIZ();
            }
            FormatUtil.LJIILL(getFormatRoomContext(), getLogServiceLogic());
            logSliceShow();
        }
    }
}
