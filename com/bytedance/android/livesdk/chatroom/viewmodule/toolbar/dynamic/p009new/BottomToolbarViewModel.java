package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.p009new;

import X.AbstractC1617200s4p;
import X.AbstractC1941107cE;
import X.C07LX;
import X.C1408360mdz;
import X.C1617190s4o;
import X.C1617210s4q;
import X.C1622200sCt;
import X.C1622900sE1;
import X.C1622960sE7;
import X.C1623000sEB;
import X.C1623010sEC;
import X.C1623080sEJ;
import X.C1623170sES;
import X.C1623220sEX;
import X.C1623260sEb;
import X.C1623300sEf;
import X.C1888507Lc;
import X.C1888807Lf;
import X.C1953707eG;
import X.InterfaceC1162204Zt;
import X.InterfaceC1577450r2i;
import X.InterfaceC1591810rPs;
import X.InterfaceC1617040s4Z;
import X.InterfaceC1621920sCR;
import X.InterfaceC1622890sE0;
import X.InterfaceC1623120sEN;
import X.InterfaceC1623330sEi;
import X.InterfaceC1702406ep;
import X.InterfaceC1953607eF;
import Y.AConsumerS119S0100000_32;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.message.IToolbarControllerMessage;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ContainerContextEnv;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ListActionEnum;
import com.bytedance.android.livesdk.config.TOOLBAR_ADD_MSG_FILTER_LOGIC;
import com.bytedance.android.livesdk.toolbarservice.api.IToolbarPlatformService;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentSkin;
import com.bytedance.android.livesdkapi.depend.model.live.toolbar.BlockComponent;
import com.bytedance.android.livesdkapi.depend.model.live.toolbar.ToolbarPermutation;
import com.bytedance.android.livesdkapi.depend.model.live.toolbar.ToolbarPermutationRule;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS255S0300000_32;
import kotlin.jvm.internal.ALambdaS348S0300000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class BottomToolbarViewModel implements InterfaceC1623120sEN, OnMessageListener {
    public final DataCenter a;
    public IRoom b;
    public final Lazy c;
    public NewToolbarOriginalDataManager d;
    public final CompositeDisposable e;
    public final ComponentConfigManager f;
    public final ToolbarOperateManager g;
    public InterfaceC1617040s4Z h;
    public final Lazy i;
    public final long j;

    @Override // X.InterfaceC1623120sEN
    public final CompositeDisposable getCompositeDisposable() {
        return this.e;
    }

    @Override // X.InterfaceC1623120sEN
    public final InterfaceC1623330sEi z6() {
        return LIZ();
    }

    public final C1623220sEX LIZ() {
        return (C1623220sEX) this.i.getValue();
    }

    @Override // X.InterfaceC1623120sEN
    public final int E7() {
        ToolbarOperateManager toolbarOperateManager = this.g;
        C1617190s4o container = C1617190s4o.LIZ;
        toolbarOperateManager.getClass();
        Intrinsics.checkNotNullParameter(container, "container");
        ContainerContextEnv containerContextEnv = toolbarOperateManager.LJ.get(container);
        if (containerContextEnv != null) {
            return containerContextEnv.LIZLLL(3);
        }
        return -1;
    }

    public final boolean LIZIZ() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Boolean) value).booleanValue();
    }

    @Override // X.InterfaceC1623120sEN
    public final void onCleared() {
        this.e.clear();
        String strLLIZ = C1623080sEJ.LIZIZ.LLIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vm clear finish this is :");
        sb.append(hashCode());
        ALogger.i(strLLIZ, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1623120sEN, X.InterfaceC1808906w0
    public final AbstractC1941107cE D3(int i) {
        return this.f.D3(i);
    }

    @Override // X.InterfaceC1623120sEN, X.InterfaceC1808906w0
    public final void gh(AbstractC1941107cE config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.f.LIZLLL(config);
    }

    @Override // X.InterfaceC1623120sEN
    public final boolean oe(int i) {
        ToolbarOperateManager toolbarOperateManager = this.g;
        C1617190s4o container = C1617190s4o.LIZ;
        toolbarOperateManager.getClass();
        Intrinsics.checkNotNullParameter(container, "container");
        ContainerContextEnv containerContextEnv = toolbarOperateManager.LJ.get(container);
        if (containerContextEnv != null && containerContextEnv.LJI(i)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1623120sEN
    public final List lt(C1617190s4o container) {
        Intrinsics.checkNotNullParameter(container, "container");
        List<C1888507Lc> listLJ = this.g.LJ(container, "showing");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10));
        Iterator<T> it = listLJ.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((C1888507Lc) it.next()).LIZ));
        }
        return arrayList;
    }

    @Override // X.InterfaceC1623120sEN
    public final int v1(int i) {
        InterfaceC1953607eF<C1888507Lc> interfaceC1953607eF;
        Integer numV1;
        ToolbarOperateManager toolbarOperateManager = this.g;
        C1617190s4o container = C1617190s4o.LIZ;
        toolbarOperateManager.getClass();
        Intrinsics.checkNotNullParameter(container, "container");
        ContainerContextEnv containerContextEnv = toolbarOperateManager.LJ.get(container);
        if (containerContextEnv != null && (interfaceC1953607eF = containerContextEnv.e) != null && (numV1 = interfaceC1953607eF.v1(i)) != null) {
            return numV1.intValue();
        }
        return -1;
    }

    public BottomToolbarViewModel(DataCenter dataCenter) {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 94));
        this.e = new CompositeDisposable();
        ComponentConfigManager componentConfigManager = new ComponentConfigManager();
        this.f = componentConfigManager;
        ToolbarOperateManager toolbarOperateManager = new ToolbarOperateManager(dataCenter);
        this.g = toolbarOperateManager;
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(74));
        LIZ().clear();
        InterfaceC1591810rPs interfaceC1591810rPsLIZIZ = C1622960sE7.LIZIZ(dataCenter);
        if (interfaceC1591810rPsLIZIZ != null && (interfaceC1702406epLJIIL = interfaceC1591810rPsLIZIZ.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS916S0100000_32(this, 207));
        }
        toolbarOperateManager.LIZLLL = componentConfigManager;
        C1623220sEX checkManagerNew = LIZ();
        Intrinsics.checkNotNullParameter(checkManagerNew, "checkManagerNew");
        toolbarOperateManager.LJII = checkManagerNew;
        ALogger.i(C1623080sEJ.LIZIZ.LLIZ(), "ViewModel init finish");
        this.j = 5L;
    }

    @Override // X.InterfaceC1623120sEN
    public final C1888507Lc Ga(int i) {
        Iterable iterableEmptyList;
        NewToolbarOriginalDataManager newToolbarOriginalDataManager = this.d;
        Object obj = null;
        if (newToolbarOriginalDataManager == null) {
            return null;
        }
        Collection collectionEmptyList = newToolbarOriginalDataManager.LJI;
        if (collectionEmptyList == null && (collectionEmptyList = CollectionsKt__CollectionsKt.emptyList()) == null) {
            return null;
        }
        NewToolbarOriginalDataManager newToolbarOriginalDataManager2 = this.d;
        if (newToolbarOriginalDataManager2 == null || ((iterableEmptyList = newToolbarOriginalDataManager2.LJFF) == null && (iterableEmptyList = CollectionsKt__CollectionsKt.emptyList()) == null)) {
            iterableEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List listPlus = CollectionsKt___CollectionsKt.plus(collectionEmptyList, iterableEmptyList);
        if (listPlus == null) {
            return null;
        }
        Iterator it = listPlus.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((C1888507Lc) next).LIZ == i) {
                obj = next;
                break;
            }
        }
        return (C1888507Lc) obj;
    }

    @Override // X.InterfaceC1623120sEN
    public final void H1(int i) {
        C1888507Lc next;
        NewToolbarOriginalDataManager newToolbarOriginalDataManager = this.d;
        if (newToolbarOriginalDataManager != null) {
            ArrayList<C1888507Lc> arrayList = newToolbarOriginalDataManager.LJFF;
            if (arrayList != null) {
                Iterator<C1888507Lc> it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next.LIZ == i) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1888507Lc c1888507Lc = next;
                if (c1888507Lc != null) {
                    newToolbarOriginalDataManager.LJIIIZ.LIZJ(new C1623000sEB(c1888507Lc, c1888507Lc, 7, null));
                    return;
                }
            }
            String strLLIZ = C1623080sEJ.LIZIZ.LLIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refresh data is null - ");
            sb.append(i);
            ALogger.i(strLLIZ, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1623120sEN
    public final List<ToolbarButton> ki(Boolean bool) {
        boolean zLIZIZ;
        List<C1888507Lc> listPlus = CollectionsKt___CollectionsKt.plus((Collection) this.g.LJ(C1617210s4q.LIZ, "showing"), (Iterable) this.g.LJ(C1617190s4o.LIZ, "ready"));
        ArrayList arrayList = new ArrayList();
        for (C1888507Lc c1888507Lc : listPlus) {
            if (bool != null) {
                zLIZIZ = bool.booleanValue();
            } else {
                zLIZIZ = LIZIZ();
            }
            ToolbarButton toolbarButtonLIZIZ = C1622900sE1.LIZIZ(c1888507Lc, zLIZIZ, true);
            if (toolbarButtonLIZIZ != null) {
                arrayList.add(toolbarButtonLIZIZ);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC1623120sEN
    public final void m21(boolean z) {
        this.e.clear();
        if (!z) {
            this.f.LIZIZ();
            LIZ().LIZLLL();
        }
        ToolbarOperateManager toolbarOperateManager = this.g;
        toolbarOperateManager.getClass();
        Iterator<Map.Entry<AbstractC1617200s4p, ContainerContextEnv>> it = toolbarOperateManager.LJ.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LJJL("onRoomExit");
        }
        Iterator<Map.Entry<Integer, Disposable>> it2 = toolbarOperateManager.LJI.entrySet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().dispose();
        }
        toolbarOperateManager.LJI.clear();
        ALogger.i(C1623080sEJ.LIZIZ.LLIZ(), "onRoomExit");
    }

    public final void onToolbarEvent(C1623010sEC c1623010sEC) {
        String string;
        AbstractC1617200s4p abstractC1617200s4p;
        boolean z = true;
        if (c1623010sEC instanceof C1623000sEB) {
            String strLLIZ = C1623080sEJ.LIZIZ.LLIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onToolbarEvent:");
            C1623000sEB c1623000sEB = (C1623000sEB) c1623010sEC;
            C1888507Lc c1888507Lc = c1623000sEB.LIZJ;
            if (c1888507Lc != null) {
                string = c1888507Lc.toString();
            } else {
                string = null;
            }
            sb.append(string);
            sb.append('-');
            sb.append(c1623000sEB.LIZLLL);
            sb.append('-');
            sb.append(c1623010sEC.LIZ);
            sb.append('-');
            sb.append(c1623010sEC.LIZIZ);
            ALogger.i(strLLIZ, StringBuilderCache.release(sb));
            switch (c1623010sEC.LIZ) {
                case 1:
                    this.g.LIZLLL("up", ((C1623000sEB) c1623010sEC).LIZLLL, new ALambdaS916S0100000_32(this, 209), null);
                    break;
                case 2:
                    C1623000sEB c1623000sEB2 = (C1623000sEB) c1623010sEC;
                    this.g.LJII(c1623000sEB2.LIZLLL);
                    this.g.LIZ(c1623000sEB2.LIZLLL);
                    break;
                case 3:
                    this.g.LJII(((C1623000sEB) c1623010sEC).LIZLLL);
                    break;
                case 4:
                    C1623000sEB c1623000sEB3 = (C1623000sEB) c1623010sEC;
                    this.g.LJII(c1623000sEB3.LIZLLL);
                    ToolbarOperateManager toolbarOperateManager = this.g;
                    C1888507Lc toolbarButton = c1623000sEB3.LIZLLL;
                    toolbarOperateManager.getClass();
                    Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
                    toolbarOperateManager.LJI(ListActionEnum.REMOVE, C1617210s4q.LIZ, toolbarButton);
                    break;
                case 5:
                    ToolbarOperateManager toolbarOperateManager2 = this.g;
                    C1888507Lc toolbarButton2 = ((C1623000sEB) c1623010sEC).LIZLLL;
                    Integer num = c1623010sEC.LIZIZ;
                    toolbarOperateManager2.getClass();
                    Intrinsics.checkNotNullParameter(toolbarButton2, "toolbarButton");
                    if (num == null || num.intValue() != 1) {
                        z = false;
                    }
                    ListActionEnum listActionEnum = ListActionEnum.UPDATE;
                    if (z) {
                        abstractC1617200s4p = C1617210s4q.LIZ;
                    } else {
                        abstractC1617200s4p = C1617190s4o.LIZ;
                    }
                    toolbarOperateManager2.LJI(listActionEnum, abstractC1617200s4p, toolbarButton2);
                    break;
                case 6:
                    C1623000sEB c1623000sEB4 = (C1623000sEB) c1623010sEC;
                    C1888507Lc c1888507Lc2 = c1623000sEB4.LIZJ;
                    if (c1888507Lc2 != null) {
                        this.g.LJII(c1888507Lc2);
                        this.g.LIZ(c1623000sEB4.LIZJ);
                        this.g.LIZLLL("switch", c1623000sEB4.LIZLLL, new ALambdaS505S0200000_32(this, c1623010sEC, 67), null);
                        break;
                    }
                    break;
                case 7:
                    ToolbarOperateManager toolbarOperateManager3 = this.g;
                    C1888507Lc model = ((C1623000sEB) c1623010sEC).LIZLLL;
                    toolbarOperateManager3.getClass();
                    Intrinsics.checkNotNullParameter(model, "model");
                    toolbarOperateManager3.LIZLLL("refresh", model, new ALambdaS505S0200000_32(model, toolbarOperateManager3, 71), new ALambdaS505S0200000_32(model, toolbarOperateManager3, 72));
                    break;
            }
            return;
        }
        if (!(c1623010sEC instanceof C1623300sEf)) {
            return;
        }
        String strLLIZ2 = C1623080sEJ.LIZIZ.LLIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onToolbarEvent:");
        sb2.append(c1623010sEC.LIZ);
        sb2.append('-');
        sb2.append(c1623010sEC.LIZIZ);
        ALogger.i(strLLIZ2, StringBuilderCache.release(sb2));
        int i = c1623010sEC.LIZ;
        if (i != 100) {
            if (i != 101) {
                return;
            }
            ToolbarOperateManager toolbarOperateManager4 = this.g;
            List<C1888507Lc> list = ((C1623300sEf) c1623010sEC).LIZJ;
            toolbarOperateManager4.getClass();
            if (list == null) {
                return;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                toolbarOperateManager4.LIZ((C1888507Lc) it.next());
            }
            return;
        }
        ToolbarOperateManager toolbarOperateManager5 = this.g;
        C1623300sEf c1623300sEf = (C1623300sEf) c1623010sEC;
        List<C1888507Lc> list2 = c1623300sEf.LIZJ;
        InterfaceC1577450r2i interfaceC1577450r2i = c1623300sEf.LIZLLL;
        toolbarOperateManager5.LJFF.clear();
        if (list2 != null) {
            for (C1888507Lc c1888507Lc3 : list2) {
                InterfaceC1617040s4Z interfaceC1617040s4Z = toolbarOperateManager5.LIZJ;
                if (interfaceC1617040s4Z != null) {
                    interfaceC1617040s4Z.YI0(c1888507Lc3.LIZ);
                }
                if (toolbarOperateManager5.LJFF(c1888507Lc3)) {
                    c1888507Lc3.LJIIL = true;
                    toolbarOperateManager5.LIZIZ(c1888507Lc3);
                    InterfaceC1617040s4Z interfaceC1617040s4Z2 = toolbarOperateManager5.LIZJ;
                    if (interfaceC1617040s4Z2 != null) {
                        interfaceC1617040s4Z2.cL0(c1888507Lc3.LIZ);
                    }
                }
                toolbarOperateManager5.LIZLLL("roomEnter", c1888507Lc3, new ALambdaS255S0300000_32(toolbarOperateManager5, c1888507Lc3, interfaceC1577450r2i, 16), new ALambdaS505S0200000_32(toolbarOperateManager5, interfaceC1577450r2i, 70));
            }
        }
        ((IToolbarPlatformService) ServiceManager.LJIIJ(IToolbarPlatformService.class)).onInitToolbarData(this.a);
        if (LIZIZ() || !C1408360mdz.LIZ.getValue().booleanValue()) {
            return;
        }
        this.a.lambda$put$1("data_is_toolbar_inited", Boolean.TRUE);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        String strRelease;
        String strValueOf;
        ArrayList<C1888507Lc> arrayList;
        IToolbarComponentSkin iToolbarComponentSkin;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        ILiveToolbarData toolbarData;
        ToolbarPermutation rules;
        List<Integer> demandList;
        IRoom value2;
        ILiveToolbarData toolbarData2;
        ToolbarPermutation rules2;
        List<BlockComponent> blockList;
        Integer componentType;
        if (C1622200sCt.LIZ(this.a) || !(iMessage instanceof IToolbarControllerMessage)) {
            return;
        }
        NewToolbarOriginalDataManager newToolbarOriginalDataManager = this.d;
        if (newToolbarOriginalDataManager != null) {
            IToolbarControllerMessage message = (IToolbarControllerMessage) iMessage;
            Intrinsics.checkNotNullParameter(message, "message");
            InterfaceC1162204Zt<IRoom> room2 = C1622960sE7.LIZIZ(newToolbarOriginalDataManager.LIZ).getRoom();
            if (room2 != null && (value2 = room2.getValue()) != null && (toolbarData2 = value2.getToolbarData()) != null && (rules2 = toolbarData2.getRules()) != null && (blockList = rules2.getBlockList()) != null) {
                for (BlockComponent blockComponent : blockList) {
                    C1623080sEJ c1623080sEJ = C1623080sEJ.LIZIZ;
                    String strLLIZ = c1623080sEJ.LLIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onMessage filter, for each toolbarData item is ");
                    if (blockComponent != null) {
                        componentType = blockComponent.getComponentType();
                    } else {
                        componentType = null;
                    }
                    sb.append(componentType);
                    ALogger.i(strLLIZ, StringBuilderCache.release(sb));
                    if (blockComponent != null) {
                        Integer componentType2 = blockComponent.getComponentType();
                        int componentType3 = message.getComponentType();
                        if (componentType2 != null && componentType2.intValue() == componentType3) {
                            ALogger.i(c1623080sEJ.LLIZ(), "onMessage filter, filterMessageFormBlockList ");
                            String strLLIZ2 = C1623080sEJ.LIZIZ.LLIZ();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onMessage filter, block list component is ");
                            sb2.append(((IToolbarControllerMessage) iMessage).getComponentType());
                            ALogger.i(strLLIZ2, StringBuilderCache.release(sb2));
                            return;
                        }
                    }
                }
                String strLLIZ3 = C1623080sEJ.LIZIZ.LLIZ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onMessage filter, filterMessageFormBlockList ");
                sb3.append(blockList.toString());
                ALogger.i(strLLIZ3, StringBuilderCache.release(sb3));
            } else {
                ALogger.i(C1623080sEJ.LIZIZ.LLIZ(), "onMessage filter, block list is null not filter! ");
            }
        }
        NewToolbarOriginalDataManager newToolbarOriginalDataManager2 = this.d;
        if (newToolbarOriginalDataManager2 != null) {
            IToolbarControllerMessage message2 = (IToolbarControllerMessage) iMessage;
            Intrinsics.checkNotNullParameter(message2, "message");
            if (DataCenterMiddlewareExKt.isInPreview(newToolbarOriginalDataManager2.LIZ) && ((room = C1622960sE7.LIZIZ(newToolbarOriginalDataManager2.LIZ).getRoom()) == null || (value = room.getValue()) == null || (toolbarData = value.getToolbarData()) == null || (rules = toolbarData.getRules()) == null || (demandList = rules.getDemandList()) == null || !demandList.contains(Integer.valueOf(message2.getComponentType())))) {
                String strLLIZ4 = C1623080sEJ.LIZIZ.LLIZ();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onMessage filter, component is ");
                sb4.append(((IToolbarControllerMessage) iMessage).getComponentType());
                ALogger.i(strLLIZ4, StringBuilderCache.release(sb4));
                return;
            }
        }
        IToolbarControllerMessage iToolbarControllerMessage = (IToolbarControllerMessage) iMessage;
        StringBuilder sb5 = new StringBuilder("Receive msg:");
        sb5.append(iToolbarControllerMessage.getComponentType());
        sb5.append(" ");
        sb5.append(iToolbarControllerMessage.getText());
        sb5.append(" ");
        int eventType = iToolbarControllerMessage.getEventType();
        if (eventType != 1) {
            if (eventType != 2) {
                if (eventType != 3) {
                    if (eventType != 4) {
                        if (eventType != 5) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("unknown action：");
                            sb6.append(iToolbarControllerMessage.getEventType());
                            strRelease = StringBuilderCache.release(sb6);
                        } else {
                            strRelease = "UPDATE";
                        }
                    } else {
                        strRelease = "NoPermission";
                    }
                } else {
                    strRelease = "HasPermission";
                }
            } else {
                strRelease = "DOWN";
            }
        } else {
            strRelease = "UP";
        }
        sb5.append(strRelease);
        sb5.append(" ");
        int opType = iToolbarControllerMessage.getOpType();
        if (opType != 0) {
            if (opType != 1) {
                strValueOf = String.valueOf(iToolbarControllerMessage.getOpType());
            } else {
                strValueOf = "toMore";
            }
        } else {
            strValueOf = "toToolbar";
        }
        sb5.append(strValueOf);
        sb5.append(" ");
        sb5.append(iToolbarControllerMessage.getMsgLogId());
        C1623080sEJ c1623080sEJ2 = C1623080sEJ.LIZIZ;
        ALogger.i(c1623080sEJ2.LLIZ(), sb5.toString());
        this.a.lambda$put$1("data_toolbar_control_message", iMessage);
        NewToolbarOriginalDataManager newToolbarOriginalDataManager3 = this.d;
        if (newToolbarOriginalDataManager3 != null) {
            C1888507Lc model = C1622900sE1.LIZ(iToolbarControllerMessage);
            if (TOOLBAR_ADD_MSG_FILTER_LOGIC.INSTANCE.getValue().booleanValue() && C07LX.LIZ(model)) {
                String string = model.toString();
                String strLLIZ5 = c1623080sEJ2.LLIZ();
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("filter msg ");
                sb7.append(string);
                ALogger.i(strLLIZ5, StringBuilderCache.release(sb7));
                return;
            }
            Map<Integer, ? extends IToolbarComponentSkin> map = newToolbarOriginalDataManager3.LJII;
            if (map != null && (iToolbarComponentSkin = map.get(Integer.valueOf(model.LIZ))) != null) {
                model.LJII = iToolbarComponentSkin;
                Boolean isPortrait = newToolbarOriginalDataManager3.LJ;
                Intrinsics.checkNotNullExpressionValue(isPortrait, "isPortrait");
                model.LJIIIIZZ = C1888807Lf.LIZ(isPortrait.booleanValue(), iToolbarComponentSkin);
            }
            int eventType2 = iToolbarControllerMessage.getEventType();
            if (eventType2 != 1) {
                if (eventType2 != 2) {
                    if (eventType2 != 3) {
                        if (eventType2 != 4) {
                            if (eventType2 != 5) {
                                return;
                            }
                            int opType2 = iToolbarControllerMessage.getOpType();
                            List<String> list = newToolbarOriginalDataManager3.LJIIIIZZ;
                            if (list != null && list.contains(String.valueOf(model.LIZ)) && (arrayList = newToolbarOriginalDataManager3.LJFF) != null && arrayList.remove(model)) {
                                model.LJIIJJI.LIZIZ = true;
                                ArrayList<C1888507Lc> arrayList2 = newToolbarOriginalDataManager3.LJFF;
                                if (arrayList2 != null) {
                                    arrayList2.add(model);
                                }
                            }
                            newToolbarOriginalDataManager3.LJIIIZ.LIZJ(new C1623000sEB(model, 5, Integer.valueOf(opType2)));
                            return;
                        }
                        C1623220sEX c1623220sEX = newToolbarOriginalDataManager3.LIZIZ;
                        c1623220sEX.getClass();
                        Intrinsics.checkNotNullParameter(model, "model");
                        Map.Entry<C1623260sEb, Runnable> entryLJI = c1623220sEX.LJI(model.LIZ);
                        if (entryLJI != null) {
                            c1623220sEX.LIZLLL.remove(entryLJI.getKey());
                        }
                        newToolbarOriginalDataManager3.LJFF(model);
                        ArrayList<C1888507Lc> arrayList3 = newToolbarOriginalDataManager3.LJI;
                        if (arrayList3 != null) {
                            arrayList3.remove(model);
                        }
                        newToolbarOriginalDataManager3.LJIIIZ.LIZJ(new C1623000sEB(model, 4, null));
                        return;
                    }
                    if (newToolbarOriginalDataManager3.LIZLLL(iToolbarControllerMessage)) {
                        return;
                    }
                    newToolbarOriginalDataManager3.LJII(iToolbarControllerMessage);
                    newToolbarOriginalDataManager3.LIZ(model, iToolbarControllerMessage.getOpType());
                    return;
                }
                newToolbarOriginalDataManager3.LJ(model, iToolbarControllerMessage.getOpType());
                return;
            }
            if (newToolbarOriginalDataManager3.LIZLLL(iToolbarControllerMessage)) {
                return;
            }
            newToolbarOriginalDataManager3.LJII(iToolbarControllerMessage);
            newToolbarOriginalDataManager3.LIZ(model, iToolbarControllerMessage.getOpType());
        }
    }

    @Override // X.InterfaceC1623120sEN
    public final void ow(AbstractC1617200s4p container, InterfaceC1621920sCR interfaceC1621920sCR) {
        Intrinsics.checkNotNullParameter(container, "container");
        ToolbarOperateManager toolbarOperateManager = this.g;
        toolbarOperateManager.getClass();
        if (toolbarOperateManager.LJ.get(container) != null) {
            C1623080sEJ c1623080sEJ = C1623080sEJ.LIZIZ;
            ALogger.e(c1623080sEJ.LLIZ(), "error to add container duplicate.");
            c1623080sEJ.LJII(c1623080sEJ.LIZIZ(), c1623080sEJ.LJFF(), "ContainerDuplicate");
        }
        DataCenter dataCenter = toolbarOperateManager.LIZ;
        HashMap<AbstractC1617200s4p, ContainerContextEnv> map = toolbarOperateManager.LJ;
        ContainerContextEnv containerContextEnv = new ContainerContextEnv();
        containerContextEnv.f = dataCenter;
        containerContextEnv.a = toolbarOperateManager.LIZLLL;
        containerContextEnv.c = interfaceC1621920sCR;
        C1953707eG.LIZ(container, containerContextEnv);
        map.put(container, containerContextEnv);
    }

    @Override // X.InterfaceC1623120sEN
    public final void xU(IRoom room, InterfaceC1577450r2i interfaceC1577450r2i) {
        Object obj;
        InterfaceC1617040s4Z interfaceC1617040s4Z;
        Integer maxCount;
        ToolbarPermutation rules;
        ToolbarPermutationRule general;
        Disposable disposableSubscribe;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epLJ;
        Intrinsics.checkNotNullParameter(room, "room");
        C1623080sEJ c1623080sEJ = C1623080sEJ.LIZIZ;
        ALogger.i(c1623080sEJ.LLIZ(), "onRoomEnter");
        IToolbarPlatformService iToolbarPlatformService = (IToolbarPlatformService) ServiceManager.getService(IToolbarPlatformService.class);
        if (iToolbarPlatformService != null) {
            iToolbarPlatformService.registerPlaceHold(this.a, LIZ());
        }
        InterfaceC1622890sE0 interfaceC1622890sE0LIZ = C1622960sE7.LIZ(this.a, 2);
        if (interfaceC1622890sE0LIZ != null && (interfaceC1702406epLJ = interfaceC1622890sE0LIZ.LJ()) != null) {
            obj = (ViewModel) interfaceC1702406epLJ.getValue();
        } else {
            obj = null;
        }
        if (obj instanceof InterfaceC1617040s4Z) {
            interfaceC1617040s4Z = (InterfaceC1617040s4Z) obj;
        } else {
            interfaceC1617040s4Z = null;
        }
        this.h = interfaceC1617040s4Z;
        this.g.LIZJ = interfaceC1617040s4Z;
        this.b = room;
        NewToolbarOriginalDataManager newToolbarOriginalDataManager = new NewToolbarOriginalDataManager(this.a, LIZ(), this);
        this.d = newToolbarOriginalDataManager;
        PropertyOwner propertyOwner = newToolbarOriginalDataManager.LJIIJ;
        if (propertyOwner != null && (disposableSubscribe = propertyOwner.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 208), 139), new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(100), 139))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.e);
        }
        C1623170sES.LIZ.clear();
        ILiveToolbarData toolbarData = room.getToolbarData();
        if (toolbarData == null || (rules = toolbarData.getRules()) == null || (general = rules.getGeneral()) == null || general.getComponentSequence() == null) {
            c1623080sEJ.LJII(c1623080sEJ.LIZIZ(), c1623080sEJ.LJ(), "componentSequence RuleDataNull");
        }
        ILiveToolbarData toolbarData2 = room.getToolbarData();
        if (toolbarData2 == null || toolbarData2.getMaxCountLandscape() <= 0) {
            c1623080sEJ.LJII(c1623080sEJ.LIZIZ(), c1623080sEJ.LJ(), "maxCountLandscape SizeIsZero");
        }
        ILiveToolbarData toolbarData3 = room.getToolbarData();
        if (toolbarData3 == null || (maxCount = toolbarData3.getMaxCount()) == null || maxCount.intValue() <= 0) {
            c1623080sEJ.LJII(c1623080sEJ.LIZIZ(), c1623080sEJ.LJ(), "maxCount SizeIsZeroP");
        }
        ((IToolbarPlatformService) ServiceManager.LJIIJ(IToolbarPlatformService.class)).doubleCheckToolbarData(room, this.a, new ALambdaS348S0300000_32(this, interfaceC1577450r2i, room, 0));
    }
}
