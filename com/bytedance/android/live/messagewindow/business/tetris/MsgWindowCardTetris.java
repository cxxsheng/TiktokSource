package com.bytedance.android.live.messagewindow.business.tetris;

import X.AbstractC1625090sHY;
import X.C07YI;
import X.C1460470o02;
import X.C1528505rs;
import X.C1596750rXq;
import X.C1619206Fn;
import X.C1623620sFB;
import X.C1623630sFC;
import X.C1623720sFL;
import X.C1623960sFj;
import X.C1624090sFw;
import X.C1689206ch;
import X.C1699506eM;
import X.C1883907Ji;
import X.C1986407jX;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1613830rzO;
import X.InterfaceC1623670sFG;
import X.InterfaceC1623710sFK;
import X.InterfaceC1623880sFb;
import X.InterfaceC1623900sFd;
import X.InterfaceC1623990sFm;
import X.InterfaceC1631406Kf;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.messagewindow.framework.container.AbsMsgWindowContainer;
import com.bytedance.android.live.messagewindow.framework.context.CardContext;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.android.live.room.api.messagewindow.service.ICardInnerService;
import com.bytedance.android.live.room.api.panel.PanelCoverListener;
import com.bytedance.android.live.room.api.panel.PanelName;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class MsgWindowCardTetris extends AbsMsgWindowContainer<MiddlewareBaseLayerContext> implements WeakHandler.IHandler, InterfaceC1631406Kf {
    public final String r = "MsgWindowCardTetris";
    public final MsgWindowPosition s = MsgWindowPosition.BOTTOM_RIGHT;

    /* renamed from: t, reason: collision with root package name */
    public ConstraintLayout f6007t;
    public final WeakHandler u;
    public InterfaceC1623670sFG v;
    public final C1624090sFw w;
    public final C1596750rXq x;

    @Override // com.bytedance.android.live.messagewindow.framework.container.AbsMsgWindowContainer, com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.messagewindow.framework.container.AbsMsgWindowContainer
    public final C1624090sFw LJJJJ() {
        return this.w;
    }

    @Override // com.bytedance.android.live.messagewindow.framework.container.AbsMsgWindowContainer
    public final String LJJJJIZL() {
        return this.r;
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsJVMKt.listOf(C1623720sFL.class);
    }

    @Override // com.bytedance.android.live.messagewindow.framework.container.AbsMsgWindowContainer
    public final DataCenter LJJJJI() {
        return ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0rXq] */
    public MsgWindowCardTetris() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "MsgWindowCardTetris_<init>_msgWindowHandler");
        this.u = weakHandler;
        this.w = new C1624090sFw(new InterfaceC1623710sFK() { // from class: X.0sFF
            @Override // X.InterfaceC1623710sFK
            public final WidgetElement LIZ(ViewGroup elementView, Class widgetClass, boolean z, boolean z2, Object[] objArr) {
                Intrinsics.checkNotNullParameter(widgetClass, "widgetClass");
                Intrinsics.checkNotNullParameter(elementView, "elementView");
                return this.LIZ.LJJIL(elementView, widgetClass, z, z2, objArr);
            }
        });
        this.x = new PanelCoverListener() { // from class: X.0rXq
            @Override // X.InterfaceC1596740rXp
            public final String getName() {
                return "MsgWindowCardTetris";
            }

            @Override // X.InterfaceC1596740rXp
            public final View LIZIZ() {
                return this.LIZJ.q;
            }

            @Override // X.InterfaceC1596740rXp
            public final boolean LIZJ(C1596670rXi panelInfo) {
                Intrinsics.checkNotNullParameter(panelInfo, "panelInfo");
                if (panelInfo.LIZ != PanelName.RightCard) {
                    return true;
                }
                return false;
            }
        };
    }

    @Override // com.bytedance.android.live.messagewindow.framework.container.AbsMsgWindowContainer
    public final void LJJJJJ() {
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi;
        super.LJJJJJ();
        CardContext cardContextLJJJIL = LJJJIL();
        if (cardContextLJJJIL != null && (interfaceC1623880sFbNi = cardContextLJJJIL.Ni(MsgWindowPosition.BOTTOM_RIGHT)) != null) {
            interfaceC1623880sFbNi.LLILLJJLI();
        }
        QmiHandler.removeMessages2(this.u, 1001);
        QmiHandler.removeMessages2(this.u, 1002);
        QmiHandler.removeMessages2(this.u, 1003);
        QmiHandler.removeMessages2(this.u, 1004);
        InterfaceC1623670sFG interfaceC1623670sFG = this.v;
        if (interfaceC1623670sFG != null) {
            interfaceC1623670sFG.unload();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        super.onDestroy();
        LJJJJJ();
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            interfaceC1623900sFdLIZ.LIZLLL();
        }
        C07YI c07yiLIZ = C1460470o02.LIZ(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter(), 0L);
        if (c07yiLIZ != null) {
            c07yiLIZ.P40(this.x);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtGb;
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi;
        Iterable<C1623630sFC> iterableLLJJIJI;
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi2;
        InterfaceC1623990sFm interfaceC1623990sFm;
        InterfaceC1623900sFd interfaceC1623900sFd;
        Object obj;
        AbstractC1625090sHY abstractC1625090sHY;
        IRoom iRoomLJ;
        InterfaceC1162704Zy<Pair<Long, Object>> interfaceC1162704ZyLJJIZ;
        DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        if (dataCenter != null && (iRoomLJ = C1883907Ji.LJ(dataCenter)) != null) {
            long id = iRoomLJ.getId();
            InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
            if (interfaceC1613830rzOLIZJ != null && (interfaceC1162704ZyLJJIZ = interfaceC1613830rzOLIZJ.LJJIZ()) != null) {
                interfaceC1162704ZyLJJIZ.setValue(new Pair<>(Long.valueOf(id), this));
            }
        }
        CardContext cardContextLJJJIL = LJJJIL();
        if (cardContextLJJJIL != null) {
            cardContextLJJJIL.al1(this.s, this);
        }
        CardContext cardContextLJJJIL2 = LJJJIL();
        Integer value = null;
        if (cardContextLJJJIL2 != null && (interfaceC1623880sFbNi = cardContextLJJJIL2.Ni(MsgWindowPosition.BOTTOM_RIGHT)) != null && (iterableLLJJIJI = interfaceC1623880sFbNi.LLJJIJI()) != null) {
            for (C1623630sFC c1623630sFC : iterableLLJJIJI) {
                CardContext cardContextLJJJIL3 = LJJJIL();
                if (cardContextLJJJIL3 != null && (interfaceC1623900sFd = cardContextLJJJIL3.i) != null) {
                    CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                    cardAlogParamsBuilder.LIZLLL(this.r);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("temporary card show, ");
                    if (c1623630sFC != null && (abstractC1625090sHY = (AbstractC1625090sHY) c1623630sFC.LIZ) != null) {
                        obj = abstractC1625090sHY.b;
                    } else {
                        obj = null;
                    }
                    sb.append(obj);
                    cardAlogParamsBuilder.LIZJ(StringBuilderCache.release(sb));
                    interfaceC1623900sFd.LIZ(cardAlogParamsBuilder.LIZIZ());
                }
                CardContext cardContextLJJJIL4 = LJJJIL();
                if (cardContextLJJJIL4 != null && (interfaceC1623990sFm = cardContextLJJJIL4.e) != null) {
                    interfaceC1623990sFm.kg1(c1623630sFC.LIZ);
                }
                CardContext cardContextLJJJIL5 = LJJJIL();
                if (cardContextLJJJIL5 != null && (interfaceC1623880sFbNi2 = cardContextLJJJIL5.Ni(MsgWindowPosition.BOTTOM_RIGHT)) != null) {
                    interfaceC1623880sFbNi2.LLILZIL(c1623630sFC.LIZ);
                }
            }
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
            ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
            interfaceC1623900sFdLIZ.LIZJ(interfaceC1591810rPsLJFF);
        }
        RxBus rxBusLIZJ = RxBus.LIZJ();
        InterfaceC1591810rPs interfaceC1591810rPsLJFF2 = C1689206ch.LJFF(0L, ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
        if (interfaceC1591810rPsLJFF2 != null && (interfaceC1162204ZtGb = interfaceC1591810rPsLJFF2.gb()) != null) {
            value = interfaceC1162204ZtGb.getValue();
        }
        rxBusLIZJ.LIZ(new C1986407jX(value));
        List<Class<? extends C1528505rs>> listCc = Cc();
        if (listCc != null) {
            Iterator<T> it = listCc.iterator();
            while (it.hasNext()) {
                LJJJI((Class) it.next(), new MsgWindowCardTetris$onViewCreated$3$1(this));
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Integer numValueOf;
        InterfaceC1623670sFG interfaceC1623670sFG = null;
        if (message != null) {
            numValueOf = Integer.valueOf(message.what);
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 1002) {
                InterfaceC1623670sFG interfaceC1623670sFG2 = this.v;
                if (interfaceC1623670sFG2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("msgWindowPositionAdjuster");
                } else {
                    interfaceC1623670sFG = interfaceC1623670sFG2;
                }
                interfaceC1623670sFG.LIZLLL();
                return;
            }
            if (numValueOf.intValue() == 1001) {
                InterfaceC1623670sFG interfaceC1623670sFG3 = this.v;
                if (interfaceC1623670sFG3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("msgWindowPositionAdjuster");
                } else {
                    interfaceC1623670sFG = interfaceC1623670sFG3;
                }
                interfaceC1623670sFG.LIZIZ();
                return;
            }
            if (numValueOf.intValue() == 1003) {
                InterfaceC1623670sFG interfaceC1623670sFG4 = this.v;
                if (interfaceC1623670sFG4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("msgWindowPositionAdjuster");
                } else {
                    interfaceC1623670sFG = interfaceC1623670sFG4;
                }
                interfaceC1623670sFG.LIZ();
                return;
            }
            if (numValueOf.intValue() == 1004) {
                InterfaceC1623670sFG interfaceC1623670sFG5 = this.v;
                if (interfaceC1623670sFG5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("msgWindowPositionAdjuster");
                } else {
                    interfaceC1623670sFG = interfaceC1623670sFG5;
                }
                interfaceC1623670sFG.LJ();
                return;
            }
            if (numValueOf.intValue() != 1005) {
                return;
            }
            InterfaceC1623670sFG interfaceC1623670sFG6 = this.v;
            if (interfaceC1623670sFG6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("msgWindowPositionAdjuster");
            } else {
                interfaceC1623670sFG = interfaceC1623670sFG6;
            }
            interfaceC1623670sFG.LIZJ();
        }
    }

    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1623720sFL) {
            C1623720sFL c1623720sFL = (C1623720sFL) event;
            if (!c1623720sFL.LJ.LIZ && !QmiHandler.hasMessages2(this.u, 1005)) {
                this.u.sendEmptyMessage(1005);
                return;
            }
            if (c1623720sFL.LIZIZ && !QmiHandler.hasMessages2(this.u, 1002)) {
                this.u.sendEmptyMessage(1002);
            }
            if (c1623720sFL.LIZ && !QmiHandler.hasMessages2(this.u, 1001)) {
                this.u.sendEmptyMessage(1001);
            }
            if (c1623720sFL.LIZJ && !QmiHandler.hasMessages2(this.u, 1003)) {
                this.u.sendEmptyMessage(1003);
            }
            if (c1623720sFL.LIZLLL && !QmiHandler.hasMessages2(this.u, 1004)) {
                this.u.sendEmptyMessage(1004);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        C07YI c07yiLIZ;
        IRoom iRoomMiddlewareRoom;
        InterfaceC1162704Zy<Pair<Long, Object>> interfaceC1162704ZyLJJIZ;
        Map<String, String> mapIb;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
        if (interfaceC1591810rPsLJFF != null && (mapIb = interfaceC1591810rPsLJFF.ib()) != null) {
            mapIb.put("onCreate", ProfileManager.VERSION);
        }
        DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        if (dataCenter != null && (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) != null) {
            long id = iRoomMiddlewareRoom.getId();
            InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
            if (interfaceC1613830rzOLIZJ != null && (interfaceC1162704ZyLJJIZ = interfaceC1613830rzOLIZJ.LJJIZ()) != null) {
                interfaceC1162704ZyLJJIZ.setValue(new Pair<>(Long.valueOf(id), this));
            }
        }
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d42a5);
        Intrinsics.checkNotNull(viewLIZJ, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewLIZJ;
        this.f6007t = constraintLayout;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            constraintLayout = null;
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.bu3);
        if (viewGroup != null) {
            InterfaceC1623670sFG interfaceC1623670sFGCreateMsgWindowPositionAdjuster = ((ICardInnerService) ServiceManager.LJIIJ(ICardInnerService.class)).createMsgWindowPositionAdjuster(viewGroup);
            interfaceC1623670sFGCreateMsgWindowPositionAdjuster.load();
            this.v = interfaceC1623670sFGCreateMsgWindowPositionAdjuster;
        } else {
            viewGroup = null;
        }
        this.q = viewGroup;
        if (C1619206Fn.LJIIIIZZ((MiddlewareBaseLayerContext) LJJIJIIJI()) && (c07yiLIZ = C1460470o02.LIZ(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter(), 0L)) != null) {
            c07yiLIZ.Lx0(this.x);
        }
        ConstraintLayout constraintLayout2 = this.f6007t;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return constraintLayout2;
    }
}
