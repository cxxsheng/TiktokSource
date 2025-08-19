package com.bytedance.android.live.messagewindow;

import X.AbstractC1625090sHY;
import X.C06FY;
import X.C06GA;
import X.C06GB;
import X.C06GC;
import X.C06NV;
import X.C06NX;
import X.C07YS;
import X.C07YY;
import X.C1471820oIL;
import X.C1623720sFL;
import X.C1623740sFN;
import X.C1623770sFQ;
import X.C1623840sFX;
import X.C1623850sFY;
import X.C1623890sFc;
import X.C1623920sFf;
import X.C1623960sFj;
import X.C1624460sGX;
import X.C1627510sLS;
import X.C1689206ch;
import X.C183Q;
import X.InterfaceC1613830rzO;
import X.InterfaceC1623860sFZ;
import X.InterfaceC1623900sFd;
import X.InterfaceC1623930sFg;
import X.InterfaceC1623990sFm;
import X.InterfaceC1625120sHb;
import X.InterfaceC1625280sHr;
import X.InterfaceC1626060sJ7;
import X.InterfaceC1702406ep;
import X.InterfaceC2395601IjT;
import X.InterfaceC652690Pc8;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.messagewindow.business.card.PortraitBottomRightBannerCard;
import com.bytedance.android.live.messagewindow.business.tetris.MsgWindowCardTetris;
import com.bytedance.android.live.messagewindow.business.widget.VideoOrLinkShellCardWidget;
import com.bytedance.android.live.messagewindow.framework.ability.CardAbilityImpl;
import com.bytedance.android.live.messagewindow.framework.context.CardContext;
import com.bytedance.android.live.messagewindow.framework.context.CommonCardContext;
import com.bytedance.android.live.messagewindow.preview.widget.PreviewMsgWinBottomRightWidget;
import com.bytedance.android.live.room.api.messagewindow.builder.card.CommonCardBuilder;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.identity.CardTypeAndPriority;
import com.bytedance.android.live.room.api.messagewindow.manager.IFloatingBannerManager;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardResponse;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.android.live.room.api.messagewindow.process.MsgWindowAdjustSource;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.room.api.messagewindow.service.IPlatformCardService;
import com.bytedance.android.live.room.api.messagewindow.state.MsgWindowState;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class MsgWindowService implements IMsgWindowService {
    public static /* synthetic */ void getFloatingBannerManagerMember$annotations(DataCenter dataCenter) {
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService
    public C06NV businessCards() {
        return new C06NV() { // from class: X.0sFo
            @Override // X.C06NV
            public final C1624140sG1 LIZ(DataCenter dataCenter) {
                return new C1624140sG1(dataCenter);
            }

            @Override // X.C06NV
            public final PortraitBottomRightBannerCard LIZIZ(DataCenter dataCenter, View bannerContainerView, CardTypeAndPriority cardTypeAndPriority) {
                Intrinsics.checkNotNullParameter(bannerContainerView, "bannerContainerView");
                Intrinsics.checkNotNullParameter(cardTypeAndPriority, "cardTypeAndPriority");
                return new PortraitBottomRightBannerCard(dataCenter, bannerContainerView, cardTypeAndPriority);
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService, com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService
    public InterfaceC652690Pc8 cardRecorder() {
        return new InterfaceC652690Pc8() { // from class: X.0sFa
            @Override // X.InterfaceC652690Pc8
            public final boolean LIZ(DataCenter dataCenter, MsgWindowPosition position) {
                InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi;
                Collection<Record> collectionLLILLL;
                Intrinsics.checkNotNullParameter(position, "position");
                CardContext.o.getClass();
                InterfaceC1623860sFZ interfaceC1623860sFZLIZ = C1623850sFY.LIZ(dataCenter);
                if (interfaceC1623860sFZLIZ != null && (interfaceC1623880sFbNi = interfaceC1623860sFZLIZ.Ni(position)) != null && (collectionLLILLL = interfaceC1623880sFbNi.LLILLL()) != 0) {
                    return !collectionLLILLL.isEmpty();
                }
                return false;
            }

            @Override // X.InterfaceC652690Pc8
            public final boolean LIZIZ(DataCenter dataCenter, Object identity, MsgWindowPosition position) {
                InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi;
                Intrinsics.checkNotNullParameter(identity, "identity");
                Intrinsics.checkNotNullParameter(position, "position");
                CardContext.o.getClass();
                InterfaceC1623860sFZ interfaceC1623860sFZLIZ = C1623850sFY.LIZ(dataCenter);
                if (interfaceC1623860sFZLIZ != null && (interfaceC1623880sFbNi = interfaceC1623860sFZLIZ.Ni(position)) != null && interfaceC1623880sFbNi.LLJJIJIIJIL(identity)) {
                    return true;
                }
                return false;
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService
    public Class<?> getBackendModelClass() {
        return CommonCardResponse.Data.class;
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService
    public Class<? extends LiveRecyclableWidget> getPreviewMsgWinBottomRightWidget() {
        return PreviewMsgWinBottomRightWidget.class;
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService, com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService
    public InterfaceC1623990sFm msgWindowManager() {
        return new InterfaceC1623990sFm() { // from class: X.0sFk
            @Override // X.InterfaceC1623990sFm
            public final void VN(AbstractC1625090sHY msgWindow) {
                InterfaceC1623990sFm interfaceC1623990sFmLJJIJIIJI;
                Intrinsics.checkNotNullParameter(msgWindow, "msgWindow");
                if (msgWindow instanceof AbstractC1625090sHY) {
                    DataCenter dataCenter = msgWindow.getDataCenter();
                    CardContext.o.getClass();
                    InterfaceC1623860sFZ interfaceC1623860sFZLIZ = C1623850sFY.LIZ(dataCenter);
                    if (interfaceC1623860sFZLIZ != null && (interfaceC1623990sFmLJJIJIIJI = interfaceC1623860sFZLIZ.LJJIJIIJI()) != null) {
                        interfaceC1623990sFmLJJIJIIJI.VN(msgWindow);
                    }
                }
            }

            @Override // X.InterfaceC1623990sFm
            public final void kg1(InterfaceC1625070sHW msgWindow) {
                InterfaceC1623990sFm interfaceC1623990sFmLJJIJIIJI;
                Intrinsics.checkNotNullParameter(msgWindow, "msgWindow");
                if (msgWindow instanceof AbstractC1625090sHY) {
                    DataCenter dataCenter = ((AbstractC1625090sHY) msgWindow).getDataCenter();
                    CardContext.o.getClass();
                    InterfaceC1623860sFZ interfaceC1623860sFZLIZ = C1623850sFY.LIZ(dataCenter);
                    if (interfaceC1623860sFZLIZ != null && (interfaceC1623990sFmLJJIJIIJI = interfaceC1623860sFZLIZ.LJJIJIIJI()) != null) {
                        interfaceC1623990sFmLJJIJIIJI.kg1(msgWindow);
                    }
                }
            }

            @Override // X.InterfaceC1623990sFm
            public final void uJ0(AbstractC1625090sHY msgWindow) {
                InterfaceC1623990sFm interfaceC1623990sFmLJJIJIIJI;
                Intrinsics.checkNotNullParameter(msgWindow, "msgWindow");
                if (msgWindow instanceof AbstractC1625090sHY) {
                    DataCenter dataCenter = msgWindow.getDataCenter();
                    CardContext.o.getClass();
                    InterfaceC1623860sFZ interfaceC1623860sFZLIZ = C1623850sFY.LIZ(dataCenter);
                    if (interfaceC1623860sFZLIZ != null && (interfaceC1623990sFmLJJIJIIJI = interfaceC1623860sFZLIZ.LJJIJIIJI()) != null) {
                        interfaceC1623990sFmLJJIJIIJI.uJ0(msgWindow);
                    }
                }
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService
    public InterfaceC2395601IjT commonCardBuilder() {
        return new CommonCardBuilder();
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService, com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService
    public boolean getCardContainerOptConfig() {
        return C1624460sGX.LIZ();
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService
    public LayerDescriptor<? extends LayerContext> getCommonCardServiceTetrisDesc() {
        return new C06FY<MiddlewareBaseLayerContext>() { // from class: X.06XI
            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return C1626030sJ4.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getPortraitCommonCardArea();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double anchorPriority(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return 0.1d;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double audienceLandscapePriority(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return 0.1d;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double audiencePortraitPriority(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return 0.1d;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return C06XN.LIZ.getValue().LJII();
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService
    public Tetris getCommonCardServiceWidget() {
        return new MsgWindowCardTetris();
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService
    public LayerDescriptor<? extends LayerContext> getMsgWindowCardTetrisDesc() {
        return new C06GC();
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService
    public LayerDescriptor<? extends LayerContext> getTempDraggableComponentTetrisDesc() {
        return new TetrisDescriptor<MiddlewareBaseLayerContext>() { // from class: X.06ER
            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
            public final Tetris LIZ() {
                return new LiveTetris() { // from class: X.0riq
                    public final EmptyDisposable o;

                    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
                    public final void LJJIJLIJ() {
                    }

                    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    {
                        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
                        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
                        this.o = emptyDisposable;
                    }

                    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
                    public final void onDestroy() {
                        super.onDestroy();
                        this.o.dispose();
                    }

                    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
                    public final View LJJIIZ(C1699506eM inflater) {
                        ViewGroup viewGroupLIZ;
                        Intrinsics.checkNotNullParameter(inflater, "inflater");
                        IFloatingBannerManager floatingBannerManager = ((IMsgWindowService) ServiceManager.LJIIJ(IMsgWindowService.class)).getFloatingBannerManager(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
                        if (floatingBannerManager == null) {
                            ALogger.e("TempDraggableTetris", "FloatingBannerManager is null!");
                            return new View(inflater.LIZIZ());
                        }
                        ViewGroup viewGroupLIZ2 = floatingBannerManager.LIZ();
                        if (viewGroupLIZ2 != null && UtilityKotlinExtentionsKt.LJIILLIIL(viewGroupLIZ2) != null && (viewGroupLIZ = floatingBannerManager.LIZ()) != null) {
                            UtilityKotlinExtentionsKt.removeFromParent(viewGroupLIZ);
                        }
                        return floatingBannerManager.LIZ();
                    }
                };
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_12;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return C1619206Fn.LJIIIIZZ(layerContext2);
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getTempDraggableWindow();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                ElementConstraint elementConstraint = new ElementConstraint(-1.0f, -1.0f);
                ElementConstraint.Side side = ElementConstraint.Side.TOP;
                elementConstraint.LJ(side, side, 128.0f);
                ElementConstraint.Side side2 = ElementConstraint.Side.RIGHT;
                elementConstraint.LJ(side2, side2, 0.0f);
                ElementConstraint.Side side3 = ElementConstraint.Side.BOTTOM;
                elementConstraint.LJ(side3, side3, 52.0f);
                return elementConstraint;
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService
    public LayerDescriptor<? extends LayerContext> getTopLeftMsgWindowCardTetrisDesc() {
        return new C06GA();
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService
    public LayerDescriptor<? extends LayerContext> getTopRightMsgWindowCardTetrisDesc() {
        return new C06GB();
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService
    public LayerDescriptor<? extends LayerContext> getVideoOrLinkShellCardTetrisDesc() {
        return new C06FY<MiddlewareBaseLayerContext>() { // from class: X.06Dh
            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return VideoOrLinkShellCardWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return true;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getVideoOrLinkCardShellService();
            }
        };
    }

    public MsgWindowService() {
        ServiceManager.registerService(IMsgWindowService.class, this);
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService, com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService
    public C06NX cardBuilder() {
        IPlatformCardService.Companion.getClass();
        IPlatformCardService iPlatformCardServiceLIZ = C1623890sFc.LIZ();
        if (iPlatformCardServiceLIZ != null) {
            return iPlatformCardServiceLIZ.newCardBuilder();
        }
        return null;
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService, com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService
    public InterfaceC1623900sFd cardMonitor() {
        IPlatformCardService.Companion.getClass();
        IPlatformCardService iPlatformCardServiceLIZ = C1623890sFc.LIZ();
        if (iPlatformCardServiceLIZ != null) {
            return iPlatformCardServiceLIZ.cardMonitor();
        }
        return null;
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService
    public boolean getSingleCommonCardSettingConfig(int i) {
        return C1624460sGX.LIZJ(i);
    }

    private final InterfaceC1623860sFZ cardContext(DataCenter dataCenter) {
        CardContext.o.getClass();
        return C1623850sFY.LIZ(dataCenter);
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService
    public InterfaceC1625120sHb cardAbilityImpl(AbstractC1625090sHY cardWindow) {
        Intrinsics.checkNotNullParameter(cardWindow, "cardWindow");
        return new CardAbilityImpl(cardWindow);
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService
    public InterfaceC1623930sFg cardStateDispatcher(DataCenter dataCenter) {
        C1623920sFf c1623920sFfUd;
        InterfaceC1623860sFZ interfaceC1623860sFZCardContext = cardContext(dataCenter);
        if (interfaceC1623860sFZCardContext == null || (c1623920sFfUd = interfaceC1623860sFZCardContext.Ud()) == null) {
            return new InterfaceC1623930sFg() { // from class: X.0sFe
                public static final C1616760s47<C0ZSH> LIZIZ = C1616770s48.LIZ();
                public static final Map<C0AE5, Map<MsgWindowPosition, C1616760s47<C1626410sJg>>> LIZJ;

                @Override // X.InterfaceC1623930sFg
                public final C1616760s47 LIZIZ() {
                    return LIZIZ;
                }

                static {
                    C1616770s48.LIZ();
                    C1616770s48.LIZ();
                    C1616770s48.LIZ();
                    C1616770s48.LIZ();
                    LIZJ = new LinkedHashMap();
                }

                @Override // X.InterfaceC1623930sFg
                public final C1616760s47<C1626410sJg> LIZ(C0AE5 c0ae5, MsgWindowPosition position) {
                    C1616760s47<C1626410sJg> c1616760s47LIZ;
                    Intrinsics.checkNotNullParameter(position, "position");
                    if (c0ae5 == null) {
                        return null;
                    }
                    Map<C0AE5, Map<MsgWindowPosition, C1616760s47<C1626410sJg>>> map = LIZJ;
                    LinkedHashMap linkedHashMap = (LinkedHashMap) map;
                    Map map2 = (Map) linkedHashMap.get(c0ae5);
                    if (map2 == null || (c1616760s47LIZ = (C1616760s47) map2.get(position)) == null) {
                        c1616760s47LIZ = C1616770s48.LIZ();
                        if (linkedHashMap.get(c0ae5) == null) {
                            map.put(c0ae5, new LinkedHashMap());
                        }
                        Map map3 = (Map) linkedHashMap.get(c0ae5);
                        if (map3 != null) {
                            map3.put(position, c1616760s47LIZ);
                        }
                    }
                    return c1616760s47LIZ;
                }
            };
        }
        return c1623920sFfUd;
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService
    public InterfaceC1625280sHr middlewareCardCtx(DataCenter dataCenter) {
        CardContext.o.getClass();
        return C1623850sFY.LIZ(dataCenter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final InterfaceC1702406ep<IFloatingBannerManager> getFloatingBannerManagerMember(DataCenter dataCenter) {
        InterfaceC1702406ep interfaceC1702406epLJIJJ;
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, dataCenter);
        if (interfaceC1613830rzOLIZJ != null) {
            interfaceC1702406epLJIJJ = interfaceC1613830rzOLIZJ.LJIJJ();
        } else {
            interfaceC1702406epLJIJJ = null;
        }
        if (!(interfaceC1702406epLJIJJ instanceof InterfaceC1702406ep)) {
            return null;
        }
        return interfaceC1702406epLJIJJ;
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService
    public IFloatingBannerManager getFloatingBannerManager(DataCenter dataCenter) {
        InterfaceC1702406ep<IFloatingBannerManager> floatingBannerManagerMember;
        if (dataCenter != null && (floatingBannerManagerMember = getFloatingBannerManagerMember(dataCenter)) != null) {
            return floatingBannerManagerMember.getValue();
        }
        return null;
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService
    public C1471820oIL getCommonCardWrapper(DataCenter dataCenter, int i) {
        Map<Integer, C1471820oIL> mapKb0;
        InterfaceC1626060sJ7 interfaceC1626060sJ7LIZIZ = C1623840sFX.LIZIZ(dataCenter);
        if (interfaceC1626060sJ7LIZIZ != null && (mapKb0 = interfaceC1626060sJ7LIZIZ.Kb0()) != null) {
            return mapKb0.get(Integer.valueOf(i));
        }
        return null;
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService, com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService
    public C1627510sLS initCardContext(DataCenter dataCenter, C1627510sLS roomContext) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        final CardContext cardContext = new CardContext(dataCenter, roomContext);
        C183Q.LIZ(C1623840sFX.LIZ(cardContext.c, "CardContextShared"), cardContext);
        InterfaceC1702406ep<InterfaceC1626060sJ7> interfaceC1702406epWa = cardContext.wa();
        if (interfaceC1702406epWa != null) {
            CommonCardContext commonCardContext = new CommonCardContext(cardContext.c, cardContext.b);
            C183Q.LIZ(C1623840sFX.LIZ(commonCardContext.b, "CommonCardContext"), commonCardContext);
            interfaceC1702406epWa.LIZLLL(commonCardContext);
        }
        InterfaceC1623900sFd interfaceC1623900sFd = cardContext.i;
        if (interfaceC1623900sFd != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZJ("initCardContext and shared");
            interfaceC1623900sFd.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("card_context_init");
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            interfaceC1623900sFdLIZ.LIZIZ(new C07YS(c07yyLIZIZ));
        }
        cardContext.n.clear();
        RxUtilKt.LIZIZ(cardContext.Yk1().subscribe(new Action() { // from class: X.0sFW
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.functions.Action
            public final void run() {
                InterfaceC1625290sHs interfaceC1625290sHs;
                cardContext.n.clear();
                Map<MsgWindowPosition, InterfaceC1625290sHs<AbstractC1625090sHY>> map = cardContext.k;
                if (map != null) {
                    Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                    while (it.hasNext()) {
                        InterfaceC1625290sHs interfaceC1625290sHs2 = (InterfaceC1625290sHs) ((Map.Entry) it.next()).getValue();
                        if (interfaceC1625290sHs2 != null) {
                            interfaceC1625290sHs2.K3();
                        }
                    }
                }
                Map<MsgWindowPosition, MsgWindowState<InterfaceC1625290sHs<AbstractC1625090sHY>>> map2 = cardContext.l;
                if (map2 != null) {
                    Iterator it2 = ((LinkedHashMap) map2).entrySet().iterator();
                    while (it2.hasNext()) {
                        MsgWindowState msgWindowState = (MsgWindowState) ((Map.Entry) it2.next()).getValue();
                        if (msgWindowState != null && (interfaceC1625290sHs = (InterfaceC1625290sHs) C1579790r6U.LIZIZ((AbstractC1443570nYm) msgWindowState.LIZ.c)) != null) {
                            interfaceC1625290sHs.K3();
                        }
                    }
                }
                Map<MsgWindowPosition, InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB>> map3 = cardContext.g;
                if (map3 != null) {
                    Iterator<Map.Entry<MsgWindowPosition, InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB>>> it3 = map3.entrySet().iterator();
                    while (it3.hasNext()) {
                        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> value = it3.next().getValue();
                        if (value != null) {
                            value.release();
                        }
                    }
                }
                cardContext.f.getClass();
                InterfaceC1623900sFd interfaceC1623900sFd2 = cardContext.i;
                if (interfaceC1623900sFd2 != null) {
                    CardAlogParamsBuilder cardAlogParamsBuilder2 = new CardAlogParamsBuilder();
                    cardAlogParamsBuilder2.LIZJ("CardContext onCleared");
                    interfaceC1623900sFd2.LIZ(cardAlogParamsBuilder2.LIZIZ());
                }
            }
        }), cardContext.n);
        return cardContext;
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService
    public void msgWindowPositionAdjust(MsgWindowAdjustSource source, C1623740sFN adjustConfig) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(adjustConfig, "adjustConfig");
        RxBus rxBusLIZJ = RxBus.LIZJ();
        C1623770sFQ c1623770sFQ = new C1623770sFQ(0);
        c1623770sFQ.LJFF = source;
        c1623770sFQ.LJ = adjustConfig;
        Float f = adjustConfig.LIZLLL;
        if (f != null) {
            f.floatValue();
            c1623770sFQ.LIZIZ = true;
        }
        Float f2 = adjustConfig.LIZIZ;
        if (f2 != null) {
            f2.floatValue();
            c1623770sFQ.LIZ = true;
        }
        Float f3 = adjustConfig.LIZJ;
        if (f3 != null) {
            f3.floatValue();
            c1623770sFQ.LIZJ = true;
        }
        Float f4 = adjustConfig.LJ;
        if (f4 != null) {
            f4.floatValue();
            c1623770sFQ.LIZLLL = true;
        }
        rxBusLIZJ.LIZ(new C1623720sFL(c1623770sFQ.LIZ, c1623770sFQ.LIZIZ, c1623770sFQ.LIZJ, c1623770sFQ.LIZLLL, c1623770sFQ.LJ, c1623770sFQ.LJFF));
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService
    public void storeCommonCardWrapper(DataCenter dataCenter, int i, C1471820oIL c1471820oIL) {
        Map<Integer, C1471820oIL> mapKb0;
        InterfaceC1626060sJ7 interfaceC1626060sJ7LIZIZ = C1623840sFX.LIZIZ(dataCenter);
        if (interfaceC1626060sJ7LIZIZ != null && (mapKb0 = interfaceC1626060sJ7LIZIZ.Kb0()) != null) {
            mapKb0.put(Integer.valueOf(i), c1471820oIL);
        }
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService
    public IFloatingBannerManager initFloatingBannerManager(Context context, C1627510sLS roomContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        InterfaceC1702406ep<IFloatingBannerManager> floatingBannerManagerMember = getFloatingBannerManagerMember(dataCenter);
        if (floatingBannerManagerMember != null) {
            floatingBannerManagerMember.LIZJ(new ALambdaS557S0200000_32(context, dataCenter, 1));
            return floatingBannerManagerMember.getValue();
        }
        return null;
    }
}
