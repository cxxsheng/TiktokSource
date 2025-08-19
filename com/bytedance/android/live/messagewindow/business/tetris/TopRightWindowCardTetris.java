package com.bytedance.android.live.messagewindow.business.tetris;

import X.C1624090sFw;
import X.C1689206ch;
import X.C1699506eM;
import X.C787200Unb;
import X.InterfaceC1162704Zy;
import X.InterfaceC1613830rzO;
import X.InterfaceC1623710sFK;
import X.InterfaceC1636606Mf;
import Y.AConsumerS119S0100000_32;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.TetrisComponentKey;
import com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.core.widget.layer.TemplateConstants$ContainerId;
import com.bytedance.android.live.messagewindow.framework.container.AbsMsgWindowContainer;
import com.bytedance.android.live.messagewindow.framework.context.CardContext;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.service.dependenceproxy.IMsgWindowProxyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.WidgetVisibilityChangeEvent;
import com.bytedance.android.livesdk.room.api.ITetrisDSLComponent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class TopRightWindowCardTetris extends AbsMsgWindowContainer<MiddlewareBaseLayerContext> {
    public ViewGroup s;
    public final MsgWindowPosition r = MsgWindowPosition.TOP_RIGHT;

    /* renamed from: t, reason: collision with root package name */
    public final CompositeDisposable f6009t = new CompositeDisposable();
    public final C1624090sFw u = new C1624090sFw(new InterfaceC1623710sFK() { // from class: X.0sFJ
        @Override // X.InterfaceC1623710sFK
        public final WidgetElement LIZ(ViewGroup elementView, Class widgetClass, boolean z, boolean z2, Object[] objArr) {
            Intrinsics.checkNotNullParameter(widgetClass, "widgetClass");
            Intrinsics.checkNotNullParameter(elementView, "elementView");
            return this.LIZ.LJJIL(elementView, widgetClass, z, z2, objArr);
        }
    });

    @Override // com.bytedance.android.live.messagewindow.framework.container.AbsMsgWindowContainer
    public final String LJJJJIZL() {
        return "TopRightWindowCardTetris";
    }

    @Override // com.bytedance.android.live.messagewindow.framework.container.AbsMsgWindowContainer, com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.messagewindow.framework.container.AbsMsgWindowContainer
    public final C1624090sFw LJJJJ() {
        return this.u;
    }

    @Override // com.bytedance.android.live.messagewindow.framework.container.AbsMsgWindowContainer
    public final DataCenter LJJJJI() {
        return ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        super.onDestroy();
        LJJJJJ();
        this.f6009t.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        IRoom iRoomMiddlewareRoom;
        InterfaceC1162704Zy<Pair<Long, Object>> interfaceC1162704ZyLJIILIIL;
        CardContext cardContextLJJJIL = LJJJIL();
        if (cardContextLJJJIL != null) {
            cardContextLJJJIL.al1(this.r, this);
        }
        DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        if (dataCenter != null && (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) != null) {
            long id = iRoomMiddlewareRoom.getId();
            InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
            if (interfaceC1613830rzOLIZJ != null && (interfaceC1162704ZyLJIILIIL = interfaceC1613830rzOLIZJ.LJIILIIL()) != null) {
                interfaceC1162704ZyLJIILIIL.setValue(new Pair<>(Long.valueOf(id), this));
            }
        }
        this.f6009t.add(RxBus.LIZJ().LIZIZ(WidgetVisibilityChangeEvent.class).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS936S0100000_52(this, 14), 26)));
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        ITetrisDSLComponent iTetrisDSLComponentLIZ;
        View viewLIZJ;
        InterfaceC1636606Mf dSLContainerDynamicProxy;
        IRoom iRoomMiddlewareRoom;
        InterfaceC1162704Zy<Pair<Long, Object>> interfaceC1162704ZyLJIILIIL;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        if (dataCenter != null && (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) != null) {
            long id = iRoomMiddlewareRoom.getId();
            InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
            if (interfaceC1613830rzOLIZJ != null && (interfaceC1162704ZyLJIILIIL = interfaceC1613830rzOLIZJ.LJIILIIL()) != null) {
                interfaceC1162704ZyLJIILIIL.setValue(new Pair<>(Long.valueOf(id), this));
            }
        }
        if (C787200Unb.LIZIZ()) {
            IMsgWindowProxyService iMsgWindowProxyService = (IMsgWindowProxyService) ServiceManager.getService(IMsgWindowProxyService.class);
            if (iMsgWindowProxyService != null && (dSLContainerDynamicProxy = iMsgWindowProxyService.getDSLContainerDynamicProxy()) != null) {
                iTetrisDSLComponentLIZ = dSLContainerDynamicProxy.LIZ((MiddlewareBaseLayerContext) LJJIJIIJI(), TemplateConstants$ContainerId.INSTANCE.getCon_4_1(), this);
            } else {
                iTetrisDSLComponentLIZ = null;
            }
            setDslComponentHelper(iTetrisDSLComponentLIZ);
            if (getDslComponentHelper() != null) {
                HashMap<String, Function1<ViewGroup, Unit>> onViewCreatedCallMap = getOnViewCreatedCallMap();
                TetrisComponentKey tetrisComponentKey = TetrisComponentKey.UNIQUE_NATIVE_VIEW;
                onViewCreatedCallMap.put(tetrisComponentKey.getKey(), new ALambdaS916S0100000_32(this, 23));
                ITetrisDSLComponent dslComponentHelper = getDslComponentHelper();
                if (dslComponentHelper == null || (viewLIZJ = dslComponentHelper.createDSLRootView()) == null) {
                    viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d42a5);
                }
                Intrinsics.checkNotNull(viewLIZJ, "null cannot be cast to non-null type android.view.ViewGroup");
                this.s = (ViewGroup) viewLIZJ;
                ITetrisDSLComponent dslComponentHelper2 = getDslComponentHelper();
                if (dslComponentHelper2 != null) {
                    String key = tetrisComponentKey.getKey();
                    ViewGroup viewGroup = this.s;
                    if (viewGroup == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        viewGroup = null;
                    }
                    dslComponentHelper2.replaceComponentView(key, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.bu3));
                }
                ViewGroup viewGroup2 = this.s;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    return null;
                }
                return viewGroup2;
            }
        }
        View viewLIZJ2 = inflater.LIZJ(R.layout.__res_0x7f0d42a5);
        Intrinsics.checkNotNull(viewLIZJ2, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup3 = (ViewGroup) viewLIZJ2;
        this.s = viewGroup3;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup3 = null;
        }
        this.q = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.bu3);
        ViewGroup viewGroup4 = this.s;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return viewGroup4;
    }
}
