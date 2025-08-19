package X;

import X.C1618190s6Q;
import Y.AConsumerS102S0100000_15;
import Y.AFunctionS448S0100000_15;
import android.view.View;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.jsbridge.base.AbsRegisterWrdsMethod;
import com.bytedance.android.live.browser.jsbridge.base.RegisterWrdsParamModel;
import com.bytedance.android.live.browser.jsbridge.base.RegisterWrdsResultModel;
import com.bytedance.android.live.browser.jsbridge.newmethods.RegisterWrdsMethod$registerMessage$2;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.processors.PublishProcessor;
import io.reactivex.schedulers.Schedulers;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS47S1300000_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0QCh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670680QCh extends AbsRegisterWrdsMethod<RegisterWrdsParamModel, RegisterWrdsResultModel> implements C0Q46 {
    public final DataCenter b;
    public C670720QCl d;
    public RegisterWrdsMethod$registerMessage$2 e;
    public final String c = "RegisterWrdsMethod";
    public final PublishProcessor<RoomDataSync> f = new PublishProcessor<>();
    public final CompositeDisposable g = new CompositeDisposable();
    public final C315230CHe h = C0C3B.LIZ.getValue();

    @Override // com.bytedance.android.live.browser.jsbridge.base.AbsRegisterWrdsMethod, com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        onClean();
    }

    @Override // X.C0Q46
    public final void onClean() {
        View hybridView;
        IMessageManager iMessageManager;
        ALogger.i(this.c, "RegisterWrdsMethod onClean");
        this.g.clear();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.b, 0L, 2);
        if (roomContextLIZLLL != null) {
            WRDSManager wRDSManagerLJFF = C1461740o25.LJFF(roomContextLIZLLL.getRoom().getValue().getRoomId(), roomContextLIZLLL);
            C670720QCl c670720QCl = this.d;
            if (c670720QCl != null) {
                wRDSManagerLJFF.removeDataSyncListener(c670720QCl);
            }
        }
        DataCenter dataCenter = this.b;
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            String str = this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeMessageListener! listener ");
            sb.append(this.e);
            ALogger.i(str, StringBuilderCache.release(sb));
            iMessageManager.removeMessageListener(this.e);
        }
        C0Q45.LIZ(getCallContext());
        C0Q4L.LIZIZ(getCallContext());
        CallContext callContext = getCallContext();
        if (C0Q4M.LIZ.getValue().booleanValue() && callContext != null && (hybridView = callContext.getHybridView()) != null) {
            hybridView.setTag(R.id.ozj, null);
        }
    }

    public C670680QCh(DataCenter dataCenter) {
        this.b = dataCenter;
    }

    public static void LJIIIZ(RoomDataSync roomDataSync, CallContext callContext) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sync_data", GsonProtectorUtils.toJson(GsonHelper.get(), roomDataSync.getDecodeValue()));
        String syncKey = roomDataSync.getKey();
        Intrinsics.checkNotNullParameter(syncKey, "syncKey");
        jSONObject.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, syncKey);
        callContext.sendJsEvent("H5_wrds", jSONObject);
    }

    /* JADX WARN: Type inference failed for: r0v44, types: [X.0QCl] */
    /* JADX WARN: Type inference failed for: r0v71, types: [com.bytedance.android.live.browser.jsbridge.newmethods.RegisterWrdsMethod$registerMessage$2] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, final CallContext context) {
        Map<String, Map<String, List<Object>>> linkedHashMap;
        String first;
        Map<String, Map<String, List<Object>>> linkedHashMap2;
        Pair<String, Map<String, Map<String, List<Object>>>> roomWrdsListenerData;
        String first2;
        Pair<String, Map<String, Map<String, List<Object>>>> roomWrdsListenerData2;
        View hybridView;
        HashSet linkedHashSet;
        List<Object> list;
        Pair<String, Map<String, Map<String, List<Object>>>> roomWrdsListenerData3;
        Pair<String, Map<String, Map<String, List<Object>>>> roomWrdsListenerData4;
        final IMessage iMessageLIZ;
        RegisterWrdsParamModel params = (RegisterWrdsParamModel) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null) {
            List<String> class_list = params.getClass_list();
            if (class_list != null) {
                for (final String clazz : class_list) {
                    if (StringsKt__StringsJVMKt.endsWith$default(clazz, "SyncData", false, 2, null)) {
                        Intrinsics.checkNotNullParameter(clazz, "clazz");
                        WRDSManager wRDSManagerLJFF = C1461740o25.LJFF(roomContextLIZLLL.getRoom().getValue().getRoomId(), roomContextLIZLLL);
                        final RoomDataSync dataSync = wRDSManagerLJFF.getDataSync(clazz);
                        if (dataSync != null) {
                            String str = this.c;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("wrds key: ");
                            sb.append(clazz);
                            sb.append(" get dataSync, version: ");
                            sb.append(dataSync.getVersion());
                            sb.append(", bizLogId: ");
                            sb.append(dataSync.getBizLogId());
                            ALogger.i(str, StringBuilderCache.release(sb));
                            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0QCj
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C670680QCh c670680QCh = this.a;
                                    RoomDataSync roomDataSync = dataSync;
                                    CallContext callContext = context;
                                    c670680QCh.getClass();
                                    C670680QCh.LJIIIZ(roomDataSync, callContext);
                                }
                            });
                        }
                        if (this.d == null) {
                            this.d = new OnRoomDataSyncListener() { // from class: X.0QCl
                                @Override // com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener
                                public final void onClear() {
                                }

                                @Override // com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener
                                public final void onRoomDataSync(final RoomDataSync roomDataSync) {
                                    Intrinsics.checkNotNullParameter(roomDataSync, "roomDataSync");
                                    String str2 = this.LIZ.c;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("wrds key: ");
                                    sb2.append(clazz);
                                    sb2.append(" notify update, version: ");
                                    sb2.append(roomDataSync.getVersion());
                                    sb2.append(", bizLogId: ");
                                    sb2.append(roomDataSync.getBizLogId());
                                    sb2.append(", key: ");
                                    sb2.append(roomDataSync.getKey());
                                    ALogger.i(str2, StringBuilderCache.release(sb2));
                                    if (this.LIZ.h.LIZLLL() && this.LIZ.h.LJ().contains(roomDataSync.getKey())) {
                                        this.LIZ.f.onNext(roomDataSync);
                                        return;
                                    }
                                    Scheduler schedulerIo = Schedulers.io();
                                    final C670680QCh c670680QCh = this.LIZ;
                                    final CallContext callContext = context;
                                    Intrinsics.checkNotNull(schedulerIo.scheduleDirect(new Runnable() { // from class: X.0QCk
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C670680QCh c670680QCh2 = c670680QCh;
                                            RoomDataSync roomDataSync2 = roomDataSync;
                                            CallContext callContext2 = callContext;
                                            c670680QCh2.getClass();
                                            C670680QCh.LJIIIZ(roomDataSync2, callContext2);
                                        }
                                    }));
                                }
                            };
                            this.g.add(this.f.LJJI().LJIJI(new AFunctionS448S0100000_15(AFLambdaS369S0000000_15.get$arr$(33), 0)).LJIILL(new AFunctionS448S0100000_15(new ALambdaS916S0100000_32(this, 13), 0)).LJJIJ(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(this, context, 19), 51)));
                        }
                        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                        if (iKtvService == null || (roomWrdsListenerData4 = iKtvService.getRoomWrdsListenerData()) == null || (linkedHashMap = roomWrdsListenerData4.getSecond()) == null) {
                            linkedHashMap = new LinkedHashMap<>();
                        }
                        IKtvService iKtvService2 = (IKtvService) ServiceManager.getService(IKtvService.class);
                        String str2 = "";
                        if (iKtvService2 == null || (roomWrdsListenerData3 = iKtvService2.getRoomWrdsListenerData()) == null || (first = roomWrdsListenerData3.getFirst()) == null) {
                            first = "";
                        }
                        Map<String, List<Object>> map = linkedHashMap.get(first);
                        if (map != null && (list = map.get(clazz)) != null) {
                            C670720QCl c670720QCl = this.d;
                            Intrinsics.checkNotNull(c670720QCl);
                            list.add(c670720QCl);
                        } else {
                            IKtvService iKtvService3 = (IKtvService) ServiceManager.getService(IKtvService.class);
                            if (iKtvService3 == null || (roomWrdsListenerData2 = iKtvService3.getRoomWrdsListenerData()) == null || (linkedHashMap2 = roomWrdsListenerData2.getSecond()) == null) {
                                linkedHashMap2 = new LinkedHashMap<>();
                            }
                            IKtvService iKtvService4 = (IKtvService) ServiceManager.getService(IKtvService.class);
                            if (iKtvService4 != null && (roomWrdsListenerData = iKtvService4.getRoomWrdsListenerData()) != null && (first2 = roomWrdsListenerData.getFirst()) != null) {
                                str2 = first2;
                            }
                            Map<String, List<Object>> map2 = linkedHashMap2.get(str2);
                            if (map2 != null) {
                                C670720QCl c670720QCl2 = this.d;
                                Intrinsics.checkNotNull(c670720QCl2);
                                map2.put(clazz, CollectionsKt__CollectionsKt.arrayListOf(c670720QCl2));
                            }
                        }
                        C670720QCl c670720QCl3 = this.d;
                        Intrinsics.checkNotNull(c670720QCl3);
                        wRDSManagerLJFF.addDataSyncListener(clazz, c670720QCl3);
                        C670720QCl c670720QCl4 = this.d;
                        if (C0Q4M.LIZ.getValue().booleanValue() && (hybridView = context.getHybridView()) != null) {
                            Object tag = hybridView.getTag(R.id.ozj);
                            if (!(tag instanceof LinkedHashSet) || (linkedHashSet = (HashSet) tag) == null) {
                                linkedHashSet = new LinkedHashSet();
                                hybridView.setTag(R.id.ozj, linkedHashSet);
                            }
                            linkedHashSet.add(c670720QCl4);
                        }
                    } else {
                        Intrinsics.checkNotNullParameter(clazz, "clazz");
                        if (this.b == null) {
                            ToastUtil.showDebugToast("RegisterWrdsMethod时dataCenter为null，请检查！");
                        }
                        DataCenter dataCenter = this.b;
                        if (dataCenter != null) {
                            IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
                            if (!StringsKt__StringsJVMKt.startsWith$default(clazz, "Webcast", false, 2, null)) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("Webcast");
                                sb2.append(clazz);
                                clazz = StringBuilderCache.release(sb2);
                            }
                            if (iMessageManager != null && (iMessageLIZ = C1DFJ.LIZ(iMessageManager, clazz)) != null) {
                                String str3 = this.c;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("wrds v2 key: ");
                                sb3.append(clazz);
                                sb3.append(" get dataSync, msgId: ");
                                sb3.append(iMessageLIZ.getMessageId());
                                sb3.append(", isFromWrds: ");
                                sb3.append(C1618190s6Q.LIZIZ(iMessageLIZ));
                                ALogger.i(str3, StringBuilderCache.release(sb3));
                                Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0QCi
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() throws JSONException {
                                        this.a.LJIIIIZZ(iMessageLIZ, clazz, context);
                                    }
                                });
                            }
                            if (this.e == null) {
                                this.e = new OnMessageListener() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.RegisterWrdsMethod$registerMessage$2
                                    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                                    public final void onMessage(IMessage iMessage) {
                                        String str4 = this.a.c;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("receive wrds v2 msg! key: ");
                                        sb4.append(clazz);
                                        sb4.append(" get dataSync, msgId: ");
                                        sb4.append(iMessage.getMessageId());
                                        sb4.append(", msgMethod: ");
                                        sb4.append(iMessage.getMessageMethod());
                                        sb4.append(" isFromWrds: ");
                                        Intrinsics.checkNotNull(iMessage);
                                        sb4.append(C1618190s6Q.LIZIZ(iMessage));
                                        ALogger.i(str4, StringBuilderCache.release(sb4));
                                        Observable.just(iMessage).observeOn(Schedulers.io()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS47S1300000_15(this.a, iMessage, context, clazz, 0), 51));
                                    }
                                };
                            }
                            String str4 = this.c;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("registerMessage! key: ");
                            sb4.append(clazz);
                            sb4.append(" get dataSync, listener ");
                            sb4.append(this.e);
                            sb4.append(", im ");
                            sb4.append(iMessageManager);
                            ALogger.i(str4, StringBuilderCache.release(sb4));
                            if (iMessageManager != null) {
                                iMessageManager.addMessageListener(clazz, this.e);
                            }
                            C0Q4L.LIZJ(context, clazz, this.e);
                        }
                    }
                }
            }
            C0Q45.LIZIZ(context, this);
            finishWithSuccess();
        }
    }

    public final void LJIIIIZZ(IMessage iMessage, String syncKey, CallContext callContext) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sync_data", GsonProtectorUtils.toJson(GsonHelper.get(), iMessage));
        Intrinsics.checkNotNullParameter(syncKey, "syncKey");
        jSONObject.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, syncKey);
        callContext.sendJsEvent("H5_wrds", jSONObject);
    }
}
