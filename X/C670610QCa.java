package X;

import X.C1618190s6Q;
import Y.AConsumerS102S0100000_15;
import android.view.View;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.jsbridge.base.AbsRegisterWrdsMethod;
import com.bytedance.android.live.browser.jsbridge.base.RegisterWrdsParamModel;
import com.bytedance.android.live.browser.jsbridge.base.RegisterWrdsResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.jsbridge.method.RegisterWrdsFeedMethod$registerMessage$2;
import com.bytedance.android.livesdkapi.depend.message.wrds.MultiPreviewSyncDataType;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS238S0300000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0QCa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670610QCa extends AbsRegisterWrdsMethod<RegisterWrdsParamModel, RegisterWrdsResultModel> implements C0Q46 {
    public final MessageHub b;
    public final Function2<String, Object, Unit> c;
    public final String d;
    public final Map<String, Map<String, List<Object>>> e;
    public final String f;
    public C670630QCc g;
    public RegisterWrdsFeedMethod$registerMessage$2 h;
    public final Set<String> i;

    @Override // com.bytedance.android.live.browser.jsbridge.base.AbsRegisterWrdsMethod, com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        onClean();
    }

    @Override // X.C0Q46
    public final void onClean() {
        View hybridView;
        MessageHub messageHub;
        C670630QCc c670630QCc = this.g;
        if (c670630QCc != null && (messageHub = this.b) != null) {
            messageHub.removeWRDSListener(MultiPreviewSyncDataType.ROOM_LINK_MIC_SYNC_DATA, c670630QCc);
        }
        for (String str : this.i) {
            MessageHub messageHub2 = this.b;
            RegisterWrdsFeedMethod$registerMessage$2 registerWrdsFeedMethod$registerMessage$2 = this.h;
            if (messageHub2 != null && registerWrdsFeedMethod$registerMessage$2 != null) {
                messageHub2.removeMessageListener(str, registerWrdsFeedMethod$registerMessage$2);
            }
        }
        C0Q45.LIZ(getCallContext());
        C0Q4L.LIZIZ(getCallContext());
        CallContext callContext = getCallContext();
        if (C0Q4M.LIZ.getValue().booleanValue() && callContext != null && (hybridView = callContext.getHybridView()) != null) {
            hybridView.setTag(R.id.ozk, null);
        }
    }

    public /* synthetic */ C670610QCa(MessageHub messageHub) {
        this(messageHub, null, "", new LinkedHashMap());
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.0QCc] */
    /* JADX WARN: Type inference failed for: r0v31, types: [com.bytedance.android.live.liveinteract.jsbridge.method.RegisterWrdsFeedMethod$registerMessage$2] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, final CallContext context) {
        View hybridView;
        HashSet linkedHashSet;
        final IMessage iMessageLJ;
        RegisterWrdsParamModel params = (RegisterWrdsParamModel) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        List<String> class_list = params.getClass_list();
        if (class_list != null) {
            for (final String clazz : class_list) {
                if (StringsKt__StringsJVMKt.endsWith$default(clazz, "SyncData", false, 2, null)) {
                    Intrinsics.checkNotNullParameter(clazz, "clazz");
                    if (this.g == null) {
                        this.g = new OnWRDSDataUpdateListener() { // from class: X.0QCc
                            public OnRoomDataSyncListener a;

                            @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
                            public final OnRoomDataSyncListener getDataSyncListener() {
                                return this.a;
                            }

                            @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
                            public final void setDataSyncListener(OnRoomDataSyncListener onRoomDataSyncListener) {
                                this.a = onRoomDataSyncListener;
                            }

                            @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
                            public final void LIZLLL(final Object obj2, final String syncKey) {
                                Intrinsics.checkNotNullParameter(syncKey, "syncKey");
                                String str = this.b.f;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("wrds key: ");
                                sb.append(clazz);
                                sb.append(" notify update, syncKey: ");
                                sb.append(syncKey);
                                sb.append(", value: ");
                                sb.append(obj2);
                                ALogger.i(str, StringBuilderCache.release(sb));
                                Function2<String, Object, Unit> function2 = this.b.c;
                                if (function2 != null) {
                                    function2.invoke(syncKey, obj2);
                                }
                                Scheduler schedulerIo = Schedulers.io();
                                final C670610QCa c670610QCa = this.b;
                                final CallContext callContext = context;
                                schedulerIo.scheduleDirect(new Runnable() { // from class: X.0QCb
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() throws JSONException {
                                        C670610QCa c670610QCa2 = c670610QCa;
                                        String syncKey2 = syncKey;
                                        Object obj3 = obj2;
                                        CallContext callContext2 = callContext;
                                        c670610QCa2.getClass();
                                        try {
                                            JSONObject jSONObject = new JSONObject();
                                            jSONObject.put("sync_data", GsonHelper.get().toJson(obj3));
                                            Intrinsics.checkNotNullParameter(syncKey2, "syncKey");
                                            jSONObject.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, syncKey2);
                                            ALogger.i(c670610QCa2.f, "sendJsEvent roomDataSync " + obj3 + ", json " + jSONObject);
                                            callContext2.sendJsEvent("H5_wrds", jSONObject);
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.j.met.reg12", "senjse", "java/lang/Exception", ProfileManager.VERSION);
                                            ALogger.e(c670610QCa2.f, "sendJsEvent error!", e);
                                        }
                                    }
                                });
                            }
                        };
                    }
                    C670630QCc c670630QCc = this.g;
                    if (c670630QCc != null) {
                        Map<String, List<Object>> map = this.e.get(this.d);
                        if (map != null) {
                            List<Object> list = map.get(MultiPreviewSyncDataType.ROOM_LINK_MIC_SYNC_DATA.getSyncKey());
                            if (list != null) {
                                list.add(c670630QCc);
                            } else {
                                map.put(MultiPreviewSyncDataType.ROOM_LINK_MIC_SYNC_DATA.getSyncKey(), CollectionsKt__CollectionsKt.arrayListOf(c670630QCc));
                            }
                        }
                        MessageHub messageHub = this.b;
                        if (messageHub != null) {
                            messageHub.addWRDSListener(MultiPreviewSyncDataType.ROOM_LINK_MIC_SYNC_DATA, c670630QCc, true);
                        }
                    }
                    MultiPreviewSyncDataType multiPreviewSyncDataType = MultiPreviewSyncDataType.ROOM_LINK_MIC_SYNC_DATA;
                    C670630QCc c670630QCc2 = this.g;
                    if (C0Q4M.LIZ.getValue().booleanValue() && (hybridView = context.getHybridView()) != null) {
                        Object tag = hybridView.getTag(R.id.ozk);
                        if (!(tag instanceof LinkedHashSet) || (linkedHashSet = (HashSet) tag) == null) {
                            linkedHashSet = new LinkedHashSet();
                            hybridView.setTag(R.id.ozk, linkedHashSet);
                        }
                        linkedHashSet.add(new Pair(multiPreviewSyncDataType, c670630QCc2));
                    }
                } else {
                    Intrinsics.checkNotNullParameter(clazz, "clazz");
                    if (!StringsKt__StringsJVMKt.startsWith$default(clazz, "Webcast", false, 2, null)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Webcast");
                        sb.append(clazz);
                        clazz = StringBuilderCache.release(sb);
                    }
                    MessageHub messageHub2 = this.b;
                    if (messageHub2 != null && (iMessageLJ = messageHub2.LJ(clazz, null)) != null) {
                        String str = this.f;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("wrds v2 key: ");
                        sb2.append(clazz);
                        sb2.append(" get dataSync, msgId: ");
                        sb2.append(iMessageLJ.getMessageId());
                        sb2.append(", isFromWrds: ");
                        sb2.append(C1618190s6Q.LIZIZ(iMessageLJ));
                        ALogger.i(str, StringBuilderCache.release(sb2));
                        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0QCd
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LJIIIIZZ(iMessageLJ, clazz, context);
                            }
                        });
                    }
                    if (this.h == null) {
                        this.h = new OnMessageListener() { // from class: com.bytedance.android.live.liveinteract.jsbridge.method.RegisterWrdsFeedMethod$registerMessage$2
                            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                            public final void onMessage(IMessage iMessage) {
                                String str2 = this.a.f;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("receive wrds v2 msg! key: ");
                                sb3.append(iMessage.getMessageMethod());
                                sb3.append(" get dataSync, msgId: ");
                                sb3.append(iMessage.getMessageId());
                                sb3.append(", isFromWrds: ");
                                Intrinsics.checkNotNull(iMessage);
                                sb3.append(C1618190s6Q.LIZIZ(iMessage));
                                ALogger.i(str2, StringBuilderCache.release(sb3));
                                Observable.just(iMessage).observeOn(Schedulers.io()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS238S0300000_15(this.a, iMessage, context, 7), 87));
                            }
                        };
                    }
                    if (messageHub2 != null) {
                        String str2 = this.f;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("register wrds v2 key: ");
                        sb3.append(clazz);
                        sb3.append(" get dataSync, clazz: ");
                        sb3.append(clazz);
                        ALogger.i(str2, StringBuilderCache.release(sb3));
                        RegisterWrdsFeedMethod$registerMessage$2 registerWrdsFeedMethod$registerMessage$2 = this.h;
                        Intrinsics.checkNotNull(registerWrdsFeedMethod$registerMessage$2);
                        messageHub2.addMessageListener(clazz, registerWrdsFeedMethod$registerMessage$2);
                        this.i.add(clazz);
                    }
                    C0Q4L.LIZJ(context, clazz, this.h);
                }
            }
        }
        C0Q45.LIZIZ(context, this);
        finishWithSuccess();
    }

    public final void LJIIIIZZ(IMessage iMessage, String str, CallContext callContext) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sync_data", GsonProtectorUtils.toJson(GsonHelper.get(), iMessage));
        jSONObject.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, str);
        String str2 = this.f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendJsEvent wrds v2 message ");
        sb.append(iMessage);
        sb.append(", json ");
        sb.append(jSONObject);
        ALogger.i(str2, StringBuilderCache.release(sb));
        callContext.sendJsEvent("H5_wrds", jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C670610QCa(MessageHub messageHub, Function2<? super String, Object, Unit> function2, String hybridCardHashCode, Map<String, Map<String, List<Object>>> wrdsDataUpdateListenerMap) {
        Intrinsics.checkNotNullParameter(hybridCardHashCode, "hybridCardHashCode");
        Intrinsics.checkNotNullParameter(wrdsDataUpdateListenerMap, "wrdsDataUpdateListenerMap");
        this.b = messageHub;
        this.c = function2;
        this.d = hybridCardHashCode;
        this.e = wrdsDataUpdateListenerMap;
        this.f = "RegisterWrdsFeedMethod";
        this.i = new LinkedHashSet();
    }
}
