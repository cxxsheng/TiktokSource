package com.bytedance.android.format.live.rips.servicelogic;

import X.C1E0F;
import X.C2277361DyF;
import X.C2277421DyL;
import X.C2277431DyM;
import X.C2277441DyN;
import X.C2277931DzA;
import X.C2278291Dzk;
import X.C2278301Dzl;
import X.C2278361Dzr;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC1728110uxi;
import X.InterfaceC2278411Dzw;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.digitalman.api.IDigitalManBaseService;
import com.bytedance.android.format.live.FormatLiveEvent$FormatCommonEvent;
import com.bytedance.android.format.live.model.FormatLiveMonitorData;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveEngineServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveRtcServiceLogic;
import com.bytedance.android.format.live.room.task.PingFormatLiveTask;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.jsbridge.methods.draft.SerializeUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class FormatLiveRtcServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final Lazy c;
    public InterfaceC2278411Dzw d;
    public C2278291Dzk e;
    public final ReadOnlyProperty f;
    public final Lazy g;
    public final ReadOnlyProperty h;
    public final ReadOnlyProperty i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<C1E0F> f5365m;
    public final C2278301Dzl n;

    public final C2277931DzA LJIILLIIL() {
        return (C2277931DzA) this.g.getValue();
    }

    public final FormatLiveLogServiceLogic LJIIZILJ() {
        return (FormatLiveLogServiceLogic) this.i.getValue(this, o[2]);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
        LJIJ();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveRtcServiceLogic.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveRtcServiceLogic.class, "formatLiveEngine", "getFormatLiveEngine()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveEngineServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatLiveRtcServiceLogic.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        InterfaceC2278411Dzw interfaceC2278411Dzw;
        super.onDestroy();
        ((FormatLiveEngineServiceLogic) this.h.getValue(this, o[1])).f.LIZ(PingFormatLiveTask.class, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cancel_ping", Boolean.TRUE)));
        this.f5365m.clear();
        if (!this.l && (interfaceC2278411Dzw = this.d) != null) {
            interfaceC2278411Dzw.LIZIZ();
        }
        C2278291Dzk c2278291Dzk = this.e;
        if (c2278291Dzk != null) {
            c2278291Dzk.LIZJ = null;
            c2278291Dzk.LIZ = null;
        }
        EventBusWrapper.unregister(this);
        FormatLiveLogServiceLogic formatLiveLogServiceLogicLJIIZILJ = LJIIZILJ();
        if (formatLiveLogServiceLogicLJIIZILJ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(MiPushCommandMessage.KEY_REASON, "exit");
            formatLiveLogServiceLogicLJIIZILJ.LJIJ("format_live_tech_rtc_destroy", linkedHashMap);
        }
    }

    public final void LJIJ() {
        boolean z;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        FormatLiveRoom value;
        FormatLiveRoom.RtcInfo rtcInfo;
        C2278291Dzk c2278291Dzk;
        long avatarUid;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl12;
        FormatLiveRoom value2;
        FormatLiveRoom.AvatarInfo avatarInfo;
        InterfaceC1162204Zt<String> interfaceC1162204ZtEl1;
        InterfaceC1702306eo<Long> interfaceC1702306eoKl1;
        C2277931DzA c2277931DzALJIILLIIL = LJIILLIIL();
        if (c2277931DzALJIILLIIL != null && C2277361DyF.LIZ(c2277931DzALJIILLIIL)) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC2278411Dzw interfaceC2278411DzwInitDigitalManRtcService = null;
        value = null;
        String value3 = null;
        if (z) {
            this.l = true;
            C2277931DzA c2277931DzALJIILLIIL2 = LJIILLIIL();
            if (c2277931DzALJIILLIIL2 != null && (interfaceC1702306eoKl1 = c2277931DzALJIILLIIL2.kl1()) != null) {
                interfaceC1702306eoKl1.LIZLLL(Long.valueOf(System.currentTimeMillis()));
            }
            C2277931DzA c2277931DzALJIILLIIL3 = LJIILLIIL();
            if (c2277931DzALJIILLIIL3 != null && (interfaceC1162204ZtEl1 = c2277931DzALJIILLIIL3.el1()) != null) {
                value3 = interfaceC1162204ZtEl1.getValue();
            }
            interfaceC2278411DzwInitDigitalManRtcService = C2278361Dzr.LJII(value3);
        } else {
            IDigitalManBaseService iDigitalManBaseService = (IDigitalManBaseService) this.c.getValue();
            if (iDigitalManBaseService != null) {
                interfaceC2278411DzwInitDigitalManRtcService = iDigitalManBaseService.initDigitalManRtcService();
            }
        }
        this.d = interfaceC2278411DzwInitDigitalManRtcService;
        if (interfaceC2278411DzwInitDigitalManRtcService != null) {
            interfaceC2278411DzwInitDigitalManRtcService.LJIIL(this.n);
        }
        this.e = new C2278291Dzk();
        C2277931DzA c2277931DzALJIILLIIL4 = LJIILLIIL();
        if (c2277931DzALJIILLIIL4 != null && (interfaceC1162704ZyPl1 = c2277931DzALJIILLIIL4.pl1()) != null && (value = interfaceC1162704ZyPl1.getValue()) != null && (rtcInfo = value.getRtcInfo()) != null && (c2278291Dzk = this.e) != null) {
            C2277931DzA c2277931DzALJIILLIIL5 = LJIILLIIL();
            if (c2277931DzALJIILLIIL5 != null && (interfaceC1162704ZyPl12 = c2277931DzALJIILLIIL5.pl1()) != null && (value2 = interfaceC1162704ZyPl12.getValue()) != null && (avatarInfo = value2.getAvatarInfo()) != null) {
                avatarUid = avatarInfo.getAvatarUid();
            } else {
                avatarUid = 0;
            }
            c2278291Dzk.LIZ = rtcInfo;
            c2278291Dzk.LIZIZ = avatarUid;
        }
        if (this.e != null) {
            Object liveServiceLogic = this.f.getValue(this, o[0]);
            Intrinsics.checkNotNullParameter(liveServiceLogic, "liveServiceLogic");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ThreadMethodProxy.currentThread());
        sb.append(" init rtcService ");
        sb.append(this.d);
        ALogger.i("FormatLiveRtcServiceLogic", StringBuilderCache.release(sb));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C2277441DyN event) {
        Intrinsics.checkNotNullParameter(event, "event");
        onDestroy();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C2277431DyM event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIJI((Context) getInjectionAware().get(Context.class, null), event.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.1Dzl] */
    public FormatLiveRtcServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(29));
        this.f = getInjectionAware().LJIIIZ(this, FormatLiveServiceLogic.class, null);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 57));
        this.h = getInjectionAware().LJIIIZ(this, FormatLiveEngineServiceLogic.class, null);
        this.i = getInjectionAware().LJI(this, FormatLiveLogServiceLogic.class, null);
        this.f5365m = new ArrayList<>();
        this.n = new C1E0F() { // from class: X.1Dzl
            @Override // X.C1E0F, X.C0P98
            public final void LJFF() {
                ALogger.i("FormatLiveRtcServiceLogic", "you join room success");
                FormatUtil.LJIIZILJ("RTC进房成功");
                FormatLiveLogServiceLogic formatLiveLogServiceLogicLJIIZILJ = this.LIZ.LJIIZILJ();
                if (formatLiveLogServiceLogicLJIIZILJ != null) {
                    KProperty<Object>[] kPropertyArr = FormatLiveLogServiceLogic.f;
                    formatLiveLogServiceLogicLJIIZILJ.LJIJ("format_live_tech_rtc_local_join_success", null);
                }
                FormatLiveLogServiceLogic formatLiveLogServiceLogicLJIIZILJ2 = this.LIZ.LJIIZILJ();
                if (formatLiveLogServiceLogicLJIIZILJ2 != null) {
                    formatLiveLogServiceLogicLJIIZILJ2.LJIL(FormatLiveMonitorData.RTC_LOCAL_JOIN_SUCCESS, null, 0, "");
                }
                Iterator<C1E0F> it = this.LIZ.f5365m.iterator();
                while (it.hasNext()) {
                    it.next().LJFF();
                }
            }

            @Override // X.C1E0F, X.C0P98
            public final void LIZLLL(long j) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError code:");
                sb.append(j);
                ALogger.i("FormatLiveRtcServiceLogic", StringBuilderCache.release(sb));
                EventBusWrapper.post(new FormatLiveEvent$FormatCommonEvent(FormatLiveEvent$FormatCommonEvent.CODE.RTC_ERROR));
                FormatLiveLogServiceLogic formatLiveLogServiceLogicLJIIZILJ = this.LIZ.LJIIZILJ();
                if (formatLiveLogServiceLogicLJIIZILJ != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("error_code", String.valueOf(j));
                    linkedHashMap.put(PushMessageHelper.ERROR_MESSAGE, "");
                    formatLiveLogServiceLogicLJIIZILJ.LJIJ("format_live_tech_rtc_error", linkedHashMap);
                }
                FormatLiveLogServiceLogic formatLiveLogServiceLogicLJIIZILJ2 = this.LIZ.LJIIZILJ();
                if (formatLiveLogServiceLogicLJIIZILJ2 != null) {
                    FormatLiveMonitorData formatLiveMonitorData = FormatLiveMonitorData.RTC_ERROR;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("error_code", String.valueOf(j));
                    linkedHashMap2.put(PushMessageHelper.ERROR_MESSAGE, "");
                    formatLiveLogServiceLogicLJIIZILJ2.LJIL(formatLiveMonitorData, linkedHashMap2, 0, "");
                }
                Iterator<C1E0F> it = this.LIZ.f5365m.iterator();
                while (it.hasNext()) {
                    it.next().LIZLLL(j);
                }
            }

            @Override // X.C1E0F, X.C0P98
            public final void LJ(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                FormatUtil.LJIIZILJ("RTC掉线啦");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("you leave room, reason: ");
                sb.append(reason);
                ALogger.i("FormatLiveRtcServiceLogic", StringBuilderCache.release(sb));
                FormatLiveLogServiceLogic formatLiveLogServiceLogicLJIIZILJ = this.LIZ.LJIIZILJ();
                if (formatLiveLogServiceLogicLJIIZILJ != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put(MiPushCommandMessage.KEY_REASON, reason);
                    formatLiveLogServiceLogicLJIIZILJ.LJIJ("format_live_tech_rtc_local_end_success", linkedHashMap);
                }
                Iterator<C1E0F> it = this.LIZ.f5365m.iterator();
                while (it.hasNext()) {
                    it.next().LJ(reason);
                }
            }

            @Override // X.C1E0F, X.C0P98
            public final void onUserJoined(String s) {
                String serverUid;
                String str;
                InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
                FormatLiveRoom value;
                FormatLiveRoom.RtcInfo rtcInfo;
                InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl12;
                FormatLiveRoom value2;
                FormatLiveRoom.RtcInfo rtcInfo2;
                Intrinsics.checkNotNullParameter(s, "s");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(s);
                sb.append(" join room");
                ALogger.i("FormatLiveRtcServiceLogic", StringBuilderCache.release(sb));
                C2277931DzA c2277931DzALJIILLIIL = this.LIZ.LJIILLIIL();
                String videoUid = null;
                if (c2277931DzALJIILLIIL != null && (interfaceC1162704ZyPl12 = c2277931DzALJIILLIIL.pl1()) != null && (value2 = interfaceC1162704ZyPl12.getValue()) != null && (rtcInfo2 = value2.getRtcInfo()) != null) {
                    serverUid = rtcInfo2.getServerUid();
                } else {
                    serverUid = null;
                }
                if (Intrinsics.areEqual(s, serverUid)) {
                    FormatUtil.LJIIZILJ("Room服务已进房");
                    FormatLiveRtcServiceLogic formatLiveRtcServiceLogic = this.LIZ;
                    formatLiveRtcServiceLogic.k = false;
                    ((FormatLiveEngineServiceLogic) formatLiveRtcServiceLogic.h.getValue(formatLiveRtcServiceLogic, FormatLiveRtcServiceLogic.o[1])).f.LIZ(PingFormatLiveTask.class, null);
                    EventBusWrapper.post(new FormatLiveEvent$FormatCommonEvent(FormatLiveEvent$FormatCommonEvent.CODE.RTC_SERVERJOIN));
                    str = "server";
                } else {
                    str = "";
                }
                C2277931DzA c2277931DzALJIILLIIL2 = this.LIZ.LJIILLIIL();
                if (c2277931DzALJIILLIIL2 != null && (interfaceC1162704ZyPl1 = c2277931DzALJIILLIIL2.pl1()) != null && (value = interfaceC1162704ZyPl1.getValue()) != null && (rtcInfo = value.getRtcInfo()) != null) {
                    videoUid = rtcInfo.getVideoUid();
                }
                if (Intrinsics.areEqual(s, videoUid)) {
                    this.LIZ.j = false;
                    FormatUtil.LJIIZILJ("数字人已进房");
                    str = UGCMonitor.TYPE_VIDEO;
                }
                FormatLiveLogServiceLogic formatLiveLogServiceLogicLJIIZILJ = this.LIZ.LJIIZILJ();
                if (formatLiveLogServiceLogicLJIIZILJ != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("role", str);
                    formatLiveLogServiceLogicLJIIZILJ.LJIJ("format_live_tech_rtc_remote_join", linkedHashMap);
                }
                FormatLiveLogServiceLogic formatLiveLogServiceLogicLJIIZILJ2 = this.LIZ.LJIIZILJ();
                if (formatLiveLogServiceLogicLJIIZILJ2 != null) {
                    FormatLiveMonitorData formatLiveMonitorData = FormatLiveMonitorData.RTC_REMOTE_JOIN_SUCCESS;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("role", str);
                    formatLiveLogServiceLogicLJIIZILJ2.LJIL(formatLiveMonitorData, linkedHashMap2, 0, "");
                }
                Iterator<C1E0F> it = this.LIZ.f5365m.iterator();
                while (it.hasNext()) {
                    it.next().onUserJoined(s);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:39:0x00d3  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00d7  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x0135  */
            @Override // X.C1E0F, X.C0P98
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(java.lang.String r9) {
                /*
                    Method dump skipped, instructions count: 323
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2278301Dzl.LIZIZ(java.lang.String):void");
            }

            @Override // X.C1E0F, X.C0P98
            public final void LJII(long j, Exception exc) {
                FormatUtil.LJIIZILJ("RTC进房失败");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("you join room fail, reason: ");
                sb.append(exc.getMessage());
                sb.append(" (");
                sb.append(j);
                sb.append(')');
                ALogger.i("FormatLiveRtcServiceLogic", StringBuilderCache.release(sb));
                EventBusWrapper.post(new FormatLiveEvent$FormatCommonEvent(FormatLiveEvent$FormatCommonEvent.CODE.JOIN_RTC_FAIL));
                FormatLiveLogServiceLogic formatLiveLogServiceLogicLJIIZILJ = this.LIZ.LJIIZILJ();
                if (formatLiveLogServiceLogicLJIIZILJ != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("error_code", String.valueOf(j));
                    String message = exc.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    linkedHashMap.put(PushMessageHelper.ERROR_MESSAGE, message);
                    formatLiveLogServiceLogicLJIIZILJ.LJIJ("format_live_tech_rtc_local_join_fail", linkedHashMap);
                }
                Iterator<C1E0F> it = this.LIZ.f5365m.iterator();
                while (it.hasNext()) {
                    it.next().LJII(j, exc);
                }
            }
        };
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C2277421DyL event) throws JSONException {
        long avatarUid;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        FormatLiveRoom value;
        FormatLiveRoom.AvatarInfo avatarInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        C2278291Dzk c2278291Dzk = this.e;
        if (c2278291Dzk != null) {
            FormatLiveRoom.RtcInfo rtcInfo = event.LIZ.getRtcInfo();
            C2277931DzA c2277931DzALJIILLIIL = LJIILLIIL();
            if (c2277931DzALJIILLIIL != null && (interfaceC1162704ZyPl1 = c2277931DzALJIILLIIL.pl1()) != null && (value = interfaceC1162704ZyPl1.getValue()) != null && (avatarInfo = value.getAvatarInfo()) != null) {
                avatarUid = avatarInfo.getAvatarUid();
            } else {
                avatarUid = 0;
            }
            c2278291Dzk.LIZ = rtcInfo;
            c2278291Dzk.LIZIZ = avatarUid;
        }
        if (this.e != null) {
            Object liveServiceLogic = this.f.getValue(this, o[0]);
            Intrinsics.checkNotNullParameter(liveServiceLogic, "liveServiceLogic");
        }
        if (this.l) {
            return;
        }
        LJIJI((Context) getInjectionAware().get(Context.class, null), event.LIZ);
    }

    public final void LJIJI(Context context, FormatLiveRoom formatLiveRoom) throws JSONException {
        long jLongValue;
        String json;
        String appId;
        String clinetUid;
        String videoUid;
        Long longOrNull;
        if (this.d != null) {
            FormatUtil.LJIIZILJ("启动RTC");
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ThreadMethodProxy.currentThread());
            sb.append(" get rtcService null");
            ALogger.i("FormatLiveRtcServiceLogic", StringBuilderCache.release(sb));
            LJIJ();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start rtc engine, ");
        sb2.append(this.d);
        ALogger.i("FormatLiveRtcServiceLogic", StringBuilderCache.release(sb2));
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        if (currentUserIdStr != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(currentUserIdStr)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        FormatLiveRoom.RtcInfo rtcInfo = formatLiveRoom.getRtcInfo();
        if (rtcInfo != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("user_id", jLongValue);
            rtcInfo.setExtraInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        FormatLiveLogServiceLogic formatLiveLogServiceLogicLJIIZILJ = LJIIZILJ();
        String serverUid = null;
        if (formatLiveLogServiceLogicLJIIZILJ != null) {
            formatLiveLogServiceLogicLJIIZILJ.LJIL(FormatLiveMonitorData.RTC_START, null, 0, "");
        }
        InterfaceC2278411Dzw interfaceC2278411Dzw = this.d;
        if (interfaceC2278411Dzw != null) {
            FormatLiveRoom.RtcInfo rtcInfo2 = formatLiveRoom.getRtcInfo();
            if (rtcInfo2 == null || (json = SerializeUtilKt.toJson(rtcInfo2)) == null) {
                json = "";
            }
            FormatLiveRoom.RtcInfo rtcInfo3 = formatLiveRoom.getRtcInfo();
            if (rtcInfo3 != null) {
                appId = rtcInfo3.getAppId();
            } else {
                appId = null;
            }
            FormatLiveRoom.RtcInfo rtcInfo4 = formatLiveRoom.getRtcInfo();
            if (rtcInfo4 != null) {
                clinetUid = rtcInfo4.getClinetUid();
            } else {
                clinetUid = null;
            }
            FormatLiveRoom.RtcInfo rtcInfo5 = formatLiveRoom.getRtcInfo();
            if (rtcInfo5 != null) {
                videoUid = rtcInfo5.getVideoUid();
            } else {
                videoUid = null;
            }
            FormatLiveRoom.RtcInfo rtcInfo6 = formatLiveRoom.getRtcInfo();
            if (rtcInfo6 != null) {
                serverUid = rtcInfo6.getServerUid();
            }
            interfaceC2278411Dzw.LIZ(context, json, appId, clinetUid, videoUid, serverUid);
        }
    }
}
