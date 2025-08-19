package com.bytedance.android.livesdk.chatroom.vs.multicamera;

import X.AnonymousClass0701;
import X.C06AF;
import X.C06D6;
import X.C06DM;
import X.C06DN;
import X.C06F4;
import X.C06FB;
import X.C07JV;
import X.C1520605qb;
import X.C1536705tC;
import X.C15821061g;
import X.C1612106Cu;
import X.C1704906fE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1519405qP;
import X.InterfaceC1561705xE;
import X.InterfaceC1617706Ey;
import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs.multicamera.VSMultiCameraLayerController;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.livesdk.vscore_api.multicamera.IMultiCameraView;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.MultiTabManagerImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class VSMultiCameraLayerController implements InterfaceC1519405qP {
    public final MiddlewareBaseLayerContext LIZ;
    public final InterfaceC1561705xE LIZIZ;
    public final C06F4 LIZJ;
    public final MiddlewareBaseLayerContext.MiddlewareElements LIZLLL;
    public final InterfaceC1617706Ey LJ;
    public final LayerDescriptorList LJFF;
    public final LayerDescriptorList LJI;
    public final Boolean LJII;
    public final Boolean LJIIIIZZ;
    public final CompositeDisposable LJIIIZ;
    public AdaptDelayLayerController LJIIJ;
    public final List<Runnable> LJIIJJI;
    public final List<ElementType> LJIIL;

    @Override // X.InterfaceC1519405qP
    public void onDestroy() {
        LIZLLL();
        this.LJIIIZ.clear();
        AdaptDelayLayerController adaptDelayLayerController = this.LJIIJ;
        if (adaptDelayLayerController != null) {
            adaptDelayLayerController.onDestroy();
        }
    }

    public final void LIZLLL() {
        DataCenter dataCenter;
        for (Runnable runnable : this.LJIIJJI) {
            MiddlewareBaseLayerContext middlewareBaseLayerContext = this.LIZ;
            if (middlewareBaseLayerContext != null) {
                dataCenter = middlewareBaseLayerContext.getDataCenter();
            } else {
                dataCenter = null;
            }
            GlobalHandler.removeCallbacks(CMCIdentifyGen.genRoomIdentify(dataCenter), runnable);
        }
        ((ArrayList) this.LJIIJJI).clear();
    }

    public final ElementType LJ() {
        MiddlewareBaseLayerContext middlewareBaseLayerContext = this.LIZ;
        boolean z = false;
        if (middlewareBaseLayerContext != null && C06AF.LIZIZ(middlewareBaseLayerContext)) {
            z = true;
        }
        if (z) {
            MiddlewareBaseLayerContext.MiddlewareElements middlewareElements = this.LIZLLL;
            if (middlewareElements == null) {
                return null;
            }
            return middlewareElements.getMediaToolbar();
        }
        MiddlewareBaseLayerContext.MiddlewareElements middlewareElements2 = this.LIZLLL;
        if (middlewareElements2 == null) {
            return null;
        }
        return middlewareElements2.getToolbar();
    }

    public final void LJIIIIZZ(boolean z) {
        MiddlewareBaseLayerContext middlewareBaseLayerContext;
        DataCenter dataCenter;
        if (this.LJIIIIZZ.booleanValue() && (middlewareBaseLayerContext = this.LIZ) != null && (dataCenter = middlewareBaseLayerContext.getDataCenter()) != null) {
            dataCenter.lambda$put$1("cmd_toolbar_reload", Boolean.valueOf(z));
        }
    }

    public final void LJI(final Runnable runnable) {
        DataCenter dataCenter;
        if (runnable == null) {
            return;
        }
        if (this.LJII.booleanValue()) {
            MiddlewareBaseLayerContext middlewareBaseLayerContext = this.LIZ;
            if (middlewareBaseLayerContext != null) {
                dataCenter = middlewareBaseLayerContext.getDataCenter();
            } else {
                dataCenter = null;
            }
            String strGenRoomIdentify = CMCIdentifyGen.genRoomIdentify(dataCenter);
            Runnable runnable2 = new Runnable() { // from class: X.06Ez
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DataCenter dataCenter2;
                    if (this.a.LIZIZ.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
                        MiddlewareBaseLayerContext middlewareBaseLayerContext2 = this.a.LIZ;
                        if (middlewareBaseLayerContext2 != null) {
                            dataCenter2 = middlewareBaseLayerContext2.getDataCenter();
                        } else {
                            dataCenter2 = null;
                        }
                        String strGenRoomIdentify2 = CMCIdentifyGen.genRoomIdentify(dataCenter2);
                        final VSMultiCameraLayerController vSMultiCameraLayerController = this.a;
                        final Runnable runnable3 = runnable;
                        Runnable runnable4 = new Runnable() { // from class: X.06F1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (vSMultiCameraLayerController.LIZIZ.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
                                    runnable3.run();
                                }
                            }
                        };
                        vSMultiCameraLayerController.getClass();
                        ((ArrayList) vSMultiCameraLayerController.LJIIJJI).add(runnable4);
                        GlobalHandler.insertFrontQueue(strGenRoomIdentify2, runnable4);
                    }
                }
            };
            ((ArrayList) this.LJIIJJI).add(runnable2);
            GlobalHandler.insertFrontQueue(strGenRoomIdentify, runnable2);
            return;
        }
        runnable.run();
    }

    @Override // X.InterfaceC1519405qP
    public void LIZJ(Runnable runnable) {
        C1520605qb c1520605qbLJ;
        C1536705tC c1536705tC;
        PropertyOwner<Boolean> propertyOwner;
        Disposable disposableSubscribe;
        C1520605qb c1520605qbLJ2;
        C1536705tC c1536705tC2;
        PropertyOwner<Boolean> propertyOwner2;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        C06F4 c06f4 = this.LIZJ;
        if (c06f4 != null && (c1520605qbLJ2 = c06f4.LJ()) != null && (c1536705tC2 = c1520605qbLJ2.LIZLLL) != null && (propertyOwner2 = c1536705tC2.LIZIZ) != null && propertyOwner2.c.booleanValue()) {
            runnable.run();
            return;
        }
        C06F4 c06f42 = this.LIZJ;
        if (c06f42 == null || (c1520605qbLJ = c06f42.LJ()) == null || (c1536705tC = c1520605qbLJ.LIZLLL) == null || (propertyOwner = c1536705tC.LIZIZ) == null || (disposableSubscribe = propertyOwner.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, runnable, 88), 440))) == null) {
            return;
        }
        RxUtilKt.LIZIZ(disposableSubscribe, this.LJIIIZ);
    }

    public final void LJIIIZ(boolean z) {
        DataCenter dataCenter;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIJJ;
        MiddlewareBaseLayerContext middlewareBaseLayerContext = this.LIZ;
        if (middlewareBaseLayerContext != null) {
            dataCenter = middlewareBaseLayerContext.getDataCenter();
        } else {
            dataCenter = null;
        }
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtLJIJJ = c07jvLJIJI.LJIJJ()) != null && !interfaceC1162204ZtLJIJJ.getValue().booleanValue()) {
            if (z) {
                MiddlewareBaseLayerContext.MiddlewareElements middlewareElements = this.LIZLLL;
                if (middlewareElements != null) {
                    this.LIZIZ.nj(C15821061g.LJ, middlewareElements.getDigg());
                    InterfaceC1561705xE interfaceC1561705xE = this.LIZIZ;
                    LayerType layerType = C15821061g.LIZJ;
                    interfaceC1561705xE.nj(layerType, middlewareElements.getGift());
                    this.LIZIZ.nj(layerType, middlewareElements.getLandscapePublicScreenService());
                    return;
                }
                return;
            }
            this.LIZIZ.lj(C15821061g.LJ, this.LJ.LIZIZ());
            InterfaceC1561705xE interfaceC1561705xE2 = this.LIZIZ;
            LayerType layerType2 = C15821061g.LIZJ;
            interfaceC1561705xE2.lj(layerType2, this.LJ.LJIIIZ());
            this.LIZIZ.lj(layerType2, this.LJ.LJIILJJIL());
            return;
        }
        ALogger.i("VSMultiCameraLayerController", "Widget will not reload/unload when change camera among groups for cameraMessageShared is not false.");
    }

    public final boolean LJIIJ(boolean z, IMultiCameraView.Source source) {
        MiddlewareBaseLayerContext middlewareBaseLayerContext;
        if (!VSSettingKeys.LIVE_VS_USE_COMPONENT_STRATEGY_IN_PORTRAIT.getValue().booleanValue() || !z || (middlewareBaseLayerContext = this.LIZ) == null || !C06DN.LIZLLL(middlewareBaseLayerContext) || source != IMultiCameraView.Source.CameraChange) {
            return false;
        }
        return true;
    }

    public final void LJFF(boolean z, boolean z2, boolean z3) {
        ElementType portraitPublicScreen;
        DataCenter dataCenter;
        ElementType elementTypeLJIILLIIL;
        ElementType elementTypeLJIILLIIL2;
        DataCenter dataCenter2 = null;
        if (z) {
            LJIIIIZZ(true);
            List<ElementType> list = this.LJIIL;
            C1704906fE.LJIIIIZZ().LIZ();
            MultiTabManagerImpl multiTabManagerImpl = MultiTabManagerImpl.LIZ;
            MiddlewareBaseLayerContext middlewareBaseLayerContext = this.LIZ;
            if (middlewareBaseLayerContext != null) {
                dataCenter = middlewareBaseLayerContext.getDataCenter();
            } else {
                dataCenter = null;
            }
            C06FB c06fbLJIIJ = multiTabManagerImpl.LJIIJ(dataCenter);
            if (c06fbLJIIJ != null) {
                c06fbLJIIJ.Dd();
            }
            LayerDescriptorList layerDescriptorList = this.LJFF;
            if ((layerDescriptorList instanceof ArrayList) && layerDescriptorList != null) {
                Iterator<LayerDescriptor<? extends LayerContext>> it = layerDescriptorList.iterator();
                while (it.hasNext()) {
                    LayerDescriptor<? extends LayerContext> next = it.next();
                    MiddlewareBaseLayerContext middlewareBaseLayerContext2 = this.LIZ;
                    if (middlewareBaseLayerContext2 != null) {
                        elementTypeLJIILLIIL2 = next.LJIILLIIL(middlewareBaseLayerContext2);
                    } else {
                        elementTypeLJIILLIIL2 = null;
                    }
                    if (!CollectionsKt___CollectionsKt.contains(list, elementTypeLJIILLIIL2) && elementTypeLJIILLIIL2 != null) {
                        this.LIZIZ.nj(C15821061g.LIZJ, elementTypeLJIILLIIL2);
                    }
                }
            }
            LayerDescriptorList layerDescriptorList2 = this.LJI;
            if ((layerDescriptorList2 instanceof ArrayList) && layerDescriptorList2 != null) {
                Iterator<LayerDescriptor<? extends LayerContext>> it2 = layerDescriptorList2.iterator();
                while (it2.hasNext()) {
                    LayerDescriptor<? extends LayerContext> next2 = it2.next();
                    MiddlewareBaseLayerContext middlewareBaseLayerContext3 = this.LIZ;
                    if (middlewareBaseLayerContext3 != null) {
                        elementTypeLJIILLIIL = next2.LJIILLIIL(middlewareBaseLayerContext3);
                    } else {
                        elementTypeLJIILLIIL = null;
                    }
                    if (!CollectionsKt___CollectionsKt.contains(list, elementTypeLJIILLIIL) && elementTypeLJIILLIIL != null) {
                        this.LIZIZ.nj(C15821061g.LJ, elementTypeLJIILLIIL);
                    }
                }
            }
        } else {
            if (!z2) {
                if (z3) {
                    LJIIIIZZ(true);
                    C1704906fE.LJIIIIZZ().LIZ();
                    MultiTabManagerImpl multiTabManagerImpl2 = MultiTabManagerImpl.LIZ;
                    MiddlewareBaseLayerContext middlewareBaseLayerContext4 = this.LIZ;
                    if (middlewareBaseLayerContext4 != null) {
                        dataCenter2 = middlewareBaseLayerContext4.getDataCenter();
                    }
                    C06FB c06fbLJIIJ2 = multiTabManagerImpl2.LJIIJ(dataCenter2);
                    if (c06fbLJIIJ2 != null) {
                        c06fbLJIIJ2.Dd();
                    }
                    this.LIZIZ.nj(C15821061g.LJ, C06D6.LIZLLL);
                    MiddlewareBaseLayerContext.MiddlewareElements middlewareElements = this.LIZLLL;
                    if (middlewareElements != null && (portraitPublicScreen = middlewareElements.getPortraitPublicScreen()) != null) {
                        this.LIZIZ.nj(C15821061g.LIZJ, portraitPublicScreen);
                    }
                    ContainerType containerTypeLJIJI = this.LJ.LJIJI();
                    if (containerTypeLJIJI != null) {
                        this.LIZIZ.nj(C15821061g.LIZJ, containerTypeLJIJI);
                    }
                }
                LJIIIZ(true);
            }
            if (z3) {
                LJIIIIZZ(true);
                ElementType elementTypeLJ = LJ();
                if (elementTypeLJ != null) {
                    this.LIZIZ.nj(C15821061g.LJ, elementTypeLJ);
                }
            }
        }
        ALogger.i("WidgetLoadProperty", "camera hide widget done");
    }

    public VSMultiCameraLayerController(MiddlewareBaseLayerContext middlewareBaseLayerContext, InterfaceC1561705xE mComponentManager, C06F4 c06f4) {
        MiddlewareBaseLayerContext.MiddlewareElements elementList;
        List<ElementType> listEmptyList;
        Intrinsics.checkNotNullParameter(mComponentManager, "mComponentManager");
        this.LIZ = middlewareBaseLayerContext;
        this.LIZIZ = mComponentManager;
        this.LIZJ = c06f4;
        LayerDescriptorList layerDescriptorList = null;
        if (middlewareBaseLayerContext != null) {
            elementList = middlewareBaseLayerContext.getElementList();
        } else {
            elementList = null;
        }
        this.LIZLLL = elementList;
        Object objProvideService = VSScopeUtil.INSTANCE.provideService(InterfaceC1617706Ey.class);
        Intrinsics.checkNotNull(objProvideService);
        InterfaceC1617706Ey interfaceC1617706Ey = (InterfaceC1617706Ey) objProvideService;
        this.LJ = interfaceC1617706Ey;
        LayerDescriptorList layerDescriptorListLJIIZILJ = interfaceC1617706Ey.LJIIZILJ();
        if (layerDescriptorListLJIIZILJ != null) {
            List listLJIJ = interfaceC1617706Ey.LJIJ();
            layerDescriptorListLJIIZILJ.addAll(listLJIJ == null ? CollectionsKt__CollectionsKt.emptyList() : listLJIJ);
            List listLJII = interfaceC1617706Ey.LJII();
            layerDescriptorListLJIIZILJ.addAll(listLJII == null ? CollectionsKt__CollectionsKt.emptyList() : listLJII);
            List listLIZLLL = interfaceC1617706Ey.LIZLLL();
            layerDescriptorListLJIIZILJ.addAll(listLIZLLL == null ? CollectionsKt__CollectionsKt.emptyList() : listLIZLLL);
            LayerDescriptorList layerDescriptorListLJFF = interfaceC1617706Ey.LJFF();
            if (layerDescriptorListLJFF != null) {
                layerDescriptorListLJIIZILJ.addAll(layerDescriptorListLJFF);
            }
        } else {
            layerDescriptorListLJIIZILJ = null;
        }
        this.LJFF = layerDescriptorListLJIIZILJ;
        LayerDescriptorList layerDescriptorListLJIIJJI = interfaceC1617706Ey.LJIIJJI();
        if (layerDescriptorListLJIIJJI != null) {
            List listLJIILLIIL = interfaceC1617706Ey.LJIILLIIL();
            layerDescriptorListLJIIJJI.addAll(listLJIILLIIL == null ? CollectionsKt__CollectionsKt.emptyList() : listLJIILLIIL);
            List listLJIIIIZZ = interfaceC1617706Ey.LJIIIIZZ();
            layerDescriptorListLJIIJJI.addAll(listLJIIIIZZ == null ? CollectionsKt__CollectionsKt.emptyList() : listLJIIIIZZ);
            layerDescriptorList = layerDescriptorListLJIIJJI;
        }
        this.LJI = layerDescriptorList;
        this.LJII = VSSettingKeys.LIVE_CAMERA_LAYER_ACTION_USE_POST.getValue();
        this.LJIIIIZZ = VSSettingKeys.LIVE_FIX_CAMERA_TOOLBAR_RELOAD.getValue();
        this.LJIIIZ = new CompositeDisposable();
        this.LJIIJJI = new ArrayList();
        if (elementList != null) {
            listEmptyList = CollectionsKt__CollectionsKt.mutableListOf(elementList.getVsAnchorInfo(), elementList.getVsSelectEntry(), elementList.getCloseRoom(), elementList.getVsMsgBoardService(), elementList.getRightExternalCardPlaceHolder(), elementList.getMsgWindowCard(), elementList.getTopRightWindowCard(), elementList.getLiveDetail(), elementList.getVsLiveDetail(), elementList.getShadowPlayer(), elementList.getPortraitRow4th(), elementList.getPlayerBottomLeftContainer(), elementList.getFirstShowPop(), elementList.getPortraitRow2ndDiscovery(), elementList.getPortraitRoomTopNavigator(), elementList.getPortraitShortTermOperation(), elementList.getVsLiveDetail(), elementList.getPortraitRoomTopNavigator(), elementList.getPortraitRightBottomBanner(), elementList.getDrawerEntrance());
            listEmptyList.addAll(interfaceC1617706Ey.LIZJ());
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.LJIIL = listEmptyList;
    }

    public final void LJII(boolean z, boolean z2, boolean z3) {
        LayerDescriptor<? extends LayerContext> layerDescriptorLJIIJ;
        DataCenter dataCenter;
        DataCenter dataCenter2;
        ITemplateContext templateContext;
        C1612106Cu c1612106CuLIZ;
        ElementType elementTypeLJIILLIIL;
        ElementType elementTypeLJIILLIIL2;
        DataCenter dataCenter3 = null;
        if (z) {
            List<ElementType> list = this.LJIIL;
            LayerDescriptorList layerDescriptorList = new LayerDescriptorList();
            LayerDescriptorList layerDescriptorList2 = new LayerDescriptorList();
            LayerDescriptorList layerDescriptorList3 = this.LJFF;
            if ((layerDescriptorList3 instanceof ArrayList) && layerDescriptorList3 != null) {
                Iterator<LayerDescriptor<? extends LayerContext>> it = layerDescriptorList3.iterator();
                while (it.hasNext()) {
                    LayerDescriptor<? extends LayerContext> next = it.next();
                    MiddlewareBaseLayerContext middlewareBaseLayerContext = this.LIZ;
                    if (middlewareBaseLayerContext != null) {
                        elementTypeLJIILLIIL2 = next.LJIILLIIL(middlewareBaseLayerContext);
                    } else {
                        elementTypeLJIILLIIL2 = null;
                    }
                    if (!CollectionsKt___CollectionsKt.contains(list, elementTypeLJIILLIIL2)) {
                        layerDescriptorList.add(next);
                    }
                }
            }
            LayerDescriptorList layerDescriptorList4 = this.LJI;
            if ((layerDescriptorList4 instanceof ArrayList) && layerDescriptorList4 != null) {
                Iterator<LayerDescriptor<? extends LayerContext>> it2 = layerDescriptorList4.iterator();
                while (it2.hasNext()) {
                    LayerDescriptor<? extends LayerContext> next2 = it2.next();
                    MiddlewareBaseLayerContext middlewareBaseLayerContext2 = this.LIZ;
                    if (middlewareBaseLayerContext2 != null) {
                        elementTypeLJIILLIIL = next2.LJIILLIIL(middlewareBaseLayerContext2);
                    } else {
                        elementTypeLJIILLIIL = null;
                    }
                    if (!CollectionsKt___CollectionsKt.contains(list, elementTypeLJIILLIIL)) {
                        layerDescriptorList2.add(next2);
                    }
                }
            }
            this.LIZIZ.pj(C15821061g.LIZJ, layerDescriptorList, false);
            this.LIZIZ.pj(C15821061g.LJ, layerDescriptorList2, false);
        } else {
            boolean z4 = true;
            if (!z2) {
                if (z3) {
                    C1704906fE.LJIIIIZZ().LIZ();
                    MultiTabManagerImpl multiTabManagerImpl = MultiTabManagerImpl.LIZ;
                    MiddlewareBaseLayerContext middlewareBaseLayerContext3 = this.LIZ;
                    if (middlewareBaseLayerContext3 != null) {
                        dataCenter = middlewareBaseLayerContext3.getDataCenter();
                    } else {
                        dataCenter = null;
                    }
                    if (!multiTabManagerImpl.LJI(dataCenter)) {
                        InterfaceC1561705xE interfaceC1561705xE = this.LIZIZ;
                        LayerType layerType = C15821061g.LIZJ;
                        interfaceC1561705xE.lj(layerType, this.LJ.LJIILIIL());
                        MiddlewareBaseLayerContext middlewareBaseLayerContext4 = this.LIZ;
                        if (middlewareBaseLayerContext4 != null && (templateContext = middlewareBaseLayerContext4.getTemplateContext()) != null && templateContext.canUseTemplate() && (c1612106CuLIZ = this.LJ.LIZ()) != null) {
                            this.LIZIZ.lj(layerType, c1612106CuLIZ);
                        }
                    } else {
                        C1704906fE.LJIIIIZZ().LIZIZ().getClass();
                        this.LIZIZ.lj(C15821061g.LJ, new C06DM());
                        C1704906fE.LJIIIIZZ().LIZ();
                        MiddlewareBaseLayerContext middlewareBaseLayerContext5 = this.LIZ;
                        if (middlewareBaseLayerContext5 != null) {
                            dataCenter2 = middlewareBaseLayerContext5.getDataCenter();
                        } else {
                            dataCenter2 = null;
                        }
                        C06FB c06fbLJIIJ = multiTabManagerImpl.LJIIJ(dataCenter2);
                        if (c06fbLJIIJ != null) {
                            c06fbLJIIJ.pq();
                        }
                    }
                }
                LJIIIZ(false);
            }
            C1704906fE.LJIIIIZZ().LIZ();
            MultiTabManagerImpl multiTabManagerImpl2 = MultiTabManagerImpl.LIZ;
            MiddlewareBaseLayerContext middlewareBaseLayerContext6 = this.LIZ;
            if (middlewareBaseLayerContext6 != null) {
                dataCenter3 = middlewareBaseLayerContext6.getDataCenter();
            }
            if (!multiTabManagerImpl2.LJI(dataCenter3) && z3) {
                InterfaceC1561705xE interfaceC1561705xE2 = this.LIZIZ;
                LayerType layerType2 = C15821061g.LJ;
                MiddlewareBaseLayerContext middlewareBaseLayerContext7 = this.LIZ;
                if (middlewareBaseLayerContext7 == null || !C06AF.LIZIZ(middlewareBaseLayerContext7)) {
                    z4 = false;
                }
                InterfaceC1617706Ey interfaceC1617706Ey = this.LJ;
                if (z4) {
                    layerDescriptorLJIIJ = interfaceC1617706Ey.LJIILL();
                } else {
                    layerDescriptorLJIIJ = interfaceC1617706Ey.LJIIJ();
                }
                interfaceC1561705xE2.lj(layerType2, layerDescriptorLJIIJ);
            }
        }
        LJIIIIZZ(false);
        ALogger.i("WidgetLoadProperty", "camera reload widget done");
    }

    @Override // X.InterfaceC1519405qP
    public void LIZ(final IMultiCameraView.Source source, final boolean z, final boolean z2, final boolean z3) {
        C1520605qb c1520605qbLJ;
        C1536705tC c1536705tC;
        PropertyOwner<Boolean> propertyOwner;
        C1520605qb c1520605qbLJ2;
        C1536705tC c1536705tC2;
        PropertyOwner<Boolean> propertyOwner2;
        Intrinsics.checkNotNullParameter(source, "source");
        C06F4 c06f4 = this.LIZJ;
        if (c06f4 != null && (c1520605qbLJ2 = c06f4.LJ()) != null && (c1536705tC2 = c1520605qbLJ2.LIZLLL) != null && (propertyOwner2 = c1536705tC2.LIZIZ) != null && !propertyOwner2.c.booleanValue() && LJIIJ(z, source)) {
            AdaptDelayLayerController adaptDelayLayerController = this.LJIIJ;
            return;
        }
        C06F4 c06f42 = this.LIZJ;
        if (c06f42 != null && (c1520605qbLJ = c06f42.LJ()) != null && (c1536705tC = c1520605qbLJ.LIZLLL) != null && (propertyOwner = c1536705tC.LIZIZ) != null && !propertyOwner.c.booleanValue()) {
            Disposable disposableSubscribe = this.LIZJ.LJ().LIZLLL.LIZIZ.subscribe(new AConsumerS91S0100000_3((Function1) new Function1<Boolean, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.vs.multicamera.VSMultiCameraLayerController$reloadWidget$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    VSMultiCameraLayerController vSMultiCameraLayerController = this.this$0;
                    vSMultiCameraLayerController.LJI(new Runnable(z2, source, z3, z) { // from class: X.06F8
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ boolean b;
                        public final /* synthetic */ boolean c;
                        public final /* synthetic */ boolean d;

                        {
                            this.c = z;
                            this.d = z;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                this.a.LJII(this.b, this.c, this.d);
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vs.mul100.VSMultiCameraLayerController$reloadWidget$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    });
                    return Unit.INSTANCE;
                }
            }, 440));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.LJIIIZ);
                return;
            }
            return;
        }
        LJII(z2, z3, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    @Override // X.InterfaceC1519405qP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZIZ(final boolean r10, final boolean r11, final boolean r12, com.bytedance.android.livesdk.vscore_api.multicamera.IMultiCameraView.Source r13, X.InterfaceC1561705xE r14) {
        /*
            r9 = this;
            java.lang.String r0 = "source"
            r7 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r9.LIZLLL()
            X.06F4 r0 = r9.LIZJ
            r6 = r12
            r5 = r11
            r4 = r10
            if (r0 == 0) goto L78
            X.05qb r1 = r0.LJ()
            if (r1 == 0) goto L78
            X.05tC r0 = r1.LIZLLL
            if (r0 == 0) goto L4a
            com.bytedance.android.live.core.arch.mvvm.PropertyOwner<java.lang.Boolean> r0 = r0.LIZIZ
            if (r0 == 0) goto L4a
            T r0 = r0.c
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L4a
            boolean r0 = r9.LJIIJ(r4, r7)
            if (r0 == 0) goto L48
            com.bytedance.android.livesdk.chatroom.vs.multicamera.AdaptDelayLayerController r0 = r9.LJIIJ
            if (r0 != 0) goto L3f
            com.bytedance.android.livesdk.chatroom.vs.multicamera.AdaptDelayLayerController r3 = new com.bytedance.android.livesdk.chatroom.vs.multicamera.AdaptDelayLayerController
            com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext r2 = r9.LIZ
            X.05xE r1 = r9.LIZIZ
            X.06F4 r0 = r9.LIZJ
            r3.<init>(r2, r1, r0)
            r9.LJIIJ = r3
        L3f:
            com.bytedance.android.livesdk.chatroom.vs.multicamera.AdaptDelayLayerController r3 = r9.LJIIJ
            if (r3 == 0) goto L47
            r8 = r14
            r3.LIZIZ(r4, r5, r6, r7, r8)
        L47:
            return
        L48:
            if (r1 == 0) goto L78
        L4a:
            X.05tC r0 = r1.LIZLLL
            if (r0 == 0) goto L78
            com.bytedance.android.live.core.arch.mvvm.PropertyOwner<java.lang.Boolean> r0 = r0.LIZIZ
            if (r0 == 0) goto L78
            T r0 = r0.c
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L78
            X.05tC r0 = r1.LIZLLL
            com.bytedance.android.live.core.arch.mvvm.PropertyOwner<java.lang.Boolean> r3 = r0.LIZIZ
            com.bytedance.android.livesdk.chatroom.vs.multicamera.VSMultiCameraLayerController$hideWidget$1 r2 = new com.bytedance.android.livesdk.chatroom.vs.multicamera.VSMultiCameraLayerController$hideWidget$1
            r2.<init>()
            Y.AConsumerS91S0100000_3 r1 = new Y.AConsumerS91S0100000_3
            r0 = 440(0x1b8, float:6.17E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r3.subscribe(r1)
            if (r1 == 0) goto L77
            io.reactivex.disposables.CompositeDisposable r0 = r9.LJIIIZ
            com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LIZIZ(r1, r0)
        L77:
            return
        L78:
            r9.LJFF(r5, r6, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.vs.multicamera.VSMultiCameraLayerController.LIZIZ(boolean, boolean, boolean, com.bytedance.android.livesdk.vscore_api.multicamera.IMultiCameraView$Source, X.05xE):void");
    }
}
