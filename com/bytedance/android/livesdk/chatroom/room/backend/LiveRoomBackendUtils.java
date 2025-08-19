package com.bytedance.android.livesdk.chatroom.room.backend;

import X.C04YF;
import X.C1634230sWI;
import X.C919500ZvV;
import X.C923240a1X;
import X.C929770aC4;
import X.InterfaceC918970Zue;
import Y.AConsumerS109S0100000_22;
import Y.AConsumerS46S0400000_22;
import Y.AObjectS20S0100100_22;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.event.ApmTraceEvent;
import com.bytedance.android.livesdk.chatroom.room.core.IPreEnterRoomManager;
import com.bytedance.android.livesdk.chatroom.room.engine.PreEnterRoomManager;
import com.bytedance.android.livesdk.config.BackendConfig;
import com.bytedance.android.livesdk.config.LIVE_BACKEND_ANCHOR_SWITCH;
import com.bytedance.android.livesdk.config.LIVE_BACKEND_COMPATIBLE_OPTIMIZE;
import com.bytedance.android.livesdk.config.LIVE_BACKEND_FAIL_FIX;
import com.bytedance.android.livesdk.config.LIVE_BACKEND_FIX;
import com.bytedance.android.livesdk.config.LIVE_CHUNK_BACKEND_ENABLE;
import com.bytedance.android.livesdk.config.LIVE_ROOM_BACKEND;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.room.BackendData;
import com.bytedance.android.livesdkapi.depend.model.live.room.BizErrInfo;
import com.bytedance.android.livesdkapi.depend.model.live.room.BizResp;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.model.BackendItem;
import com.bytedance.android.livesdkapi.model.ErrorBackendItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.ECShopBackgroundModuleV2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS2S0210100_22;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveRoomBackendUtils implements ILiveRoomBackendUtils {
    public static final LiveRoomBackendUtils LIZ = new LiveRoomBackendUtils();
    public static final List<IBackendHandler> LIZIZ = new ArrayList();
    public static final Map<Long, Long> LIZJ = new LinkedHashMap();
    public static final List<Class<?>> LIZLLL;

    @Override // com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils
    public final void clearApiStartTimestamp() {
        ((LinkedHashMap) LIZJ).clear();
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils
    public final void LIZ() {
        Iterator<Class<?>> it = LIZLLL.iterator();
        while (it.hasNext()) {
            LIZ.tryUnRegisterBackendServiceWithSettings(it.next());
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C929770aC4.class);
        LIZLLL = arrayList;
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils
    public final long getApiStartTimestamp(long j) {
        Long l = (Long) ((LinkedHashMap) LIZJ).get(Long.valueOf(j));
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils
    public final String createEnterRoomBizParams(Bundle bundle) {
        List<IBackendHandler> list = LIZIZ;
        if (list == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            IBackendHandler iBackendHandler = (IBackendHandler) it.next();
            BaseMonitor.LJIILL(jSONObject, iBackendHandler.getPath(), iBackendHandler.LIZ(bundle));
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils
    public final void tryToRegisterBackendServiceWithSettings(IBackendHandler iBackendHandler) {
        List<String> invalidList;
        List<IBackendHandler> list = LIZIZ;
        if (list != null && iBackendHandler != null && iBackendHandler.enable()) {
            BackendConfig value = LIVE_ROOM_BACKEND.INSTANCE.getValue();
            if (value != null && (invalidList = value.getInvalidList()) != null && invalidList.contains(iBackendHandler.getPath())) {
                return;
            }
            ArrayList arrayList = (ArrayList) list;
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().getClass(), iBackendHandler.getClass())) {
                        return;
                    }
                }
            }
            ((ArrayList) LIZIZ).add(iBackendHandler);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils
    public final void tryUnRegisterBackendServiceWithSettings(Class<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        List<IBackendHandler> list = LIZIZ;
        if (list != null && !((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) list).iterator();
            Object obj = null;
            while (it.hasNext()) {
                Object next = it.next();
                if (Intrinsics.areEqual(next.getClass(), clazz)) {
                    obj = next;
                }
            }
            if (obj != null) {
                ((ArrayList) LIZIZ).remove(obj);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryUnRegisterBackendServiceWithSettings ");
                sb.append(clazz.getCanonicalName());
                ALogger.i("LiveRoomBackendUtils", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils
    public final void updateApiStartTimestamp(long j, long j2) {
        LIZJ.put(Long.valueOf(j), Long.valueOf(j2));
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils
    public final void updateEnterRoomTime(Object obj, Bundle bundle) {
        MiddlewareRoomContext middlewareRoomContext;
        if (!(obj instanceof MiddlewareRoomContext) || (middlewareRoomContext = (MiddlewareRoomContext) obj) == null || bundle == null) {
            return;
        }
        middlewareRoomContext.G2().setValue(Long.valueOf(bundle.getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", -1L)));
    }

    @JvmStatic
    public static final Map<Class<?>, BackendItem> LIZLLL(long j, Object obj) {
        BackendData backendData;
        Map<String, BizResp> map;
        List<IBackendHandler> list;
        HashMap map2 = new HashMap();
        if (obj instanceof BackendData) {
            backendData = (BackendData) obj;
        } else {
            backendData = null;
        }
        if (backendData == null || (map = backendData.bizResp) == null || (list = LIZIZ) == null) {
            return map2;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            linkedHashMap.put(((IBackendHandler) next).getPath(), next);
        }
        try {
            for (Map.Entry<String, BizResp> entry : map.entrySet()) {
                String key = entry.getKey();
                BizResp value = entry.getValue();
                IBackendHandler iBackendHandler = (IBackendHandler) linkedHashMap.get(key);
                if (iBackendHandler != null) {
                    if (!value.isSuccess) {
                        BizErrInfo bizErrInfo = value.errorInfo;
                        if (bizErrInfo != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("code: ");
                            sb.append(bizErrInfo.errorCode);
                            sb.append(", msg: ");
                            sb.append(bizErrInfo.errorMsg);
                            String strRelease = StringBuilderCache.release(sb);
                            RxBus.LIZJ().LIZ(new ApmTraceEvent("backend", strRelease));
                            ALogger.i("LiveRoomBackendUtils", strRelease);
                            Class<?> clsLIZLLL = iBackendHandler.LIZLLL();
                            String str = backendData.traceId;
                            String str2 = backendData.logId;
                            int i = backendData.requestType;
                            long j2 = bizErrInfo.errorCode;
                            String str3 = bizErrInfo.errorMsg;
                            if (str3 == null) {
                                str3 = "";
                            }
                            map2.put(clsLIZLLL, new ErrorBackendItem(str, str2, i, j2, str3));
                        } else {
                            map2.put(iBackendHandler.LIZLLL(), new ErrorBackendItem(backendData.traceId, backendData.logId, backendData.requestType));
                        }
                    } else {
                        long j3 = value.actualRoomId;
                        if (j3 == 0) {
                            j3 = j;
                        }
                        try {
                        } catch (Exception e) {
                            e = e;
                        }
                        try {
                            map2.put(iBackendHandler.LIZLLL(), new BackendItem(backendData.traceId, backendData.logId, backendData.requestType, j3, value.waitTime, backendData.now, backendData.localBackendResponseTimeStamp, LIZJ(iBackendHandler, value)));
                        } catch (Exception e2) {
                            e = e2;
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.r.bac5.liv45", "gebac2", "java/lang/Exception", ProfileManager.VERSION);
                            ALogger.e("LiveRoomBackendUtils", "get fields error", e);
                            return map2;
                        }
                    }
                }
            }
        } catch (Exception e3) {
            e = e3;
        }
        return map2;
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils
    public final BackendGeneratedData generateBackendWrapperData(long j, Object obj) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        BackendData backendData;
        List<IBackendHandler> list;
        long j2;
        if ((obj instanceof BackendData) && (backendData = (BackendData) obj) != null) {
            BackendGeneratedData backendGeneratedData = new BackendGeneratedData();
            backendGeneratedData.now = backendData.now;
            String str = backendData.logId;
            if (str == null) {
                str = "";
            }
            backendGeneratedData.logId = str;
            backendGeneratedData.requestType = backendData.requestType;
            String str2 = backendData.traceId;
            if (str2 == null) {
                str2 = "";
            }
            backendGeneratedData.traceId = str2;
            backendGeneratedData.localBackendResponseTimeStamp = backendData.localBackendResponseTimeStamp;
            Map<String, BizResp> map = backendData.bizResp;
            if (map == null || (list = LIZIZ) == null) {
                return backendGeneratedData;
            }
            BizResp bizResp = map.get("backend_short_touch_request");
            if (bizResp != null) {
                j2 = bizResp.actualRoomId;
            } else {
                j2 = j;
            }
            backendGeneratedData.roomId = j2;
            if (j2 == 0) {
                backendGeneratedData.roomId = j;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                linkedHashMap.put(((IBackendHandler) next).getPath(), next);
            }
            final Set of = SetsKt__SetsKt.setOf((Object[]) new String[]{"roomId", "now", "logId", "traceId", "requestType", "typedDataMap", "localBackendResponseTimeStamp"});
            Field[] fields = BackendGeneratedData.class.getFields();
            Intrinsics.checkNotNullExpressionValue(fields, "getFields(...)");
            Sequence sequenceFilterNot = SequencesKt___SequencesKt.filterNot(ArraysKt___ArraysKt.asSequence(fields), new Function1<Field, Boolean>() { // from class: com.bytedance.android.livesdk.chatroom.room.backend.LiveRoomBackendUtils$generateBackendWrapperData$associatedFields$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Field field) {
                    return Boolean.valueOf(of.contains(field.getName()));
                }
            });
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj2 : sequenceFilterNot) {
                linkedHashMap2.put(((Field) obj2).getName(), obj2);
            }
            try {
                for (Map.Entry<String, BizResp> entry : map.entrySet()) {
                    String key = entry.getKey();
                    BizResp value = entry.getValue();
                    IBackendHandler iBackendHandler = (IBackendHandler) linkedHashMap.get(key);
                    if (iBackendHandler != null) {
                        if (!value.isSuccess) {
                            BizErrInfo bizErrInfo = value.errorInfo;
                            if (bizErrInfo != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("code: ");
                                sb.append(bizErrInfo.errorCode);
                                sb.append(", msg: ");
                                sb.append(bizErrInfo.errorMsg);
                                String strRelease = StringBuilderCache.release(sb);
                                RxBus.LIZJ().LIZ(new ApmTraceEvent("backend", strRelease));
                                ALogger.i("LiveRoomBackendUtils", strRelease);
                                backendGeneratedData.setTypedErrorCodeMap(iBackendHandler.LIZLLL(), Long.valueOf(bizErrInfo.errorCode));
                                Class<?> clsLIZLLL = iBackendHandler.LIZLLL();
                                String str3 = bizErrInfo.errorMsg;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                backendGeneratedData.setTypedErrorMsgMap(clsLIZLLL, str3);
                                long j3 = value.actualRoomId;
                                if (j3 == 0) {
                                    j3 = j;
                                }
                                backendGeneratedData.setTypedRoomId(iBackendHandler.LIZLLL(), Long.valueOf(j3));
                            }
                        } else {
                            backendGeneratedData.setTypedWaitTime(iBackendHandler.LIZLLL(), Long.valueOf(value.waitTime));
                            long j4 = value.actualRoomId;
                            if (j4 == 0) {
                                j4 = j;
                            }
                            backendGeneratedData.setTypedRoomId(iBackendHandler.LIZLLL(), Long.valueOf(j4));
                            if (iBackendHandler.LJFF()) {
                                try {
                                    backendGeneratedData.setTypedData(iBackendHandler.LIZLLL(), LIZJ(iBackendHandler, value));
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.r.bac5.liv45", "gebac2wra1d", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("convert ");
                                    sb2.append(iBackendHandler.LIZLLL());
                                    sb2.append(" to map error");
                                    ALogger.e("LiveRoomBackendUtils", StringBuilderCache.release(sb2), e);
                                }
                            } else {
                                Field field = (Field) linkedHashMap2.get(iBackendHandler.LIZIZ());
                                if (field != null) {
                                    try {
                                        field.set(backendGeneratedData, LIZJ(iBackendHandler, value));
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.r.bac5.liv45", "gebac2wra1d", "java/lang/Exception", ProfileManager.VERSION);
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("convert ");
                                        sb3.append(field.getName());
                                        sb3.append(" error");
                                        ALogger.e("LiveRoomBackendUtils", StringBuilderCache.release(sb3), e2);
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.li.ch.r.bac5.liv45", "gebac2wra1d", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("LiveRoomBackendUtils", "get fields error", e3);
            }
            return backendGeneratedData;
        }
        return new BackendGeneratedData();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZJ(com.bytedance.android.livesdk.room.api.IBackendHandler r17, com.bytedance.android.livesdkapi.depend.model.live.room.BizResp r18) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.backend.LiveRoomBackendUtils.LIZJ(com.bytedance.android.livesdk.room.api.IBackendHandler, com.bytedance.android.livesdkapi.depend.model.live.room.BizResp):java.lang.Object");
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils
    public final <T> void runPreBackend(long j, Class<T> cls, Function2<? super T, ? super Room, Unit> function2) {
        IPreEnterRoomManager preEnterRoomManager;
        MutableLiveData<BackendGeneratedData> feedViewStoreData;
        BackendGeneratedData value;
        Object data;
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService != null && (preEnterRoomManager = iRoomModuleService.getPreEnterRoomManager()) != null && (feedViewStoreData = preEnterRoomManager.getFeedViewStoreData()) != null && (value = feedViewStoreData.getValue()) != null) {
            BackendItem backendItem = value.getBackendItem(Room.class);
            ECShopBackgroundModuleV2 eCShopBackgroundModuleV2 = (Object) null;
            if (backendItem != null) {
                data = backendItem.getData(Room.class);
            } else {
                data = null;
            }
            BackendItem backendItem2 = value.getBackendItem(cls);
            if (backendItem2 != null && backendItem2.actualRoomId == j) {
                if (function2 != null) {
                    if (backendItem2 != null) {
                        eCShopBackgroundModuleV2 = (Object) backendItem2.getData(cls);
                    }
                    function2.invoke(eCShopBackgroundModuleV2, data);
                    return;
                }
                return;
            }
            ALogger.i("LiveRoomBackendUtils", "prebackend room_id is wrong");
            if (function2 == null) {
                return;
            }
            function2.invoke(null, null);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils
    public final void setBackRoomDataIfNeed(Object obj, long j, LifecycleOwner lifecycleOwner) {
        MiddlewareRoomContext middlewareRoomContext;
        BackendConfig value;
        if ((obj instanceof MiddlewareRoomContext) && (middlewareRoomContext = (MiddlewareRoomContext) obj) != null && (value = LIVE_ROOM_BACKEND.INSTANCE.getValue()) != null && value.getEnable()) {
            BackendGeneratedData value2 = middlewareRoomContext.j50().getValue();
            if ((value2 == null || value2.roomId <= 0) && lifecycleOwner != null) {
                Lazy<PreEnterRoomManager> lazy = PreEnterRoomManager.LJII;
                MutableLiveData<BackendGeneratedData> preEnterRoomBackendData = C919500ZvV.LIZ().getPreEnterRoomBackendData(j);
                if (preEnterRoomBackendData == null) {
                    return;
                }
                if (preEnterRoomBackendData.getValue() != null) {
                    middlewareRoomContext.j50().setValue(preEnterRoomBackendData.getValue());
                    BackendGeneratedData value3 = preEnterRoomBackendData.getValue();
                    if (value3 != null) {
                        middlewareRoomContext.f6249X.onNext(value3);
                        return;
                    }
                    return;
                }
                preEnterRoomBackendData.observe(lifecycleOwner, new AObjectS20S0100100_22(j, middlewareRoomContext, 0));
            }
        }
    }

    public static void LIZIZ(BackendItem backendItem, Consumer consumer, long j, Class cls, boolean z) throws JSONException {
        String simpleName = "BackendTag";
        if (backendItem instanceof ErrorBackendItem) {
            C923240a1X.LJIJ("biz fail", String.valueOf(j), String.valueOf(cls), null);
            if (cls != null) {
                simpleName = cls.getSimpleName();
            }
            ALogger.i(simpleName, "get ErrorBackendItem");
            consumer.accept(backendItem);
            return;
        }
        long j2 = backendItem.actualRoomId;
        if (LIVE_BACKEND_FIX.INSTANCE.getValue().booleanValue() && j2 != j && !z) {
            if (j2 != 0) {
                if (cls != null) {
                    simpleName = cls.getSimpleName();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("current room: ");
                sb.append(j);
                sb.append(", observe backend data's: ");
                sb.append(j2);
                ALogger.i(simpleName, StringBuilderCache.release(sb));
            }
            C923240a1X.LJIJ("room_id invalid", String.valueOf(j), String.valueOf(cls), String.valueOf(j2));
            consumer.accept(null);
            return;
        }
        consumer.accept(backendItem);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
    
        if (r1 == null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(java.lang.Class r15, com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r16, io.reactivex.functions.Consumer r17, androidx.lifecycle.LifecycleOwner r18, io.reactivex.disposables.CompositeDisposable r19, long r20, boolean r22, boolean r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.backend.LiveRoomBackendUtils.LJ(java.lang.Class, com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext, io.reactivex.functions.Consumer, androidx.lifecycle.LifecycleOwner, io.reactivex.disposables.CompositeDisposable, long, boolean, boolean):void");
    }

    public static void LJFF(Class cls, MiddlewareRoomContext middlewareRoomContext, Consumer consumer, LifecycleOwner lifecycleOwner, CompositeDisposable compositeDisposable, long j, boolean z, boolean z2) {
        BackendGeneratedData value;
        String simpleName;
        IPreEnterRoomManager preEnterRoomManager;
        MutableLiveData<BackendGeneratedData> preEnterRoomBackendData;
        if (!z) {
            value = middlewareRoomContext.j50().getValue();
        } else {
            value = middlewareRoomContext.f6249X.getValue();
        }
        BackendGeneratedData value2 = value;
        if (LIVE_BACKEND_FAIL_FIX.INSTANCE.getValue().booleanValue() && value2 == null) {
            IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            value2 = (iRoomModuleService == null || (preEnterRoomManager = iRoomModuleService.getPreEnterRoomManager()) == null || (preEnterRoomBackendData = preEnterRoomManager.getPreEnterRoomBackendData(j)) == null) ? null : preEnterRoomBackendData.getValue();
        }
        if (LIVE_BACKEND_FIX.INSTANCE.getValue().booleanValue()) {
            if (value2 != null) {
                Long typedRoomId = value2.getTypedRoomId(cls);
                if ((typedRoomId == null || typedRoomId.longValue() != j) && !z2) {
                    if (typedRoomId == null || typedRoomId.longValue() != 0) {
                        if (cls != null) {
                            simpleName = cls.getSimpleName();
                        } else {
                            simpleName = "BackendTag";
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("current room: ");
                        sb.append(j);
                        sb.append(", straightly get backend data's: ");
                        sb.append(typedRoomId);
                        ALogger.i(simpleName, StringBuilderCache.release(sb));
                    }
                    consumer.accept(null);
                    return;
                }
                consumer.accept(value2);
                return;
            }
            if (lifecycleOwner != null) {
                if (!z) {
                    ((InterfaceC918970Zue) middlewareRoomContext.j50().onValueChanged().as(C1634230sWI.LJFF(lifecycleOwner))).LIZJ(new AConsumerS109S0100000_22((Function1) new ALambdaS2S0210100_22(cls, (Class<Object>) j, (long) z2, (boolean) consumer, (Consumer<BackendGeneratedData>) 0), 62), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(consumer, (Consumer<BackendGeneratedData>) 162), 62));
                    return;
                } else {
                    ((InterfaceC918970Zue) middlewareRoomContext.f6249X.as(C1634230sWI.LJFF(lifecycleOwner))).LIZJ(new AConsumerS109S0100000_22((Function1) new ALambdaS2S0210100_22(cls, (Class<Object>) j, (long) z2, (boolean) consumer, (Consumer<BackendGeneratedData>) 1), 62), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(consumer, (Consumer<BackendGeneratedData>) 163), 62));
                    return;
                }
            }
            if (compositeDisposable == null) {
                return;
            }
            if (!z) {
                Disposable disposableSubscribe = middlewareRoomContext.j50().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS2S0210100_22(cls, (Class<Object>) j, (long) z2, (boolean) consumer, (Consumer<BackendGeneratedData>) 2), 62), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(consumer, (Consumer<BackendGeneratedData>) 164), 62));
                if (disposableSubscribe == null) {
                    return;
                }
                RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
                return;
            }
            Disposable disposableSubscribe2 = middlewareRoomContext.f6249X.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS2S0210100_22(cls, (Class<Object>) j, (long) z2, (boolean) consumer, (Consumer<BackendGeneratedData>) 3), 62), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(consumer, (Consumer<BackendGeneratedData>) 165), 62));
            if (disposableSubscribe2 == null) {
                return;
            }
            RxUtilKt.LIZIZ(disposableSubscribe2, compositeDisposable);
            return;
        }
        if (value2 != null) {
            consumer.accept(value2);
            return;
        }
        if (lifecycleOwner != null) {
            if (!z) {
                ((InterfaceC918970Zue) middlewareRoomContext.j50().onValueChanged().as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(new AConsumerS109S0100000_22((Function1) new ALambdaS899S0100000_15(consumer, (Consumer<BackendGeneratedData>) 382), 62));
                return;
            } else {
                ((InterfaceC918970Zue) middlewareRoomContext.f6249X.as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(consumer, (Consumer<BackendGeneratedData>) 172), 62));
                return;
            }
        }
        if (compositeDisposable == null) {
            return;
        }
        if (!z) {
            Disposable disposableSubscribe3 = middlewareRoomContext.j50().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS899S0100000_15(consumer, (Consumer<BackendGeneratedData>) 383), 62));
            if (disposableSubscribe3 == null) {
                return;
            }
            RxUtilKt.LIZIZ(disposableSubscribe3, compositeDisposable);
            return;
        }
        Disposable disposableSubscribe4 = middlewareRoomContext.f6249X.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(consumer, (Consumer<BackendGeneratedData>) 173), 62));
        if (disposableSubscribe4 == null) {
            return;
        }
        RxUtilKt.LIZIZ(disposableSubscribe4, compositeDisposable);
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils
    public final <T> void runBackend(long j, Object obj, Class<T> cls, Function0<Unit> function0, Function2<? super Long, ? super String, Unit> function2, Function3<? super T, ? super BackendGeneratedData, ? super BackendItem, Unit> function3, Function3<? super List<? extends T>, ? super BackendGeneratedData, ? super BackendItem, Unit> function32, LifecycleOwner lifecycleOwner, CompositeDisposable compositeDisposable, boolean z, boolean z2, boolean z3) throws JSONException {
        MiddlewareRoomContext middlewareRoomContextLIZ;
        if (!(obj instanceof MiddlewareRoomContext) || (middlewareRoomContextLIZ = (MiddlewareRoomContext) obj) == null) {
            MiddlewareRoomContext.y8.getClass();
            middlewareRoomContextLIZ = C04YF.LIZ(j, null);
        }
        if (middlewareRoomContextLIZ == null) {
            if (function0 != null) {
                function0.invoke();
            }
            ALogger.i("LiveRoomBackendUtils", "RoomContext is null");
            return;
        }
        if (!LIVE_BACKEND_ANCHOR_SWITCH.INSTANCE.getValue().booleanValue() && middlewareRoomContextLIZ.isAnchor().getValue().booleanValue()) {
            if (function0 != null) {
                function0.invoke();
            }
            ALogger.i("LiveRoomBackendUtils", "anchor backend switch is closed");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("room_id = ");
        sb.append(j);
        sb.append(" dataContext = ");
        sb.append(middlewareRoomContextLIZ.hashCode());
        ALogger.i("LiveRoomBackendUtils", StringBuilderCache.release(sb));
        if (LIVE_BACKEND_COMPATIBLE_OPTIMIZE.INSTANCE.getValue().booleanValue()) {
            if (function3 != null) {
                if (LIVE_ROOM_BACKEND.INSTANCE.getValue().getEnable() && z) {
                    if (LIVE_CHUNK_BACKEND_ENABLE.INSTANCE.getValue().booleanValue()) {
                        LJ(cls, middlewareRoomContextLIZ, new AConsumerS46S0400000_22(cls, function0, function2, function3, 0), lifecycleOwner, compositeDisposable, j, z2, z3);
                    } else {
                        LJFF(cls, middlewareRoomContextLIZ, new AConsumerS46S0400000_22(cls, function0, function2, function3, 1), lifecycleOwner, compositeDisposable, j, z2, z3);
                    }
                } else if (function0 != null) {
                    function0.invoke();
                }
            }
            if (function32 != null) {
                if (middlewareRoomContextLIZ.isBackendToInterface().getValue().booleanValue()) {
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                } else {
                    if (LIVE_ROOM_BACKEND.INSTANCE.getValue().getEnable() && z) {
                        if (LIVE_CHUNK_BACKEND_ENABLE.INSTANCE.getValue().booleanValue()) {
                            LJ(cls, middlewareRoomContextLIZ, new AConsumerS46S0400000_22(cls, function0, function2, function32, 2), lifecycleOwner, compositeDisposable, j, z2, z3);
                            return;
                        } else {
                            LJFF(cls, middlewareRoomContextLIZ, new AConsumerS46S0400000_22(cls, function0, function2, function32, 3), lifecycleOwner, compositeDisposable, j, z2, z3);
                            return;
                        }
                    }
                    if (function0 == null) {
                        return;
                    }
                    function0.invoke();
                    return;
                }
            }
            return;
        }
        if (function0 != null) {
            function0.invoke();
        }
    }
}
