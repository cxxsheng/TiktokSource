package com.bytedance.android.live.broadcast;

import X.C04YG;
import X.C1162004Zr;
import X.C1394205Qz;
import X.C1424720n4N;
import X.C1456850nuC;
import X.C1477210oR2;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C296960Bdj;
import X.C639150OvO;
import X.C639200OvT;
import X.C639220OvV;
import X.C944660aa5;
import X.InterfaceC1162204Zt;
import X.InterfaceC1447950nfq;
import X.InterfaceC1477200oR1;
import X.InterfaceC1702306eo;
import X.InterfaceC639290Ovc;
import Y.ACListenerS66S1100000_2;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.content.DialogInterface;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.cast.view.CastFloatDialog;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.gift.IRoomStateService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS56S0100100_30;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class BroadcastCastService implements InterfaceC1447950nfq {
    @Override // X.InterfaceC1447950nfq
    public int getCastingType() {
        Set<Long> set = BroadcastCastManager.i;
        C639220OvV c639220OvV = C1394205Qz.LIZ().b;
        if (c639220OvV != null) {
            return c639220OvV.LIZ;
        }
        return 0;
    }

    @Override // X.InterfaceC1447950nfq
    public void minimizeCast() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIsCasting;
        int i;
        CastFloatDialog castFloatDialog;
        Window window;
        WindowManager.LayoutParams attributes;
        Window window2;
        WindowManager.LayoutParams attributes2;
        InterfaceC639290Ovc interfaceC639290Ovc;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Set<Long> set = BroadcastCastManager.i;
        BroadcastCastManager broadcastCastManagerLIZ = C1394205Qz.LIZ();
        broadcastCastManagerLIZ.getClass();
        C04YG c04yg = RoomContext.R9;
        Context context = null;
        long roomId = 0;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        int i2 = 0;
        if (roomContextLIZLLL != null && (interfaceC1162204ZtIsCasting = roomContextLIZLLL.isCasting()) != null && interfaceC1162204ZtIsCasting.getValue().booleanValue()) {
            C639220OvV c639220OvV = broadcastCastManagerLIZ.b;
            if (c639220OvV != null) {
                C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_CAST_MINIMIZE, "room", null, null);
                c944660aa5LIZJ.LIZJ(C1162004Zr.LIZIZ(c639220OvV.LIZ));
                c944660aa5LIZJ.LJIIIIZZ(c639220OvV, "castOptions");
                c944660aa5LIZJ.LIZ().LIZ();
            }
            broadcastCastManagerLIZ.a = true;
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null) {
                roomId = value.getRoomId();
            }
            Set<Long> set2 = BroadcastCastManager.i;
            if (!set2.contains(Long.valueOf(roomId))) {
                set2.add(Long.valueOf(roomId));
                ToastUtil.centerToast(R.string.__res_0x7f119186);
            }
            C639220OvV c639220OvV2 = broadcastCastManagerLIZ.b;
            if (c639220OvV2 != null && (interfaceC639290Ovc = c639220OvV2.LJIIIZ) != null) {
                interfaceC639290Ovc.LJI();
            }
            C296960Bdj c296960Bdj = CastFloatDialog.Companion;
            CastFloatDialog castFloatDialog2 = broadcastCastManagerLIZ.e;
            if (castFloatDialog2 != null && (window2 = castFloatDialog2.getWindow()) != null && (attributes2 = window2.getAttributes()) != null) {
                i = attributes2.x;
            } else {
                i = 0;
            }
            c296960Bdj.getClass();
            CastFloatDialog.dialogX = i;
            CastFloatDialog castFloatDialog3 = broadcastCastManagerLIZ.e;
            if (castFloatDialog3 != null && (window = castFloatDialog3.getWindow()) != null && (attributes = window.getAttributes()) != null) {
                i2 = attributes.y;
            }
            CastFloatDialog.dialogY = i2;
            CastFloatDialog castFloatDialog4 = broadcastCastManagerLIZ.e;
            if (castFloatDialog4 != null) {
                context = castFloatDialog4.getContext();
            }
            if (BroadcastCastManager.LIZLLL(context) && (castFloatDialog = broadcastCastManagerLIZ.e) != null) {
                castFloatDialog.dismiss();
            }
            C639220OvV c639220OvV3 = broadcastCastManagerLIZ.b;
            if (c639220OvV3 != null) {
                broadcastCastManagerLIZ.LIZ(c639220OvV3);
                CastFloatDialog castFloatDialog5 = broadcastCastManagerLIZ.e;
                if (castFloatDialog5 != null) {
                    castFloatDialog5.fold();
                }
            }
            broadcastCastManagerLIZ.LIZJ();
        }
    }

    @Override // X.InterfaceC1447950nfq
    public void pauseCast(Integer num) {
        InterfaceC639290Ovc interfaceC639290Ovc;
        InterfaceC1477200oR1 interfaceC1477200oR1;
        Lazy<InteractCastManager> lazy = InteractCastManager.c;
        InteractCastManager interactCastManagerLIZ = C1477210oR2.LIZ();
        C639220OvV c639220OvV = interactCastManagerLIZ.a;
        if (c639220OvV != null && (interfaceC1477200oR1 = c639220OvV.LJ) != null) {
            interfaceC1477200oR1.pause();
        }
        C639220OvV c639220OvV2 = interactCastManagerLIZ.a;
        if (c639220OvV2 != null && (interfaceC639290Ovc = c639220OvV2.LJIIIZ) != null) {
            interfaceC639290Ovc.LJI();
        }
    }

    @Override // X.InterfaceC1447950nfq
    public void stopCast(Integer num) {
        if (num != null && num.intValue() == 3) {
            Lazy<InteractCastManager> lazy = InteractCastManager.c;
            C1477210oR2.LIZ().LIZ();
        } else {
            Set<Long> set = BroadcastCastManager.i;
            C1394205Qz.LIZ().LJI();
        }
    }

    @Override // X.InterfaceC1447950nfq
    public void resumeCast(Integer num) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIsCasting;
        int i;
        int i2;
        Room value;
        String idString;
        String idStr;
        String str;
        String str2;
        int i3;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        String str3;
        User owner;
        InterfaceC1162204Zt<Room> room;
        InterfaceC639290Ovc interfaceC639290Ovc;
        Window window;
        WindowManager.LayoutParams attributes;
        Window window2;
        WindowManager.LayoutParams attributes2;
        InterfaceC639290Ovc interfaceC639290Ovc2;
        InterfaceC1477200oR1 interfaceC1477200oR1;
        if (num != null && num.intValue() == 3) {
            Lazy<InteractCastManager> lazy = InteractCastManager.c;
            InteractCastManager interactCastManagerLIZ = C1477210oR2.LIZ();
            C639220OvV c639220OvV = interactCastManagerLIZ.a;
            if (c639220OvV != null && (interfaceC1477200oR1 = c639220OvV.LJ) != null) {
                interfaceC1477200oR1.resume();
            }
            C639220OvV c639220OvV2 = interactCastManagerLIZ.a;
            if (c639220OvV2 != null && (interfaceC639290Ovc2 = c639220OvV2.LJIIIZ) != null) {
                interfaceC639290Ovc2.LJFF();
                return;
            }
            return;
        }
        Set<Long> set = BroadcastCastManager.i;
        BroadcastCastManager broadcastCastManagerLIZ = C1394205Qz.LIZ();
        broadcastCastManagerLIZ.getClass();
        C04YG c04yg = RoomContext.R9;
        LiveMode value2 = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL == null || (interfaceC1162204ZtIsCasting = roomContextLIZLLL.isCasting()) == null || !interfaceC1162204ZtIsCasting.getValue().booleanValue() || !broadcastCastManagerLIZ.a) {
            return;
        }
        C639220OvV c639220OvV3 = broadcastCastManagerLIZ.b;
        if (c639220OvV3 != null) {
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_CAST_RESUME, "room", null, null);
            c944660aa5LIZJ.LIZJ(C1162004Zr.LIZIZ(c639220OvV3.LIZ));
            c944660aa5LIZJ.LJIIIIZZ(c639220OvV3, "castOptions");
            c944660aa5LIZJ.LIZ().LIZ();
        }
        broadcastCastManagerLIZ.a = false;
        broadcastCastManagerLIZ.LIZIZ();
        C296960Bdj c296960Bdj = CastFloatDialog.Companion;
        CastFloatDialog castFloatDialog = broadcastCastManagerLIZ.e;
        if (castFloatDialog != null && (window2 = castFloatDialog.getWindow()) != null && (attributes2 = window2.getAttributes()) != null) {
            i = attributes2.x;
        } else {
            i = 0;
        }
        c296960Bdj.getClass();
        CastFloatDialog.dialogX = i;
        CastFloatDialog castFloatDialog2 = broadcastCastManagerLIZ.e;
        if (castFloatDialog2 != null && (window = castFloatDialog2.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            i2 = attributes.y;
        } else {
            i2 = 0;
        }
        CastFloatDialog.dialogY = i2;
        CastFloatDialog castFloatDialog3 = broadcastCastManagerLIZ.e;
        if (castFloatDialog3 != null) {
            castFloatDialog3.dismiss();
        }
        C639220OvV c639220OvV4 = broadcastCastManagerLIZ.b;
        if (c639220OvV4 != null) {
            broadcastCastManagerLIZ.LIZ(c639220OvV4);
            CastFloatDialog castFloatDialog4 = broadcastCastManagerLIZ.e;
            if (castFloatDialog4 != null) {
                castFloatDialog4.unfold();
            }
        }
        C639220OvV c639220OvV5 = broadcastCastManagerLIZ.b;
        if (c639220OvV5 != null && (interfaceC639290Ovc = c639220OvV5.LJIIIZ) != null) {
            interfaceC639290Ovc.LJFF();
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[7];
        if (value != null && (owner = value.getOwner()) != null) {
            idString = owner.getIdString();
        } else {
            idString = null;
        }
        pairArr[0] = TuplesKt.to("anchor_id", String.valueOf(idString));
        if (value != null) {
            idStr = value.getIdStr();
        } else {
            idStr = null;
        }
        pairArr[1] = TuplesKt.to("room_id", String.valueOf(idStr));
        C639220OvV c639220OvV6 = broadcastCastManagerLIZ.b;
        String str4 = "";
        if (c639220OvV6 == null || (str = c639220OvV6.LIZJ) == null) {
            str = "";
        }
        pairArr[2] = TuplesKt.to("content_id", str);
        C639220OvV c639220OvV7 = broadcastCastManagerLIZ.b;
        if (c639220OvV7 != null && (str3 = c639220OvV7.LIZLLL) != null) {
            str4 = str3;
        }
        pairArr[3] = TuplesKt.to("content_name", str4);
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL3 != null && (interfaceC1702306eoYl1 = roomContextLIZLLL3.Yl1()) != null) {
            value2 = interfaceC1702306eoYl1.getValue();
        }
        pairArr[4] = TuplesKt.to("live_type", C1162004Zr.LIZ(value2));
        if (currentScene == 0) {
            str2 = "single";
        } else {
            str2 = "multi";
        }
        pairArr[5] = TuplesKt.to("cast_scene", str2);
        C639220OvV c639220OvV8 = broadcastCastManagerLIZ.b;
        if (c639220OvV8 != null) {
            i3 = c639220OvV8.LIZ;
        } else {
            i3 = 0;
        }
        pairArr[6] = TuplesKt.to("cast_biz_value", C1162004Zr.LIZIZ(i3));
        iLiveLoggerLIZLLL.sendLog("livesdk_anchor_screenprojection_screenpack_return_button_click", MapsKt__MapsKt.mapOf(pairArr), C274780Aj3.class);
    }

    @Override // X.InterfaceC1447950nfq
    public void startCast(C639220OvV c639220OvV) {
        boolean z;
        String str;
        InterfaceC1162204Zt<Room> room;
        Room value;
        String str2;
        if (c639220OvV != null && c639220OvV.LIZ == 3) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Lazy<InteractCastManager> lazy = InteractCastManager.c;
            InteractCastManager interactCastManagerLIZ = C1477210oR2.LIZ();
            interactCastManagerLIZ.getClass();
            if (c639220OvV != null) {
                if (C1424720n4N.LIZ.getValue().booleanValue() && (str2 = c639220OvV.LIZJ) != null && str2.length() > 0) {
                    interactCastManagerLIZ.b.put(str2, c639220OvV);
                }
                interactCastManagerLIZ.a = c639220OvV;
                C639200OvT c639200OvT = new C639200OvT();
                c639220OvV.LJ = c639200OvT;
                c639200OvT.LIZIZ(c639220OvV);
                InterfaceC639290Ovc interfaceC639290Ovc = c639220OvV.LJIIIZ;
                if (interfaceC639290Ovc != null) {
                    interfaceC639290Ovc.LIZIZ();
                }
                ((IRoomStateService) ServiceManager.LJIIJ(IRoomStateService.class)).registRoomStateListner(interactCastManagerLIZ);
                IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                if (iPerformanceManager != null) {
                    iPerformanceManager.onModuleStart("interact_plugin", null);
                    return;
                }
                return;
            }
            return;
        }
        Set<Long> set = BroadcastCastManager.i;
        BroadcastCastManager broadcastCastManagerLIZ = C1394205Qz.LIZ();
        if (c639220OvV == null) {
            broadcastCastManagerLIZ.getClass();
            return;
        }
        broadcastCastManagerLIZ.b = c639220OvV;
        if (c639220OvV.LJ == null) {
            if (c639220OvV.LJFF == 1) {
                c639220OvV.LJ = new C639150OvO();
            } else {
                c639220OvV.LJ = new C639150OvO();
            }
        }
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_CAST_START, "room", null, null);
        c944660aa5LIZJ.LIZJ(C1162004Zr.LIZIZ(c639220OvV.LIZ));
        c944660aa5LIZJ.LJIIIIZZ(c639220OvV, "castOptions");
        c944660aa5LIZJ.LIZ().LIZ();
        if (broadcastCastManagerLIZ.b != null) {
            long roomId = 0;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                roomId = value.getRoomId();
            }
            C639220OvV c639220OvV2 = broadcastCastManagerLIZ.b;
            if (c639220OvV2 == null || (str = c639220OvV2.LIZLLL) == null) {
                str = "";
            }
            ((BroadcastCastApi) LiveClient.get().getService(BroadcastCastApi.class)).switchCastStatus(roomId, 1L, 1L, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS56S0100100_30(broadcastCastManagerLIZ, roomId, 0), 15), new AConsumerS117S0100000_30((Function1) new ALambdaS899S0100000_15(broadcastCastManagerLIZ, 3), 15), new Action() { // from class: X.0oR4
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            });
        }
        ((IRoomStateService) ServiceManager.LJIIJ(IRoomStateService.class)).registRoomStateListner(broadcastCastManagerLIZ);
    }

    public void pauseCast(Integer num, String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Lazy<InteractCastManager> lazy = InteractCastManager.c;
        InteractCastManager interactCastManagerLIZ = C1477210oR2.LIZ();
        interactCastManagerLIZ.getClass();
        C639220OvV c639220OvV = (C639220OvV) ((LinkedHashMap) interactCastManagerLIZ.b).get(appId);
        if (c639220OvV != null) {
            InterfaceC1477200oR1 interfaceC1477200oR1 = c639220OvV.LJ;
            if (interfaceC1477200oR1 != null) {
                interfaceC1477200oR1.pause();
            }
            InterfaceC639290Ovc interfaceC639290Ovc = c639220OvV.LJIIIZ;
            if (interfaceC639290Ovc != null) {
                interfaceC639290Ovc.LJI();
            }
        }
    }

    public void resumeCast(Integer num, String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (num != null && num.intValue() == 3) {
            Lazy<InteractCastManager> lazy = InteractCastManager.c;
            InteractCastManager interactCastManagerLIZ = C1477210oR2.LIZ();
            interactCastManagerLIZ.getClass();
            C639220OvV c639220OvV = (C639220OvV) ((LinkedHashMap) interactCastManagerLIZ.b).get(appId);
            if (c639220OvV != null) {
                InterfaceC1477200oR1 interfaceC1477200oR1 = c639220OvV.LJ;
                if (interfaceC1477200oR1 != null) {
                    interfaceC1477200oR1.resume();
                }
                InterfaceC639290Ovc interfaceC639290Ovc = c639220OvV.LJIIIZ;
                if (interfaceC639290Ovc != null) {
                    interfaceC639290Ovc.LJFF();
                }
            }
        }
    }

    @Override // X.InterfaceC1447950nfq
    public void stopCastWithDialog(Context context, String closeFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(closeFrom, "closeFrom");
        Set<Long> set = BroadcastCastManager.i;
        BroadcastCastManager broadcastCastManagerLIZ = C1394205Qz.LIZ();
        broadcastCastManagerLIZ.getClass();
        C1456850nuC c1456850nuC = new C1456850nuC(context, 2);
        c1456850nuC.LIZ.LJFF = C1621630sBy.LJJIII(R.string.__res_0x7f119189);
        c1456850nuC.LIZLLL("取消", new DialogInterface.OnClickListener() { // from class: X.0oR3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        c1456850nuC.LJFF("确认", new ACListenerS66S1100000_2(broadcastCastManagerLIZ, closeFrom, 0));
        c1456850nuC.LJIIIZ();
    }

    @Override // X.InterfaceC1447950nfq
    public void stopCast(Integer num, String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (num != null && num.intValue() == 3) {
            Lazy<InteractCastManager> lazy = InteractCastManager.c;
            InteractCastManager interactCastManagerLIZ = C1477210oR2.LIZ();
            interactCastManagerLIZ.getClass();
            C639220OvV c639220OvVRemove = interactCastManagerLIZ.b.remove(appId);
            if (c639220OvVRemove != null) {
                InterfaceC1477200oR1 interfaceC1477200oR1 = c639220OvVRemove.LJ;
                if (interfaceC1477200oR1 != null) {
                    interfaceC1477200oR1.LIZJ(interactCastManagerLIZ.b.isEmpty());
                }
                InterfaceC639290Ovc interfaceC639290Ovc = c639220OvVRemove.LJIIIZ;
                if (interfaceC639290Ovc != null) {
                    interfaceC639290Ovc.LJ();
                }
                IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                if (iPerformanceManager != null) {
                    iPerformanceManager.onModuleStop("interact_plugin");
                }
            }
        }
    }

    @Override // X.InterfaceC1447950nfq
    public void updateCast(float f, float f2, float f3, float f4, int i, int i2) {
        InterfaceC1477200oR1 interfaceC1477200oR1;
        Lazy<InteractCastManager> lazy = InteractCastManager.c;
        C639220OvV c639220OvV = C1477210oR2.LIZ().a;
        if (c639220OvV != null && (interfaceC1477200oR1 = c639220OvV.LJ) != null) {
            interfaceC1477200oR1.LIZ(f, f2, f3, f4, i, i2);
        }
    }

    @Override // X.InterfaceC1447950nfq
    public void updateCast(String appId, float f, float f2, float f3, float f4, int i, int i2) {
        InterfaceC1477200oR1 interfaceC1477200oR1;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Lazy<InteractCastManager> lazy = InteractCastManager.c;
        InteractCastManager interactCastManagerLIZ = C1477210oR2.LIZ();
        interactCastManagerLIZ.getClass();
        C639220OvV c639220OvV = (C639220OvV) ((LinkedHashMap) interactCastManagerLIZ.b).get(appId);
        if (c639220OvV != null && (interfaceC1477200oR1 = c639220OvV.LJ) != null) {
            interfaceC1477200oR1.LIZ(f, f2, f3, f4, i, i2);
        }
    }
}
