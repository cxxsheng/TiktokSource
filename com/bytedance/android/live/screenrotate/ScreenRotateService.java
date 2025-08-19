package com.bytedance.android.live.screenrotate;

import X.C04KD;
import X.C04L5;
import X.C04L6;
import X.C04Y7;
import X.C07N6;
import X.C07R0;
import X.C07VK;
import X.C07VR;
import X.C1139004Qv;
import X.C1627510sLS;
import X.C183Q;
import X.C1EMI;
import X.InterfaceC1903207Qt;
import X.InterfaceC1903307Qu;
import Y.AActionS406S0200000_3;
import Y.AActionS571S0100000_3;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService;
import com.bytedance.android.live.room.api.screenrotation.entrance.IRotateEntrance;
import com.bytedance.android.live.room.api.screenrotation.rotate.RotateInnerRequest;
import com.bytedance.android.live.screenrotate.config.ConfigChangeHandler;
import com.bytedance.android.live.screenrotate.rotate.ScreenRotateContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.util.IScreenRotateMonitor;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ScreenRotateService implements IScreenRotateService {
    @Override // com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService
    public C04L5 configHandler() {
        return ConfigChangeHandler.LIZ;
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService
    public InterfaceC1903207Qt entranceVisibleNotify() {
        return new InterfaceC1903207Qt() { // from class: X.07Qo
            public static final PublishSubject<IRotateEntrance> LIZIZ;
            public static final PublishSubject LIZJ;

            @Override // X.InterfaceC1903207Qt
            public final PublishSubject LIZIZ() {
                return LIZJ;
            }

            static {
                PublishSubject<IRotateEntrance> publishSubjectCreate = PublishSubject.create();
                Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
                LIZIZ = publishSubjectCreate;
                LIZJ = publishSubjectCreate;
            }

            @Override // X.InterfaceC1903207Qt
            public final void LIZ() {
                C079Q entrance = C079Q.LIZ;
                Intrinsics.checkNotNullParameter(entrance, "entrance");
                SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                simpleAlogArgsBuilder.LIZLLL("EntranceVisibleNotify");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyVisibilityChange by entrance [");
                sb.append(entrance);
                sb.append(']');
                simpleAlogArgsBuilder.LIZJ(StringBuilderCache.release(sb));
                C07R0.LIZ(simpleAlogArgsBuilder.LIZIZ());
                LIZIZ.onNext(entrance);
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService
    public C04KD rotateHandler() {
        return new C04KD() { // from class: X.07VI
            @Override // X.C04KD
            public final void LIZ(InterfaceC1903307Qu session, RotateInnerRequest request) {
                List<C04KD> listEmptyList;
                C07VK c07vkBw0;
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(request, "request");
                RoomContext roomContextLIZ = session.LIZ();
                Intrinsics.checkNotNull(roomContextLIZ, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.RoomContext");
                C07VR c07vrLIZ = C07US.LIZ(roomContextLIZ);
                if (c07vrLIZ == null || (c07vkBw0 = c07vrLIZ.Bw0()) == null || (listEmptyList = c07vkBw0.LIZ) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                for (C04KD c04kd : CollectionsKt___CollectionsKt.plus((Collection<? extends Object>) listEmptyList, request.LJFF.getValue())) {
                    if (c04kd != null) {
                        c04kd.LIZ(session, request);
                    }
                }
            }

            @Override // X.C04KD
            public final void LIZIZ(InterfaceC1903307Qu session, RotateInnerRequest request) {
                List<C04KD> listEmptyList;
                C07VK c07vkBw0;
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(request, "request");
                RoomContext roomContextLIZ = session.LIZ();
                Intrinsics.checkNotNull(roomContextLIZ, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.RoomContext");
                C07VR c07vrLIZ = C07US.LIZ(roomContextLIZ);
                if (c07vrLIZ == null || (c07vkBw0 = c07vrLIZ.Bw0()) == null || (listEmptyList = c07vkBw0.LIZ) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                for (C04KD c04kd : CollectionsKt___CollectionsKt.plus((Collection<? extends Object>) listEmptyList, request.LJFF.getValue())) {
                    if (c04kd != null) {
                        c04kd.LIZIZ(session, request);
                    }
                    SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                    simpleAlogArgsBuilder.LIZLLL("ScreenRotateHandler");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("beforeRotate for handler--");
                    sb.append(c04kd);
                    simpleAlogArgsBuilder.LIZJ(StringBuilderCache.release(sb));
                    C07R0.LIZ(simpleAlogArgsBuilder.LIZIZ());
                }
            }

            @Override // X.C04KD
            public final boolean LIZLLL(InterfaceC1903307Qu session, RotateInnerRequest request) {
                List<C04KD> listEmptyList;
                C07VK c07vkBw0;
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(request, "request");
                RoomContext roomContextLIZ = session.LIZ();
                Intrinsics.checkNotNull(roomContextLIZ, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.RoomContext");
                C07VR c07vrLIZ = C07US.LIZ(roomContextLIZ);
                if (c07vrLIZ == null || (c07vkBw0 = c07vrLIZ.Bw0()) == null || (listEmptyList = c07vkBw0.LIZ) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                List<C04KD> listPlus = CollectionsKt___CollectionsKt.plus((Collection<? extends Object>) listEmptyList, request.LJFF.getValue());
                if (!(listPlus instanceof Collection) || !listPlus.isEmpty()) {
                    for (C04KD c04kd : listPlus) {
                        if (c04kd != null && c04kd.LIZLLL(session, request)) {
                            SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                            simpleAlogArgsBuilder.LIZLLL("ScreenRotateHandler");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("force rotate by handler--");
                            sb.append(c04kd);
                            simpleAlogArgsBuilder.LIZJ(StringBuilderCache.release(sb));
                            C07R0.LIZ(simpleAlogArgsBuilder.LIZIZ());
                            return true;
                        }
                    }
                }
                return false;
            }

            @Override // X.C04KD
            public final void LJ(InterfaceC1903307Qu session, RotateInnerRequest request) {
                List<C04KD> listEmptyList;
                C07VK c07vkBw0;
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(request, "request");
                RoomContext roomContextLIZ = session.LIZ();
                Intrinsics.checkNotNull(roomContextLIZ, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.RoomContext");
                C07VR c07vrLIZ = C07US.LIZ(roomContextLIZ);
                if (c07vrLIZ == null || (c07vkBw0 = c07vrLIZ.Bw0()) == null || (listEmptyList = c07vkBw0.LIZ) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                for (C04KD c04kd : CollectionsKt___CollectionsKt.plus((Collection<? extends Object>) listEmptyList, request.LJFF.getValue())) {
                    if (c04kd != null) {
                        c04kd.LJ(session, request);
                    }
                    SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                    simpleAlogArgsBuilder.LIZLLL("ScreenRotateHandler");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("afterRotate for handler--");
                    sb.append(c04kd);
                    simpleAlogArgsBuilder.LIZJ(StringBuilderCache.release(sb));
                    C07R0.LIZ(simpleAlogArgsBuilder.LIZIZ());
                }
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService
    public C04L6 rotateInterceptor() {
        return new C04L6() { // from class: X.07Ub
            @Override // X.C04L6
            public final String getTag() {
                return "RotateInterceptor";
            }

            @Override // X.C04L6
            public final boolean LIZ(InterfaceC1903307Qu session, RotateInnerRequest request) {
                C07VR c07vrLIZ;
                C07VK c07vkBw0;
                List<C04L6> list;
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(request, "request");
                RoomContext roomContextLIZ = session.LIZ();
                if ((roomContextLIZ instanceof RoomContext) && roomContextLIZ != null && (c07vrLIZ = C07US.LIZ(roomContextLIZ)) != null && (c07vkBw0 = c07vrLIZ.Bw0()) != null && (list = c07vkBw0.LIZIZ) != null) {
                    for (Object obj : list) {
                        if (((C04L6) obj).LIZ(session, request)) {
                            if (obj != null) {
                                SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                                simpleAlogArgsBuilder.LIZLLL("RotateInterceptor");
                                simpleAlogArgsBuilder.LIZJ("转屏被拦截了");
                                C07R0.LIZ(simpleAlogArgsBuilder.LIZIZ());
                                return true;
                            }
                            return false;
                        }
                    }
                    return false;
                }
                return false;
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.api.IMiddlewareScreenRotateService
    public C04Y7 rotation() {
        return C1EMI.LIZ;
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService
    public C04L6 paidLiveRotateInterceptor() {
        C07VK c07vkBw0;
        List<C04L6> list;
        ScreenRotateContext.i.getClass();
        C07VR c07vrLIZ = ScreenRotateContext.Companion.LIZ(null);
        if (c07vrLIZ == null || (c07vkBw0 = c07vrLIZ.Bw0()) == null || (list = c07vkBw0.LIZIZ) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((C04L6) obj).getTag(), "paid_live")) {
                arrayList.add(obj);
            }
        }
        return (C04L6) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService
    public C07VR rotateContext(DataCenter dataCenter) {
        ScreenRotateContext.i.getClass();
        return ScreenRotateContext.Companion.LIZIZ(dataCenter);
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService
    public void registerRotateHandler(C04KD handler) {
        C07VK c07vkBw0;
        Intrinsics.checkNotNullParameter(handler, "handler");
        ScreenRotateContext.i.getClass();
        C07VR c07vrLIZ = ScreenRotateContext.Companion.LIZ(null);
        if (c07vrLIZ != null && (c07vkBw0 = c07vrLIZ.Bw0()) != null) {
            c07vkBw0.LIZ(handler);
        }
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService
    public void registerRotateInterceptor(C04L6 interceptor) {
        C07VK c07vkBw0;
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ScreenRotateContext.i.getClass();
        C07VR c07vrLIZ = ScreenRotateContext.Companion.LIZ(null);
        if (c07vrLIZ != null && (c07vkBw0 = c07vrLIZ.Bw0()) != null) {
            c07vkBw0.LIZIZ(interceptor);
        }
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService
    public IScreenRotateMonitor rotateMonitor(DataCenter dataCenter) {
        ScreenRotateContext.i.getClass();
        C07VR c07vrLIZIZ = ScreenRotateContext.Companion.LIZIZ(dataCenter);
        if (c07vrLIZIZ != null) {
            return c07vrLIZIZ.getMonitor();
        }
        return null;
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService
    public void unregisterOnGlobalConfigChanged(C07N6 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Disposable disposable = (Disposable) ((ConcurrentHashMap) ConfigChangeHandler.LIZIZ).get(action);
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService
    public void unregisterRotateHandler(C04KD handler) {
        C07VK c07vkBw0;
        Intrinsics.checkNotNullParameter(handler, "handler");
        ScreenRotateContext.i.getClass();
        C07VR c07vrLIZ = ScreenRotateContext.Companion.LIZ(null);
        if (c07vrLIZ != null && (c07vkBw0 = c07vrLIZ.Bw0()) != null) {
            c07vkBw0.LIZJ(handler);
        }
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService
    public void unregisterRotateInterceptor(C04L6 interceptor) {
        C07VK c07vkBw0;
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ScreenRotateContext.i.getClass();
        C07VR c07vrLIZ = ScreenRotateContext.Companion.LIZ(null);
        if (c07vrLIZ != null && (c07vkBw0 = c07vrLIZ.Bw0()) != null) {
            c07vkBw0.LIZLLL(interceptor);
        }
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService
    public Disposable registerGlobalOnConfigChanged(C07N6 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ConfigChangeHandler.LIZIZ;
        Disposable disposable = (Disposable) concurrentHashMap.get(action);
        if (disposable == null) {
            Disposable disposableLIZ = Disposables.LIZ(new AActionS406S0200000_3(concurrentHashMap, action, 0));
            Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
            concurrentHashMap.put(action, disposableLIZ);
            return disposableLIZ;
        }
        return disposable;
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService
    public Disposable registerOnConfigChanged(DataCenter dataCenter, C07N6 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ConfigChangeHandler.LIZ.getClass();
        return ConfigChangeHandler.LIZIZ(dataCenter, action);
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService
    public void unregisterOnConfigChanged(DataCenter dataCenter, C07N6 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ConfigChangeHandler.LIZ.getClass();
        ConfigChangeHandler.LIZJ(dataCenter, action);
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService
    public InterfaceC1903307Qu rotateSession(DataCenter dataCenter, RoomContext roomContext) {
        InterfaceC1903307Qu interfaceC1903307QuG80;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        ScreenRotateContext.i.getClass();
        C07VR c07vrLIZ = ScreenRotateContext.Companion.LIZ(roomContext);
        if (c07vrLIZ == null || (interfaceC1903307QuG80 = c07vrLIZ.G80()) == null) {
            return new C1139004Qv(dataCenter, roomContext);
        }
        return interfaceC1903307QuG80;
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService
    public C1627510sLS initRotateContext(DataCenter dataCenter, RoomContext roomContext) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        ScreenRotateContext screenRotateContext = new ScreenRotateContext(roomContext, dataCenter);
        SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
        simpleAlogArgsBuilder.LIZLLL("ScreenRotateContext");
        simpleAlogArgsBuilder.LIZJ("rotate context init");
        C07R0.LIZ(simpleAlogArgsBuilder.LIZIZ());
        ScreenRotateContext.i.getClass();
        Intrinsics.checkNotNull(screenRotateContext, "null cannot be cast to non-null type com.bytedance.live.datacontext.DataContext");
        C183Q.LIZ(ScreenRotateContext.class, screenRotateContext);
        screenRotateContext.f.getClass();
        RxUtilKt.LIZIZ(screenRotateContext.Yk1().observeOn(AndroidSchedulers.mainThread()).subscribe(new AActionS571S0100000_3(screenRotateContext, 6)), screenRotateContext.d);
        return screenRotateContext;
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService
    public <R> R useContext(RoomContext roomContext, DataCenter dataCenter, Function1<? super C07VR, ? extends R> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ScreenRotateContext.i.getClass();
        return (R) ScreenRotateContext.Companion.LIZJ(roomContext, dataCenter, action);
    }
}
