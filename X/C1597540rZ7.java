package X;

import com.bytedance.android.live.base.model.message.HotWord;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.hotmsg.NewHotMsgPSTopView;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0rZ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1597540rZ7 implements InterfaceC1597720rZP, OnMessageListener {
    public InterfaceC1597590rZC a;
    public C1718006hL b;
    public boolean c;
    public C1597250rYe e;
    public final CompositeDisposable d = new CompositeDisposable();
    public final List<Runnable> f = new ArrayList();
    public C1597560rZ9 g = new C1597560rZ9(false, 3);
    public final C1597570rZA h = new InterfaceC1602710rhS<C1597560rZ9>() { // from class: X.0rZA
        @Override // X.InterfaceC1602710rhS
        public final void LIZ(InterfaceC1591640rPb interfaceC1591640rPb) {
            C1597560rZ9 newConfig = (C1597560rZ9) interfaceC1591640rPb;
            Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            this.LIZ.g = newConfig;
        }
    };
    public final String i = "NewHotMsgViewManager";

    @Override // X.InterfaceC1597720rZP
    public final String getId() {
        return this.i;
    }

    public final C1597250rYe LJII() {
        C1597250rYe c1597250rYe = this.e;
        if (c1597250rYe == null) {
            InterfaceC1597590rZC interfaceC1597590rZC = this.a;
            if (interfaceC1597590rZC == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                interfaceC1597590rZC = null;
            }
            c1597250rYe = new C1597250rYe(interfaceC1597590rZC.getContext());
            c1597250rYe.setVisibility(8);
            this.e = c1597250rYe;
            InterfaceC1597590rZC interfaceC1597590rZC2 = this.a;
            if (interfaceC1597590rZC2 != null) {
                c1597250rYe.setShowInPSHighlightArea(C1589730rMW.LIZ(interfaceC1597590rZC2.getDataCenter()));
            }
        }
        return c1597250rYe;
    }

    @Override // X.InterfaceC1597720rZP
    public final void onUnload() {
        ALogger.i("NewHotMsgViewManager", "onUnload");
        this.d.clear();
        Iterator it = ((ArrayList) this.f).iterator();
        while (it.hasNext()) {
            MainThreadPostUtils.LIZLLL((Runnable) it.next());
        }
        ((ArrayList) this.f).clear();
    }

    @Override // X.InterfaceC1597720rZP
    public final void LIZIZ(InterfaceC1597590rZC container) {
        boolean zX0;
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
        ALogger.i("NewHotMsgViewManager", "onLoad");
        InterfaceC1591810rPs roomContext = container.getRoomContext();
        if (roomContext != null) {
            zX0 = roomContext.x0();
        } else {
            zX0 = false;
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
            String wsMethod = MessageType.NEW_HOT_MSG_MESSAGE.getWsMethod();
            Intrinsics.checkNotNullExpressionValue(wsMethod, "<get-wsMethod>(...)");
            RxUtilKt.LIZIZ(C1576400r11.LIZJ(value2, wsMethod, this), this.d);
        }
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(dataCenter, null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epJk1 = interfaceC1583400rCJLIZ.jk1()) != null && (value = interfaceC1702406epJk1.getValue()) != null && (interfaceC1602720rhTLJI = value.LJI()) != null) {
            RxUtilKt.LIZIZ(C1602680rhP.LIZ(interfaceC1602720rhTLJI, this.h), this.d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        List<HotWord> list;
        final List<HotWord> list2;
        long jLongValue;
        C1718006hL c1718006hL;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        ALogger.i("NewHotMsgViewManager", "receive new message");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (iMessage == 0) {
            return;
        }
        objectRef.element = iMessage;
        if (iMessage instanceof C0A0B) {
            C0A0B c0a0b = (C0A0B) iMessage;
            if (this.c && (c1718006hL = this.b) != null && (interfaceC1162204ZtZk1 = c1718006hL.Zk1()) != null && !interfaceC1162204ZtZk1.getValue().booleanValue()) {
                return;
            }
            if ((C1594250rTo.LIZ.getValue().booleanValue() && !this.g.LIZ) || (list = c0a0b.a) == null || list.isEmpty() || (list2 = ((C0A0B) objectRef.element).a) == null) {
                return;
            }
            for (HotWord hotWord : list2) {
                hotWord.setMsgId(Long.valueOf(((AbstractC1602990rhu) objectRef.element).getMessageId()));
                hotWord.setSwitchDuration(Long.valueOf(((C0A0B) objectRef.element).b));
            }
            Iterator it = ((ArrayList) this.f).iterator();
            while (it.hasNext()) {
                MainThreadPostUtils.LIZLLL((Runnable) it.next());
            }
            ((ArrayList) this.f).clear();
            if (((C0A0B) objectRef.element).b == 0) {
                for (HotWord hotWord2 : list2) {
                    ALogger.i("NewHotMsgViewManager", "requestShow，assemble");
                    InterfaceC1597590rZC interfaceC1597590rZC = this.a;
                    if (interfaceC1597590rZC == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("container");
                        interfaceC1597590rZC = null;
                    }
                    Intrinsics.checkNotNull(hotWord2);
                    NewHotMsgPSTopView newHotMsgPSTopView = new NewHotMsgPSTopView(hotWord2, LJII());
                    newHotMsgPSTopView.LJIILJJIL = ((C0A0B) objectRef.element).c;
                    interfaceC1597590rZC.LIZIZ(newHotMsgPSTopView);
                }
                return;
            }
            int size = list2.size();
            long j = 0;
            for (final int i = 0; i < size; i++) {
                Runnable runnable = new Runnable() { // from class: X.0rZ8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1597590rZC interfaceC1597590rZC2 = this.a.a;
                        if (interfaceC1597590rZC2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("container");
                            interfaceC1597590rZC2 = null;
                        }
                        HotWord hotWord3 = list2.get(i);
                        Intrinsics.checkNotNullExpressionValue(hotWord3, "get(...)");
                        NewHotMsgPSTopView newHotMsgPSTopView2 = new NewHotMsgPSTopView(hotWord3, this.a.LJII());
                        newHotMsgPSTopView2.LJIILJJIL = ((C0A0B) objectRef.element).c;
                        interfaceC1597590rZC2.LIZIZ(newHotMsgPSTopView2);
                    }
                };
                ((ArrayList) this.f).add(runnable);
                MainThreadPostUtils.LIZJ(runnable, j);
                Long showDuration = list2.get(i).getShowDuration();
                if (showDuration != null) {
                    jLongValue = showDuration.longValue() + ((C0A0B) objectRef.element).b;
                } else {
                    jLongValue = 0;
                }
                j += jLongValue * 1000;
            }
        }
    }
}
