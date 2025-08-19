package com.bytedance.android.format.live.rips.xplay;

import X.C0UUC;
import X.C12DI;
import X.C1E02;
import X.C1E03;
import X.C1E04;
import X.C1E0A;
import X.C1E0F;
import X.C1E0Z;
import X.C2277421DyL;
import X.C2277931DzA;
import X.C2278361Dzr;
import X.C960280azH;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702306eo;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.format.live.model.FormatLiveErrorStatus;
import com.bytedance.android.format.live.rips.api.IFormatLiveXplayApi;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveEngineServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveErrorLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveMessageServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveRtcServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.utils.ConstValue$LeaveReason;
import com.bytedance.android.format.utils.ConstValue$LinkStatus;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.formatimpl.xplay.FormatLiveXplayEngine;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class FormatLiveXplayLogic extends BasicRipsLogic<C0UUC> implements IFormatLiveXplayApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public String cacheKey;
    public C1E04 cloudPlayData;
    public final ReadOnlyProperty errorLogic$delegate;
    public final ReadOnlyProperty formatLiveEngine$delegate;
    public final Lazy formatRoomContext$delegate;
    public boolean hasSendStartMsg;
    public boolean hasStart;
    public boolean isAvatarAlive;
    public boolean isEnterWithCache;
    public boolean isResume;
    public boolean isServerAlive;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public final ReadOnlyProperty logServiceLogic$delegate;
    public final ReadOnlyProperty loggerServiceLogic$delegate;
    public final ReadOnlyProperty messageLogic$delegate;
    public boolean needPauseWhenPlay;
    public FormatLiveRoom roomInfo;
    public C1E0F rtcListener;
    public final ReadOnlyProperty rtcServiceLogic$delegate;
    public final Lazy xPlayService$delegate;
    public C1E02 xplayEngine;
    public C12DI xplayListener;

    public final C1E02 getXplayEngine() {
        return this.xplayEngine;
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveXplayApi
    public void mute() {
        onPause();
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveXplayApi
    public void unMute() {
        onResume();
    }

    private final C1E0F getRtcListener() {
        return new C1E0F() { // from class: X.1Dzt
            @Override // X.C1E0F, X.C0P98
            public final void LIZLLL(long j) {
            }

            @Override // X.C1E0F, X.C0P98
            public final void LJFF() {
            }

            @Override // X.C1E0F, X.C0P98
            public final void LIZIZ(String str) {
                String videoUid;
                FormatLiveRoom.RtcInfo rtcInfo;
                FormatLiveEngineServiceLogic formatLiveEngine;
                FormatLiveRoom.RtcInfo rtcInfo2;
                FormatLiveRoom formatLiveRoom = this.LIZ.roomInfo;
                String serverUid = null;
                if (formatLiveRoom != null && (rtcInfo2 = formatLiveRoom.getRtcInfo()) != null) {
                    videoUid = rtcInfo2.getVideoUid();
                } else {
                    videoUid = null;
                }
                if (Intrinsics.areEqual(str, videoUid)) {
                    C2277931DzA formatRoomContext = this.LIZ.getFormatRoomContext();
                    if (formatRoomContext != null && C2277361DyF.LIZLLL(formatRoomContext) && (formatLiveEngine = this.LIZ.getFormatLiveEngine()) != null) {
                        formatLiveEngine.LJIJJLI(ConstValue$LeaveReason.XPLAY_ERROR);
                    }
                    this.LIZ.isAvatarAlive = false;
                }
                FormatLiveRoom formatLiveRoom2 = this.LIZ.roomInfo;
                if (formatLiveRoom2 != null && (rtcInfo = formatLiveRoom2.getRtcInfo()) != null) {
                    serverUid = rtcInfo.getServerUid();
                }
                if (Intrinsics.areEqual(str, serverUid)) {
                    this.LIZ.isServerAlive = false;
                }
            }

            @Override // X.C1E0F, X.C0P98
            public final void onUserJoined(String s) {
                String videoUid;
                FormatLiveRoom.RtcInfo rtcInfo;
                FormatLiveRoom.RtcInfo rtcInfo2;
                Intrinsics.checkNotNullParameter(s, "s");
                FormatLiveRoom formatLiveRoom = this.LIZ.roomInfo;
                String serverUid = null;
                if (formatLiveRoom != null && (rtcInfo2 = formatLiveRoom.getRtcInfo()) != null) {
                    videoUid = rtcInfo2.getVideoUid();
                } else {
                    videoUid = null;
                }
                if (Intrinsics.areEqual(s, videoUid)) {
                    this.LIZ.isAvatarAlive = true;
                }
                FormatLiveRoom formatLiveRoom2 = this.LIZ.roomInfo;
                if (formatLiveRoom2 != null && (rtcInfo = formatLiveRoom2.getRtcInfo()) != null) {
                    serverUid = rtcInfo.getServerUid();
                }
                if (Intrinsics.areEqual(s, serverUid)) {
                    this.LIZ.isServerAlive = true;
                }
                this.LIZ.triggerStartMessage();
            }
        };
    }

    private final C12DI getXPlayListener() {
        return new C12DI() { // from class: com.bytedance.android.format.live.rips.xplay.FormatLiveXplayLogic.getXPlayListener.1
            @Override // X.C12DI
            public void onPlayEvent(int i, JSONObject jSONObject) {
            }

            @Override // X.C12DI
            public final void LIZIZ() {
                FormatLiveXplayLogic.this.cloudPlayData.LIZ(ConstValue$LinkStatus.LINK_STATUS_INITIALIZING);
            }

            @Override // X.C12DI
            public final void LIZ() {
                FormatLiveXplayLogic.this.cloudPlayData.LIZ(ConstValue$LinkStatus.LINK_STATUS_ERROR);
                FormatLiveEngineServiceLogic formatLiveEngine = FormatLiveXplayLogic.this.getFormatLiveEngine();
                if (formatLiveEngine != null) {
                    formatLiveEngine.LJIJJLI(ConstValue$LeaveReason.XPLAY_ERROR);
                }
            }

            @Override // X.C12DI
            public final void LIZJ() {
                FormatLiveXplayLogic.this.cloudPlayData.getClass();
                FormatLiveXplayLogic.this.cloudPlayData.LIZ(ConstValue$LinkStatus.LINK_STATUS_ERROR);
                FormatLiveEngineServiceLogic formatLiveEngine = FormatLiveXplayLogic.this.getFormatLiveEngine();
                if (formatLiveEngine != null) {
                    formatLiveEngine.LJIJJLI(ConstValue$LeaveReason.XPLAY_ERROR);
                }
            }

            @Override // X.C12DI
            public final void LIZLLL() {
                FormatLiveXplayLogic.this.cloudPlayData.LIZ(ConstValue$LinkStatus.LINK_STATUS_ERROR);
                FormatLiveEngineServiceLogic formatLiveEngine = FormatLiveXplayLogic.this.getFormatLiveEngine();
                if (formatLiveEngine != null) {
                    formatLiveEngine.LJIJJLI(ConstValue$LeaveReason.XPLAY_ERROR);
                }
            }

            @Override // X.C12DI
            public final void onError() {
                FormatLiveXplayLogic.this.cloudPlayData.getClass();
                FormatLiveXplayLogic.this.cloudPlayData.LIZ(ConstValue$LinkStatus.LINK_STATUS_ERROR);
                FormatLiveEngineServiceLogic formatLiveEngine = FormatLiveXplayLogic.this.getFormatLiveEngine();
                if (formatLiveEngine != null) {
                    formatLiveEngine.LJIJJLI(ConstValue$LeaveReason.XPLAY_ERROR);
                }
            }

            @Override // X.C12DI
            public final void onInitSuccess() {
                FormatLiveXplayLogic formatLiveXplayLogic = FormatLiveXplayLogic.this;
                if (!formatLiveXplayLogic.isEnterWithCache) {
                    C1E02 c1e02 = formatLiveXplayLogic.cloudPlayData.LIZIZ;
                    if (c1e02 != null) {
                        c1e02.play();
                    }
                    FormatLiveXplayLogic.this.needPauseWhenPlay = true;
                }
            }

            @Override // X.C12DI
            public final void onPlaySuccess() {
                FormatLiveXplayLogic formatLiveXplayLogic = FormatLiveXplayLogic.this;
                if (formatLiveXplayLogic.needPauseWhenPlay) {
                    formatLiveXplayLogic.needPauseWhenPlay = false;
                    C1E02 c1e02 = formatLiveXplayLogic.cloudPlayData.LIZIZ;
                    if (c1e02 != null) {
                        c1e02.pause();
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:53:0x00fa  */
            @Override // X.C12DI
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onReceiveCustomMsg(java.lang.String r6) {
                /*
                    Method dump skipped, instructions count: 273
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.format.live.rips.xplay.FormatLiveXplayLogic.AnonymousClass1.onReceiveCustomMsg(java.lang.String):void");
            }
        };
    }

    private final FormatLiveLogServiceLogic getLoggerServiceLogic() {
        return (FormatLiveLogServiceLogic) this.loggerServiceLogic$delegate.getValue(this, $$delegatedProperties[6]);
    }

    private final FormatLiveMessageServiceLogic getMessageLogic() {
        return (FormatLiveMessageServiceLogic) this.messageLogic$delegate.getValue(this, $$delegatedProperties[4]);
    }

    private final FormatLiveRtcServiceLogic getRtcServiceLogic() {
        return (FormatLiveRtcServiceLogic) this.rtcServiceLogic$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final C1E0Z getXPlayService() {
        return (C1E0Z) this.xPlayService$delegate.getValue();
    }

    public final FormatLiveErrorLogic getErrorLogic() {
        return (FormatLiveErrorLogic) this.errorLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final FormatLiveEngineServiceLogic getFormatLiveEngine() {
        return (FormatLiveEngineServiceLogic) this.formatLiveEngine$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final C2277931DzA getFormatRoomContext() {
        return (C2277931DzA) this.formatRoomContext$delegate.getValue();
    }

    public final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final FormatLiveLogServiceLogic getLogServiceLogic() {
        return (FormatLiveLogServiceLogic) this.logServiceLogic$delegate.getValue(this, $$delegatedProperties[5]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onPause() {
        if (!this.isResume) {
            return;
        }
        this.isResume = false;
        C1E02 c1e02 = this.xplayEngine;
        if (c1e02 != null) {
            c1e02.pause();
        }
    }

    private final void init() {
        this.isResume = true;
        if (this.isEnterWithCache) {
            initWithCache();
            return;
        }
        FormatLiveErrorLogic errorLogic = getErrorLogic();
        if (errorLogic == null) {
            return;
        }
        errorLogic.LJIJ(FormatLiveErrorStatus.LOADING);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        if (this.isResume) {
            return;
        }
        this.isResume = true;
        C1E02 c1e02 = this.xplayEngine;
        if (c1e02 != null) {
            c1e02.resume();
        }
        triggerStartMessage();
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveXplayApi
    public void handleTalkStart() {
        if (this.isEnterWithCache) {
            return;
        }
        C1E04 c1e04 = this.cloudPlayData;
        if (c1e04.LJIIIIZZ) {
            return;
        }
        c1e04.LJIIIIZZ = true;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.cloudPlayData.LJII;
        FormatLiveLogServiceLogic loggerServiceLogic = getLoggerServiceLogic();
        if (loggerServiceLogic != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("duration", String.valueOf(jCurrentTimeMillis));
            loggerServiceLogic.LJIIZILJ("avatar_live_preview_voice_duration", linkedHashMap);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        Bundle bundle;
        InterfaceC1702306eo<Bundle> interfaceC1702306eoLl1;
        super.onCreate();
        EventBusWrapper.register(this);
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext == null || (interfaceC1702306eoLl1 = formatRoomContext.ll1()) == null || (bundle = interfaceC1702306eoLl1.getValue()) == null) {
            bundle = new Bundle();
        }
        initParams(bundle);
        init();
    }

    public final void triggerStartMessage() {
        if (!this.hasSendStartMsg && this.isResume && this.isAvatarAlive && this.isServerAlive && this.hasStart) {
            this.hasSendStartMsg = true;
            FormatLiveMessageServiceLogic messageLogic = getMessageLogic();
            if (messageLogic != null) {
                messageLogic.LJJI();
            }
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveXplayLogic.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveXplayLogic.class, "errorLogic", "getErrorLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveErrorLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatLiveXplayLogic.class, "formatLiveEngine", "getFormatLiveEngine()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveEngineServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FormatLiveXplayLogic.class, "rtcServiceLogic", "getRtcServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveRtcServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(FormatLiveXplayLogic.class, "messageLogic", "getMessageLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveMessageServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(FormatLiveXplayLogic.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(FormatLiveXplayLogic.class, "loggerServiceLogic", "getLoggerServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl7);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    private final void initWithCache() {
        String value;
        C1E0F c1e0f;
        InterfaceC1162204Zt<String> interfaceC1162204ZtEl1;
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext == null || (interfaceC1162204ZtEl1 = formatRoomContext.el1()) == null || (value = interfaceC1162204ZtEl1.getValue()) == null) {
            value = "";
        }
        this.cacheKey = value;
        C1E0A c1e0aLJIIIZ = C2278361Dzr.LJIIIZ(value);
        if (c1e0aLJIIIZ == null) {
            return;
        }
        this.roomInfo = c1e0aLJIIIZ.LIZJ;
        C1E04 c1e04 = c1e0aLJIIIZ.LJFF;
        this.cloudPlayData = c1e04;
        C1E02 c1e02 = c1e04.LIZIZ;
        this.xplayEngine = c1e02;
        if (c1e02 != null) {
            c1e02.play();
        }
        setState(AFLambdaS408S0000000_49.get$arr$(16));
        FormatLiveErrorLogic errorLogic = getErrorLogic();
        if (errorLogic != null) {
            errorLogic.LJIJ(FormatLiveErrorStatus.NORMAL);
        }
        TransmitHandler transmitHandler = FormatUtil.LIZ;
        FormatUtil.LJIILL(getLiveServiceLogic().c, getLogServiceLogic());
        this.isAvatarAlive = true;
        this.isServerAlive = true;
        this.hasSendStartMsg = true;
        this.hasStart = true;
        this.rtcListener = getRtcListener();
        FormatLiveRtcServiceLogic rtcServiceLogic = getRtcServiceLogic();
        if (rtcServiceLogic != null && (c1e0f = this.rtcListener) != null) {
            rtcServiceLogic.f5365m.add(c1e0f);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        C1E02 c1e02;
        C1E0F c1e0f;
        C1E02 c1e022;
        super.onDestroy();
        EventBusWrapper.unregister(this);
        C12DI c12di = this.xplayListener;
        if (c12di != null && (c1e022 = this.xplayEngine) != null) {
            c1e022.LIZIZ(c12di);
        }
        this.xplayListener = null;
        FormatLiveRtcServiceLogic rtcServiceLogic = getRtcServiceLogic();
        if (rtcServiceLogic != null && (c1e0f = this.rtcListener) != null && rtcServiceLogic.f5365m.contains(c1e0f)) {
            rtcServiceLogic.f5365m.remove(c1e0f);
        }
        this.rtcListener = null;
        if (!this.isEnterWithCache && (c1e02 = this.cloudPlayData.LIZIZ) != null) {
            c1e02.destroy();
        }
        this.xplayEngine = null;
        this.cloudPlayData = new C1E04();
    }

    public final void setXplayEngine(C1E02 c1e02) {
        this.xplayEngine = c1e02;
    }

    private final void initParams(Bundle bundle) {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoPl1;
        C2277931DzA formatRoomContext = getFormatRoomContext();
        boolean z = false;
        if (formatRoomContext != null && (interfaceC1702306eoPl1 = formatRoomContext.Pl1()) != null && interfaceC1702306eoPl1.getValue().booleanValue()) {
            z = true;
        }
        this.isEnterWithCache = z;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C960280azH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            C1E02 c1e02 = this.xplayEngine;
            if (c1e02 != null) {
                c1e02.mute();
                return;
            }
            return;
        }
        C1E02 c1e022 = this.xplayEngine;
        if (c1e022 == null) {
            return;
        }
        c1e022.unMute();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C2277421DyL event) {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoPl1;
        Intrinsics.checkNotNullParameter(event, "event");
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext != null && (interfaceC1702306eoPl1 = formatRoomContext.Pl1()) != null && interfaceC1702306eoPl1.getValue().booleanValue()) {
            return;
        }
        initWithEmpty((Context) getInjectionAware().get(Context.class, null), event.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveXplayLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.liveServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatLiveServiceLogic.class, null);
        this.formatRoomContext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 62));
        this.errorLogic$delegate = getInjectionAware().LJI(this, FormatLiveErrorLogic.class, null);
        this.formatLiveEngine$delegate = getInjectionAware().LJI(this, FormatLiveEngineServiceLogic.class, null);
        this.rtcServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveRtcServiceLogic.class, null);
        this.messageLogic$delegate = getInjectionAware().LJI(this, FormatLiveMessageServiceLogic.class, null);
        this.logServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveLogServiceLogic.class, null);
        this.loggerServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveLogServiceLogic.class, null);
        this.xPlayService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(30));
        this.cloudPlayData = new C1E04();
    }

    private final void initWithEmpty(Context context, FormatLiveRoom formatLiveRoom) {
        FormatLiveXplayEngine formatLiveXplayEngineLIZ;
        C1E0F c1e0f;
        C1E0Z xPlayService = getXPlayService();
        boolean z = true;
        if (xPlayService != null && xPlayService.isExistCloudGameInstance()) {
            FormatLiveEngineServiceLogic formatLiveEngine = getFormatLiveEngine();
            if (formatLiveEngine != null) {
                formatLiveEngine.LJIJJLI(ConstValue$LeaveReason.XPLAY_ERROR);
                return;
            }
            return;
        }
        C1E0Z xPlayService2 = getXPlayService();
        if (xPlayService2 != null) {
            formatLiveXplayEngineLIZ = xPlayService2.LIZ();
        } else {
            formatLiveXplayEngineLIZ = null;
        }
        this.xplayEngine = formatLiveXplayEngineLIZ;
        this.roomInfo = formatLiveRoom;
        C1E04 c1e04 = new C1E04();
        this.cloudPlayData = c1e04;
        C1E02 c1e02 = this.xplayEngine;
        c1e04.LIZIZ = c1e02;
        if (c1e02 != null) {
            FormatLiveRoom.CharacterInfo characterInfo = formatLiveRoom.getCharacterInfo();
            if (characterInfo == null || !characterInfo.getEnableHotLoad()) {
                z = false;
            }
            c1e04.LJIJ = z;
            C12DI xPlayListener = getXPlayListener();
            this.xplayListener = xPlayListener;
            C1E03 c1e03 = C1E03.LIZ;
            C1E04 c1e042 = this.cloudPlayData;
            c1e03.getClass();
            C1E03.LIZLLL(context, c1e02, formatLiveRoom, c1e042, xPlayListener);
        }
        this.rtcListener = getRtcListener();
        FormatLiveRtcServiceLogic rtcServiceLogic = getRtcServiceLogic();
        if (rtcServiceLogic != null && (c1e0f = this.rtcListener) != null) {
            rtcServiceLogic.f5365m.add(c1e0f);
        }
    }
}
