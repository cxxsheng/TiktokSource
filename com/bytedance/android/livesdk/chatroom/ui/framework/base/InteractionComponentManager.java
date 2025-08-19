package com.bytedance.android.livesdk.chatroom.ui.framework.base;

import X.AbstractC1569505yU;
import X.AbstractC15943065y;
import X.C060L;
import X.C067M;
import X.C067N;
import X.C067O;
import X.C067Q;
import X.C069J;
import X.C06E2;
import X.C06F4;
import X.C06LK;
import X.C06UM;
import X.C06UP;
import X.C06UT;
import X.C06UV;
import X.C06XK;
import X.C0Q4F;
import X.C0ZNJ;
import X.C1116204Ib;
import X.C1479200oUF;
import X.C1520605qb;
import X.C1525005rJ;
import X.C1528305rq;
import X.C1544905uW;
import X.C1546105ui;
import X.C1548305v4;
import X.C1555205wB;
import X.C1555405wD;
import X.C1555605wF;
import X.C1555805wH;
import X.C1555905wI;
import X.C1556405wN;
import X.C1557005wT;
import X.C1559805wv;
import X.C1563105xS;
import X.C1564005xb;
import X.C1564505xg;
import X.C1567305y8;
import X.C1572805z1;
import X.C15821061g;
import X.C15928065j;
import X.C16028069f;
import X.C16045069w;
import X.C1622406Gt;
import X.C1630906Ka;
import X.C1631206Kd;
import X.C1632406Kp;
import X.C1633406Kz;
import X.C1633706Lc;
import X.C1641106Ny;
import X.C1756906nc;
import X.C183P;
import X.C183Q;
import X.C187O;
import X.C284470Ayg;
import X.C307960BvT;
import X.C668970Q5s;
import X.C944720aaB;
import X.InterfaceC1144304Sw;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1519405qP;
import X.InterfaceC1539505te;
import X.InterfaceC1546605un;
import X.InterfaceC1546905uq;
import X.InterfaceC1554905w8;
import X.InterfaceC1558805wl;
import X.InterfaceC16047069y;
import X.InterfaceC1634606Ll;
import X.InterfaceC1702506eq;
import X.InterfaceC1754706nG;
import X.InterfaceC1936107bQ;
import X.InterfaceC639450Ovs;
import Y.AActionS406S0200000_3;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.ComponentManagerABHelper;
import com.bytedance.android.live.core.tetris.componentx.ability.AbilityCenter;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.element.ElementBuilderMap;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.LayerConfig;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.tetris.template.TemplateLogger;
import com.bytedance.android.live.core.tetris.template.delegate.ITemplateDelagateHolder;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.tetris.widgets.LiveWidgetMonitorSwitch;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.functional.Optional;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.room.apm.ILiveMkMetricHelper;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.helper.RoomContextInitHelper;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.ui.framework.InteractionComponentInfos;
import com.bytedance.android.livesdk.chatroom.ui.framework.LoadState;
import com.bytedance.android.livesdk.chatroom.ui.framework.base.IComponentScheduler;
import com.bytedance.android.livesdk.chatroom.ui.framework.base.InteractionComponentManager;
import com.bytedance.android.livesdk.chatroom.ui.framework.log.InteractionSlardarUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.stats.ToolbarLoadTimeStatsVM;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.config.LiveWidgetMonitorConfig;
import com.bytedance.android.livesdk.config.setting.AnchorPerformanceConfig;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.vscore_api.multicamera.IMultiCameraView;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.MultiTabManagerImpl;
import com.bytedance.android.livesdk.widgetdescriptor.InteractionDelegateConfig;
import com.bytedance.android.livesdk.widgetdescriptor.delegate.Portrait5thDelegate;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.DescriptorContainer;
import com.bytedance.android.livesdk.widgetdescriptor.template.LiveTemplateContext;
import com.bytedance.android.livesdk.widgetdescriptor.template.delegate.TemplateDelegateHolder;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveBroadcastSDKService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.api.WidgetService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.core.LiveCore;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposables;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS416S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class InteractionComponentManager extends AbstractC1569505yU implements InterfaceC1554905w8, IMultiCameraView, InterfaceC1546905uq {
    public RecyclableWidgetManager b;
    public C1564505xg c;
    public InterfaceC1546605un d;
    public IComponentScheduler e;
    public InterfaceC1519405qP f;
    public final C067N g = new C067N();
    public final C067O h = new C067O();
    public final C067M i = new C067M();
    public final C1520605qb j = new C1520605qb();
    public final PropertyOwner<LoadState> k = new PropertyOwner<>(LoadState.NONE, AFLambdaS416S0000000_3.get$arr$(10));
    public final PropertyOwner<Optional<C060L>> l;

    /* renamed from: m, reason: collision with root package name */
    public final PropertyOwner<Optional<C060L>> f6353m;
    public long n;
    public final CompositeDisposable o;

    @Override // X.AbstractC1569505yU
    public final void LJI() {
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC1554905w8
    public final RecyclableWidgetManager Ke0() {
        return this.b;
    }

    @Override // X.InterfaceC1554905w8
    public final C067O Tw0() {
        return this.h;
    }

    @Override // X.InterfaceC1554905w8
    public final PropertyOwner es() {
        return this.f6353m;
    }

    @Override // X.InterfaceC1554905w8
    public final PropertyOwner getLoadState() {
        return this.k;
    }

    @Override // X.InterfaceC1554905w8
    public final PropertyOwner rz() {
        return this.l;
    }

    @Override // X.InterfaceC1554905w8
    public final C067N xC0() {
        return this.g;
    }

    @Override // X.AbstractC1569505yU
    public final void LJIIIZ() {
        IComponentScheduler iComponentScheduler = this.e;
        if (iComponentScheduler != null) {
            iComponentScheduler.LJIIIIZZ();
        }
    }

    @Override // X.AbstractC1569505yU
    public final void LJIIL() {
        RecyclableWidgetManager recyclableWidgetManager = this.b;
        if (recyclableWidgetManager != null) {
            recyclableWidgetManager.onScreenRotation();
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_api.multicamera.IMultiCameraView
    public final Lifecycle cameraViewLifeCycle() {
        Lifecycle lifecycle = LIZLLL().LIZ.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    @Override // X.InterfaceC1554905w8
    public final ViewLayerDelegate<? extends LayerContext> JX0() {
        C1564505xg c1564505xg = this.c;
        if (c1564505xg != null) {
            return (ViewLayerDelegate) c1564505xg.kj(C15821061g.LJ, LayerIndex.INDEX_3);
        }
        return null;
    }

    @Override // X.InterfaceC1554905w8
    public final ViewLayerDelegate<? extends LayerContext> Jt0() {
        C1564505xg c1564505xg = this.c;
        if (c1564505xg != null) {
            return (ViewLayerDelegate) c1564505xg.kj(C15821061g.LJ, LayerIndex.INDEX_6);
        }
        return null;
    }

    public final ILiveMkMetricHelper LJIIZILJ() {
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService != null) {
            return iRoomModuleService.getLiveMkMetricHelper();
        }
        return null;
    }

    public final void LJIL() {
        InterfaceC1539505te interfaceC1539505teLIZ;
        InterfaceC1936107bQ value = LIZLLL().LIZLLL().to1().getValue();
        if (value != null && (interfaceC1539505teLIZ = C1563105xS.LIZ(value)) != null) {
            interfaceC1539505teLIZ.v41();
        }
    }

    @Override // X.InterfaceC1554905w8
    public final ViewLayerDelegate<? extends LayerContext> g20() {
        C1564505xg c1564505xg = this.c;
        if (c1564505xg != null) {
            return (ViewLayerDelegate) c1564505xg.kj(C15821061g.LIZJ, LayerIndex.INDEX_2);
        }
        return null;
    }

    @Override // X.AbstractC1569505yU
    public final void LJ() {
        Bundle bundleLIZ = LIZLLL().LIZ();
        long j = -1;
        if (bundleLIZ != null) {
            j = bundleLIZ.getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", -1L);
        }
        this.n = j;
        if (j > 0) {
            boolean z = C06UP.LIZ;
            C06UP.LIZIZ(LIZLLL().LIZJ().getRoomId(), String.valueOf(System.currentTimeMillis() - this.n));
        }
    }

    @Override // X.AbstractC1569505yU
    public final void LJIIIIZZ() {
        WidgetService.getInstance().creatorMap.clear();
        IComponentScheduler iComponentScheduler = this.e;
        if (iComponentScheduler != null) {
            iComponentScheduler.LJIIIIZZ();
        }
        IComponentScheduler iComponentScheduler2 = this.e;
        if (iComponentScheduler2 != null) {
            iComponentScheduler2.release();
        }
        InterfaceC1519405qP interfaceC1519405qP = this.f;
        if (interfaceC1519405qP != null) {
            interfaceC1519405qP.onDestroy();
        }
        this.o.dispose();
        C1567305y8 c1567305y8 = LIZLLL().LJFF;
        if (c1567305y8 != null) {
            C1572805z1.LJIILL(c1567305y8, InterfaceC1554905w8.class);
        }
        this.c = null;
        this.b = null;
    }

    public final InterfaceC1519405qP LJIJ() {
        C1567305y8 c1567305y8;
        C1564505xg c1564505xg;
        if (this.f == null) {
            C06E2 c06e2LJIIZILJ = C1756906nc.LJIIZILJ();
            if (c06e2LJIIZILJ == null || (c1567305y8 = LIZLLL().LJFF) == null || (c1564505xg = this.c) == null) {
                return null;
            }
            this.f = c06e2LJIIZILJ.LIZLLL(c1567305y8, c1564505xg, new C06F4() { // from class: X.05ye
                public final TreeMap<Double, DescriptorContainer> LIZ = new TreeMap<>();

                @Override // X.C06F4
                public final C1520605qb LJ() {
                    return this.LIZIZ.j;
                }

                @Override // X.C06F4
                public final TreeMap<Double, DescriptorContainer> LIZ() {
                    InterfaceC1570705yg interfaceC1570705ygLIZ;
                    TreeMap<Double, DescriptorContainer> treeMapLIZ;
                    IComponentScheduler iComponentScheduler = this.LIZIZ.e;
                    if (iComponentScheduler == null || (interfaceC1570705ygLIZ = iComponentScheduler.LIZ()) == null || (treeMapLIZ = interfaceC1570705ygLIZ.LIZ()) == null) {
                        return this.LIZ;
                    }
                    return treeMapLIZ;
                }

                @Override // X.C06F4
                public final TreeMap<Double, DescriptorContainer> LIZIZ() {
                    InterfaceC1570705yg interfaceC1570705ygLIZ;
                    TreeMap<Double, DescriptorContainer> treeMapLIZIZ;
                    IComponentScheduler iComponentScheduler = this.LIZIZ.e;
                    if (iComponentScheduler == null || (interfaceC1570705ygLIZ = iComponentScheduler.LIZ()) == null || (treeMapLIZIZ = interfaceC1570705ygLIZ.LIZIZ()) == null) {
                        return this.LIZ;
                    }
                    return treeMapLIZIZ;
                }

                @Override // X.C06F4
                public final TreeMap<Double, DescriptorContainer> LIZJ() {
                    InterfaceC1570705yg interfaceC1570705ygLIZ;
                    TreeMap<Double, DescriptorContainer> treeMapLIZJ;
                    IComponentScheduler iComponentScheduler = this.LIZIZ.e;
                    if (iComponentScheduler == null || (interfaceC1570705ygLIZ = iComponentScheduler.LIZ()) == null || (treeMapLIZJ = interfaceC1570705ygLIZ.LIZJ()) == null) {
                        return this.LIZ;
                    }
                    return treeMapLIZJ;
                }

                @Override // X.C06F4
                public final TreeMap<Double, DescriptorContainer> LIZLLL() {
                    InterfaceC1570705yg interfaceC1570705ygLIZ;
                    TreeMap<Double, DescriptorContainer> treeMapLIZLLL;
                    IComponentScheduler iComponentScheduler = this.LIZIZ.e;
                    if (iComponentScheduler == null || (interfaceC1570705ygLIZ = iComponentScheduler.LIZ()) == null || (treeMapLIZLLL = interfaceC1570705ygLIZ.LIZLLL()) == null) {
                        return this.LIZ;
                    }
                    return treeMapLIZLLL;
                }
            });
        }
        return this.f;
    }

    public InteractionComponentManager() {
        Optional<?> optional = Optional.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(optional, "empty(...)");
        this.l = new PropertyOwner<>(optional, AFLambdaS416S0000000_3.get$arr$(11));
        this.f6353m = new PropertyOwner<>(optional, AFLambdaS416S0000000_3.get$arr$(9));
        this.n = -1L;
        this.o = new CompositeDisposable();
    }

    public final void LJIJJ() {
        Context context = LIZLLL().LIZ.getContext();
        if (context != null) {
            C1479200oUF c1479200oUF = C1479200oUF.LIZ;
            c1479200oUF.startRecord("room_context_init");
            RoomContextInitHelper.LIZ(LIZLLL().LIZLLL(), context, LIZLLL().LIZIZ(), !LIZLLL().LIZIZ);
            c1479200oUF.LIZ("room_context_init");
            if (this.n > 0) {
                boolean z = C06UP.LIZ;
                C06UP.LJ(LIZLLL().LIZJ().getRoomId(), String.valueOf(System.currentTimeMillis() - this.n));
            }
            C284470Ayg.LJI("RoomContextInitHelper init");
            return;
        }
        throw new RuntimeException("context is null!!!");
    }

    public final void LJIJJLI() {
        PadOrientation padOrientation;
        RoomContext roomContextLIZLLL = LIZLLL().LIZLLL();
        DataCenter dataCenterLIZIZ = LIZLLL().LIZIZ();
        roomContextLIZLLL.Ll1().setValue(new InterfaceC1144304Sw() { // from class: X.05w9
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                FragmentManager supportFragmentManager;
                Fragment fragment = this.LIZ.LIZLLL().LIZ;
                FragmentActivity activity = this.LIZ.LIZLLL().LIZ.getActivity();
                if (activity != null) {
                    supportFragmentManager = activity.getSupportFragmentManager();
                } else {
                    supportFragmentManager = null;
                }
                return new Pair(fragment, supportFragmentManager);
            }
        });
        roomContextLIZLLL.sn1().setValue(this.b);
        InterfaceC1754706nG interfaceC1754706nGLJIILJJIL = C1756906nc.LJIILJJIL();
        if (interfaceC1754706nGLJIILJJIL != null) {
            interfaceC1754706nGLJIILJJIL.LIZ();
            if (MultiTabManagerImpl.LIZ.LJII(dataCenterLIZIZ)) {
                ((InterfaceC1162304Zu) roomContextLIZLLL.F6.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[207])).setValue(new InterfaceC1144304Sw() { // from class: X.05ut
                    @Override // X.InterfaceC1144304Sw
                    public final Object get() {
                        ITemplateDelagateHolder iTemplateDelagateHolder;
                        InteractionComponentManager interactionComponentManager = this.LIZ;
                        C1567305y8 c1567305y8 = interactionComponentManager.LIZLLL().LJFF;
                        if (c1567305y8 != null) {
                            DataCenter dataCenterLIZIZ2 = interactionComponentManager.LIZLLL().LIZIZ();
                            RoomContext roomContextLIZLLL2 = interactionComponentManager.LIZLLL().LIZLLL();
                            Fragment fragment = interactionComponentManager.LIZLLL().LIZ;
                            LayerConfig layerConfig = new LayerConfig();
                            layerConfig.LIZJ(c1567305y8);
                            layerConfig.LIZLLL(new InteractionDelegateConfig());
                            C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(dataCenterLIZIZ2.hashCode()));
                            Intrinsics.checkNotNull(c1631206KdLIZ);
                            layerConfig.LIZIZ(c1631206KdLIZ);
                            Set<? extends C067Q<?>> chains = SetsKt__SetsKt.mutableSetOf(interactionComponentManager.g, interactionComponentManager.h, interactionComponentManager.i);
                            Intrinsics.checkNotNullParameter(chains, "chains");
                            layerConfig.LJIIJJI.LIZ = chains;
                            ViewModelProvider viewModelProviderOf = ViewModelProviders.of(fragment);
                            Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
                            layerConfig.LJIIIZ = viewModelProviderOf;
                            ElementBuilderMap elementBuilderMap = new ElementBuilderMap();
                            RecyclableWidgetManager recyclableWidgetManager = interactionComponentManager.b;
                            Intrinsics.checkNotNull(recyclableWidgetManager);
                            elementBuilderMap.put(C06LK.class, new C1622406Gt(recyclableWidgetManager));
                            layerConfig.LIZ(elementBuilderMap);
                            Object value = roomContextLIZLLL2.Ym1().getValue();
                            if (value instanceof ITemplateDelagateHolder) {
                                iTemplateDelagateHolder = (ITemplateDelagateHolder) value;
                            } else {
                                iTemplateDelagateHolder = null;
                            }
                            layerConfig.configTemplateDelagteHolder(iTemplateDelagateHolder);
                            layerConfig.LJFF = new C1555605wF();
                            return layerConfig;
                        }
                        throw new RuntimeException("componentContext is null!!!");
                    }
                });
            }
        }
        if (PadConfigUtils.LIZJ()) {
            InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyMm1 = roomContextLIZLLL.mm1();
            if (OrientationUtils.LJIIL()) {
                padOrientation = PadOrientation.LANDSCAPE;
            } else {
                padOrientation = PadOrientation.PORTRAIT;
            }
            interfaceC1162704ZyMm1.setValue(padOrientation);
        }
        roomContextLIZLLL.gm1().LIZJ(AFLambdaS299S0000000_3.get$arr$(176));
        roomContextLIZLLL.rn1().setValue(this.j);
    }

    public final C1567305y8 LJIILLIIL() {
        AbilityCenter abilityCenter;
        C1544905uW c1544905uW;
        C1116204Ib c1116204Ib;
        Fragment fragment = LIZLLL().LIZ;
        Context context = LIZLLL().LIZ.getContext();
        if (context != null) {
            DataCenter dataCenterLIZIZ = LIZLLL().LIZIZ();
            RoomContext roomContextLIZLLL = LIZLLL().LIZLLL();
            Room roomLIZJ = LIZLLL().LIZJ();
            C1556405wN c1556405wNLIZLLL = LIZLLL();
            if (!(c1556405wNLIZLLL instanceof C1544905uW) || (c1544905uW = (C1544905uW) c1556405wNLIZLLL) == null || (c1116204Ib = c1544905uW.LJIJ) == null || (abilityCenter = c1116204Ib.getAbilityCenter()) == null) {
                abilityCenter = new AbilityCenter();
            }
            C1567305y8 c1567305y8 = new C1567305y8(context, dataCenterLIZIZ, abilityCenter);
            c1567305y8.LJI = roomContextLIZLLL;
            c1567305y8.LJIIIIZZ = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            c1567305y8.LJFF = true;
            C1641106Ny c1641106Ny = (C1641106Ny) C183P.LIZIZ(fragment, null).LIZ(C1641106Ny.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("abs create hashcode=");
            sb.append(c1641106Ny.hashCode());
            ALogger.i("interactionContext", StringBuilderCache.release(sb));
            C183Q.LIZ("interaction_context", c1641106Ny);
            c1567305y8.LJIIJJI = c1641106Ny;
            if (C1633406Kz.LIZIZ(roomLIZJ)) {
                InterfaceC1162704Zy<ITemplateContext> interfaceC1162704ZyXm1 = roomContextLIZLLL.Xm1();
                LiveTemplateContext liveTemplateContext = new LiveTemplateContext(dataCenterLIZIZ, roomLIZJ, c1567305y8);
                c1567305y8.setTemplateContext(liveTemplateContext);
                interfaceC1162704ZyXm1.setValue(liveTemplateContext);
                InterfaceC1162704Zy<Object> interfaceC1162704ZyYm1 = roomContextLIZLLL.Ym1();
                TemplateDelegateHolder templateDelegateHolder = new TemplateDelegateHolder();
                ViewModelProvider viewModelProviderOf = ViewModelProviders.of(fragment);
                Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
                templateDelegateHolder.LIZIZ = viewModelProviderOf;
                templateDelegateHolder.LIZ = c1567305y8;
                interfaceC1162704ZyYm1.setValue(templateDelegateHolder);
                TemplateLogger.log("use template and init template context success");
                return c1567305y8;
            }
            roomContextLIZLLL.Xm1().setValue(null);
            roomContextLIZLLL.Ym1().setValue(null);
            return c1567305y8;
        }
        throw new RuntimeException("context is null!!!");
    }

    public final void LJJ() {
        if (this.n > 0) {
            boolean z = C06UP.LIZ;
            long roomId = LIZLLL().LIZJ().getRoomId();
            String duration = String.valueOf(System.currentTimeMillis() - this.n);
            Intrinsics.checkNotNullParameter(duration, "duration");
            if (C06UP.LIZ && !TextUtils.isEmpty(duration)) {
                Map<Long, HashMap<String, String>> map = C06UP.LIZJ;
                HashMap<String, String> map2 = (HashMap) ((LinkedHashMap) map).get(Long.valueOf(roomId));
                if (map2 == null) {
                    map2 = new HashMap<>();
                    map.put(Long.valueOf(roomId), map2);
                }
                map2.put("base_load_start_duration", duration);
            }
        }
        IComponentScheduler iComponentScheduler = this.e;
        if (iComponentScheduler != null) {
            iComponentScheduler.LJFF();
        }
        if (this.n > 0) {
            boolean z2 = C06UP.LIZ;
            long roomId2 = LIZLLL().LIZJ().getRoomId();
            String duration2 = String.valueOf(System.currentTimeMillis() - this.n);
            Intrinsics.checkNotNullParameter(duration2, "duration");
            if (C06UP.LIZ && !TextUtils.isEmpty(duration2)) {
                Map<Long, HashMap<String, String>> map3 = C06UP.LIZJ;
                HashMap<String, String> map4 = (HashMap) ((LinkedHashMap) map3).get(Long.valueOf(roomId2));
                if (map4 == null) {
                    map4 = new HashMap<>();
                    map3.put(Long.valueOf(roomId2), map4);
                }
                map4.put("base_load_finish_duration", duration2);
            }
        }
    }

    @Override // X.InterfaceC1554905w8
    public final void k10(Widget widget) {
        RecyclableWidgetManager recyclableWidgetManager = this.b;
        if (recyclableWidgetManager != null) {
            recyclableWidgetManager.unload(widget);
        }
    }

    @Override // X.InterfaceC1554905w8
    public final Element<?> Ad0(ElementType elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        C1564505xg c1564505xg = this.c;
        if (c1564505xg != null) {
            return c1564505xg.LIZIZ(elementType);
        }
        return null;
    }

    @Override // X.InterfaceC1554905w8
    public final void rE(ElementType elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        C1564505xg c1564505xg = this.c;
        if (c1564505xg != null) {
            c1564505xg.LJ(elementType);
        }
    }

    public final void LJIJI(IComponentScheduler componentScheduler) {
        Intrinsics.checkNotNullParameter(componentScheduler, "componentScheduler");
        this.e = componentScheduler;
        C1556405wN c1556405wNLIZLLL = LIZLLL();
        InterfaceC1546605un interfaceC1546605un = this.d;
        Intrinsics.checkNotNull(interfaceC1546605un);
        RecyclableWidgetManager recyclableWidgetManager = this.b;
        Intrinsics.checkNotNull(recyclableWidgetManager);
        C1564505xg c1564505xg = this.c;
        Intrinsics.checkNotNull(c1564505xg);
        componentScheduler.LIZIZ(c1556405wNLIZLLL, interfaceC1546605un, recyclableWidgetManager, c1564505xg);
        IComponentScheduler iComponentScheduler = this.e;
        if (iComponentScheduler != null) {
            iComponentScheduler.LJII(this);
        }
    }

    @Override // X.InterfaceC1554905w8
    public final void nB(ElementType elementType) {
        SceneType sceneType;
        Function1<SceneType, LayerDescriptor<? extends LayerContext>> function1;
        LayerDescriptor<? extends LayerContext> layerDescriptorInvoke;
        C1564505xg c1564505xg;
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        Map<ElementType, C15928065j> map = InteractionComponentInfos.LIZ;
        if (!LIZLLL().LIZIZ) {
            sceneType = SceneType.ANCHOR_PORTRAIT;
        } else if (LIZLLL().LIZIZ && (!LIZLLL().LIZJ)) {
            sceneType = SceneType.AUDIENCE_LANDSCAPE;
        } else {
            sceneType = SceneType.AUDIENCE_PORTRAIT;
        }
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        C15928065j c15928065j = InteractionComponentInfos.LIZ.get(elementType);
        if (c15928065j != null && (function1 = c15928065j.LIZ) != null && (layerDescriptorInvoke = function1.invoke(sceneType)) != null && (c1564505xg = this.c) != null) {
            c1564505xg.LIZJ(layerDescriptorInvoke);
        }
    }

    @Override // X.InterfaceC1546905uq
    public final void LIZIZ(IComponentScheduler.LoadBatch loadBatch) {
        ViewLayerDelegate viewLayerDelegate;
        Intrinsics.checkNotNullParameter(loadBatch, "loadBatch");
        int i = C1548305v4.LIZ[loadBatch.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            this.k.LIZJ(LoadState.P3_END);
                            if (LIZLLL().LIZIZ) {
                                boolean z = LIZLLL().LIZJ;
                            }
                            Context context = LIZLLL().LIZ.getContext();
                            C1564505xg c1564505xg = this.c;
                            if (c1564505xg != null) {
                                viewLayerDelegate = (ViewLayerDelegate) c1564505xg.kj(C15821061g.LJ, LayerIndex.INDEX_5);
                            } else {
                                viewLayerDelegate = null;
                            }
                            if (context != null && (viewLayerDelegate instanceof Portrait5thDelegate)) {
                                Portrait5thDelegate portrait5thDelegate = (Portrait5thDelegate) viewLayerDelegate;
                                portrait5thDelegate.getClass();
                                portrait5thDelegate.f6967t = context;
                            }
                            if (LIZLLL().LIZIZ && LIZLLL().LIZJ) {
                                LIZLLL().LIZLLL().Ml1().setValue(Boolean.TRUE);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    this.k.LIZJ(LoadState.P2_END);
                    return;
                }
                this.k.LIZJ(LoadState.P1_END);
                return;
            }
            C1479200oUF.LIZ.LIZ("fragment_load_p0");
            this.k.LIZJ(LoadState.P0_END);
            return;
        }
        this.k.LIZJ(LoadState.FS_END);
    }

    @Override // X.InterfaceC1546905uq
    public final void LIZJ(IComponentScheduler.LoadBatch loadBatch) throws JSONException {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        Intrinsics.checkNotNullParameter(loadBatch, "loadBatch");
        int i = C1548305v4.LIZ[loadBatch.ordinal()];
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i == 5) {
                        ALogger.i("WidgetLoadProperty", "all widget loaded");
                        ILiveMkMetricHelper iLiveMkMetricHelperLJIIZILJ = LJIIZILJ();
                        if (iLiveMkMetricHelperLJIIZILJ != null) {
                            iLiveMkMetricHelperLJIIZILJ.onWidgetLoaded(LIZLLL().LIZJ().getId(), LIZLLL().LIZ());
                        }
                        if ((!LIZLLL().LIZIZ) && AnchorPerformanceConfig.open()) {
                            ILiveMkMetricHelper iLiveMkMetricHelperLJIIZILJ2 = LJIIZILJ();
                            if (iLiveMkMetricHelperLJIIZILJ2 != null) {
                                iLiveMkMetricHelperLJIIZILJ2.sendLog(LIZLLL().LIZJ().getId(), "all");
                            }
                            C1479200oUF c1479200oUF = C1479200oUF.LIZ;
                            C1479200oUF.LIZJ();
                            c1479200oUF.LIZ("inter_load_total");
                            C1479200oUF.LIZLLL();
                        }
                        C06UV.LIZ();
                        WidgetService.getInstance().onWidgetLoadEnd(3);
                        C0ZNJ c0znj = (C0ZNJ) LIZLLL().LIZIZ().get("zygote_event_hub", (String) null);
                        if (c0znj != null) {
                            MutableLiveData<Boolean> mutableLiveData4 = c0znj.LJIILJJIL;
                            Boolean bool = Boolean.TRUE;
                            mutableLiveData4.postValue(bool);
                            c0znj.LJIILL.postValue(bool);
                        }
                        C1555205wB c1555205wB = LIZLLL().LJIILLIIL;
                        if (c1555205wB != null) {
                            C1556405wN context = LIZLLL();
                            Intrinsics.checkNotNullParameter(context, "context");
                            C1555405wD c1555405wD = c1555205wB.LIZ;
                            if (c1555405wD != null && c1555405wD.LIZIZ > 0 && c1555405wD.LIZLLL.size() == 6) {
                                long j = c1555405wD.LIZIZ;
                                Map<String, Long> processCost = c1555405wD.LIZLLL;
                                Intrinsics.checkNotNullParameter(processCost, "processCost");
                                C944720aaB c944720aaBLIZIZ = InteractionSlardarUtils.LIZIZ(InteractionSlardarUtils.Event.INTERACTION_CORE_PROCESS_COST);
                                InteractionSlardarUtils.LIZ(c944720aaBLIZIZ, context);
                                c944720aaBLIZIZ.LJII(j);
                                for (Map.Entry entry : ((LinkedHashMap) processCost).entrySet()) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append((String) entry.getKey());
                                    sb.append("_cost");
                                    c944720aaBLIZIZ.LJI(((Number) entry.getValue()).longValue(), StringBuilderCache.release(sb));
                                }
                                c944720aaBLIZIZ.LIZ().LIZ();
                            }
                            C1555805wH c1555805wH = c1555205wB.LIZIZ;
                            if (c1555805wH != null && !c1555805wH.LIZJ.isEmpty()) {
                                Map<String, Long> map = c1555805wH.LIZJ;
                                ArrayList arrayList = new ArrayList();
                                for (Map.Entry entry2 : ((LinkedHashMap) map).entrySet()) {
                                    if (((Number) entry2.getValue()).longValue() > c1555805wH.LIZ.LJ()) {
                                        arrayList.add(entry2);
                                    }
                                }
                                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: X.02Bh
                                    @Override // java.util.Comparator
                                    public final int compare(T t2, T t3) {
                                        return ComparisonsKt__ComparisonsKt.compareValues((Long) ((Map.Entry) t3).getValue(), (Long) ((Map.Entry) t2).getValue());
                                    }
                                });
                                if (!listSortedWith.isEmpty()) {
                                    List<Map.Entry> listSubList = listSortedWith.subList(0, RangesKt___RangesKt.coerceAtMost(listSortedWith.size(), c1555805wH.LIZ.LIZJ()));
                                    if (!listSubList.isEmpty()) {
                                        C944720aaB c944720aaBLIZIZ2 = InteractionSlardarUtils.LIZIZ(InteractionSlardarUtils.Event.INTERACTION_CORE_WIDGET_COST);
                                        InteractionSlardarUtils.LIZ(c944720aaBLIZIZ2, context);
                                        for (Map.Entry entry3 : listSubList) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append((String) entry3.getKey());
                                            sb2.append("_cost");
                                            c944720aaBLIZIZ2.LJI(((Number) entry3.getValue()).longValue(), StringBuilderCache.release(sb2));
                                        }
                                        c944720aaBLIZIZ2.LIZ().LIZ();
                                    }
                                }
                            }
                        }
                        this.j.LIZLLL.LIZIZ.LIZJ(Boolean.TRUE);
                        this.k.LIZJ(LoadState.P3_REAL_END);
                        C1556405wN c1556405wNLIZLLL = LIZLLL();
                        View view = LIZLLL().LIZ.getView();
                        Runnable runnable = c1556405wNLIZLLL.LJIIJJI;
                        if (runnable != null) {
                            if (view != null) {
                                TimonTransmit.android_view_View_post(view, runnable);
                            }
                            c1556405wNLIZLLL.LJIIJJI = null;
                            return;
                        }
                        return;
                    }
                    return;
                }
                ILiveMkMetricHelper iLiveMkMetricHelperLJIIZILJ3 = LJIIZILJ();
                if (iLiveMkMetricHelperLJIIZILJ3 != null) {
                    iLiveMkMetricHelperLJIIZILJ3.onP2WidgetLoaded(LIZLLL().LIZJ().getId(), LIZLLL().LIZ());
                }
                WidgetService.getInstance().onWidgetLoadEnd(2);
                C0ZNJ c0znj2 = (C0ZNJ) LIZLLL().LIZIZ().get("zygote_event_hub", (String) null);
                if (c0znj2 != null && (mutableLiveData3 = c0znj2.LJIILIIL) != null) {
                    mutableLiveData3.postValue(Boolean.TRUE);
                }
                this.j.LIZJ.LIZIZ.LIZJ(Boolean.TRUE);
                this.k.LIZJ(LoadState.P2_REAL_END);
                return;
            }
            ILiveMkMetricHelper iLiveMkMetricHelperLJIIZILJ4 = LJIIZILJ();
            if (iLiveMkMetricHelperLJIIZILJ4 != null) {
                iLiveMkMetricHelperLJIIZILJ4.onP1WidgetLoaded(LIZLLL().LIZJ().getId(), LIZLLL().LIZ());
            }
            WidgetService.getInstance().onWidgetLoadEnd(1);
            C0ZNJ c0znj3 = (C0ZNJ) LIZLLL().LIZIZ().get("zygote_event_hub", (String) null);
            if (c0znj3 != null && (mutableLiveData2 = c0znj3.LJIIL) != null) {
                mutableLiveData2.postValue(Boolean.TRUE);
            }
            this.j.LIZIZ.LIZIZ.LIZJ(Boolean.TRUE);
            this.k.LIZJ(LoadState.P1_REAL_END);
            return;
        }
        ILiveMkMetricHelper iLiveMkMetricHelperLJIIZILJ5 = LJIIZILJ();
        if (iLiveMkMetricHelperLJIIZILJ5 != null) {
            iLiveMkMetricHelperLJIIZILJ5.onP0WidgetLoaded(LIZLLL().LIZJ().getId(), LIZLLL().LIZ());
        }
        WidgetService.getInstance().onWidgetLoadEnd(0);
        C0ZNJ c0znj4 = (C0ZNJ) LIZLLL().LIZIZ().get("zygote_event_hub", (String) null);
        if (c0znj4 != null && (mutableLiveData = c0znj4.LJIIJJI) != null) {
            mutableLiveData.postValue(Boolean.TRUE);
        }
        this.j.LIZ.LIZIZ.LIZJ(Boolean.TRUE);
        this.k.LIZJ(LoadState.P0_REAL_END);
        if (C1559805wv.LIZ.getValue().booleanValue()) {
            RxBus.LIZJ().LIZ(new C1528305rq());
        }
    }

    @Override // X.AbstractC1569505yU
    public final void LJIILL(View view, Bundle bundle) {
        View rootView;
        ITemplateDelagateHolder iTemplateDelagateHolder;
        LiveWidgetMonitorConfig config;
        C1555805wH c1555805wH;
        ILiveBroadcastSDKService iLiveBroadcastSDKService;
        AbstractC15943065y<LayerContext> broadcastMediaElementFilter;
        IVSPlayerService iVSPlayerService;
        C06XK c06xkProvideVSPlayerViewControlService;
        Intrinsics.checkNotNullParameter(view, "view");
        Fragment fragment = LIZLLL().LIZ;
        Context context = LIZLLL().LIZ.getContext();
        if (context != null) {
            InterfaceC1558805wl interfaceC1558805wlLJI = C1572805z1.LJI(LIZLLL().LJFF);
            if (interfaceC1558805wlLJI != null && (rootView = interfaceC1558805wlLJI.getRootView()) != null) {
                DataCenter dataCenterLIZIZ = LIZLLL().LIZIZ();
                RoomContext roomContextLIZLLL = LIZLLL().LIZLLL();
                C1567305y8 c1567305y8 = LIZLLL().LJFF;
                if (c1567305y8 != null) {
                    RecyclableWidgetManager recyclableWidgetManagerGV = RecyclableWidgetManager.GV(fragment, rootView);
                    recyclableWidgetManagerGV.c = C187O.LIZJ();
                    recyclableWidgetManagerGV.setDataCenter(dataCenterLIZIZ);
                    recyclableWidgetManagerGV.setWidgetConfigHandler(new C16028069f(roomContextLIZLLL));
                    if (LIZLLL().LIZIZ && (iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)) != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(dataCenterLIZIZ)) != null) {
                        Intrinsics.checkNotNull(recyclableWidgetManagerGV);
                        c06xkProvideVSPlayerViewControlService.LJIIIIZZ(recyclableWidgetManagerGV);
                    }
                    this.b = recyclableWidgetManagerGV;
                    LayerConfig layerConfig = new LayerConfig();
                    layerConfig.LIZJ(c1567305y8);
                    layerConfig.LIZLLL(new InteractionDelegateConfig());
                    C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(dataCenterLIZIZ.hashCode()));
                    Intrinsics.checkNotNull(c1631206KdLIZ);
                    layerConfig.LIZIZ(c1631206KdLIZ);
                    Set<? extends C067Q<?>> chains = SetsKt__SetsKt.mutableSetOf(this.g, this.h, this.i);
                    Intrinsics.checkNotNullParameter(chains, "chains");
                    layerConfig.LJIIJJI.LIZ = chains;
                    ViewModelProvider viewModelProviderOf = ViewModelProviders.of(fragment);
                    Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
                    layerConfig.LJIIIZ = viewModelProviderOf;
                    ElementBuilderMap elementBuilderMap = new ElementBuilderMap();
                    Intrinsics.checkNotNull(recyclableWidgetManagerGV);
                    elementBuilderMap.put(C06LK.class, new C1622406Gt(recyclableWidgetManagerGV));
                    layerConfig.LIZ(elementBuilderMap);
                    Object value = roomContextLIZLLL.Ym1().getValue();
                    ArrayList arrayList = null;
                    if (value instanceof ITemplateDelagateHolder) {
                        iTemplateDelagateHolder = (ITemplateDelagateHolder) value;
                    } else {
                        iTemplateDelagateHolder = null;
                    }
                    layerConfig.configTemplateDelagteHolder(iTemplateDelagateHolder);
                    layerConfig.LJFF = new C1555605wF();
                    InterfaceC1754706nG interfaceC1754706nGLJIILJJIL = C1756906nc.LJIILJJIL();
                    if (interfaceC1754706nGLJIILJJIL != null) {
                        interfaceC1754706nGLJIILJJIL.LIZ();
                        MultiTabManagerImpl multiTabManagerImpl = MultiTabManagerImpl.LIZ;
                        if (multiTabManagerImpl != null && multiTabManagerImpl.LJII(dataCenterLIZIZ)) {
                            multiTabManagerImpl.getClass();
                            C16045069w handler = C1546105ui.LIZ.LIZ(fragment);
                            Intrinsics.checkNotNullParameter(handler, "handler");
                            layerConfig.LJI.put(InterfaceC16047069y.class, handler);
                            this.o.add(Disposables.LIZ(new AActionS406S0200000_3(multiTabManagerImpl, fragment, 5)));
                        }
                    }
                    if ((!LIZLLL().LIZIZ) && DataCenterExtensionsKt.isBroadcastMedia(dataCenterLIZIZ) && (iLiveBroadcastSDKService = (ILiveBroadcastSDKService) ServiceManager.getService(ILiveBroadcastSDKService.class)) != null && (broadcastMediaElementFilter = iLiveBroadcastSDKService.getBroadcastMediaElementFilter()) != null) {
                        layerConfig.LJ = broadcastMediaElementFilter;
                    }
                    InterfaceC1634606Ll interfaceC1634606Ll = new InterfaceC1634606Ll(this) { // from class: X.05w6
                        public final InterfaceC1558805wl LIZ;

                        {
                            this.LIZ = C1572805z1.LJI(this.LIZLLL().LJFF);
                        }

                        @Override // X.InterfaceC1634606Ll
                        public final ViewGroup LIZ(LayerType layerType) {
                            ViewGroup viewGroupPa0;
                            Intrinsics.checkNotNullParameter(layerType, "layerType");
                            InterfaceC1558805wl interfaceC1558805wl = this.LIZ;
                            if (interfaceC1558805wl != null && (viewGroupPa0 = interfaceC1558805wl.pa0(layerType)) != null) {
                                return viewGroupPa0;
                            }
                            throw new RuntimeException("masterView is null!!!");
                        }
                    };
                    C1555205wB c1555205wB = LIZLLL().LJIILLIIL;
                    if (c1555205wB != null && (c1555805wH = c1555205wB.LIZIZ) != null) {
                        arrayList = new ArrayList();
                        arrayList.add(c1555805wH);
                    }
                    C069J config2 = C1525005rJ.LIZ(context, fragment, interfaceC1634606Ll, layerConfig, dataCenterLIZIZ, "room", arrayList);
                    Intrinsics.checkNotNullParameter(config2, "config");
                    this.c = new C1564505xg(new C1632406Kp(config2));
                    if (LiveWidgetMonitorSwitch.LIZ() && (config = LiveWidgetMonitorSwitch.getConfig()) != null && config.getEnableWidgetMonitor()) {
                        C06UM c06um = new C06UM(LIZLLL().LIZIZ());
                        recyclableWidgetManagerGV.IV(c06um);
                        LIZLLL().LIZIZ().lambda$put$1("data_live_widget_lifecycle_observers", CollectionsKt__CollectionsKt.arrayListOf(c06um));
                    }
                    C1567305y8 c1567305y82 = LIZLLL().LJFF;
                    if (c1567305y82 != null) {
                        C1572805z1.LJIILJJIL(c1567305y82, InterfaceC1554905w8.class, this);
                        return;
                    }
                    return;
                }
                throw new RuntimeException("componentContext is null!!!");
            }
            throw new RuntimeException("rootView is null!!!");
        }
        throw new RuntimeException("context is null!!!");
    }

    @Override // X.InterfaceC1546905uq
    public final void LIZ(IComponentScheduler.LoadBatch loadBatch, LayerDescriptorList layerDescriptorList) {
        C1557005wT c1557005wT;
        LiveCore liveCore;
        boolean z;
        InterfaceC1702506eq interfaceC1702506eq;
        ILinkServiceExternal iLinkServiceExternal;
        Intrinsics.checkNotNullParameter(loadBatch, "loadBatch");
        int i = C1548305v4.LIZ[loadBatch.ordinal()];
        boolean z2 = false;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            ILiveMkMetricHelper iLiveMkMetricHelperLJIIZILJ = LJIIZILJ();
                            if (iLiveMkMetricHelperLJIIZILJ != null) {
                                iLiveMkMetricHelperLJIIZILJ.onOtherWidgetLoadStart(LIZLLL().LIZJ().getId(), LIZLLL().LIZ());
                            }
                            this.j.LIZLLL.LIZ = true;
                            this.k.LIZJ(LoadState.P3_BEGIN);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (LIZLLL().LIZLLL().Hl1().LIZLLL(Long.valueOf(jCurrentTimeMillis)) && (iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)) != null) {
                                iLinkServiceExternal.setEnterRoomTime(jCurrentTimeMillis);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    ILiveMkMetricHelper iLiveMkMetricHelperLJIIZILJ2 = LJIIZILJ();
                    if (iLiveMkMetricHelperLJIIZILJ2 != null) {
                        iLiveMkMetricHelperLJIIZILJ2.onP2WidgetLoadStart(LIZLLL().LIZJ().getId(), LIZLLL().LIZ());
                    }
                    this.j.LIZJ.LIZ = true;
                    this.k.LIZJ(LoadState.P2_BEGIN);
                    return;
                }
                ILiveMkMetricHelper iLiveMkMetricHelperLJIIZILJ3 = LJIIZILJ();
                if (iLiveMkMetricHelperLJIIZILJ3 != null) {
                    iLiveMkMetricHelperLJIIZILJ3.onP1WidgetLoadStart(LIZLLL().LIZJ().getId(), LIZLLL().LIZ());
                }
                this.j.LIZIZ.LIZ = true;
                this.k.LIZJ(LoadState.P1_BEGIN);
                ToolbarLoadTimeStatsVM.Companion.LIZIZ(LIZLLL().LIZLLL()).Oz0("room_p1_load_start");
                if (!(!LIZLLL().LIZIZ)) {
                    return;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                LIZLLL().LIZIZ().lambda$put$1("data_live_interaction_load_p1_ts", Long.valueOf(jCurrentTimeMillis2));
                ILinkServiceExternal iLinkServiceExternal2 = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                if (iLinkServiceExternal2 == null) {
                    return;
                }
                iLinkServiceExternal2.updateLoad1Ts(jCurrentTimeMillis2);
                return;
            }
            C1479200oUF.LIZ.startRecord("fragment_load_p0");
            ILiveMkMetricHelper iLiveMkMetricHelperLJIIZILJ4 = LJIIZILJ();
            if (iLiveMkMetricHelperLJIIZILJ4 != null) {
                iLiveMkMetricHelperLJIIZILJ4.onP0WidgetLoadStart(LIZLLL().LIZJ().getId(), LIZLLL().LIZ());
            }
            this.j.LIZ.LIZ = true;
            this.k.LIZJ(LoadState.P0_BEGIN);
            if (LIZLLL().LIZIZ) {
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                LIZLLL().LIZIZ().lambda$put$1("data_live_interaction_load_p0_ts", Long.valueOf(jCurrentTimeMillis3));
                LIZLLL().LIZIZ().lambda$put$1("data_prepare_room", LIZLLL().LIZJ());
                ILinkServiceExternal iLinkServiceExternal3 = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                if (iLinkServiceExternal3 != null) {
                    iLinkServiceExternal3.updateLoad0Ts(jCurrentTimeMillis3);
                }
                LIZLLL().LIZLLL().Am1().setValue(LIZLLL().LIZJ());
            }
            if (LIZLLL().LIZIZ && LIZLLL().LIZJ) {
                C0Q4F.LJ("loadChildP0Widgets", "call");
                MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
                if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
                    multiSceneEnterRoomStatisticsUtilsLIZ.recordSubElementShow("p0_widget", System.currentTimeMillis());
                }
            }
            C1556405wN c1556405wNLIZLLL = LIZLLL();
            if (!(c1556405wNLIZLLL instanceof C1557005wT) || (c1557005wT = (C1557005wT) c1556405wNLIZLLL) == null) {
                return;
            }
            ALogger.i("AnchorInteractionContext", "loadLiveStreamData-start");
            InterfaceC639450Ovs interfaceC639450Ovs = c1557005wT.LJIJ;
            if (interfaceC639450Ovs == null || (liveCore = interfaceC639450Ovs.getLiveCore()) == null) {
                return;
            }
            C1555905wI c1555905wI = C1641106Ny.f;
            DataCenter dataCenterLIZIZ = c1557005wT.LIZIZ();
            c1555905wI.getClass();
            C1641106Ny c1641106NyLIZ = C1555905wI.LIZ(dataCenterLIZIZ);
            if (c1641106NyLIZ != null && (interfaceC1702506eq = (InterfaceC1702506eq) c1641106NyLIZ.b.LIZ(c1641106NyLIZ, C1641106Ny.g[0])) != null) {
                interfaceC1702506eq.LIZLLL(liveCore);
            }
            c1557005wT.LIZLLL().getLiveStream().LIZLLL(interfaceC639450Ovs);
            DataCenter dataCenterLIZIZ2 = c1557005wT.LIZIZ();
            C1564005xb c1564005xb = new C1564005xb();
            if ((2 & C668970Q5s.LJJL().getType()) > 0) {
                z = true;
            } else {
                z = false;
            }
            c1564005xb.LIZIZ(z);
            if ((C668970Q5s.LJJL().getType() & 1) > 0) {
                z2 = true;
            }
            c1564005xb.LIZJ(interfaceC639450Ovs, z2);
            dataCenterLIZIZ2.lambda$put$1("live_stream_info_sender_manager", c1564005xb.LIZ());
            ALogger.i("AnchorInteractionContext", "loadLiveStreamData-end");
            return;
        }
        if (layerDescriptorList != null && !layerDescriptorList.isEmpty()) {
            if (this.n >= 0) {
                boolean z3 = C06UP.LIZ;
                long roomId = LIZLLL().LIZJ().getRoomId();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis() - this.n);
                sb.append("");
                C06UP.LIZJ(roomId, StringBuilderCache.release(sb));
            }
            if (C06UT.LIZ()) {
                RoomContextInitHelper.LIZJ(LIZLLL().LIZLLL(), LIZLLL().LIZIZ());
            }
        }
        this.k.LIZJ(LoadState.FS_BEGIN);
    }

    @Override // X.InterfaceC1554905w8
    public final <T extends LiveRecyclableWidget> void uI0(Class<T> cls, boolean z, boolean z2) {
        RecyclableWidgetManager recyclableWidgetManager = this.b;
        if (recyclableWidgetManager != null) {
            recyclableWidgetManager.EV(cls, z, z2);
        }
    }

    @Override // X.InterfaceC1554905w8
    public final void K11(Widget widget, boolean z, boolean z2) {
        RecyclableWidgetManager recyclableWidgetManager = this.b;
        if (recyclableWidgetManager != null && !recyclableWidgetManager.widgets.contains(widget)) {
            recyclableWidgetManager.load(widget, z, z2);
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_api.multicamera.IMultiCameraView
    public final void reloadWidget(boolean z, boolean z2, IMultiCameraView.Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        InterfaceC1519405qP interfaceC1519405qPLJIJ = LJIJ();
        if (interfaceC1519405qPLJIJ == null) {
            return;
        }
        C1633706Lc.LIZIZ("multi camera, reload widget");
        interfaceC1519405qPLJIJ.LIZ(source, LIZLLL().LIZJ, z, z2);
        interfaceC1519405qPLJIJ.LIZJ(new Runnable() { // from class: X.05us
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ALogger.i("WidgetLoadProperty", "camera load end");
                IComponentScheduler iComponentScheduler = this.a.e;
                if (iComponentScheduler != null) {
                    iComponentScheduler.LIZLLL(true);
                }
                RecyclableWidgetManager recyclableWidgetManager = this.a.b;
                if (recyclableWidgetManager != null && recyclableWidgetManager.asyncTaskEmpty()) {
                    this.a.LIZLLL().LIZIZ().lambda$put$1("cmd_camera_switch_widget_loaded", Boolean.TRUE);
                }
            }
        });
        PropertyOwner<Optional<C060L>> propertyOwner = this.l;
        Optional<C060L> optionalOf = Optional.of(new C060L(z, z2));
        Intrinsics.checkNotNullExpressionValue(optionalOf, "of(...)");
        propertyOwner.LIZJ(optionalOf);
    }

    @Override // com.bytedance.android.livesdk.vscore_api.multicamera.IMultiCameraView
    public final void hideWidget(boolean z, boolean z2, IMultiCameraView.Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        InterfaceC1519405qP interfaceC1519405qPLJIJ = LJIJ();
        if (interfaceC1519405qPLJIJ == null) {
            return;
        }
        C1633706Lc.LIZIZ("multi camera, hide widget");
        if (ComponentManagerABHelper.LIZLLL() && ComponentManagerABHelper.LIZJ() && this.c != null && !this.j.LIZLLL.LIZIZ.c.booleanValue()) {
            interfaceC1519405qPLJIJ.LIZIZ(LIZLLL().LIZJ, z, z2, source, this.c);
        } else {
            interfaceC1519405qPLJIJ.LIZIZ(LIZLLL().LIZJ, z, z2, source, null);
        }
        interfaceC1519405qPLJIJ.LIZJ(new Runnable() { // from class: X.05vX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<InterfaceC15989067s, InterfaceC1939807c1> map;
                C1641106Ny c1641106Ny = (C1641106Ny) C183P.LIZIZ(this.a.LIZLLL().LIZ, null).LIZ(C1641106Ny.class);
                Map<InterfaceC15989067s, InterfaceC1939807c1> value = c1641106Ny.bl1().getValue();
                if (TypeIntrinsics.isMutableMap(value) && (map = value) != null) {
                    map.clear();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clear interactionContext hashcode=");
                sb.append(c1641106Ny.hashCode());
                ALogger.i("interactionContext", StringBuilderCache.release(sb));
                IComponentScheduler iComponentScheduler = this.a.e;
                if (iComponentScheduler != null) {
                    iComponentScheduler.LIZJ();
                }
            }
        });
        PropertyOwner<Optional<C060L>> propertyOwner = this.f6353m;
        Optional<C060L> optionalOf = Optional.of(new C060L(z, z2));
        Intrinsics.checkNotNullExpressionValue(optionalOf, "of(...)");
        propertyOwner.LIZJ(optionalOf);
    }

    @Override // X.InterfaceC1554905w8
    public final void Uf0(int i, Widget widget, boolean z, boolean z2) {
        RecyclableWidgetManager recyclableWidgetManager = this.b;
        if (recyclableWidgetManager != null && !recyclableWidgetManager.widgets.contains(widget)) {
            recyclableWidgetManager.AV(i, widget, z, z2);
        }
    }
}
