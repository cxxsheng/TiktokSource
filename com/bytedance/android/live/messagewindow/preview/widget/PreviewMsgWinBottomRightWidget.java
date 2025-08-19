package com.bytedance.android.live.messagewindow.preview.widget;

import X.AbstractC1625090sHY;
import X.C04YF;
import X.C1528505rs;
import X.C1623620sFB;
import X.C1623630sFC;
import X.C1623720sFL;
import X.C1623960sFj;
import X.C1624090sFw;
import X.C1689206ch;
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
import Y.AConsumerS119S0100000_32;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.messagewindow.framework.context.CardContext;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.lifecycle.ICardLifecycle$State;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.android.live.room.api.messagewindow.service.ICardInnerService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.preview.merge.IPreviewClientComponentKey;
import com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.livesdk.preview.merge.MergeDataContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PreviewMsgWinBottomRightWidget extends PreviewMsgWinCommonWidget implements WeakHandler.IHandler, IPreviewDynamicWidget {
    public final String d = "PreviewMsgWinBottomRightWidget";
    public final MsgWindowPosition e = MsgWindowPosition.BOTTOM_RIGHT;
    public ConstraintLayout f;
    public final WeakHandler g;
    public InterfaceC1623670sFG h;
    public final C1624090sFw i;
    public final CompositeDisposable j;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d42a5;
    }

    @Override // com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public final boolean isDefaultPreviewClientComponentOpen(MergeDataContext mergeDataContext, IRoom iRoom) {
        return false;
    }

    @Override // com.bytedance.android.live.messagewindow.preview.widget.PreviewMsgWinCommonWidget, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.messagewindow.preview.widget.PreviewMsgWinCommonWidget
    public final C1624090sFw Jg() {
        return this.i;
    }

    @Override // com.bytedance.android.live.messagewindow.preview.widget.PreviewMsgWinCommonWidget
    public final String LLIZ() {
        return this.d;
    }

    @Override // com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public final String getPreviewClientComponentKey() {
        return IPreviewClientComponentKey.INSTANCE.getPREVIEW_INTERACT_CARD();
    }

    public PreviewMsgWinBottomRightWidget() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "PreviewMsgWinBottomRightWidget_<init>_msgWindowHandler");
        this.g = weakHandler;
        this.i = new C1624090sFw(new InterfaceC1623710sFK() { // from class: X.0sFH
            @Override // X.InterfaceC1623710sFK
            public final WidgetElement LIZ(ViewGroup elementView, Class widgetClass, boolean z, boolean z2, Object[] objArr) {
                Intrinsics.checkNotNullParameter(widgetClass, "widgetClass");
                Intrinsics.checkNotNullParameter(elementView, "elementView");
                return null;
            }
        });
        this.j = new CompositeDisposable();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi;
        CompositeDisposable compositeDisposable;
        List<AbstractC1625090sHY> list;
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi2;
        InterfaceC1623900sFd interfaceC1623900sFd;
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi3;
        Set setKeySet = ((ConcurrentHashMap) this.b).keySet();
        if ((!setKeySet.isEmpty()) && (list = CollectionsKt___CollectionsKt.toList(setKeySet)) != null) {
            for (AbstractC1625090sHY abstractC1625090sHY : list) {
                if (abstractC1625090sHY.LJJIII()) {
                    if (abstractC1625090sHY.isShowing()) {
                        CardContext cardContextIg = Ig();
                        if (cardContextIg != null && (interfaceC1623880sFbNi3 = cardContextIg.Ni(abstractC1625090sHY.getPosition())) != null) {
                            interfaceC1623880sFbNi3.LLJ(abstractC1625090sHY);
                        }
                        CardContext cardContextIg2 = Ig();
                        if (cardContextIg2 != null && (interfaceC1623880sFbNi2 = cardContextIg2.Ni(abstractC1625090sHY.getPosition())) != null) {
                            interfaceC1623880sFbNi2.LLJJI(abstractC1625090sHY);
                            abstractC1625090sHY.LJFF(ICardLifecycle$State.Stored);
                            CardContext cardContextIg3 = Ig();
                            if (cardContextIg3 != null && (interfaceC1623900sFd = cardContextIg3.i) != null) {
                                CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                                cardAlogParamsBuilder.LIZLLL(this.d);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("showing temporary card store, ");
                                sb.append(abstractC1625090sHY.b);
                                cardAlogParamsBuilder.LIZJ(StringBuilderCache.release(sb));
                                interfaceC1623900sFd.LIZ(cardAlogParamsBuilder.LIZIZ());
                            }
                        }
                    }
                } else {
                    abstractC1625090sHY.dismiss();
                }
            }
        }
        CardContext cardContextIg4 = Ig();
        if (cardContextIg4 != null && (compositeDisposable = cardContextIg4.f6012m) != null) {
            compositeDisposable.clear();
        }
        CardContext cardContextIg5 = Ig();
        if (cardContextIg5 != null && (interfaceC1623880sFbNi = cardContextIg5.Ni(MsgWindowPosition.BOTTOM_RIGHT)) != null) {
            interfaceC1623880sFbNi.LLILLJJLI();
        }
        QmiHandler.removeMessages2(this.g, 1001);
        QmiHandler.removeMessages2(this.g, 1002);
        QmiHandler.removeMessages2(this.g, 1003);
        QmiHandler.removeMessages2(this.g, 1004);
        InterfaceC1623670sFG interfaceC1623670sFG = this.h;
        if (interfaceC1623670sFG != null) {
            interfaceC1623670sFG.unload();
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            interfaceC1623900sFdLIZ.LIZLLL();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View view = this.contentView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        this.f = (ConstraintLayout) view;
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Integer numValueOf;
        InterfaceC1623670sFG interfaceC1623670sFG;
        if (message != null && (numValueOf = Integer.valueOf(message.what)) != null) {
            if (numValueOf.intValue() == 1002) {
                InterfaceC1623670sFG interfaceC1623670sFG2 = this.h;
                if (interfaceC1623670sFG2 != null) {
                    interfaceC1623670sFG2.LIZLLL();
                    return;
                }
                return;
            }
            if (numValueOf.intValue() == 1001) {
                InterfaceC1623670sFG interfaceC1623670sFG3 = this.h;
                if (interfaceC1623670sFG3 == null) {
                    return;
                }
                interfaceC1623670sFG3.LIZIZ();
                return;
            }
            if (numValueOf.intValue() == 1003) {
                InterfaceC1623670sFG interfaceC1623670sFG4 = this.h;
                if (interfaceC1623670sFG4 == null) {
                    return;
                }
                interfaceC1623670sFG4.LIZ();
                return;
            }
            if (numValueOf.intValue() == 1004) {
                InterfaceC1623670sFG interfaceC1623670sFG5 = this.h;
                if (interfaceC1623670sFG5 == null) {
                    return;
                }
                interfaceC1623670sFG5.LJ();
                return;
            }
            if (numValueOf.intValue() != 1005 || (interfaceC1623670sFG = this.h) == null) {
                return;
            }
            interfaceC1623670sFG.LIZJ();
        }
    }

    public final void onEvent(C1528505rs event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1623720sFL) {
            C1623720sFL c1623720sFL = (C1623720sFL) event;
            if (!c1623720sFL.LJ.LIZ && !QmiHandler.hasMessages2(this.g, 1005)) {
                this.g.sendEmptyMessage(1005);
                return;
            }
            if (c1623720sFL.LIZIZ && !QmiHandler.hasMessages2(this.g, 1002)) {
                this.g.sendEmptyMessage(1002);
            }
            if (c1623720sFL.LIZ && !QmiHandler.hasMessages2(this.g, 1001)) {
                this.g.sendEmptyMessage(1001);
            }
            if (c1623720sFL.LIZJ && !QmiHandler.hasMessages2(this.g, 1003)) {
                this.g.sendEmptyMessage(1003);
            }
            if (c1623720sFL.LIZLLL && !QmiHandler.hasMessages2(this.g, 1004)) {
                this.g.sendEmptyMessage(1004);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtFm1;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi;
        Iterable<C1623630sFC> iterableLLJJIJI;
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi2;
        InterfaceC1623990sFm interfaceC1623990sFm;
        InterfaceC1623900sFd interfaceC1623900sFd;
        Object obj;
        AbstractC1625090sHY abstractC1625090sHY;
        InterfaceC1613830rzO interfaceC1613830rzOLIZLLL;
        InterfaceC1162704Zy<Pair<Long, Object>> interfaceC1162704ZyLJJIZ;
        InterfaceC1591810rPs interfaceC1591810rPsLJI;
        Map<String, String> mapIb;
        MiddlewareRoomContext middlewareRoomContext = getMiddlewareRoomContext();
        if (middlewareRoomContext != null && (interfaceC1591810rPsLJI = C1689206ch.LJI(middlewareRoomContext)) != null && (mapIb = interfaceC1591810rPsLJI.ib()) != null) {
            mapIb.put("onCreate", ProfileManager.VERSION);
        }
        DataCenter dataCenter = this.dataCenter;
        Integer value = null;
        if (dataCenter != null) {
            IRoom empty_iroom = DataCenterMiddlewareExKt.getEMPTY_IROOM();
            Object obj2 = dataCenter.get("data_room", (String) null);
            if (!(obj2 instanceof IRoom)) {
                obj2 = null;
            }
            IRoom iRoom = (IRoom) obj2;
            if (iRoom == null) {
                if (empty_iroom != null) {
                }
            } else {
                empty_iroom = iRoom;
            }
            long id = empty_iroom.getId();
            MiddlewareRoomContext middlewareRoomContext2 = getMiddlewareRoomContext();
            if (middlewareRoomContext2 != null && (interfaceC1613830rzOLIZLLL = C1689206ch.LIZLLL(middlewareRoomContext2)) != null && (interfaceC1162704ZyLJJIZ = interfaceC1613830rzOLIZLLL.LJJIZ()) != null) {
                interfaceC1162704ZyLJJIZ.setValue(new Pair<>(Long.valueOf(id), this));
            }
        }
        ConstraintLayout constraintLayout = this.f;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            constraintLayout = null;
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.bu3);
        if (viewGroup != null) {
            InterfaceC1623670sFG interfaceC1623670sFGCreateMsgWindowPositionAdjuster = ((ICardInnerService) ServiceManager.LJIIJ(ICardInnerService.class)).createMsgWindowPositionAdjuster(viewGroup);
            interfaceC1623670sFGCreateMsgWindowPositionAdjuster.load();
            this.h = interfaceC1623670sFGCreateMsgWindowPositionAdjuster;
        } else {
            viewGroup = null;
        }
        this.c = viewGroup;
        CardContext cardContextIg = Ig();
        if (cardContextIg != null) {
            cardContextIg.al1(this.e, this);
        }
        CardContext cardContextIg2 = Ig();
        if (cardContextIg2 != null && (interfaceC1623880sFbNi = cardContextIg2.Ni(MsgWindowPosition.BOTTOM_RIGHT)) != null && (iterableLLJJIJI = interfaceC1623880sFbNi.LLJJIJI()) != null) {
            for (C1623630sFC c1623630sFC : iterableLLJJIJI) {
                CardContext cardContextIg3 = Ig();
                if (cardContextIg3 != null && (interfaceC1623900sFd = cardContextIg3.i) != null) {
                    CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                    cardAlogParamsBuilder.LIZLLL(this.d);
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
                CardContext cardContextIg4 = Ig();
                if (cardContextIg4 != null && (interfaceC1623990sFm = cardContextIg4.e) != null) {
                    interfaceC1623990sFm.kg1(c1623630sFC.LIZ);
                }
                CardContext cardContextIg5 = Ig();
                if (cardContextIg5 != null && (interfaceC1623880sFbNi2 = cardContextIg5.Ni(MsgWindowPosition.BOTTOM_RIGHT)) != null) {
                    interfaceC1623880sFbNi2.LLILZIL(c1623630sFC.LIZ);
                }
            }
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            if (this.dataContext != null) {
                roomDataContext = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(this.dataCenter, 0L);
            } else {
                roomDataContext = null;
            }
            interfaceC1623900sFdLIZ.LIZJ(roomDataContext);
        }
        RxBus rxBusLIZJ = RxBus.LIZJ();
        C04YF c04yf = MiddlewareRoomContext.y8;
        DataCenter dataCenter2 = this.dataCenter;
        c04yf.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, dataCenter2);
        if (middlewareRoomContextLIZ != null && (interfaceC1162204ZtFm1 = middlewareRoomContextLIZ.Fm1()) != null) {
            value = interfaceC1162204ZtFm1.getValue();
        }
        rxBusLIZJ.LIZ(new C1986407jX(value));
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(C1623720sFL.class);
        if (listListOf != null) {
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ((Class) it.next()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new PreviewMsgWinBottomRightWidget$onLoad$5$1(this), 44)), this.j);
            }
        }
    }
}
