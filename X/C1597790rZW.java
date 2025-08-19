package X;

import android.animation.AnimatorSet;
import com.bytedance.android.live.base.model.message.IHotGatherMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.hotmsg.HotMsgPSTopView;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rZW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1597790rZW implements InterfaceC1597720rZP, OnMessageListener {
    public InterfaceC1597590rZC a;
    public C1718006hL b;
    public boolean c;
    public C1597820rZZ f;
    public final CompositeDisposable d = new CompositeDisposable();
    public final C1597850rZc e = new C1597850rZc();
    public C1597560rZ9 g = new C1597560rZ9(false, 3);
    public final C1597800rZX h = new InterfaceC1602710rhS<C1597560rZ9>() { // from class: X.0rZX
        @Override // X.InterfaceC1602710rhS
        public final void LIZ(InterfaceC1591640rPb interfaceC1591640rPb) {
            AnimatorSet animatorSet;
            C1597560rZ9 newConfig = (C1597560rZ9) interfaceC1591640rPb;
            Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            C1597790rZW c1597790rZW = this.LIZ;
            c1597790rZW.g = newConfig;
            if (newConfig.LIZIZ) {
                C1597820rZZ c1597820rZZ = c1597790rZW.f;
                if (c1597820rZZ != null) {
                    c1597820rZZ.l = false;
                    AnimatorSet animatorSet2 = c1597820rZZ.f3485m;
                    if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = c1597820rZZ.f3485m) != null) {
                        animatorSet.cancel();
                    }
                    c1597820rZZ.f3485m = null;
                    return;
                }
                return;
            }
            C1597820rZZ c1597820rZZ2 = c1597790rZW.f;
            if (c1597820rZZ2 == null) {
                return;
            }
            c1597820rZZ2.LIZ();
        }
    };
    public final String i = "HotMsgViewManager";

    @Override // X.InterfaceC1597720rZP
    public final String getId() {
        return this.i;
    }

    @Override // X.InterfaceC1597720rZP
    public final void onUnload() {
        String strValueOf;
        String strValueOf2;
        String currentUserIdStr;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        String string;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        ALogger.i("HotMsgViewManager", "onUnload");
        this.d.clear();
        if (C1597810rZY.LIZ.booleanValue()) {
            if (C1597810rZY.LIZIZ > 0 || C1597810rZY.LJ > 0) {
                HashMap map = new HashMap();
                int i = C1597810rZY.LIZJ;
                String str = "0";
                if (i <= 0) {
                    strValueOf = "0";
                } else {
                    strValueOf = String.valueOf(C1597810rZY.LIZIZ / i);
                }
                map.put("init_view_cost", strValueOf);
                map.put("bind_view_cnt", String.valueOf(C1597810rZY.LJ));
                int i2 = C1597810rZY.LJ;
                if (i2 <= 0) {
                    strValueOf2 = "0";
                } else {
                    strValueOf2 = String.valueOf(C1597810rZY.LIZLLL / i2);
                }
                map.put("bind_view_cost", strValueOf2);
                IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
                    currentUserIdStr = "0";
                }
                map.put("user_id", currentUserIdStr);
                IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null && (string = Long.valueOf(value.getRoomId()).toString()) != null) {
                    str = string;
                }
                map.put("room_id", str);
                MiddlewareLiveLogger.inst().sendLog("ttlive_hot_msg_performance", map, new Object[0]);
            }
            C1597810rZY.LIZIZ = 0L;
            C1597810rZY.LIZJ = 0;
            C1597810rZY.LIZLLL = 0L;
            C1597810rZY.LJ = 0;
        }
    }

    @Override // X.InterfaceC1597720rZP
    public final void LIZIZ(InterfaceC1597590rZC container) {
        C1718006hL c1718006hLProvideContext;
        InterfaceC1702406ep<InterfaceC1602690rhQ> interfaceC1702406epJk1;
        InterfaceC1602690rhQ value;
        InterfaceC1602720rhT<C1597560rZ9> interfaceC1602720rhTLJI;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value2;
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = container;
        boolean zX0 = false;
        if (C1597810rZY.LIZ.booleanValue()) {
            C1597810rZY.LIZIZ = 0L;
            C1597810rZY.LIZJ = 0;
            C1597810rZY.LIZLLL = 0L;
            C1597810rZY.LJ = 0;
        }
        if (!new SettingKey<Boolean>() { // from class: X.081n
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            ALogger.i("HotMsgViewManager", "switch off. disabled");
            return;
        }
        ALogger.i("HotMsgViewManager", "onLoad");
        InterfaceC1591810rPs roomContext = container.getRoomContext();
        if (roomContext != null) {
            zX0 = roomContext.x0();
        }
        this.c = zX0;
        DataCenter dataCenter = container.getDataCenter();
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService != null && (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(dataCenter)) != null) {
            c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(dataCenter);
        } else {
            c1718006hLProvideContext = null;
        }
        this.b = c1718006hLProvideContext;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(dataCenter, 0L)) != null && (interfaceC1702406epLJIIL = roomDataContext.LJIIL()) != null && (value2 = interfaceC1702406epLJIIL.getValue()) != null) {
            RxUtilKt.LIZIZ(C1576400r11.LIZJ(value2, "WebcastHotChatMessage", this), this.d);
        }
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(dataCenter, null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epJk1 = interfaceC1583400rCJLIZ.jk1()) != null && (value = interfaceC1702406epJk1.getValue()) != null && (interfaceC1602720rhTLJI = value.LJI()) != null) {
            RxUtilKt.LIZIZ(C1602680rhP.LIZ(interfaceC1602720rhTLJI, this.h), this.d);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        List<Long> showDuration;
        List<Long> num;
        Integer numValueOf;
        Integer numValueOf2;
        C1718006hL c1718006hL;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        if (this.c && (c1718006hL = this.b) != null && (interfaceC1162204ZtZk1 = c1718006hL.Zk1()) != null && !interfaceC1162204ZtZk1.getValue().booleanValue()) {
            return;
        }
        if ((C1594250rTo.LIZ.getValue().booleanValue() && !this.g.LIZ) || !(iMessage instanceof IHotGatherMessage)) {
            return;
        }
        IHotGatherMessage iHotGatherMessage = (IHotGatherMessage) iMessage;
        InterfaceC1597590rZC interfaceC1597590rZC = null;
        if (iHotGatherMessage.getSequenceId() == 0 || (showDuration = iHotGatherMessage.getShowDuration()) == null || !(!showDuration.isEmpty()) || (num = iHotGatherMessage.getNum()) == null || !(!num.isEmpty())) {
            return;
        }
        List<Long> showDuration2 = iHotGatherMessage.getShowDuration();
        if (showDuration2 != null) {
            numValueOf = Integer.valueOf(showDuration2.size());
        } else {
            numValueOf = null;
        }
        List<Long> num2 = iHotGatherMessage.getNum();
        if (num2 != null) {
            numValueOf2 = Integer.valueOf(num2.size());
        } else {
            numValueOf2 = null;
        }
        if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive msg. id=");
        sb.append(iHotGatherMessage.getMessageId());
        sb.append(" sequenceId=");
        sb.append(iHotGatherMessage.getSequenceId());
        sb.append(" maxSequenceId=");
        sb.append(this.e.LIZ);
        ALogger.i("HotMsgViewManager", StringBuilderCache.release(sb));
        if (iHotGatherMessage.getSequenceId() < this.e.LIZ) {
            return;
        }
        iHotGatherMessage.setReceiveTime(System.currentTimeMillis());
        InterfaceC1597590rZC interfaceC1597590rZC2 = this.a;
        if (interfaceC1597590rZC2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
        } else {
            interfaceC1597590rZC = interfaceC1597590rZC2;
        }
        C1597820rZZ c1597820rZZ = this.f;
        if (c1597820rZZ == null) {
            Boolean bool = C1597810rZY.LIZ;
            ALambdaS863S0100000_32 aLambdaS863S0100000_32 = new ALambdaS863S0100000_32(this, 331);
            if (!C1597810rZY.LIZ.booleanValue()) {
                c1597820rZZ = (C1597820rZZ) aLambdaS863S0100000_32.invoke();
            } else {
                long jNanoTime = System.nanoTime();
                c1597820rZZ = (C1597820rZZ) aLambdaS863S0100000_32.invoke();
                C1597810rZY.LIZIZ += System.nanoTime() - jNanoTime;
                C1597810rZY.LIZJ++;
            }
        }
        interfaceC1597590rZC.LIZIZ(new HotMsgPSTopView(iHotGatherMessage, c1597820rZZ, this.e));
    }
}
