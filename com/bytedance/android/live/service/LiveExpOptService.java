package com.bytedance.android.live.service;

import X.C06FY;
import X.C1408310mdu;
import X.C1620890sAm;
import X.C1620930sAq;
import X.C1620950sAs;
import X.C1620980sAv;
import X.C1621020sAz;
import X.C1627510sLS;
import X.C313670CBe;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1611180rv7;
import X.InterfaceC1620800sAd;
import X.InterfaceC1620880sAl;
import X.InterfaceC1620900sAn;
import X.InterfaceC1621030sB0;
import X.InterfaceC1621060sB3;
import X.InterfaceC1621500sBl;
import Y.AActionS572S0100000_6;
import com.bytedance.android.live.LiveExpPushHelper;
import com.bytedance.android.live.context.LiveExpRoomContext;
import com.bytedance.android.live.context.NewExpContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.observer.ExpBizPerfObserver;
import com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService;
import com.bytedance.android.live.room.api.experience.service.ILiveExpOptService;
import com.bytedance.android.live.room.api.experience.service.ILiveTopSpeedExpService;
import com.bytedance.android.live.room.api.experience.utils.PlatformExpUtils;
import com.bytedance.android.live.room.api.playopt.topspeed.TopSpeedModeUtils;
import com.bytedance.android.live.tetris.ExpPushServiceWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS255S0300000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public class LiveExpOptService implements ILiveExpOptService {
    public Disposable consumeStatusDp;
    public NewExpContext newExpCtx;

    @Override // com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService
    public LayerDescriptor<? extends MiddlewareBaseLayerContext> getExpPushTetrisDesc() {
        return new C06FY<MiddlewareBaseLayerContext>() { // from class: X.06XH
            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return ExpPushServiceWidget.class;
            }

            @Override // X.C06FY, X.C06LK
            public final boolean loadAsync() {
                Object value = PlatformExpUtils.LIZIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return ((C1611310rvK) value).LIZJ();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getExpPushServiceWidget();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (!PlatformExpUtils.LIZ() || DataCenterMiddlewareExKt.isMiddlewareAnchor(layerContext2.getDataCenter(), false)) {
                    return false;
                }
                return true;
            }
        };
    }

    public LiveExpOptService() {
        ServiceManager.registerService(ILiveExpOptService.class, this);
        ServiceManager.registerService(ILiveExpMiddlewareService.class, this);
    }

    private final InterfaceC1620880sAl getExpCtx() {
        if (PlatformExpUtils.LIZIZ()) {
            return this.newExpCtx;
        }
        return LiveExpRoomContext.Companion.LIZ();
    }

    @Override // com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService
    public InterfaceC1621030sB0 dispatcher() {
        InterfaceC1620880sAl expCtx = getExpCtx();
        if (expCtx != null) {
            return expCtx.wP();
        }
        return null;
    }

    @Override // com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService
    public void showExpOptDialog() {
        RxBus.LIZJ().LIZ(new C1621020sAz());
    }

    @Override // com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService
    public void showWIFISwitch4GPush() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        if (interfaceC1591810rPsLJ != null && (room = interfaceC1591810rPsLJ.getRoom()) != null && (value = room.getValue()) != null) {
            final long roomId = value.getRoomId();
            if (C1408310mdu.LIZ.getValue().booleanValue()) {
                GlobalHandler.LJFF(new Runnable() { // from class: X.0sBG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Lazy lazy = LiveExpPushHelper.LIZ;
                        LiveExpPushHelper.LIZJ(String.valueOf(roomId));
                    }
                });
            }
        }
    }

    @Override // com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService
    public void checkResetPerfWhenRoomExit() {
        Collection collectionValues;
        NewExpContext newExpContext = this.newExpCtx;
        if (newExpContext != null) {
            Map<InterfaceC1611180rv7, Pair<ExpBizPerfObserver, Disposable>> map = newExpContext.j;
            if (map != null && (collectionValues = ((LinkedHashMap) map).values()) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Pair) it.next()).getFirst());
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    newExpContext.Zk1((ExpBizPerfObserver) it2.next());
                }
            }
            newExpContext.g = false;
        }
    }

    @Override // com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService
    public void shouldResetPerfBySwitchClose(boolean z) {
        NewExpContext newExpContext = this.newExpCtx;
        if (newExpContext != null) {
            newExpContext.g = z;
        }
    }

    private final Object useExpContext(Function1<? super InterfaceC1620880sAl, Unit> function1) {
        if (PlatformExpUtils.LIZIZ()) {
            NewExpContext newExpContext = this.newExpCtx;
            if (newExpContext != null) {
                function1.invoke(newExpContext);
                return newExpContext;
            }
            return null;
        }
        LiveExpRoomContext.Companion.LIZIZ(function1);
        return Unit.INSTANCE;
    }

    @Override // com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService
    public void handleResult(InterfaceC1621500sBl<? extends Object> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(result, (InterfaceC1621500sBl<? extends Object>) 113);
        if (PlatformExpUtils.LIZIZ()) {
            NewExpContext newExpContext = this.newExpCtx;
            if (newExpContext != null) {
                aLambdaS916S0100000_32.invoke(newExpContext);
                return;
            }
            return;
        }
        LiveExpRoomContext.Companion.LIZIZ(aLambdaS916S0100000_32);
    }

    @Override // com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService
    public void processSource(InterfaceC1621060sB3 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(source, 114);
        if (PlatformExpUtils.LIZIZ()) {
            NewExpContext newExpContext = this.newExpCtx;
            if (newExpContext != null) {
                aLambdaS916S0100000_32.invoke(newExpContext);
                return;
            }
            return;
        }
        LiveExpRoomContext.Companion.LIZIZ(aLambdaS916S0100000_32);
    }

    @Override // com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService
    public void launch(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveExpOptService#launch, tag:");
        sb.append(i);
        ALogger.i("LiveExpOptLog", StringBuilderCache.release(sb));
        Disposable disposable = this.consumeStatusDp;
        if (disposable != null) {
            disposable.dispose();
        }
        this.consumeStatusDp = PlatformExpUtils.LJ();
        NewExpContext newExpContext = this.newExpCtx;
        if (newExpContext != null) {
            newExpContext.release();
        }
        NewExpContext newExpContext2 = new NewExpContext(i);
        newExpContext2.b.start();
        this.newExpCtx = newExpContext2;
    }

    @Override // com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService
    public void stop(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveExpOptService#stop, tag:");
        sb.append(i);
        ALogger.i("LiveExpOptLog", StringBuilderCache.release(sb));
        Disposable disposable = this.consumeStatusDp;
        if (disposable != null) {
            disposable.dispose();
        }
        NewExpContext newExpContext = this.newExpCtx;
        if (newExpContext != null && newExpContext.c == i) {
            newExpContext.release();
        }
    }

    @Override // com.bytedance.android.live.room.api.experience.service.ILiveExpOptService
    public C1627510sLS initRoomExpContext(DataCenter dataCenter, MiddlewareRoomContext roomContext) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        LiveExpRoomContext liveExpRoomContext = new LiveExpRoomContext(roomContext, dataCenter);
        liveExpRoomContext.Zk1();
        return liveExpRoomContext;
    }

    @Override // com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService
    public void unregisterExpBizListener(InterfaceC1611180rv7 scene, InterfaceC1620800sAd listener) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (TopSpeedModeUtils.LIZ()) {
            ILiveTopSpeedExpService iLiveTopSpeedExpService = (ILiveTopSpeedExpService) ServiceManager.getService(ILiveTopSpeedExpService.class);
            if (iLiveTopSpeedExpService != null) {
                iLiveTopSpeedExpService.unregisterExpBizListener(scene, listener);
                return;
            }
            return;
        }
        ALambdaS505S0200000_32 aLambdaS505S0200000_32 = new ALambdaS505S0200000_32(scene, listener, 23);
        if (PlatformExpUtils.LIZIZ()) {
            NewExpContext newExpContext = this.newExpCtx;
            if (newExpContext == null) {
                return;
            }
            aLambdaS505S0200000_32.invoke(newExpContext);
            return;
        }
        LiveExpRoomContext.Companion.LIZIZ(aLambdaS505S0200000_32);
    }

    @Override // com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService
    public InterfaceC1620900sAn getSceneState(DataCenter dataCenter, InterfaceC1611180rv7 scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (dataCenter != null && DataCenterExtensionsKt.isAnchor(dataCenter, false)) {
            InterfaceC1620900sAn.LIZ.getClass();
            return C1620890sAm.LIZIZ;
        }
        if (TopSpeedModeUtils.LIZ()) {
            ILiveTopSpeedExpService iLiveTopSpeedExpService = (ILiveTopSpeedExpService) ServiceManager.getService(ILiveTopSpeedExpService.class);
            if (iLiveTopSpeedExpService != null && iLiveTopSpeedExpService.isDegradingForScene(scene)) {
                C1620980sAv c1620980sAv = new C1620980sAv();
                c1620980sAv.LIZIZ = true;
                return c1620980sAv;
            }
            InterfaceC1620900sAn.LIZ.getClass();
            return C1620890sAm.LIZIZ;
        }
        C1620930sAq c1620930sAq = C1620950sAs.LIZIZ;
        if (c1620930sAq != null) {
            ExpBizPerfObserver expBizPerfObserver = new ExpBizPerfObserver(scene, null);
            expBizPerfObserver.LIZIZ(c1620930sAq);
            C1620980sAv c1620980sAv2 = new C1620980sAv();
            c1620980sAv2.LIZIZ = expBizPerfObserver.LIZJ;
            return c1620980sAv2;
        }
        InterfaceC1620900sAn.LIZ.getClass();
        return C1620890sAm.LIZIZ;
    }

    @Override // com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService
    public Disposable registerExpBizListener(InterfaceC1611180rv7 scene, InterfaceC1620800sAd listener) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (TopSpeedModeUtils.LIZ()) {
            ILiveTopSpeedExpService iLiveTopSpeedExpService = (ILiveTopSpeedExpService) ServiceManager.getService(ILiveTopSpeedExpService.class);
            if (iLiveTopSpeedExpService != null) {
                iLiveTopSpeedExpService.registerExpBizListener(scene, listener);
            }
        } else {
            ALambdaS255S0300000_32 aLambdaS255S0300000_32 = new ALambdaS255S0300000_32(scene, (InterfaceC1611180rv7) listener, (InterfaceC1620800sAd) objectRef, (Ref.ObjectRef<Function0<Unit>>) 6);
            if (PlatformExpUtils.LIZIZ()) {
                NewExpContext newExpContext = this.newExpCtx;
                if (newExpContext != null) {
                    aLambdaS255S0300000_32.invoke(newExpContext);
                }
            } else {
                LiveExpRoomContext.Companion.LIZIZ(aLambdaS255S0300000_32);
            }
        }
        Disposable disposableLIZ = Disposables.LIZ(new AActionS572S0100000_6(objectRef, 3));
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
        return disposableLIZ;
    }
}
