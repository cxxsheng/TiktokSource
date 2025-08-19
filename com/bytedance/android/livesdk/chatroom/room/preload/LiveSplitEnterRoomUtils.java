package com.bytedance.android.livesdk.chatroom.room.preload;

import X.AbstractC904960ZVj;
import X.C0B4C;
import X.C279740Ar3;
import X.C280530AsK;
import X.C284470Ayg;
import X.C919960ZwF;
import X.InterfaceC275220Ajl;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.room.LiveRoomCacheManager;
import com.bytedance.android.livesdk.chatroom.room.preload.LiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.config.LIVE_ENTER_SPLIT;
import com.bytedance.android.livesdk.config.LIVE_ENTER_SPLIT_ENTRANCE;
import com.bytedance.android.livesdk.config.LIVE_ENTER_SPLIT_INNER;
import com.bytedance.android.livesdk.config.LIVE_PREVIEW_PRELOAD;
import com.bytedance.android.livesdkapi.depend.live.IMiddlewareLiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveRoomPreloadService;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveSplitEnterRoomUtils implements ILiveSplitEnterRoomUtils {
    public static TransmitHandler LIZJ;
    public static HashMap<String, Disposable> LJFF;
    public static HashMap<String, Disposable> LJI;
    public static final LiveSplitEnterRoomUtils LIZ = new LiveSplitEnterRoomUtils();
    public static final List<String> LIZIZ = LIVE_ENTER_SPLIT_ENTRANCE.INSTANCE.getValue();
    public static final Integer LIZLLL = LIVE_ENTER_SPLIT.INSTANCE.getValue();
    public static final Integer LJ = LIVE_ENTER_SPLIT_INNER.INSTANCE.getValue();
    public static final Integer LJII = LIVE_PREVIEW_PRELOAD.INSTANCE.getValue();

    @Override // com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils
    public final boolean needInvokeInnerPreload(int i, int i2) {
        return i == i2 && i != 0;
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils
    public final boolean enableSplitEnterRoom() {
        if (LIZLLL.intValue() > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final int LJI() {
        Integer num = LIZLLL;
        if (num.intValue() > 0 && num.intValue() <= 5) {
            return num.intValue() - 1;
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils
    public final boolean enableInnerPreload() {
        Integer num = LJ;
        if (num != null) {
            if (num.intValue() == 2 || num.intValue() == 3 || num.intValue() == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils
    public final boolean enableSplitForInner() {
        Integer num = LJ;
        if (num != null) {
            if (num.intValue() == 1 || num.intValue() == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils
    public final boolean enableSplitReplaceForInner() {
        Integer num = LJ;
        if (num != null) {
            if (num.intValue() == 2 || num.intValue() == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJ() {
        if (LJFF != null && (!r0.isEmpty())) {
            HashMap<String, Disposable> map = LJFF;
            if (map != null) {
                for (Map.Entry<String, Disposable> entry : map.entrySet()) {
                    entry.getKey();
                    Disposable value = entry.getValue();
                    if (value != null && !value.isDisposed()) {
                        value.dispose();
                    }
                }
            }
            HashMap<String, Disposable> map2 = LJFF;
            if (map2 != null) {
                map2.clear();
            }
        }
        TransmitHandler transmitHandler = LIZJ;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
    }

    public static void LIZLLL(long j) {
        Disposable disposable;
        HashMap<String, Disposable> map = LJI;
        if (map != null && (disposable = map.get(String.valueOf(j))) != null) {
            if (!disposable.isDisposed()) {
                disposable.dispose();
            }
            HashMap<String, Disposable> map2 = LJI;
            if (map2 != null) {
                map2.remove(String.valueOf(j));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(long r5) {
        /*
            com.bytedance.android.live.network.LiveClient r1 = X.C919980ZwH.LIZ()
            if (r1 == 0) goto L6c
            java.lang.Class<com.bytedance.android.livesdk.chatroom.room.api.RoomManagementRetrofitApi> r0 = com.bytedance.android.livesdk.chatroom.room.api.RoomManagementRetrofitApi.class
            java.lang.Object r4 = r1.getService(r0)
            com.bytedance.android.livesdk.chatroom.room.api.RoomManagementRetrofitApi r4 = (com.bytedance.android.livesdk.chatroom.room.api.RoomManagementRetrofitApi) r4
            if (r4 == 0) goto L6c
            int r3 = LJI()
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            com.bytedance.android.livesdk.config.LIVE_ENTER_LATENCY_IMPROVE_LEVEL r0 = com.bytedance.android.livesdk.config.LIVE_ENTER_LATENCY_IMPROVE_LEVEL.INSTANCE
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "latency_ab_tag"
            r2.put(r0, r1)
            io.reactivex.Observable r1 = r4.splitEnterRoom(r5, r3, r2)
            if (r1 == 0) goto L6c
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            if (r1 == 0) goto L6c
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r4 = r1.observeOn(r0)
            if (r4 == 0) goto L6c
            r0 = 86
            kotlin.jvm.internal.AFLambdaS380S0000000_22 r1 = kotlin.jvm.internal.AFLambdaS380S0000000_22.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS380S0000000_22 r1 = (kotlin.jvm.internal.AFLambdaS380S0000000_22) r1
            Y.AConsumerS109S0100000_22 r3 = new Y.AConsumerS109S0100000_22
            r0 = 65
            r3.<init>(r1, r0)
            r0 = 87
            kotlin.jvm.internal.AFLambdaS380S0000000_22 r2 = kotlin.jvm.internal.AFLambdaS380S0000000_22.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS380S0000000_22 r2 = (kotlin.jvm.internal.AFLambdaS380S0000000_22) r2
            Y.AConsumerS109S0100000_22 r1 = new Y.AConsumerS109S0100000_22
            r0 = 65
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r2 = r4.subscribe(r3, r1)
        L60:
            java.util.HashMap<java.lang.String, io.reactivex.disposables.Disposable> r1 = com.bytedance.android.livesdk.chatroom.room.preload.LiveSplitEnterRoomUtils.LJFF
            if (r1 == 0) goto L6b
            java.lang.String r0 = java.lang.String.valueOf(r5)
            r1.put(r0, r2)
        L6b:
            return
        L6c:
            r2 = 0
            goto L60
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.preload.LiveSplitEnterRoomUtils.LJII(long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0085  */
    @Override // com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.Long r8) {
        /*
            r7 = this;
            if (r8 == 0) goto L84
            long r3 = r8.longValue()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L84
            com.bytedance.android.live.network.LiveClient r1 = X.C919980ZwH.LIZ()
            if (r1 == 0) goto L85
            java.lang.Class<com.bytedance.android.livesdk.chatroom.room.api.RoomManagementRetrofitApi> r0 = com.bytedance.android.livesdk.chatroom.room.api.RoomManagementRetrofitApi.class
            java.lang.Object r6 = r1.getService(r0)
            com.bytedance.android.livesdk.chatroom.room.api.RoomManagementRetrofitApi r6 = (com.bytedance.android.livesdk.chatroom.room.api.RoomManagementRetrofitApi) r6
            if (r6 == 0) goto L85
            long r2 = r8.longValue()
            int r5 = LJI()
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            com.bytedance.android.livesdk.config.LIVE_ENTER_LATENCY_IMPROVE_LEVEL r0 = com.bytedance.android.livesdk.config.LIVE_ENTER_LATENCY_IMPROVE_LEVEL.INSTANCE
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "latency_ab_tag"
            r4.put(r0, r1)
            io.reactivex.Observable r1 = r6.splitEnterRoom(r2, r5, r4)
            if (r1 == 0) goto L85
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            if (r1 == 0) goto L85
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r4 = r1.observeOn(r0)
            if (r4 == 0) goto L85
            kotlin.jvm.internal.ALambdaS906S0100000_22 r1 = new kotlin.jvm.internal.ALambdaS906S0100000_22
            r0 = 179(0xb3, float:2.51E-43)
            r1.<init>(r8, r0)
            Y.AConsumerS109S0100000_22 r3 = new Y.AConsumerS109S0100000_22
            r0 = 65
            r3.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS906S0100000_22 r2 = new kotlin.jvm.internal.ALambdaS906S0100000_22
            r0 = 180(0xb4, float:2.52E-43)
            r2.<init>(r8, r0)
            Y.AConsumerS109S0100000_22 r1 = new Y.AConsumerS109S0100000_22
            r0 = 65
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r2 = r4.subscribe(r3, r1)
        L6e:
            java.util.HashMap<java.lang.String, io.reactivex.disposables.Disposable> r0 = com.bytedance.android.livesdk.chatroom.room.preload.LiveSplitEnterRoomUtils.LJI
            if (r0 != 0) goto L79
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.bytedance.android.livesdk.chatroom.room.preload.LiveSplitEnterRoomUtils.LJI = r0
        L79:
            java.util.HashMap<java.lang.String, io.reactivex.disposables.Disposable> r1 = com.bytedance.android.livesdk.chatroom.room.preload.LiveSplitEnterRoomUtils.LJI
            if (r1 == 0) goto L84
            java.lang.String r0 = r8.toString()
            r1.put(r0, r2)
        L84:
            return
        L85:
            r2 = 0
            goto L6e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.preload.LiveSplitEnterRoomUtils.LIZ(java.lang.Long):void");
    }

    public static void LIZIZ(Room room, AbstractC904960ZVj abstractC904960ZVj) {
        if (room == null || abstractC904960ZVj == null) {
            return;
        }
        if (room.getOwner() == null) {
            User user = new User();
            user.setIdStr(abstractC904960ZVj.LJIILJJIL);
            String str = abstractC904960ZVj.LJJIL;
            if (str == null) {
                str = "";
            }
            user.setNickName(str);
            room.setOwner(user);
            return;
        }
        User owner = room.getOwner();
        if (owner == null || C280530AsK.LIZIZ(owner.getIdStr())) {
            return;
        }
        owner.setIdStr(abstractC904960ZVj.LJIILJJIL);
    }

    @JvmStatic
    public static final boolean LIZJ(Room room, AbstractC904960ZVj abstractC904960ZVj) {
        if (room == null || abstractC904960ZVj == null || !LIZ.enableSplitEnterRoom() || abstractC904960ZVj.LJI() != null || !C284470Ayg.LIZIZ() || !LJFF(room, abstractC904960ZVj) || abstractC904960ZVj.LJJZ != null) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJFF(Room room, AbstractC904960ZVj abstractC904960ZVj) {
        IMiddlewareMicRoomService iMiddlewareMicRoomService;
        if (abstractC904960ZVj == null || room == null) {
            return false;
        }
        String ownerUserIdString = room.getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        if (!C280530AsK.LIZIZ(ownerUserIdString)) {
            ownerUserIdString = abstractC904960ZVj.LJIILJJIL;
        }
        if (!C279740Ar3.LIZ(abstractC904960ZVj.LJFF.LJIIIIZZ, GeckoXAdapter.INVALID_BUCKET_ID, "0", ownerUserIdString) || abstractC904960ZVj.LJJLIIIIJ || ((iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMiddlewareMicRoomService.class)) != null && iMiddlewareMicRoomService.isMicRoom(room))) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils
    public final void preloadBeforehand(final IRoom iRoom, Object obj) {
        ILiveRoomPreloadService.TriggerState triggerState;
        Disposable disposable;
        if (!(obj instanceof ILiveRoomPreloadService.TriggerState) || (triggerState = (ILiveRoomPreloadService.TriggerState) obj) == null || iRoom == null) {
            return;
        }
        Integer num = LJII;
        if (num.intValue() < 0) {
            return;
        }
        if (LIZJ == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LiveSplitEnterRoomUtils_preloadBeforehand_handler");
            LIZJ = transmitHandler;
        }
        if (LJFF == null) {
            LJFF = new HashMap<>();
        }
        if (iRoom.getRoomId() <= 0) {
            return;
        }
        int i = C0B4C.LIZ[triggerState.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (((LiveRoomCacheManager) C919960ZwF.LIZ()).LIZIZ(iRoom.getRoomId()) != null) {
                    return;
                }
                LJ();
                if (num.intValue() == 0) {
                    LJII(iRoom.getRoomId());
                    return;
                }
                TransmitHandler transmitHandler2 = LIZJ;
                if (transmitHandler2 != null) {
                    transmitHandler2.postDelayed(new Runnable() { // from class: X.0ZwE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (((LiveRoomCacheManager) C919960ZwF.LIZ()).LIZIZ(iRoom.getRoomId()) == null) {
                                LiveSplitEnterRoomUtils liveSplitEnterRoomUtils = LiveSplitEnterRoomUtils.LIZ;
                                LiveSplitEnterRoomUtils.LJII(iRoom.getRoomId());
                            }
                        }
                    }, num.intValue());
                    return;
                }
                return;
            }
            return;
        }
        long roomId = iRoom.getRoomId();
        HashMap<String, Disposable> map = LJFF;
        if (map != null && (disposable = map.get(String.valueOf(roomId))) != null) {
            if (!disposable.isDisposed()) {
                disposable.dispose();
            }
            HashMap<String, Disposable> map2 = LJFF;
            if (map2 != null) {
                map2.remove(String.valueOf(roomId));
            }
        }
        TransmitHandler transmitHandler3 = LIZJ;
        if (transmitHandler3 != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler3, null);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils
    public final void onPageScrolled(int i, int i2, int i3, int i4, Object obj) {
        IMiddlewareLiveRoomPlayFragment iMiddlewareLiveRoomPlayFragment;
        if ((obj instanceof IMiddlewareLiveRoomPlayFragment) && (iMiddlewareLiveRoomPlayFragment = (IMiddlewareLiveRoomPlayFragment) obj) != null && enableSplitForInner() && i == i2 && i != 0 && C284470Ayg.LIZIZ() && i4 + 1 < i3) {
            if (iMiddlewareLiveRoomPlayFragment instanceof InterfaceC275220Ajl) {
                InterfaceC275220Ajl realAction = ((InterfaceC275220Ajl) iMiddlewareLiveRoomPlayFragment).getRealAction();
                if (realAction != null) {
                    realAction.preFetchRoomInfo(false);
                    return;
                }
                return;
            }
            iMiddlewareLiveRoomPlayFragment.preFetchRoomInfo(true);
        }
    }
}
