package X;

import O.O;
import Y.AConsumerS0S0200200_22;
import Y.AConsumerS184S0000000_22;
import Y.AConsumerS93S0100000_5;
import Y.AObjectS313S0100000_22;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController;
import com.bytedance.android.livesdk.chatroom.event.ApmTraceEvent;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.chatroom.room.LiveRoomCacheManager;
import com.bytedance.android.livesdk.chatroom.room.RoomEnterInfo;
import com.bytedance.android.livesdk.chatroom.room.api.RoomManagementRetrofitApi;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.android.livesdk.chatroom.room.backend.LiveRoomBackendUtils;
import com.bytedance.android.livesdk.chatroom.room.business.permission.RoomForceLoginHelper;
import com.bytedance.android.livesdk.chatroom.room.core.config.LiveStartRoomOptUtils;
import com.bytedance.android.livesdk.chatroom.room.engine.PreEnterRoomManager;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.chatroom.room.preload.LiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.config.LIVE_BACKEND_COMPATIBLE_OPTIMIZE;
import com.bytedance.android.livesdk.config.LIVE_CHUNK_BACKEND_ENABLE;
import com.bytedance.android.livesdk.config.LIVE_ENTER_LATENCY_IMPROVE_LEVEL;
import com.bytedance.android.livesdk.config.LIVE_ENTER_SPLIT_EXCEPT_EC;
import com.bytedance.android.livesdk.config.LIVE_ROOM_BACKEND;
import com.bytedance.android.livesdk.config.LIVE_START_ROOM_OPT_SWITCH;
import com.bytedance.android.livesdk.config.WeakNetRoomConfig;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.paramtransfer.RoomParamsConsumeStage;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import com.bytedance.android.livesdk.room.utils.RoomEnterInfoExtKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.EnterOptimizeUtil;
import com.bytedance.android.livesdk.utils.GenerateApiMap;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.android.livesdkapi.service.IMiddlewareHostCommerceServiceLive;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.android.livesdkapi.util.RxP4SchedulerHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZyW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921370ZyW implements WeakHandler.IHandler, IEnterRoomController {
    public C919820Zw1 A;
    public EnterRoomExtra B;
    public Disposable C;
    public Disposable D;
    public Disposable E;
    public Disposable F;
    public Disposable G;
    public CompositeDisposable H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public final String f2693J;
    public final WeakHandler a;
    public final IEnterRoomController.EnterListener b;
    public final long c;
    public final String d;
    public final Bundle e;
    public final String f;
    public final String g;
    public final long h;
    public final int i;
    public final String j;
    public final String k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final String f2694m;
    public final String n;
    public final String o;
    public final String p;
    public final long q;
    public final String r;
    public final Room s;

    /* renamed from: t, reason: collision with root package name */
    public final String f2695t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final Queue<AbstractC1602990rhu> x = new LinkedList();
    public boolean y = false;
    public boolean z = false;

    @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController
    public final boolean LIZIZ() {
        return this.w;
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController
    public final Object getResult() {
        return this.A;
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController
    public final Object getRoomExtra() {
        return this.B;
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController
    public final long getRoomId() {
        return this.c;
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController
    public final boolean isEntering() {
        return this.z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController
    public final void finishRoomAbnormal() {
        if (ServiceManager.getService(IRoomModuleService.class) == null) {
            return;
        }
        ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getRoomManager().finishRoomAbnormal(this.a);
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController
    public final void firePendingMsgsAndStopCollecting() {
        IMessageManager iMessageManagerLIZJ = C1461740o25.LIZJ(this.c);
        while (!this.x.isEmpty() && iMessageManagerLIZJ != null) {
            iMessageManagerLIZJ.insertMessage((IMessage) ((LinkedList) this.x).poll());
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController
    public final void stop() {
        this.z = false;
        this.w = false;
        this.y = true;
        this.A = null;
        QmiHandler.removeCallbacksAndMessages2(this.a, null);
        ((LinkedList) this.x).clear();
        Disposable disposable = this.C;
        if (disposable != null) {
            disposable.dispose();
            this.C = null;
        }
        Disposable disposable2 = this.D;
        if (disposable2 != null) {
            disposable2.dispose();
            this.D = null;
        }
        if (this.E != null) {
            ALogger.e("preEnterRoom", "enter info for play mode dispose", new Throwable());
            this.E.dispose();
            this.E = null;
        }
        Disposable disposable3 = this.F;
        if (disposable3 != null) {
            disposable3.dispose();
            this.F = null;
        }
        Disposable disposable4 = this.G;
        if (disposable4 != null) {
            disposable4.dispose();
            this.G = null;
        }
        CompositeDisposable compositeDisposable = this.H;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
            this.H = null;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController
    public final void LIZ() {
        ALogger.i("EnterRoomController", "BackendTask:backend接口请求发出requestRoomBackend");
        if (this.v) {
            LIVE_ROOM_BACKEND live_room_backend = LIVE_ROOM_BACKEND.INSTANCE;
            if (live_room_backend.getValue() != null && live_room_backend.getValue().getEnable() && ServiceManager.getService(IRoomModuleService.class) != null && ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getLiveRoomBackendUtils() != null && LIVE_BACKEND_COMPATIBLE_OPTIMIZE.INSTANCE.getValue().booleanValue()) {
                this.w = true;
                ILiveRoomBackendUtils liveRoomBackendUtils = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getLiveRoomBackendUtils();
                Iterator<IBackendHandler> it = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getBackendHandlers().iterator();
                while (it.hasNext()) {
                    liveRoomBackendUtils.tryToRegisterBackendServiceWithSettings(it.next());
                }
                Bundle bundle = this.e;
                if (bundle != null && bundle.getString("live_chat_mention_msg") != null) {
                    liveRoomBackendUtils.tryToRegisterBackendServiceWithSettings(new IBackendHandler(this.e.getString("live_chat_mention_msg")) { // from class: X.0aC4
                        public final String a;
                        public final String b;

                        @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                        public final /* synthetic */ boolean LIZJ() {
                            return IBackendHandler.CC.$default$isList(this);
                        }

                        @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                        public final boolean LJFF() {
                            return true;
                        }

                        @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                        public final boolean enable() {
                            return true;
                        }

                        @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                        public final /* synthetic */ boolean isPBWithoutBody() {
                            return IBackendHandler.CC.$default$isPBWithoutBody(this);
                        }

                        @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                        public final /* synthetic */ boolean returnOriginalResponse() {
                            return IBackendHandler.CC.$default$returnOriginalResponse(this);
                        }

                        @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                        public final String LIZIZ() {
                            return this.b;
                        }

                        @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                        public final Class<?> LIZLLL() {
                            return C260300A1x.class;
                        }

                        @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                        public final String getPath() {
                            return this.b;
                        }

                        {
                            Intrinsics.checkNotNullParameter(requestParam, "requestParam");
                            this.a = requestParam;
                            this.b = "live_chat_mention_msg";
                        }

                        @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                        public final JSONObject LIZ(Bundle bundle2) throws JSONException {
                            long j;
                            if (bundle2 != null) {
                                j = bundle2.getLong("live_backend_roomid");
                            } else {
                                j = 0;
                            }
                            JSONObject jSONObject = new JSONObject();
                            BaseMonitor.LJIILIIL(jSONObject, "room_id", j);
                            BaseMonitor.LJIIL(jSONObject, "biz_data_type", 2);
                            BaseMonitor.LJIILLIIL(jSONObject, "open", true);
                            BaseMonitor.LJIILJJIL(jSONObject, "live_chat_mention_msg", this.a);
                            return jSONObject;
                        }
                    });
                }
                Iterator<IBackendHandler> it2 = ((InterfaceC921420Zyb) C1486650ogG.LIZJ(InterfaceC921420Zyb.class)).getRoomBackendHandlers().iterator();
                while (it2.hasNext()) {
                    liveRoomBackendUtils.tryToRegisterBackendServiceWithSettings(it2.next());
                }
                liveRoomBackendUtils.tryToRegisterBackendServiceWithSettings(((IDynamicStrategyService) ServiceManager.getService(IDynamicStrategyService.class)).getFeatureBackendHandler());
                if (EnterOptimizeUtil.LIZ(this.e, this.k, this.f) && ServiceManager.getService(IHostLiveLocalLife.class) != null) {
                    Iterator<IBackendHandler> it3 = ((IHostLiveLocalLife) ServiceManager.getService(IHostLiveLocalLife.class)).getRoomBackendHandlers().iterator();
                    while (it3.hasNext()) {
                        liveRoomBackendUtils.tryToRegisterBackendServiceWithSettings(it3.next());
                    }
                }
                InterfaceC921430Zyc interfaceC921430Zyc = (InterfaceC921430Zyc) ServiceManager.getService(InterfaceC921430Zyc.class);
                if (interfaceC921430Zyc != null && !interfaceC921430Zyc.getRoomBackendHandlers().isEmpty()) {
                    Iterator<IBackendHandler> it4 = ((InterfaceC921430Zyc) ServiceManager.getService(InterfaceC921430Zyc.class)).getRoomBackendHandlers().iterator();
                    while (it4.hasNext()) {
                        liveRoomBackendUtils.tryToRegisterBackendServiceWithSettings(it4.next());
                    }
                }
                liveRoomBackendUtils.tryToRegisterBackendServiceWithSettings(((IMiddlewareOpenPlatformAudienceService) ServiceManager.getService(IMiddlewareOpenPlatformAudienceService.class)).getShelfInfoBackendHandler());
                ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getLiveRoomBackendUtils().updateApiStartTimestamp(this.c, System.currentTimeMillis());
                this.e.putLong("live_backend_roomid", this.c);
                if (LIVE_CHUNK_BACKEND_ENABLE.INSTANCE.getValue().booleanValue()) {
                    this.G = C921520Zyl.a.LIZIZ(this.c, this.f, this.k, this.j, LiveRoomBackendUtils.LIZ.createEnterRoomBizParams(this.e), this.e, new C921460Zyf(this));
                } else {
                    this.G = C921520Zyl.a.LIZIZ(this.c, this.f, this.k, this.j, LiveRoomBackendUtils.LIZ.createEnterRoomBizParams(this.e), this.e, new C921390ZyY(this, liveRoomBackendUtils));
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController
    public final void setEnableBackend(boolean z) {
        this.v = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController
    public final void setEnableSplit(boolean z) {
        this.u = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController
    public final void start(boolean z) {
        LIZLLL(z, false);
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController
    public final void enterRoomInfo(long j) {
        if (j == this.c && ServiceManager.getService(IRoomModuleService.class) != null) {
            this.D = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getRoomManager().enterRoomInfo(this.a, j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x01c9  */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleMsg(android.os.Message r14) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C921370ZyW.handleMsg(android.os.Message):void");
    }

    public static String LJ(Object obj, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(obj.getClass().getSimpleName());
        sb.append(": ");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController
    public final void enterRoomInfoForPlayMode(long j, Function1<Object, Unit> function1) {
        if (j == this.c && ServiceManager.getService(IRoomModuleService.class) != null) {
            this.E = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getRoomManager().enterRoomInfo(j, function1);
        }
    }

    public final void LIZLLL(boolean z, boolean z2) {
        String string;
        String string2;
        final long j;
        String str;
        String string3;
        JSONObject jSONObjectOrNull;
        String strOptString;
        Bundle enterLiveExtra;
        C921450Zye c921450Zye;
        C921410Zya c921410ZyaLIZ;
        Map<String, String> mapLIZ;
        Map<String, String> mapLIZJ;
        Map<String, String> mapLIZIZ;
        if (!this.z && ServiceManager.getService(IRoomModuleService.class) != null) {
            LiveStartRoomOptUtils.traceTime("enter room request start ");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("进房接口请求发出EnterRoomRequest，liveReason=");
            sb.append(this.j);
            sb.append(" enterType=");
            sb.append(this.f);
            ALogger.d("BackendTask:", StringBuilderCache.release(sb));
            this.y = false;
            this.z = true;
            this.I = System.currentTimeMillis();
            final C921520Zyl c921520Zyl = C921520Zyl.a;
            final WeakHandler weakHandler = this.a;
            final long j2 = this.c;
            String str2 = this.d;
            String str3 = this.f;
            String str4 = this.g;
            String str5 = this.k;
            final long j3 = this.h;
            int i = this.i;
            String str6 = this.j;
            String str7 = this.l;
            String str8 = this.f2694m;
            String str9 = this.n;
            String str10 = this.r;
            String str11 = this.o;
            String str12 = this.p;
            final long j4 = this.q;
            String str13 = this.f2695t;
            Bundle bundle = this.e;
            c921520Zyl.getClass();
            String strLJFF = C921520Zyl.LJFF("video_point_type");
            if (TextUtils.isEmpty(strLJFF) && TextUtils.equals(C921520Zyl.LJFF("extra_live_notice_video_room_info"), String.valueOf(j2))) {
                strLJFF = "anchor_video_preview";
            }
            Bundle enterLiveExtra2 = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
            Disposable disposableSubscribe = null;
            string = null;
            String string4 = null;
            disposableSubscribe = null;
            if (enterLiveExtra2 != null) {
                string = enterLiveExtra2.getString("popularity_box_id");
            } else {
                string = null;
            }
            if (bundle != null && bundle.getString("live_distribution_scene") != null) {
                string2 = bundle.getString("live_distribution_scene");
            } else {
                string2 = null;
            }
            GenerateApiMap generateApiMap = new GenerateApiMap();
            generateApiMap.putIfNotNull("common_label_list", str4);
            generateApiMap.putIfNotNull("enter_source", str5);
            generateApiMap.putIfNotNull("request_id", str2);
            generateApiMap.putIfNotNull("enter_type", str3);
            generateApiMap.putIfNotNull("scenario", String.valueOf(i));
            generateApiMap.putIfNotNull("live_reason", str6);
            generateApiMap.putIfNotNull("enter_source_extra", strLJFF);
            generateApiMap.putIfNotNull("live_room_mode", str7);
            generateApiMap.putIfNotNull("prefer_tag_id", str8);
            generateApiMap.putIfNotNull("sec_pay_renqibao_user_id", str9);
            generateApiMap.putIfNotNull("link_guest_user_id", str10);
            generateApiMap.putIfNotNull("sec_dou_plus_user_id", str11);
            generateApiMap.putIfNotNull("eco_goods_ids", str12);
            generateApiMap.putIfNotNull("shop_guide_id", str13);
            generateApiMap.putIfNotNull("latency_ab_tag", LIVE_ENTER_LATENCY_IMPROVE_LEVEL.INSTANCE.getValue());
            generateApiMap.putIfNotNull("creative_id", bundle.getString("creative_id"));
            generateApiMap.putIfNotNull("popularity_box_id", string);
            generateApiMap.putIfNotNull("insert_task_id", bundle.getString("insert_task_id"));
            generateApiMap.putIfNotNull("live_reason", bundle.getString("live_reason"));
            generateApiMap.putIfNotNull("live_distribution_scene", string2);
            final HashMap<String, String> map = generateApiMap.getMap();
            if (map != null) {
                if (bundle.getBoolean("from_schema_webcast_room", false)) {
                    map.put("schema_enter", "true");
                    enterLiveExtra = null;
                } else {
                    enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
                    if (enterLiveExtra != null && enterLiveExtra.getBoolean("from_schema_webcast_room", false)) {
                        map.put("schema_enter", "true");
                    }
                }
                bundle.putBoolean("from_schema_webcast_room", false);
                String string5 = bundle.getString("live.intent.extra.BUSINESS_PARAMS", "");
                try {
                    if (!TextUtils.isEmpty(string5) && !map.isEmpty() && (c921450Zye = (C921450Zye) JsonUtil.parse(string5, C921450Zye.class)) != null && c921450Zye.LIZ() != null && (c921410ZyaLIZ = c921450Zye.LIZ()) != null) {
                        if (c921410ZyaLIZ.LIZIZ() != null && (mapLIZIZ = c921410ZyaLIZ.LIZIZ()) != null) {
                            map.putAll(mapLIZIZ);
                        }
                        if (c921410ZyaLIZ.LIZJ() != null && (mapLIZJ = c921410ZyaLIZ.LIZJ()) != null) {
                            map.putAll(mapLIZJ);
                        }
                        if (c921410ZyaLIZ.LIZ() != null && (mapLIZ = c921410ZyaLIZ.LIZ()) != null) {
                            map.putAll(mapLIZ);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bl.roo52", "pufscfla", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("RoomManager", e);
                }
                if (enterLiveExtra != null) {
                    enterLiveExtra.putBoolean("from_schema_webcast_room", false);
                }
            }
            if (ServiceManager.getService(IRoomModuleService.class) != null && ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getRoomParamsConsumeManager() != null) {
                ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getRoomParamsConsumeManager().notifyConsumeParams(bundle, RoomParamsConsumeStage.SEND_ENTER_REQUEST, map);
            }
            if (C1423605ax.LIZIZ().isLogin()) {
                j = 1;
            } else {
                j = 0;
            }
            if (RoomForceLoginHelper.LIZ.enableForceLogin()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            this.C = C921520Zyl.LIZJ(j2, j, j3, j4, map, str).compose(C281340Atd.LIZ(str5.startsWith("homepage_hot"))).subscribe(new Consumer() { // from class: X.0Zyg
                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    C921520Zyl c921520Zyl2 = c921520Zyl;
                    Handler handler = weakHandler;
                    long j5 = j2;
                    long j6 = jCurrentTimeMillis;
                    HashMap map2 = map;
                    long j7 = j;
                    long j8 = j3;
                    long j9 = j4;
                    C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
                    c921520Zyl2.getClass();
                    if (handler != null) {
                        C919820Zw1 c919820Zw1 = new C919820Zw1();
                        Room room = (Room) c1430760nE7.data;
                        c919820Zw1.LIZ = room;
                        if (room == null || room.getId() == 0) {
                            c919820Zw1.LIZ = C274080Ahv.LIZ(j5);
                        }
                        EnterRoomExtra enterRoomExtra = (EnterRoomExtra) c1430760nE7.extra;
                        c919820Zw1.LIZIZ = enterRoomExtra;
                        Room room2 = c919820Zw1.LIZ;
                        if (room2 != null) {
                            room2.nowTime = enterRoomExtra.now / 1000;
                            room2.setEnterLogId(c1430760nE7.logId);
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - j6;
                        HashMap map3 = new HashMap(map2);
                        map3.put("room_id", String.valueOf(j5));
                        map3.put("hold_living_room", String.valueOf(1));
                        map3.put("is_login", String.valueOf(j7));
                        map3.put("enter_from_uid_by_shared", String.valueOf(j8));
                        map3.put("video_id", String.valueOf(j9));
                        map3.put("enter_api_time_cost", String.valueOf(jCurrentTimeMillis2));
                        map3.put("enter_api_time_stamp", String.valueOf(j6));
                        map3.put("enter_api_socket_reuse", String.valueOf(c1430760nE7.isSocketReuse));
                        MiddlewareRoomContext middlewareRoomContextLm1 = MiddlewareRoomContext.Lm1();
                        if (middlewareRoomContextLm1 != null) {
                            if (middlewareRoomContextLm1.Gl1().getValue() != null) {
                                map3.putAll(middlewareRoomContextLm1.Gl1().getValue());
                            }
                            middlewareRoomContextLm1.Gl1().setValue(map3);
                        }
                        if (jCurrentTimeMillis2 >= 4000) {
                            RxBus.LIZJ().LIZ(new ApmTraceEvent("enter_cost", String.valueOf(jCurrentTimeMillis2)));
                        }
                        C303350Bo2.LIZ(j5, j6, ProfileManager.VERSION);
                        ((ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class)).traceDirectDuration("enter_room_api_duration", jCurrentTimeMillis2);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("api success, use time ");
                        sb2.append(jCurrentTimeMillis2);
                        C284470Ayg.LJI(StringBuilderCache.release(sb2));
                        C1423605ax.LIZIZ().isLogin();
                        Message messageObtainMessage = handler.obtainMessage(4);
                        messageObtainMessage.obj = c919820Zw1;
                        if (WidgetFrameworkOptHelper.LIZJ()) {
                            handler.sendMessageAtTime(messageObtainMessage, 4L);
                        } else {
                            handler.sendMessage(messageObtainMessage);
                        }
                    }
                    ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                    if (filter != null) {
                        filter.remove("first_video_id");
                    }
                }
            }, new AConsumerS0S0200200_22(j2, c921520Zyl, jCurrentTimeMillis, weakHandler, 2));
            WeakNetRoomConfig weakNetRoomConfig = C919750Zvu.LIZ;
            if ((weakNetRoomConfig == null || !weakNetRoomConfig.getSplitRequestSkip()) && this.u && this.s == null) {
                LiveSplitEnterRoomUtils liveSplitEnterRoomUtils = LiveSplitEnterRoomUtils.LIZ;
                if (liveSplitEnterRoomUtils.enableSplitEnterRoom()) {
                    if (((LiveRoomCacheManager) C919960ZwF.LIZ()).LIZIZ(this.c) == null) {
                        Boolean boolValueOf = Boolean.valueOf(this.e.getBoolean("enable_split"));
                        String str14 = this.k;
                        List<String> list = LiveSplitEnterRoomUtils.LIZIZ;
                        if ((list != null && CollectionsKt___CollectionsKt.contains(list, str14)) || boolValueOf.booleanValue()) {
                            Lazy<PreEnterRoomManager> lazy = PreEnterRoomManager.LJII;
                            if ((C919500ZvV.LIZ().LIZIZ(this.c) == null || C919500ZvV.LIZ().LIZIZ(this.c).getValue() == null) && C284470Ayg.LIZIZ() && LIVE_START_ROOM_OPT_SWITCH.INSTANCE.getValue().LIZJ() && ((!z || !liveSplitEnterRoomUtils.enableInnerPreload()) && ((!LIVE_ENTER_SPLIT_EXCEPT_EC.INSTANCE.getValue().booleanValue() || (string3 = this.e.getString("ecom_live_params", "{}")) == null || (jSONObjectOrNull = ILiveSplitEnterRoomUtils.Utils.INSTANCE.toJSONObjectOrNull(string3)) == null || (strOptString = jSONObjectOrNull.optString("show_cart")) == null || (!Intrinsics.areEqual(ProfileManager.VERSION, strOptString) && !StringsKt__StringsJVMKt.equals("true", strOptString, true))) && ServiceManager.getService(IRoomModuleService.class) != null))) {
                                C921520Zyl c921520Zyl2 = C921520Zyl.a;
                                WeakHandler weakHandler2 = this.a;
                                long j5 = this.c;
                                int iLJI = LiveSplitEnterRoomUtils.LJI();
                                Bundle bundle2 = this.e;
                                AObjectS313S0100000_22 aObjectS313S0100000_22 = new AObjectS313S0100000_22(this, 2);
                                c921520Zyl2.getClass();
                                if (weakHandler2 != null && C919980ZwH.LIZ().getService(RoomManagementRetrofitApi.class) != null) {
                                    if (bundle2 != null && bundle2.getString("live_distribution_scene") != null) {
                                        string4 = bundle2.getString("live_distribution_scene");
                                    }
                                    GenerateApiMap generateApiMap2 = new GenerateApiMap();
                                    generateApiMap2.putIfNotNull("latency_ab_tag", LIVE_ENTER_LATENCY_IMPROVE_LEVEL.INSTANCE.getValue());
                                    generateApiMap2.putIfNotNull("live_distribution_scene", string4);
                                    disposableSubscribe = ((RoomManagementRetrofitApi) C919980ZwH.LIZ().getService(RoomManagementRetrofitApi.class)).splitEnterRoom(j5, iLJI, generateApiMap2.getMap()).compose(RxP4SchedulerHelper.rxP4SchedulerHelper()).subscribe(new AConsumerS93S0100000_5((Object) aObjectS313S0100000_22, 56), new AConsumerS184S0000000_22(15));
                                }
                                this.F = disposableSubscribe;
                            }
                        }
                    }
                }
            }
            if (z2) {
                LIZ();
            }
            Single.create(new SingleOnSubscribe() { // from class: X.076j
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter singleEmitter) {
                    C921370ZyW c921370ZyW = this.LIZ;
                    IMiddlewareHostCommerceServiceLive iMiddlewareHostCommerceServiceLive = (IMiddlewareHostCommerceServiceLive) ServiceManager.getService(IMiddlewareHostCommerceServiceLive.class);
                    if (iMiddlewareHostCommerceServiceLive != null) {
                        C18486075t c18486075t = new C18486075t(null);
                        String string6 = c921370ZyW.e.getString("enter_from_merge");
                        if (TextUtils.isEmpty(string6)) {
                            string6 = LiveRoomEventParamUtils.getLiveRoomEnterFromMerge();
                        }
                        c18486075t.LIZLLL(string6);
                        String string7 = c921370ZyW.e.getString("enter_method");
                        if (TextUtils.isEmpty(string7)) {
                            string7 = LiveRoomEventParamUtils.getLiveRoomEnterMethod();
                        }
                        c18486075t.LJ(string7);
                        String liveRoomActionType = LiveRoomEventParamUtils.getLiveRoomActionType();
                        if (TextUtils.isEmpty(liveRoomActionType)) {
                            liveRoomActionType = c921370ZyW.f;
                        }
                        c18486075t.LIZ(liveRoomActionType);
                        try {
                            c18486075t.LJFF(LiveRoomEventParamUtils.getIESLiveEffectAdTrackExtraServiceKey());
                            if (c921370ZyW.e.getBoolean("enter_from_dou_plus", false)) {
                                c18486075t.LIZIZ((Map) c921370ZyW.e.getSerializable("live_douplus_log_extra"));
                            }
                            if (c921370ZyW.e.getBoolean("enter_from_effect_ad", false)) {
                                c18486075t.LIZJ((Map) c921370ZyW.e.getSerializable("live_effect_ad_log_extra_map"));
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.de.ent19", "ecenro", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        c18486075t.LJIIIIZZ(String.valueOf(c921370ZyW.q));
                        String uidStrFromBundle = UserIdCompat.CC.readUidStrFromBundle(c921370ZyW.e, "anchor_id");
                        if (!UserIdCompat.CC.isValidUid(uidStrFromBundle)) {
                            uidStrFromBundle = UserIdCompat.CC.readUidStrFromBundle(c921370ZyW.e, "enter_from_user_id");
                        }
                        IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class);
                        Boolean bool = Boolean.FALSE;
                        if (iMiddlewareLiveService != null) {
                            bool = (Boolean) iMiddlewareLiveService.getLiveSettingValue("ec_live_enable_pass_through_address_sdk", Boolean.TRUE);
                        }
                        if (bool.booleanValue()) {
                            try {
                                JSONObject jSONObjectOrNull2 = ILiveSplitEnterRoomUtils.Utils.INSTANCE.toJSONObjectOrNull(c921370ZyW.e.getString("ecom_live_params"));
                                if (jSONObjectOrNull2 != null) {
                                    String strOptString2 = jSONObjectOrNull2.optString("receive_address_id");
                                    int iOptInt = jSONObjectOrNull2.optInt("address_type", -1);
                                    String strOptString3 = jSONObjectOrNull2.optString("address_strategy_type");
                                    if (!TextUtils.isEmpty(strOptString2)) {
                                        IMiddlewareHostCommerceServiceLive iMiddlewareHostCommerceServiceLive2 = (IMiddlewareHostCommerceServiceLive) ServiceManager.getService(IMiddlewareHostCommerceServiceLive.class);
                                        if (!TextUtils.isEmpty(strOptString2) && iMiddlewareHostCommerceServiceLive2 != null) {
                                            iMiddlewareHostCommerceServiceLive2.setAddress(strOptString2, iOptInt, strOptString3);
                                        }
                                        ALogger.d("EnterRoomController", O.C("preEnterRoom: hostCommerceServiceLive setAddress: ", strOptString2, ", type=", Integer.valueOf(iOptInt), ", addressStrategyType=", strOptString3));
                                    }
                                }
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.a.li.ch.de.ent19", "precpasthraddi", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            }
                        }
                        iMiddlewareHostCommerceServiceLive.roomEnter(String.valueOf(c921370ZyW.c), String.valueOf(uidStrFromBundle), c921370ZyW.e.getString("ecom_live_params", "{}"), c18486075t.LIZ);
                    }
                }
            }).subscribeOn(Schedulers.io()).subscribe();
            ((LinkedList) this.x).clear();
        }
    }

    public final void LIZJ(int i, String str, String str2, String str3, EnterRoomExtra enterRoomExtra) {
        this.z = false;
        if (enterRoomExtra != null) {
            this.B = enterRoomExtra;
            enterRoomExtra.errorMsg = str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter room api failed, use time ");
        sb.append(System.currentTimeMillis() - this.I);
        C284470Ayg.LJI(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enter room api failed, use time ");
        sb2.append(System.currentTimeMillis() - this.I);
        LiveStartRoomOptUtils.log(StringBuilderCache.release(sb2));
        this.b.onEnterFailed(i, str, str2, str3);
    }

    public C921370ZyW(IEnterRoomController.EnterListener enterListener, long j, String str, RoomEnterInfo roomEnterInfo, Room room) {
        boolean z = false;
        this.b = enterListener;
        this.c = j;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "EnterRoomController_<init>_mHandler");
        this.a = weakHandler;
        this.g = str;
        this.d = roomEnterInfo.getRequestId();
        String string = roomEnterInfo.LJIJJ.getString("live.intent.extra.ENTER_TYPE", "click");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.f = string;
        this.k = RoomEnterInfoExtKt.makeEnterRoomSource(roomEnterInfo);
        this.h = roomEnterInfo.getShareUserId();
        this.i = roomEnterInfo.getScenario();
        this.l = String.valueOf(roomEnterInfo.getRoomType());
        this.f2694m = roomEnterInfo.getTagId();
        this.n = roomEnterInfo.getSecRenQiBaoBuyerId();
        this.o = roomEnterInfo.getSecDouPlusBuyerId();
        this.r = roomEnterInfo.getLinkGuestUserId();
        this.e = roomEnterInfo.getEnterArgs();
        this.f2693J = roomEnterInfo.LJJIII;
        this.p = roomEnterInfo.getEcoGoodsIds();
        if (LiveStartRoomOptUtils.enablePreEnterRoom()) {
            this.j = roomEnterInfo.getLiveReason();
            this.q = roomEnterInfo.getVideoId();
        } else {
            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            String str2 = filter.getMap().get("first_video_id");
            this.j = filter.getMap().get("live_reason");
            this.q = C918490Zts.LJFF(str2);
        }
        this.s = room;
        this.f2695t = roomEnterInfo.getShopGuideId();
        this.u = LiveSplitEnterRoomUtils.LIZ.enableSplitEnterRoom();
        LIVE_ROOM_BACKEND live_room_backend = LIVE_ROOM_BACKEND.INSTANCE;
        if (live_room_backend.getValue() != null && live_room_backend.getValue().getEnable()) {
            z = true;
        }
        this.v = z;
    }
}
