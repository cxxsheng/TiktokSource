package com.bytedance.android.live.room.discovery.drawer.processor;

import X.C12M5;
import X.C1E2R;
import X.C950490ajU;
import X.InterfaceC1162204Zt;
import com.bytedance.android.live.base.model.moreliveentrance.MoreLiveEntranceData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.discovery.drawer.DrawerEntranceApi;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$3$deferredTask$1", f = "MoreLiveEntranceMarqueeProcessorController.kt", i = {}, l = {139}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes46.dex */
public final class MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$3$deferredTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C950490ajU>, Object> {
    public final /* synthetic */ Map<String, Object> $extraQueryMap;
    public int label;
    public final /* synthetic */ MoreLiveEntranceMarqueeProcessorController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$3$deferredTask$1(MoreLiveEntranceMarqueeProcessorController moreLiveEntranceMarqueeProcessorController, Map<String, Object> map, Continuation<? super MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$3$deferredTask$1> continuation) {
        super(2, continuation);
        this.this$0 = moreLiveEntranceMarqueeProcessorController;
        this.$extraQueryMap = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$3$deferredTask$1(this.this$0, this.$extraQueryMap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C950490ajU> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        T moreEntranceData;
        String ownerUserIdString;
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        SsResponse ssResponseExecute;
        C12M5 c12m5;
        MoreLiveEntranceData moreLiveEntranceData;
        T moreEntranceDataNew;
        String ownerUserIdString2;
        InterfaceC1162204Zt<Room> room3;
        Room value3;
        InterfaceC1162204Zt<Room> room4;
        Room value4;
        Object result = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(result);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(result);
            MoreLiveEntranceMarqueeProcessorController moreLiveEntranceMarqueeProcessorController = this.this$0;
            Map<String, Object> map = this.$extraQueryMap;
            this.label = 1;
            moreLiveEntranceMarqueeProcessorController.getClass();
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            cancellableContinuationImpl.invokeOnCancellation(new ALambdaS933S0100000_49(objectRef, (Ref.ObjectRef<Call<C12M5<MoreLiveEntranceData>>>) 98));
            String strRelease = null;
            try {
                String str = "";
                long roomId = -1;
                if (moreLiveEntranceMarqueeProcessorController.LIZ.LIZ()) {
                    DrawerEntranceApi drawerEntranceApi = (DrawerEntranceApi) LiveClient.get().getService(DrawerEntranceApi.class);
                    if (drawerEntranceApi != null) {
                        RoomContext roomContext = moreLiveEntranceMarqueeProcessorController.LIZ.LIZ;
                        if (roomContext != null && (room4 = roomContext.getRoom()) != null && (value4 = room4.getValue()) != null) {
                            roomId = value4.getRoomId();
                        }
                        RoomContext roomContext2 = moreLiveEntranceMarqueeProcessorController.LIZ.LIZ;
                        if (roomContext2 == null || (room3 = roomContext2.getRoom()) == null || (value3 = room3.getValue()) == null || (ownerUserIdString2 = value3.getOwnerUserIdString()) == null) {
                            ownerUserIdString2 = GeckoXAdapter.INVALID_BUCKET_ID;
                        }
                        String str2 = moreLiveEntranceMarqueeProcessorController.LIZ.LIZIZ;
                        if (str2 != null) {
                            str = str2;
                        }
                        moreEntranceDataNew = drawerEntranceApi.getMoreEntranceDataNew(2, roomId, ownerUserIdString2, "", str, map);
                    } else {
                        moreEntranceDataNew = 0;
                    }
                    objectRef.element = moreEntranceDataNew;
                } else {
                    DrawerEntranceApi drawerEntranceApi2 = (DrawerEntranceApi) LiveClient.get().getService(DrawerEntranceApi.class);
                    if (drawerEntranceApi2 != null) {
                        RoomContext roomContext3 = moreLiveEntranceMarqueeProcessorController.LIZ.LIZ;
                        if (roomContext3 != null && (room2 = roomContext3.getRoom()) != null && (value2 = room2.getValue()) != null) {
                            roomId = value2.getRoomId();
                        }
                        RoomContext roomContext4 = moreLiveEntranceMarqueeProcessorController.LIZ.LIZ;
                        if (roomContext4 == null || (room = roomContext4.getRoom()) == null || (value = room.getValue()) == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
                            ownerUserIdString = GeckoXAdapter.INVALID_BUCKET_ID;
                        }
                        String str3 = moreLiveEntranceMarqueeProcessorController.LIZ.LIZIZ;
                        if (str3 != null) {
                            str = str3;
                        }
                        moreEntranceData = drawerEntranceApi2.getMoreEntranceData(2, roomId, ownerUserIdString, "", str);
                    } else {
                        moreEntranceData = 0;
                    }
                    objectRef.element = moreEntranceData;
                }
                Call call = (Call) objectRef.element;
                if (call != null && (ssResponseExecute = call.execute()) != null && (c12m5 = (C12M5) ssResponseExecute.body()) != null && (moreLiveEntranceData = (MoreLiveEntranceData) c12m5.LIZJ) != null) {
                    objCreateFailure = moreLiveEntranceData.b;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.r.dis.dra6.pro13.MoreLiveEntranceMarqueeProcessorController", "fetchDrawerEntranceDataAsync", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                moreLiveEntranceMarqueeProcessorController.LIZ.LJIIL++;
                ALogger.e("LiveDrawerLog", "fetchDrawerEntranceDataAsync error call back.", thM1869exceptionOrNullimpl);
                Result.m1866constructorimpl(null);
                cancellableContinuationImpl.resumeWith(null);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                C950490ajU c950490ajU = (C950490ajU) objCreateFailure;
                moreLiveEntranceMarqueeProcessorController.LIZ.LJIIL++;
                C1E2R.LIZ("fetchDrawerEntranceDataAsync success call back.");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get entrance info ");
                if (c950490ajU != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("{name: ");
                    sb2.append(c950490ajU.f);
                    sb2.append(", validTime: ");
                    sb2.append(c950490ajU.h);
                    sb2.append(", tabItemId:");
                    sb2.append(c950490ajU.l);
                    sb2.append(", tabItemName:");
                    sb2.append(c950490ajU.f2752m);
                    sb2.append(", tabItemEvent:");
                    sb2.append(c950490ajU.n);
                    sb2.append(", guideType:");
                    sb2.append(c950490ajU.o);
                    sb2.append(", entranceType: ");
                    sb2.append(c950490ajU.p);
                    strRelease = StringBuilderCache.release(sb2);
                }
                sb.append(strRelease);
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
                ALogger.d("LiveDrawerLog", msg);
                Result.m1866constructorimpl(c950490ajU);
                cancellableContinuationImpl.resumeWith(c950490ajU);
            }
            result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return result;
    }
}
