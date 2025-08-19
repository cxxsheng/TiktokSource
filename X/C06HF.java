package X;

import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.room.api.IVisibilityControlBrickService;
import com.bytedance.android.live.room.api.IVisibilityControlService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.VSDataContext;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$InteractType;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IQuality;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomExtra;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06HF, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06HF {
    public static boolean LIZJ() {
        InterfaceC1162704Zy<Function0<Boolean>> interfaceC1162704ZySn1;
        Function0<Boolean> value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZySn1 = roomContextLIZLLL.Sn1()) != null && (value = interfaceC1162704ZySn1.getValue()) != null && value.invoke().booleanValue()) {
            return true;
        }
        return false;
    }

    public static boolean LIZ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
        InterfaceC1162204Zt<Integer> cleanMode;
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (cleanMode = roomContextLIZLLL.getCleanMode()) != null && cleanMode.getValue().intValue() == ClearScreenConst$InteractType.INTERACT_SHOW.getId()) {
            return true;
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1162204ZtLJI = roomContextLIZLLL2.LJI()) != null && interfaceC1162204ZtLJI.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    public static C06YA LJI(DataCenter dataCenter) {
        IVisibilityControlBrickService iVisibilityControlBrickService;
        IVisibilityControlService iVisibilityControlServiceProvideVisibilityControlService;
        if (dataCenter == null || (iVisibilityControlBrickService = (IVisibilityControlBrickService) ServiceManager.getService(IVisibilityControlBrickService.class)) == null || (iVisibilityControlServiceProvideVisibilityControlService = iVisibilityControlBrickService.provideVisibilityControlService(dataCenter)) == null) {
            return null;
        }
        return iVisibilityControlServiceProvideVisibilityControlService.provideContext();
    }

    public static IVisibilityControlService LJII(DataCenter dataCenter) {
        IVisibilityControlBrickService iVisibilityControlBrickService;
        if (dataCenter == null || (iVisibilityControlBrickService = (IVisibilityControlBrickService) ServiceManager.getService(IVisibilityControlBrickService.class)) == null) {
            return null;
        }
        return iVisibilityControlBrickService.provideVisibilityControlService(dataCenter);
    }

    public static boolean LIZLLL(RoomContext roomContext, DataCenter dataCenter) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        if (roomContext == null || dataCenter == null) {
            return false;
        }
        if (!roomContext.pn1().isMergeVSRoom()) {
            VSDataContext.f6253m.getClass();
            VSDataContext vSDataContextLIZIZ = C1566805y3.LIZIZ(dataCenter);
            if ((vSDataContextLIZIZ == null || (interfaceC1162204ZtCl1 = vSDataContextLIZIZ.cl1()) == null || !interfaceC1162204ZtCl1.getValue().booleanValue()) && C1756906nc.LIZLLL(dataCenter) == null) {
                return false;
            }
        }
        return true;
    }

    public static boolean LIZIZ(RoomContext roomContext, DataCenter dataCenter) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI2;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        boolean zLIZJ = LIZJ();
        if (DataCenterExtensionsKt.isPortrait(dataCenter, true) && !zLIZJ) {
            if (roomContext == null || (interfaceC1162204ZtLJI2 = roomContext.LJI()) == null || !interfaceC1162204ZtLJI2.getValue().booleanValue()) {
                return false;
            }
            return true;
        }
        if (!DataCenterExtensionsKt.isPortrait(dataCenter, true) || (!PadConfigUtils.LIZ() && !FoldScreenUtils.LJ())) {
            return true;
        }
        if (roomContext == null || (interfaceC1162204ZtLJI = roomContext.LJI()) == null || !interfaceC1162204ZtLJI.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    public static Disposable LJFF(RoomContext roomContext, Room room, DataCenter dataCenter) {
        if (roomContext == null || dataCenter == null) {
            return null;
        }
        if (room != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("room != null. id is ");
            sb.append(room.getId());
            ALogger.d("enterRoomInPlayback", StringBuilderCache.release(sb));
            LJ(roomContext, room, dataCenter);
        }
        return roomContext.getInteractionDataPrepared().onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(dataCenter, roomContext, 69), 346));
    }

    public static void LJ(RoomContext context, IRoom iRoom, DataCenter dataCenter) {
        Boolean boolValueOf;
        boolean z;
        List<IQuality> realTimePlaybackQualities;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        if (iRoom != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("room.getExtra() realTimeReplayEnable is ");
            RoomExtra roomExtraExtra = iRoom.extra();
            Boolean boolValueOf2 = null;
            if (roomExtraExtra != null) {
                boolValueOf = Boolean.valueOf(roomExtraExtra.getRealTimeReplayEnable());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            sb.append(", realTimePlaybackQualities.isEmpty() ");
            RoomExtra roomExtraExtra2 = iRoom.extra();
            if (roomExtraExtra2 != null && (realTimePlaybackQualities = roomExtraExtra2.getRealTimePlaybackQualities()) != null) {
                boolValueOf2 = Boolean.valueOf(realTimePlaybackQualities.isEmpty());
            }
            sb.append(boolValueOf2);
            ALogger.d("enterRoomInPlayback", StringBuilderCache.release(sb));
            RoomExtra roomExtraExtra3 = iRoom.extra();
            if (roomExtraExtra3 != null && roomExtraExtra3.supportPlayBack()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ALogger.d("enterRoomInPlayback", "supportPlayBack() == true");
                C06YA c06yaLJI = LJI(dataCenter);
                if (c06yaLJI != null) {
                    c06yaLJI.g = true;
                    c06yaLJI.Zk1();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("LiveVisibilityControlContext #  set enablePlayBackAbilityInRoom to ");
                    sb2.append(true);
                    ALogger.i("enablePlayBackTag", StringBuilderCache.release(sb2));
                }
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                long realTimePlaybackShift = 0;
                if (iRoom.getStartTimeFlex() != 0) {
                    long startTimeFlex = jCurrentTimeMillis - iRoom.getStartTimeFlex();
                    RoomExtra roomExtraExtra4 = iRoom.extra();
                    if (roomExtraExtra4 != null) {
                        realTimePlaybackShift = roomExtraExtra4.getRealTimePlaybackShift();
                    }
                    if (startTimeFlex >= realTimePlaybackShift) {
                        ALogger.d("enterRoomInPlayback", "shift 满足要求");
                        C06YA c06yaLJI2 = LJI(dataCenter);
                        if (c06yaLJI2 != null) {
                            ((InterfaceC1162304Zu) c06yaLJI2.i.LIZ(c06yaLJI2, C06YA.q[5])).setValue(Boolean.TRUE);
                            c06yaLJI2.Zk1();
                        }
                        if (LIZIZ(context, dataCenter)) {
                            C06YA c06yaLJI3 = LJI(dataCenter);
                            if (c06yaLJI3 != null) {
                                c06yaLJI3.il1(true);
                                return;
                            }
                            return;
                        }
                    } else {
                        ALogger.d("enterRoomInPlayback", "shift 不满足要求");
                        C06YA c06yaLJI4 = LJI(dataCenter);
                        if (c06yaLJI4 != null) {
                            ((InterfaceC1162304Zu) c06yaLJI4.i.LIZ(c06yaLJI4, C06YA.q[5])).setValue(Boolean.FALSE);
                            c06yaLJI4.Zk1();
                        }
                        long j = realTimePlaybackShift - startTimeFlex;
                        IVisibilityControlService iVisibilityControlServiceLJII = LJII(dataCenter);
                        if (iVisibilityControlServiceLJII != null) {
                            iVisibilityControlServiceLJII.countDownShift(j);
                        }
                    }
                }
            } else {
                ALogger.d("enterRoomInPlayback", "supportPlayBack() == false");
                C06YA c06yaLJI5 = LJI(dataCenter);
                if (c06yaLJI5 != null) {
                    c06yaLJI5.g = false;
                    c06yaLJI5.Zk1();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("LiveVisibilityControlContext #  set enablePlayBackAbilityInRoom to ");
                    sb3.append(false);
                    ALogger.i("enablePlayBackTag", StringBuilderCache.release(sb3));
                }
            }
        }
        C06YA c06yaLJI6 = LJI(dataCenter);
        if (c06yaLJI6 == null) {
            return;
        }
        c06yaLJI6.il1(false);
    }
}
