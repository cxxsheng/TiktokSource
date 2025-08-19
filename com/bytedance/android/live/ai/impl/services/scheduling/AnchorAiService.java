package com.bytedance.android.live.ai.impl.services.scheduling;

import X.AbstractC912750Zkc;
import X.C435340GvR;
import X.C595602Dv;
import X.C638750Ouk;
import X.C912690ZkW;
import X.C912700ZkX;
import X.C912740Zkb;
import X.InterfaceC630880Oi3;
import X.InterfaceC912680ZkV;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.anchor.IAudioCallback;
import com.bytedance.android.live.ai.api.anchor.IBroadcastLifecycleListener;
import com.bytedance.android.live.ai.api.anchor.IBroadcastPreviewLifecycleListener;
import com.bytedance.android.live.ai.api.anchor.IVideoCallback;
import com.bytedance.android.live.ai.impl.services.scheduling.manager.ScheduleServiceManager;
import com.bytedance.android.live.ai.impl.services.scheduling.manager.ServiceError;
import com.bytedance.android.live.ai.impl.services.scheduling.manager.ServiceState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes16.dex */
public final class AnchorAiService implements IVideoCallback, IAudioCallback, IBroadcastPreviewLifecycleListener, IBroadcastLifecycleListener, InterfaceC630880Oi3 {
    public static final AnchorAiService a = new AnchorAiService();
    public static final ScheduleServiceManager b = new ScheduleServiceManager();
    public static final ServiceConfigurationProvider c = new ServiceConfigurationProvider();
    public static final C638750Ouk d = C595602Dv.LIZ.getValue();
    public static volatile boolean e;
    public static volatile boolean f;
    public static volatile boolean g;
    public static volatile boolean h;

    /* loaded from: classes13.dex */
    public static final class ServiceFactory {
        public static final Map<String, Function0<InterfaceC912680ZkV>> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("aweme_live_asr", AFLambdaS312S0000000_15.get$arr$(0)), TuplesKt.to("live_anchor_ocr", AFLambdaS317S0000000_19.get$arr$(71)), TuplesKt.to("porn_live_demo", AFLambdaS317S0000000_19.get$arr$(72)), TuplesKt.to("live_qr_code", AFLambdaS317S0000000_19.get$arr$(73)));
    }

    @Override // X.InterfaceC630880Oi3
    public final void LIZ() {
        g = true;
    }

    @Override // X.InterfaceC630880Oi3
    public final void LIZIZ() {
        h = false;
    }

    @Override // X.InterfaceC630880Oi3
    public final void LIZJ() {
        h = true;
    }

    @Override // X.InterfaceC630880Oi3
    public final void LJ() {
        g = false;
    }

    @Override // com.bytedance.android.live.ai.api.anchor.IBroadcastPreviewLifecycleListener
    public final void onPreviewDestroyed() {
    }

    @Override // com.bytedance.android.live.ai.api.anchor.IBroadcastPreviewLifecycleListener
    public final void onRoomStartCreate() {
    }

    @Override // com.bytedance.android.live.ai.api.anchor.IBroadcastPreviewLifecycleListener
    public final void LIZLLL() {
        System.currentTimeMillis();
        if (d.LJIIIZ()) {
            LJIIIIZZ();
        }
    }

    @Override // com.bytedance.android.live.ai.api.anchor.IBroadcastPreviewLifecycleListener
    public final void onPreviewCreated() {
        System.currentTimeMillis();
        if (d.LJIIJ()) {
            LJIIIIZZ();
        }
    }

    @Override // com.bytedance.android.live.ai.api.anchor.IBroadcastLifecycleListener
    public final void onBroadcastStarted() {
        f = true;
        b.LIZ(AFLambdaS380S0000000_22.get$arr$(19));
    }

    @Override // com.bytedance.android.live.ai.api.anchor.IBroadcastLifecycleListener
    public final void onBroadcastStopped() {
        f = false;
        b.LIZIZ(AFLambdaS380S0000000_22.get$arr$(20));
    }

    @Override // com.bytedance.android.live.ai.api.anchor.IBroadcastLifecycleListener
    public final void onRelease() {
        b.LIZJ(AFLambdaS380S0000000_22.get$arr$(21));
        e = false;
    }

    public static void LJIIIIZZ() {
        if (e) {
            return;
        }
        if (!d.LJ()) {
            LJIIJ();
            e = true;
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnchorAiService$init$1(null), 3, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0179  */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0Zlf] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJ() {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ai.impl.services.scheduling.AnchorAiService.LJIIJ():void");
    }

    public static boolean LJIIIZ(Class serviceClass) {
        C912700ZkX c912700ZkX;
        ScheduleServiceManager scheduleServiceManager = b;
        scheduleServiceManager.getClass();
        Intrinsics.checkNotNullParameter(serviceClass, "serviceClass");
        C435340GvR c435340GvR = scheduleServiceManager.LIZIZ.get(serviceClass);
        if (c435340GvR != null && (c912700ZkX = scheduleServiceManager.LIZ.get(c435340GvR)) != null && c912700ZkX.LIZ != null) {
            return true;
        }
        return false;
    }

    public static void LJFF(Map map) {
        InterfaceC912680ZkV interfaceC912680ZkVInvoke;
        AbstractC912750Zkc c912690ZkW;
        for (Map.Entry entry : map.entrySet()) {
            Object algorithmType = entry.getKey();
            if (((Boolean) entry.getValue()).booleanValue()) {
                Map<String, Function0<InterfaceC912680ZkV>> map2 = ServiceFactory.LIZ;
                Intrinsics.checkNotNullParameter(algorithmType, "algorithmType");
                Function0<InterfaceC912680ZkV> function0 = ServiceFactory.LIZ.get(algorithmType);
                if (function0 != null && (interfaceC912680ZkVInvoke = function0.invoke()) != null) {
                    ScheduleServiceManager scheduleServiceManager = b;
                    scheduleServiceManager.getClass();
                    try {
                        C435340GvR serviceId = interfaceC912680ZkVInvoke.getServiceId();
                        C912700ZkX c912700ZkX = new C912700ZkX(interfaceC912680ZkVInvoke);
                        synchronized (scheduleServiceManager) {
                            scheduleServiceManager.LIZ.put(serviceId, c912700ZkX);
                            if (interfaceC912680ZkVInvoke instanceof IAudioCallback) {
                                scheduleServiceManager.LIZJ.add(interfaceC912680ZkVInvoke);
                            }
                            if (interfaceC912680ZkVInvoke instanceof IVideoCallback) {
                                scheduleServiceManager.LIZLLL.add(interfaceC912680ZkVInvoke);
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Added service: ");
                            sb.append(serviceId);
                            sb.append(", type: ");
                            sb.append(interfaceC912680ZkVInvoke.getServiceType());
                            StringBuilderCache.release(sb);
                        }
                        c912690ZkW = new C912740Zkb("Service added successfully", 2);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.ser.scheduling.man.ScheduleServiceManager", "addService", "java/lang/Exception", ProfileManager.VERSION);
                        c912690ZkW = new C912690ZkW(ServiceError.UNKNOWN, "Failed to add service", e2);
                    }
                    if (c912690ZkW instanceof C912740Zkb) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Successfully registered service: ");
                        sb2.append(interfaceC912680ZkVInvoke.getClass().getSimpleName());
                        StringBuilderCache.release(sb2);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Failed to register service: ");
                        sb3.append(interfaceC912680ZkVInvoke.getClass().getSimpleName());
                        StringBuilderCache.release(sb3);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.live.ai.api.anchor.IVideoCallback
    public final void onVideoFrameReceived(ByteBuffer byteBuffer, int i, int i2, long j) {
        if (f && !g) {
            ScheduleServiceManager scheduleServiceManager = b;
            CopyOnWriteArrayList<IVideoCallback> copyOnWriteArrayList = scheduleServiceManager.LIZLLL;
            ArrayList arrayList = new ArrayList();
            Iterator<IVideoCallback> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                IVideoCallback next = it.next();
                Collection<C912700ZkX> collectionValues = scheduleServiceManager.LIZ.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                Iterator<T> it2 = collectionValues.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object next2 = it2.next();
                        C912700ZkX c912700ZkX = (C912700ZkX) next2;
                        if (c912700ZkX.LIZ == next && c912700ZkX.LIZIZ == ServiceState.ACTIVE) {
                            if (next2 != null) {
                                arrayList.add(next);
                            }
                        }
                    }
                }
            }
            LJII(arrayList, byteBuffer, i, i2, j);
        }
    }

    public static void LJII(List list, ByteBuffer byteBuffer, int i, int i2, long j) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((IVideoCallback) it.next()).onVideoFrameReceived(byteBuffer, i, i2, j);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.ser.scheduling.AnchorAiService", "dispatchToVideoServices", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.android.live.ai.api.anchor.IAudioCallback
    public final void onAudioReceived(Buffer buffer, int i, int i2, int i3, long j) {
        if (f && !h) {
            ScheduleServiceManager scheduleServiceManager = b;
            CopyOnWriteArrayList<IAudioCallback> copyOnWriteArrayList = scheduleServiceManager.LIZJ;
            ArrayList arrayList = new ArrayList();
            Iterator<IAudioCallback> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                IAudioCallback next = it.next();
                Collection<C912700ZkX> collectionValues = scheduleServiceManager.LIZ.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                Iterator<T> it2 = collectionValues.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object next2 = it2.next();
                        C912700ZkX c912700ZkX = (C912700ZkX) next2;
                        if (c912700ZkX.LIZ == next && c912700ZkX.LIZIZ == ServiceState.ACTIVE) {
                            if (next2 != null) {
                                arrayList.add(next);
                            }
                        }
                    }
                }
            }
            LJI(arrayList, buffer, i, i2, i3, j);
        }
    }

    public static void LJI(List list, Buffer buffer, int i, int i2, int i3, long j) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((IAudioCallback) it.next()).onAudioReceived(buffer, i, i2, i3, j);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.ser.scheduling.AnchorAiService", "dispatchToAudioServices", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
