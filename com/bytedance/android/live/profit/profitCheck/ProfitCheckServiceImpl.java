package com.bytedance.android.live.profit.profitCheck;

import X.C07VH;
import X.C1234820i85;
import X.C1486800ogV;
import X.C1642840skB;
import X.C1642880skF;
import X.C1642910skI;
import X.C1642940skL;
import X.C1642970skO;
import X.C17O1;
import X.C460901k4;
import X.C946800adX;
import X.InterfaceC1413680mmZ;
import X.InterfaceC1486810ogW;
import X.InterfaceC1642850skC;
import Y.AConsumerS119S0100000_32;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.privilege.ProfitCheckConfig;
import com.bytedance.android.live.profit.privilege.model.ProfitCheckType;
import com.bytedance.android.live.profit.privilege.model.ReportType;
import com.bytedance.android.live.revenue.platform.trace.api.ProductId;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.BackpressureStrategy;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS306S0300000_32;
import kotlin.jvm.internal.ALambdaS98S1300000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class ProfitCheckServiceImpl implements InterfaceC1413680mmZ, C07VH {
    public static final /* synthetic */ int h = 0;
    public final C17O1 a;
    public final InterfaceC1486810ogW b;
    public final List<C1642940skL> c;
    public final TransmitHandler d;
    public final PublishSubject<Function0<Unit>> e;
    public final CompositeDisposable f;
    public final ReentrantLock g;

    @Override // X.C07VH
    public final void onStop() {
        ((CopyOnWriteArrayList) this.c).clear();
        this.f.clear();
        QmiHandler.removeCallbacksAndMessages2(this.d, null);
    }

    @Override // X.C07VH
    public final void onStart() {
        RxUtilKt.LIZIZ(this.e.toFlowable(BackpressureStrategy.BUFFER).observeOn(Schedulers.io()).subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(31), 53), new AConsumerS119S0100000_32((Function1) AFLambdaS388S0000000_30.get$arr$(250), 53)), this.f);
    }

    public static Map LIZ(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("consume_time", Long.valueOf(C946800adX.LIZIZ()));
        Object obj = map.get("to_user_id");
        if (obj != null) {
            linkedHashMap.put("to_user_id", obj);
        }
        return linkedHashMap;
    }

    public final Map<String, String> LIZLLL(Map<String, String> map) {
        String ownerUserIdString;
        String string;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IRoom room = this.a.getRoom();
        String str = "0";
        if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
            ownerUserIdString = "0";
        }
        linkedHashMap.put("anchor_id", ownerUserIdString);
        linkedHashMap.put("user_id", this.b.getCurrentUserId());
        IRoom room2 = this.a.getRoom();
        if (room2 != null && (string = Long.valueOf(room2.getId()).toString()) != null) {
            str = string;
        }
        linkedHashMap.put("room_id", str);
        linkedHashMap.putAll(map);
        return linkedHashMap;
    }

    @Override // X.InterfaceC1413680mmZ
    public final void LLLI(Map requestParam, ProfitCheckConfig profitCheckConfigArg) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        Intrinsics.checkNotNullParameter(profitCheckConfigArg, "profitCheckConfigArg");
        if (!profitCheckConfigArg.getNeedReport()) {
            return;
        }
        this.e.onNext(new ALambdaS306S0300000_32(profitCheckConfigArg, (ProfitCheckConfig) this, (ProfitCheckServiceImpl) requestParam, (Map<String, String>) 6));
    }

    public ProfitCheckServiceImpl(C17O1 roomService, InterfaceC1486810ogW userService) {
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(userService, "userService");
        this.a = roomService;
        this.b = userService;
        this.c = new CopyOnWriteArrayList();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ProfitCheckServiceImpl_<init>_handler");
        this.d = transmitHandler;
        PublishSubject<Function0<Unit>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.e = publishSubjectCreate;
        this.f = new CompositeDisposable();
        this.g = new ReentrantLock(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3, types: [org.json.JSONObject] */
    public static void LJIIIZ(C1642940skL c1642940skL, Map map) throws JSONException {
        Map map2;
        C1642910skI c1642910skI = new C1642910skI(c1642940skL.LIZ.LIZ, "default");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        C1642840skB c1642840skB = new C1642840skB(c1642910skI, jSONObject2, jSONObject3, jSONObject);
        C1642910skI c1642910skI2 = c1642840skB.LIZ;
        String str = c1642940skL.LIZLLL.get("anchor_id");
        if (str != null) {
            c1642910skI2.LIZ(str);
        }
        String str2 = c1642940skL.LIZLLL.get("user_id");
        if (str2 != null) {
            c1642910skI2.LJI(str2);
        }
        String str3 = c1642940skL.LIZLLL.get("room_id");
        if (str3 != null) {
            c1642910skI2.LIZLLL(str3);
        }
        String str4 = c1642940skL.LIZLLL.get("trace_id");
        if (str4 != null) {
            c1642910skI2.LJFF(str4);
        }
        String str5 = c1642940skL.LIZLLL.get("log_id");
        if (str5 != null) {
            c1642910skI2.LIZIZ(str5);
        }
        Map<String, Object> index = c1642940skL.LJ;
        c1642910skI2.getClass();
        Intrinsics.checkNotNullParameter(index, "index");
        c1642910skI2.LIZ.LJIIJJI = index;
        c1642910skI2.LIZJ(ProductId.REVENUE_PROFIT_CHECK);
        C1642880skF c1642880skF = new C1642880skF(c1642840skB.LIZLLL);
        for (Map.Entry entry : map.entrySet()) {
            String str6 = (String) entry.getKey();
            Object value = entry.getValue();
            if ((value instanceof Map) && (map2 = (Map) value) != null) {
                value = new JSONObject();
                for (Map.Entry entry2 : map2.entrySet()) {
                    C460901k4.LIZ(value, String.valueOf(entry2.getKey()), entry2.getValue());
                }
            }
            c1642880skF.LIZ(str6, value);
        }
        ((InterfaceC1642850skC) C1486800ogV.LIZ(InterfaceC1642850skC.class)).T0(c1642910skI.LIZ, jSONObject2, jSONObject3, jSONObject);
    }

    public final void LJIIJ(C1642940skL c1642940skL, Map<String, ? extends Object> map, long j) throws JSONException {
        String string;
        long jLIZIZ = C946800adX.LIZIZ();
        IRoom room = this.a.getRoom();
        if (room != null) {
            string = Long.valueOf(room.getId()).toString();
        } else {
            string = null;
        }
        String currentUserId = this.b.getCurrentUserId();
        if (c1642940skL.LIZJ >= jLIZIZ && Intrinsics.areEqual(c1642940skL.LIZLLL.get("room_id"), string) && Intrinsics.areEqual(c1642940skL.LIZLLL.get("user_id"), currentUserId)) {
            Map<String, Object> map2 = c1642940skL.LJ;
            map2.put("collect_time", Long.valueOf(C946800adX.LIZIZ()));
            map2.put("report_time", Long.valueOf(C946800adX.LIZIZ()));
            map2.put("unique_id", Long.valueOf(j));
            LJIIIZ(c1642940skL, map);
        }
    }

    @Override // X.InterfaceC1413680mmZ
    public final void z(ProfitCheckType type, Map<String, ? extends Object> data, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        if (type.getLocalReport()) {
            C1234820i85 c1234820i85 = new C1234820i85(type.getTypeName(), type.getIndex());
            ReportType.Companion.getClass();
            ReportType reportTypeLIZ = C1642970skO.LIZ(0L);
            Map<String, String> mapLIZLLL = LIZLLL(new LinkedHashMap());
            if (str != null) {
                mapLIZLLL.put("trace_id", str);
            }
            LJIIIZ(new C1642940skL(c1234820i85, reportTypeLIZ, Long.MAX_VALUE, mapLIZLLL, LIZ(new LinkedHashMap())), data);
            return;
        }
        this.e.onNext(new ALambdaS98S1300000_32(type, (ProfitCheckType) this, (ProfitCheckServiceImpl) data, (Map<String, ? extends Object>) str, (String) 0));
    }
}
