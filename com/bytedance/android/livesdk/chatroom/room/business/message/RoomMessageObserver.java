package com.bytedance.android.livesdk.chatroom.room.business.message;

import X.AbstractC904960ZVj;
import X.AnonymousClass0761;
import X.C06E2;
import X.C0Q4F;
import X.C1141104Rq;
import X.C1407680mct;
import X.C1414490mns;
import X.C1461740o25;
import X.C1593170rS4;
import X.C1602920rhn;
import X.C1602940rhp;
import X.C1611380rvR;
import X.C1756906nc;
import X.C1775806qf;
import X.C1DGN;
import X.C1DH8;
import X.C1DHA;
import X.C1DHL;
import X.C1DLE;
import X.C284470Ayg;
import X.C287390B8c;
import X.C668970Q5s;
import X.C787400Unv;
import X.InterfaceC1611350rvO;
import X.RunnableC1602930rho;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.config.LIVE_MESSAGE_DISPATCH_STOP_WHEN_SCROLL;
import com.bytedance.android.livesdk.config.LIVE_MESSAGE_START_DISPATCH_STAGE;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.monitor.PublicScreenTraceMonitor;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.message.interceptor.CommonFilterInterceptor;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.RoomMessageParams;
import com.bytedance.android.livesdk.vscore_api.IEpisodeInteractiveService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IDispatchController;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2;
import com.ss.ugc.live.sdk.message.interfaces.OnFirstRequestMessageListener;
import com.ss.ugc.live.sdk.message.stream.IStreamMessage;
import com.ss.ugc.live.sdk.msg.replay.IReplayMessageManager;
import com.ss.ugc.live.sdk.msg.replay.ReplayBufferConfig;
import com.ss.ugc.live.sdk.msg.stream.MessageStreamManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class RoomMessageObserver implements IRoomLifecycleObserver, Observer<KVData>, OnFirstRequestMessageListener {
    public final AbstractC904960ZVj a;
    public IMessageManager b;
    public final C287390B8c c;
    public boolean d;
    public final CompositeDisposable e;
    public final Boolean f;
    public final Integer g;
    public final Long h;
    public final Integer i;
    public RunnableC1602930rho j;
    public final Boolean k;
    public final Integer l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f6325m;
    public long n;
    public long o;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "RoomMessageObserver";
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.IEnvData
    public final Map<String, Object> getEnvData() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final boolean isIgnored() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onOrientationChangeV2(int i) {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomBackgroundV2() {
    }

    public final ReplayBufferConfig LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replay buffer size: ");
        sb.append(this.g);
        C1DGN.LIZ(StringBuilderCache.release(sb));
        if (this.g.intValue() > 0) {
            ReplayBufferConfig.Companion companion = ReplayBufferConfig.LIZIZ;
            Integer replayBufferSize = this.g;
            Intrinsics.checkNotNullExpressionValue(replayBufferSize, "replayBufferSize");
            return companion.withSizeLimit(replayBufferSize.intValue());
        }
        ReplayBufferConfig.LIZIZ.getClass();
        return new ReplayBufferConfig(-1);
    }

    public static String LIZ() {
        String string;
        String secUid = C1775806qf.LIZ().getCurrentUser().getSecUid();
        if (secUid != null) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(secUid.getBytes());
                StringBuffer stringBuffer = new StringBuffer();
                for (byte b : bArrDigest) {
                    char[] cArr = C1602940rhp.LIZ;
                    stringBuffer.append(cArr[(b & 240) >> 4]);
                    stringBuffer.append(cArr[b & 15]);
                }
                string = stringBuffer.toString();
            } catch (NoSuchAlgorithmException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv4.uti.MD5Utils", "gmd5str", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            string = null;
        }
        if (string == null) {
            return "";
        }
        return string;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0039, code lost:
    
        if (X.C1869107Dq.LIZ().LIZ != false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF() throws java.lang.NumberFormatException {
        /*
            r8 = this;
            java.lang.Class<com.bytedance.android.live.user.IMiddlewareUserService> r0 = com.bytedance.android.live.user.IMiddlewareUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IMiddlewareUserService r0 = (com.bytedance.android.live.user.IMiddlewareUserService) r0
            r7 = 0
            if (r0 == 0) goto L5c
            com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = r0.user()
            if (r0 == 0) goto L5c
            boolean r3 = r0.isLogin()
        L15:
            X.0ZVj r0 = r8.a
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r0.LJI
            if (r2 == 0) goto L28
            java.lang.String r1 = "data_is_anchor"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r1 = r2.get(r1, r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L28:
            kotlin.Lazy r0 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper.LIZ
            boolean r0 = X.C1591610rPY.LIZ()
            r2 = 1
            if (r0 != 0) goto L46
            if (r3 == 0) goto La1
        L33:
            X.06tT r0 = X.C1869107Dq.LIZ()
            boolean r0 = r0.LIZ
            if (r0 == 0) goto La1
        L3b:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.util.HashMap<java.lang.String, java.lang.String>> r0 = X.InterfaceC1584170rDY.LIZIZ
            java.lang.Object r1 = r0.LIZ()
            java.util.HashMap r1 = (java.util.HashMap) r1
            if (r1 != 0) goto L5e
            return r2
        L46:
            if (r3 == 0) goto La1
            X.0rPa r0 = X.C1591630rPa.LIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L3b
            goto L33
        L5c:
            r3 = 0
            goto L15
        L5e:
            java.lang.String r0 = "watch"
            java.lang.Object r0 = r1.get(r0)
            if (r0 != 0) goto L67
            return r2
        L67:
            java.lang.String r0 = "public_screen_operate_freq"
            java.lang.Object r0 = r1.get(r0)
            if (r0 != 0) goto L70
            return r2
        L70:
            java.lang.String r0 = "timestamp"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto La0
            long r5 = java.lang.Long.parseLong(r0)
            java.lang.String r0 = "md5_uid"
            java.lang.Object r1 = r1.get(r0)
            if (r1 != 0) goto L87
            return r2
        L87:
            java.lang.String r0 = LIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L92
            return r2
        L92:
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r5
            r1 = 86400000(0x5265c00, double:4.2687272E-316)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L9f
            r7 = 1
        L9f:
            return r7
        La0:
            return r2
        La1:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.business.message.RoomMessageObserver.LJFF():boolean");
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPrepareV2() {
        IInteractivityInjectService iInteractivityInjectService;
        C06E2 c06e2LJIIZILJ;
        this.n = System.currentTimeMillis();
        DataCenter dataCenter = this.a.LJI;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_room_text_message_presenter", null);
        }
        DataCenter dataCenter2 = this.a.LJI;
        if (dataCenter2 != null) {
            dataCenter2.observeForever("cmd_widget_loaded", this);
            dataCenter2.observeForever("cmd_text_message_widget_loaded", this);
            dataCenter2.observeForever("cmd_landscape_text_message_widget_loaded", this);
        }
        if (this.k.booleanValue()) {
            AbstractC904960ZVj abstractC904960ZVj = this.a;
            Context context = abstractC904960ZVj.LIZ;
            RoomMessageParams.Builder builder = new RoomMessageParams.Builder();
            builder.setRoomId(abstractC904960ZVj.LJIIL);
            builder.setAnchor(false);
            builder.setWrdsManager(C1461740o25.LJFF(abstractC904960ZVj.LJIIL, C1141104Rq.LIZ(abstractC904960ZVj)));
            builder.setSupportDispatchControl(true);
            this.b = C1407680mct.LIZ(context, builder.build());
            if (this.i.intValue() > 0) {
                IMessageManager iMessageManager = this.b;
                Integer maxBufferSizeWhenDispatchStop = this.i;
                Intrinsics.checkNotNullExpressionValue(maxBufferSizeWhenDispatchStop, "maxBufferSizeWhenDispatchStop");
                int iIntValue = maxBufferSizeWhenDispatchStop.intValue();
                if (iMessageManager != null && (iMessageManager instanceof IDispatchController)) {
                    ((IDispatchController) iMessageManager).setMaxBufferSizeWhenStop(iIntValue);
                }
            }
            IMessageManager iMessageManager2 = this.b;
            if (iMessageManager2 != null) {
                iMessageManager2.addFirstRequestMessageListener(this);
            }
            if (C1141104Rq.LIZ(abstractC904960ZVj).getCameraId().getValue().longValue() > 0 && (c06e2LJIIZILJ = C1756906nc.LJIIZILJ()) != null) {
                c06e2LJIIZILJ.LIZJ();
                AnonymousClass0761.LIZ.LIZ(this.b, abstractC904960ZVj.LJI);
            }
            DataCenter dataCenter3 = abstractC904960ZVj.LJI;
            if (dataCenter3 != null) {
                dataCenter3.lambda$put$1("data_message_manager", this.b);
            }
            IMessageManager iMessageManager3 = this.b;
            if (iMessageManager3 != null) {
                this.c.LIZ(iMessageManager3, this.a);
            }
            IMessageManager iMessageManager4 = this.b;
            if (iMessageManager4 != null && (iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)) != null) {
                iInteractivityInjectService.initKmpRoomMessageCenter(abstractC904960ZVj.LJIIL, iMessageManager4);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create message manager on room prepare, use roomId: ");
            sb.append(this.a.LJIIL);
            C1DGN.LIZ(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("message manager start message before room enter, use roomId: ");
            sb2.append(this.a.LJIIL);
            C1DGN.LIZ(StringBuilderCache.release(sb2));
            this.o = this.a.LJIIL;
            IMessageManager iMessageManager5 = this.b;
            if (iMessageManager5 != null) {
                iMessageManager5.startMessage();
            }
            PublicScreenTraceMonitor.LJIIIZ(System.currentTimeMillis(), "onRoomPrepareV2:startMessage");
            IMessageManager iMessageManager6 = this.b;
            ReplayBufferConfig replayBufferConfig = LIZIZ();
            Intrinsics.checkNotNullParameter(replayBufferConfig, "replayBufferConfig");
            if (iMessageManager6 != null && (iMessageManager6 instanceof IReplayMessageManager)) {
                ((IReplayMessageManager) iMessageManager6).LJ(replayBufferConfig);
            }
            if (this.h.longValue() > 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("replay max duration: ");
                sb3.append(this.h);
                C1DGN.LIZ(StringBuilderCache.release(sb3));
                RunnableC1602930rho runnableC1602930rho = new RunnableC1602930rho(this);
                this.j = runnableC1602930rho;
                Long replayMaxDuration = this.h;
                Intrinsics.checkNotNullExpressionValue(replayMaxDuration, "replayMaxDuration");
                MainThreadPostUtils.LIZJ(runnableC1602930rho, replayMaxDuration.longValue());
            }
        }
    }

    public RoomMessageObserver(AbstractC904960ZVj roomSession) {
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        this.a = roomSession;
        this.c = new C287390B8c();
        this.e = new CompositeDisposable();
        this.f = C787400Unv.LIZ.getValue();
        this.g = new SettingKey<Integer>() { // from class: X.0Unu
        }.getValue();
        this.h = new SettingKey<Long>() { // from class: X.04Vw
        }.getValue();
        this.i = new SettingKey<Integer>() { // from class: X.04Vv
        }.getValue();
        this.k = C1593170rS4.LIZ.getValue();
        this.l = LIVE_MESSAGE_START_DISPATCH_STAGE.INSTANCE.getValue();
        Boolean value = LIVE_MESSAGE_DISPATCH_STOP_WHEN_SCROLL.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.f6325m = value.booleanValue();
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.d = true;
        if (!this.k.booleanValue()) {
            LIZLLL(this, room);
        } else {
            long j = this.o;
            if (j > 0 && j != room.getId()) {
                IMessageManager iMessageManager = this.b;
                if (iMessageManager != null) {
                    iMessageManager.release();
                    C287390B8c c287390B8c = this.c;
                    c287390B8c.getClass();
                    C1DGN.LIZ("room message service clear");
                    iMessageManager.removeMessageListener(c287390B8c);
                }
                this.b = null;
                C1DGN.LIZ("start before enter room id is not equal to preload room id");
                LIZLLL(this, room);
            }
        }
        if (C668970Q5s.LJJJJL().enableInitMessageManagerOpt()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReady messageManager = ");
            sb.append(this.b);
            C0Q4F.LJ("RoomMessageService", StringBuilderCache.release(sb));
            C1141104Rq.LIZ(this.a).LJIIL().LIZLLL(this.b);
        }
    }

    public final void LJ(Room room) {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        HashMap<String, String> map = new HashMap<>();
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            map.put("target_uid", iMiddlewareUserCenterUser.getCurrentUserIdStr());
            map.put("user_open_id", iMiddlewareUserCenterUser.getCurrentUserIdStr());
            String secUid = iMiddlewareUserCenterUser.getCurrentUser().getSecUid();
            if (secUid != null) {
                map.put("sec_target_uid", secUid);
            }
        }
        map.put("packed_level", "2");
        map.put("request_from", "chat_config");
        map.put("current_room_id", String.valueOf(room.getId()));
        RxUtilKt.LIZIZ(C1775806qf.LIZ().queryUserWithParamsMap(map).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 182), 119), new AConsumerS119S0100000_32((Function1) AFLambdaS355S0000000_3.get$arr$(221), 119)), this.e);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            switch (key.hashCode()) {
                case -1836833765:
                    if (key.equals("cmd_widget_loaded")) {
                        C1DGN.LIZ("all widget loaded");
                        IMessageManager iMessageManager = this.b;
                        if (iMessageManager != null && (iMessageManager instanceof IReplayMessageManager)) {
                            ((IReplayMessageManager) iMessageManager).LJIIIIZZ();
                        }
                        MainThreadPostUtils.LIZLLL(this.j);
                        C1611380rvR.LJIIJJI(C1461740o25.LJ(this.a.LJI));
                        PublicScreenTraceMonitor.LJIIIZ(System.currentTimeMillis(), "cmd_widget_loaded:startDispatch");
                        break;
                    }
                    break;
                case -18059649:
                    if (key.equals("cmd_landscape_text_message_widget_loaded")) {
                        C1DGN.LIZ("text message landscape widget loaded");
                        C1611380rvR.LJIIJJI(C1461740o25.LJ(this.a.LJI));
                        PublicScreenTraceMonitor.LJIIIZ(System.currentTimeMillis(), "cmd_landscape_text_message_widget_loaded:startDispatch");
                        break;
                    }
                    break;
                case 238973229:
                    if (key.equals("data_is_scroll")) {
                        Boolean bool = (Boolean) kVData.getData(Boolean.FALSE);
                        if (bool != null && bool.booleanValue()) {
                            C1DGN.LIZ("stop message dispatch due to scroll");
                            IMessageManager iMessageManagerLJ = C1461740o25.LJ(this.a.LJI);
                            if (iMessageManagerLJ != null && (iMessageManagerLJ instanceof IDispatchController)) {
                                Boolean value = C1414490mns.LIZ.getValue();
                                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                ((IDispatchController) iMessageManagerLJ).stopDispatch(value.booleanValue());
                                break;
                            }
                        } else {
                            C1DGN.LIZ("start message dispatch due to scroll end");
                            C1611380rvR.LJIIJJI(C1461740o25.LJ(this.a.LJI));
                            break;
                        }
                    }
                    break;
                case 1267773627:
                    if (key.equals("cmd_text_message_widget_loaded")) {
                        C1DGN.LIZ("text message widget loaded");
                        Integer num = this.l;
                        if (num != null && num.intValue() == 1) {
                            C1611380rvR.LJIIJJI(C1461740o25.LJ(this.a.LJI));
                            PublicScreenTraceMonitor.LJIIIZ(System.currentTimeMillis(), "cmd_text_message_widget_loaded:startDispatch");
                        }
                        if (this.f6325m) {
                            C1DGN.LIZ("start observe data is scroll");
                            DataCenter dataCenter = this.a.LJI;
                            if (dataCenter != null) {
                                dataCenter.observe("data_is_scroll", this);
                                break;
                            }
                        }
                    }
                    break;
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnFirstRequestMessageListener
    public final void onFirstMessage(List<IMessage> list, boolean z) throws JSONException {
        if (this.n <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.n;
        JSONObject jSONObject = new JSONObject();
        Boolean startBeforeEnterRoom = this.k;
        Intrinsics.checkNotNullExpressionValue(startBeforeEnterRoom, "startBeforeEnterRoom");
        jSONObject.put("start_before_enter_room", startBeforeEnterRoom.booleanValue());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("duration", jCurrentTimeMillis);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("room_id", this.a.LJIIL);
        LiveTracingMonitor.LJ("ttlive_first_msg_duration_on_room_prepare", LiveTracingMonitor.EventModule.LIVE_MESSAGE, jSONObject, jSONObject2, jSONObject3);
    }

    public static final void LIZLLL(RoomMessageObserver roomMessageObserver, Room room) {
        IInteractivityInjectService iInteractivityInjectService;
        AbstractC904960ZVj abstractC904960ZVj = roomMessageObserver.a;
        Context context = abstractC904960ZVj.LIZ;
        RoomMessageParams.Builder builder = new RoomMessageParams.Builder();
        builder.setRoomId(room.getId());
        builder.setAnchor(false);
        builder.setMedia(room.isMediaRoom());
        builder.setEpisode(room.isMergeVSRoom());
        builder.setWrdsManager(C1461740o25.LJFF(room.getId(), C1141104Rq.LIZ(abstractC904960ZVj)));
        String ownerUserIdString = room.getOwnerUserIdString();
        builder.LIZIZ = ownerUserIdString;
        UserIdCompat.CC.toAwemeUserId(ownerUserIdString);
        builder.setSupportDispatchControl(true);
        roomMessageObserver.b = C1407680mct.LIZ(context, builder.build());
        if (roomMessageObserver.i.intValue() > 0) {
            IMessageManager iMessageManager = roomMessageObserver.b;
            Integer maxBufferSizeWhenDispatchStop = roomMessageObserver.i;
            Intrinsics.checkNotNullExpressionValue(maxBufferSizeWhenDispatchStop, "maxBufferSizeWhenDispatchStop");
            int iIntValue = maxBufferSizeWhenDispatchStop.intValue();
            if (iMessageManager != null && (iMessageManager instanceof IDispatchController)) {
                ((IDispatchController) iMessageManager).setMaxBufferSizeWhenStop(iIntValue);
            }
        }
        DataCenter dataCenter = abstractC904960ZVj.LJI;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_message_manager", roomMessageObserver.b);
        }
        IMessageManager iMessageManager2 = roomMessageObserver.b;
        if (iMessageManager2 != null) {
            roomMessageObserver.c.LIZ(iMessageManager2, roomMessageObserver.a);
        }
        IMessageManager iMessageManager3 = roomMessageObserver.b;
        if (iMessageManager3 != null && (iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)) != null) {
            iInteractivityInjectService.initKmpRoomMessageCenter(abstractC904960ZVj.LJIIL, iMessageManager3);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create message manager on room preload, use roomId: ");
        sb.append(room.getId());
        C1DGN.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        String str;
        boolean z;
        boolean z2;
        DataCenter dataCenter;
        long j;
        long j2;
        String str2;
        Room room2;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        try {
            AbstractC904960ZVj abstractC904960ZVj = this.a;
            if (room.isMergeVSRoom()) {
                str = "format";
            } else if (((int) room.getLiveRoomMode()) == 4 && !TextUtils.isEmpty(room.livePlatformSource)) {
                str = room.livePlatformSource;
            } else if (room.isMediaRoom()) {
                str = "media";
            } else if (room.hasValidImInfo()) {
                str = room.getRoomIMInfo().roomTag;
            } else {
                str = null;
            }
            if (!this.k.booleanValue()) {
                LIZJ(this, room, abstractC904960ZVj.LIZ, str, C1141104Rq.LIZ(abstractC904960ZVj));
            } else {
                long j3 = this.o;
                if (j3 > 0 && j3 != room.getId()) {
                    IMessageManager iMessageManager = this.b;
                    if (iMessageManager != null) {
                        iMessageManager.release();
                        C287390B8c c287390B8c = this.c;
                        c287390B8c.getClass();
                        C1DGN.LIZ("room message service clear");
                        iMessageManager.removeMessageListener(c287390B8c);
                    }
                    this.b = null;
                    C1DGN.LIZ("start before enter room id is not equal to enter room id");
                    LIZJ(this, room, abstractC904960ZVj.LIZ, str, C1141104Rq.LIZ(abstractC904960ZVj));
                }
            }
            if (LJFF()) {
                LJ(room);
            }
            if (C284470Ayg.LIZIZ() && this.d && (room2 = abstractC904960ZVj.LJJZ) != null && room2.hasValidImInfo()) {
                z = true;
            } else {
                z = false;
            }
            if ((room.hasValidImInfo() || z) && C284470Ayg.LIZJ() && !room.isMergeVSRoom()) {
                z2 = true;
            } else {
                z2 = false;
            }
            IMessageManager iMessageManager2 = this.b;
            if (iMessageManager2 != null) {
                MiddlewareRoomContext middlewareRoomContextLIZ = C1141104Rq.LIZ(abstractC904960ZVj);
                C1611380rvR.LJIILIIL(iMessageManager2, C1461740o25.LJFF(middlewareRoomContextLIZ.getRoom().getValue().getRoomId(), middlewareRoomContextLIZ), abstractC904960ZVj.LJIIL, str, z2);
            }
            ((LinkedHashMap) CommonFilterInterceptor.b).clear();
            DataCenter dataCenter2 = abstractC904960ZVj.LJI;
            if (dataCenter2 != null) {
                dataCenter2.lambda$put$1("data_message_manager", this.b);
            }
            C1141104Rq.LIZ(abstractC904960ZVj).LJIIL().LIZLLL(this.b);
            MessageStreamManager messageStreamManager = new MessageStreamManager(this.b);
            messageStreamManager.i = new InterfaceC1611350rvO() { // from class: X.0rvM
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1611350rvO
                public final void LIZJ(IStreamMessage iStreamMessage) {
                    if (iStreamMessage == 0) {
                        return;
                    }
                    HashMap map = new HashMap();
                    map.put("event_name", "consume");
                    map.put("is_delay", Boolean.valueOf(iStreamMessage.isStreamMessage()));
                    map.put("delay_time", iStreamMessage.getDelayMode());
                    if (iStreamMessage instanceof BaseLiveMessage) {
                        map.put("message_name", ((BaseLiveMessage) iStreamMessage).getMessageType().getWsMethod());
                        map.put("message_id", Long.valueOf(iStreamMessage.getMessageId()));
                    }
                    InterfaceC1162204Zt<IRoom> room3 = C313670CBe.LJ().getRoom();
                    if (room3 != null) {
                        map.put("room_id", Long.valueOf(room3.getValue().getId()));
                    }
                    if (iStreamMessage.isStreamMessage()) {
                        C936910aNa.LJII(C1461700o21.LIZIZ("ttlive_fetch_stream_message"), 1, map);
                    }
                    LiveTraceLogger.inst().LJIIJJI("ttlive_stream_msg", map);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1611350rvO
                public final void LIZ(IStreamMessage iStreamMessage) {
                    HashMap map = new HashMap();
                    map.put("event_name", "ignore");
                    if (iStreamMessage != 0) {
                        map.put("is_delay", Boolean.valueOf(iStreamMessage.isStreamMessage()));
                        map.put("delay_time", iStreamMessage.getDelayMode());
                        if (iStreamMessage instanceof BaseLiveMessage) {
                            BaseLiveMessage baseLiveMessage = (BaseLiveMessage) iStreamMessage;
                            map.put("message_name", baseLiveMessage.getMessageType().getWsMethod());
                            map.put("message_id", Long.valueOf(iStreamMessage.getMessageId()));
                            if (baseLiveMessage.getBaseMessage() != null) {
                                map.put("diff_sei2abs_second", Long.valueOf(baseLiveMessage.getBaseMessage().getDiffSei2absSecond()));
                            }
                        }
                    }
                    InterfaceC1162204Zt<IRoom> room3 = C313670CBe.LJ().getRoom();
                    if (room3 != null) {
                        map.put("room_id", Long.valueOf(room3.getValue().getId()));
                    }
                    if (iStreamMessage != 0 && iStreamMessage.isStreamMessage()) {
                        C936910aNa.LJII(C1461700o21.LIZIZ("ttlive_fetch_stream_message"), 1, map);
                    }
                    LiveTraceLogger.inst().LJIIJJI("ttlive_stream_msg", map);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1611350rvO
                public final void LIZIZ(IStreamMessage iStreamMessage, long j4, long j5) throws JSONException {
                    if (iStreamMessage == 0) {
                        return;
                    }
                    HashMap map = new HashMap();
                    map.put("event_name", "receive");
                    map.put("is_delay", Boolean.valueOf(iStreamMessage.isStreamMessage()));
                    map.put("delay_time", iStreamMessage.getDelayMode());
                    map.put("targetSei", Long.valueOf(iStreamMessage.getTargetSei()));
                    if (iStreamMessage instanceof BaseLiveMessage) {
                        map.put("message_name", ((BaseLiveMessage) iStreamMessage).getMessageType().getWsMethod());
                        map.put("message_id", Long.valueOf(iStreamMessage.getMessageId()));
                    }
                    map.put("dealy", Long.valueOf(j4));
                    map.put("streamSei", Long.valueOf(j5));
                    InterfaceC1162204Zt<IRoom> room3 = C313670CBe.LJ().getRoom();
                    if (room3 != null) {
                        map.put("room_id", Long.valueOf(room3.getValue().getId()));
                    }
                    if (iStreamMessage.isStreamMessage()) {
                        C936910aNa.LJIIIZ(0, C1461700o21.LIZ("ttlive_fetch_stream_message"), j4, map);
                    }
                    LiveTraceLogger.inst().LJIIJJI("ttlive_stream_msg", map);
                }
            };
            C1141104Rq.LIZ(abstractC904960ZVj).Sm1().LIZLLL(messageStreamManager);
            DataCenter dataCenter3 = abstractC904960ZVj.LJI;
            if (dataCenter3 != null) {
                dataCenter3.lambda$put$1("data_stream_message_manager", messageStreamManager);
            }
            if (C1141104Rq.LIZ(abstractC904960ZVj).x0() && (dataCenter = abstractC904960ZVj.LJI) != null) {
                IEpisodeInteractiveService iEpisodeInteractiveService = (IEpisodeInteractiveService) ServiceManager.LJIIJ(IEpisodeInteractiveService.class);
                Context context = abstractC904960ZVj.LIZ;
                long j4 = this.a.LJIIL;
                EpisodeExtraInfo episodeExtraInfo = room.episodeExtra;
                if (episodeExtraInfo != null) {
                    j = episodeExtraInfo.id;
                } else {
                    j = 0;
                }
                if (episodeExtraInfo != null && (str2 = episodeExtraInfo.seasonId) != null) {
                    j2 = Long.parseLong(str2);
                } else {
                    j2 = 0;
                }
                IMessageManager iMessageManagerProvideSeekMessageManager = iEpisodeInteractiveService.provideSeekMessageManager(context, dataCenter, true, j4, j, 2, j2);
                Intrinsics.checkNotNullExpressionValue(iMessageManagerProvideSeekMessageManager, "provideSeekMessageManager(...)");
                C1DGN.LIZ("set seek message manager");
                C1141104Rq.LIZ(abstractC904960ZVj).Jm1().LIZLLL(iMessageManagerProvideSeekMessageManager);
            }
            if (this.f.booleanValue()) {
                IMessageManager iMessageManager3 = this.b;
                ReplayBufferConfig replayBufferConfig = LIZIZ();
                Intrinsics.checkNotNullParameter(replayBufferConfig, "replayBufferConfig");
                if (iMessageManager3 != null && (iMessageManager3 instanceof IReplayMessageManager)) {
                    ((IReplayMessageManager) iMessageManager3).LJ(replayBufferConfig);
                }
                if (this.h.longValue() > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("replay max duration: ");
                    sb.append(this.h);
                    C1DGN.LIZ(StringBuilderCache.release(sb));
                    RunnableC1602930rho runnableC1602930rho = new RunnableC1602930rho(this);
                    this.j = runnableC1602930rho;
                    Long replayMaxDuration = this.h;
                    Intrinsics.checkNotNullExpressionValue(replayMaxDuration, "replayMaxDuration");
                    MainThreadPostUtils.LIZJ(runnableC1602930rho, replayMaxDuration.longValue());
                }
                DataCenter dataCenter4 = abstractC904960ZVj.LJI;
                if (dataCenter4 != null) {
                    dataCenter4.observeForever("cmd_widget_loaded", this);
                }
            }
            if (!DataCenterExtensionsKt.isAnchor(this.a.LJI, false)) {
                HashMap map = new HashMap();
                map.put("exclude_history_msg", ProfileManager.VERSION);
                IMessageManager iMessageManager4 = this.b;
                if (iMessageManager4 != null) {
                    C1611380rvR.LJI(iMessageManager4, map);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.r.bu.mes.roo44", "oroenv2", "java/lang/Throwable", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(th, "on room enter exception");
            ALogger.e("RoomMessageObserver", "on room enter exception", th);
        }
    }

    public static final void LIZJ(RoomMessageObserver roomMessageObserver, Room room, Context context, String str, MiddlewareRoomContext middlewareRoomContext) {
        IMessageManager iMessageManagerLIZ = roomMessageObserver.b;
        if (iMessageManagerLIZ == null) {
            RoomMessageParams.Builder builder = new RoomMessageParams.Builder();
            builder.setRoomId(room.getId());
            builder.setAnchor(false);
            builder.setMedia(room.isMediaRoom());
            builder.setEpisode(room.isMergeVSRoom());
            builder.setRoomTag(str);
            builder.setWrdsManager(C1461740o25.LJFF(room.getId(), middlewareRoomContext));
            String ownerUserIdString = room.getOwnerUserIdString();
            builder.LIZIZ = ownerUserIdString;
            UserIdCompat.CC.toAwemeUserId(ownerUserIdString);
            builder.setSupportDispatchControl(true);
            iMessageManagerLIZ = C1407680mct.LIZ(context, builder.build());
            if (roomMessageObserver.i.intValue() > 0) {
                Integer maxBufferSizeWhenDispatchStop = roomMessageObserver.i;
                Intrinsics.checkNotNullExpressionValue(maxBufferSizeWhenDispatchStop, "maxBufferSizeWhenDispatchStop");
                int iIntValue = maxBufferSizeWhenDispatchStop.intValue();
                if (iMessageManagerLIZ instanceof IDispatchController) {
                    ((IDispatchController) iMessageManagerLIZ).setMaxBufferSizeWhenStop(iIntValue);
                }
            }
            C287390B8c c287390B8c = roomMessageObserver.c;
            Intrinsics.checkNotNull(iMessageManagerLIZ);
            c287390B8c.LIZ(iMessageManagerLIZ, roomMessageObserver.a);
            IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
            if (iInteractivityInjectService != null) {
                iInteractivityInjectService.initKmpRoomMessageCenter(room.getId(), iMessageManagerLIZ);
            }
        }
        roomMessageObserver.b = iMessageManagerLIZ;
        iMessageManagerLIZ.addFirstRequestMessageListener(roomMessageObserver);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create message manager on room enter, use roomId: ");
        sb.append(room.getId());
        C1DGN.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) throws JSONException {
        IMessageManager iMessageManager;
        C1DLE c1dle;
        List<C1602920rhn> info;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        MainThreadPostUtils.LIZLLL(this.j);
        IMessageManager iMessageManager2 = this.b;
        Long lValueOf = null;
        if (iMessageManager2 instanceof IMessageManagerV2) {
            C1DHL messageConfig = ((IMessageManagerV2) iMessageManager2).getMessageConfig();
            if ((messageConfig instanceof C1DLE) && (c1dle = (C1DLE) messageConfig) != null) {
                C1DH8 c1dh8 = c1dle.LJIL;
                if ((c1dh8 instanceof C1DHA) && c1dh8 != null && (info = c1dh8.getInfo()) != null) {
                    for (C1602920rhn c1602920rhn : info) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("name", c1602920rhn.LIZ);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("total_cnt", c1602920rhn.LIZIZ);
                            jSONObject2.put("equal_ratio", c1602920rhn.LIZJ);
                            jSONObject2.put("larger_ratio", c1602920rhn.LIZLLL);
                            jSONObject2.put("smaller_ratio", c1602920rhn.LJ);
                            jSONObject2.put("avg_save_mem", c1602920rhn.LJFF);
                            c1dle.LJIIZILJ.monitor("message_mem_opt_info", jSONObject, jSONObject2, null);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ut.LiveMessageUtils", "reportMemOptInfo", "java/lang/Exception", ProfileManager.VERSION);
                            SafetyGuard.ensureNotReachHere("[LiveMessage] report mem opt info error", null, e);
                        }
                    }
                }
            }
        }
        IMessageManager iMessageManager3 = this.b;
        if (iMessageManager3 != null) {
            iMessageManager3.removeFirstRequestMessageListener(this);
        }
        this.b = null;
        this.d = false;
        DataCenter dataCenter = this.a.LJI;
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            DataCenter dataCenter2 = this.a.LJI;
            if (dataCenter2 != null) {
                dataCenter2.lambda$put$1("data_room_text_message_presenter", null);
            }
            iMessageManager.stopMessage(true);
        }
        this.e.clear();
        DataCenter dataCenter3 = this.a.LJI;
        if (dataCenter3 != null) {
            dataCenter3.removeObserver(this);
        }
        IMessageManager iMessageManager4 = this.b;
        if (iMessageManager4 != null) {
            C287390B8c c287390B8c = this.c;
            c287390B8c.getClass();
            C1DGN.LIZ("room message service clear");
            iMessageManager4.removeMessageListener(c287390B8c);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRoomExit, roomId: ");
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        }
        sb.append(lValueOf);
        C1DGN.LIZ(StringBuilderCache.release(sb));
    }
}
