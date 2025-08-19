package com.bytedance.android.livesdk.arch.strategy;

import X.AbstractC1622330sD6;
import X.AbstractC1622940sE5;
import X.C079C;
import X.C1621880sCN;
import X.C1622230sCw;
import X.C1622240sCx;
import X.C1622800sDr;
import X.C1622980sE9;
import X.C18537077s;
import X.C18568078x;
import X.C1861807Av;
import X.C1861907Aw;
import X.C1931207ad;
import X.InterfaceC1621890sCO;
import X.InterfaceC1622790sDq;
import X.InterfaceC1623330sEi;
import android.util.SparseArray;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushClient;
import io.reactivex.Emitter;
import io.reactivex.ObservableEmitter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class TbDoubleCheckManager implements InterfaceC1623330sEi {
    public final List<Integer> LIZIZ;
    public final List<Integer> LIZJ;
    public final SparseArray<ToolbarComponentCheckInterface> LIZLLL;
    public final Map<AbstractC1622330sD6, ObservableEmitter<AbstractC1622940sE5>> LJ;

    @Override // X.InterfaceC1623330sEi
    public final void clear() {
        InterfaceC1621890sCO interfaceC1621890sCOLIZ;
        if (InterfaceC1621890sCO.LIZ != null && (interfaceC1621890sCOLIZ = C1621880sCN.LIZ()) != null) {
            SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
            simpleAlogArgsBuilder.LIZJ("TbDoubleCheckManager clear");
            interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
            interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(new C1622230sCw("TbDoubleCheckManager clear")));
        }
        this.LIZLLL.clear();
    }

    @Override // X.InterfaceC1623330sEi
    public final void LIZLLL() {
        InterfaceC1621890sCO interfaceC1621890sCOLIZ;
        if (InterfaceC1621890sCO.LIZ != null && (interfaceC1621890sCOLIZ = C1621880sCN.LIZ()) != null) {
            SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
            simpleAlogArgsBuilder.LIZJ("TbDoubleCheckManager clearCheckList");
            interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
            interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(new C1622230sCw("TbDoubleCheckManager clearCheckList")));
        }
        this.LIZLLL.clear();
        for (Map.Entry entry : ((HashMap) this.LJ).entrySet()) {
            if (!((ObservableEmitter) entry.getValue()).isDisposed()) {
                ((Emitter) entry.getValue()).onError(new Throwable("clear check list"));
            }
        }
        ((HashMap) this.LJ).clear();
    }

    public final boolean LJI(AbstractC1622330sD6 abstractC1622330sD6) {
        List<Integer> list;
        boolean zLIZ = C079C.LIZ(abstractC1622330sD6.LIZ.getDataCenter(), false);
        ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = abstractC1622330sD6.LIZLLL();
        if (toolbarMatchInterfaceLIZLLL != null) {
            int componentId = toolbarMatchInterfaceLIZLLL.getComponentId();
            ToolbarComponentCheckInterface toolbarComponentCheckInterface = this.LIZLLL.get(componentId);
            if (zLIZ) {
                list = this.LIZJ;
            } else {
                list = this.LIZIZ;
            }
            boolean zContains = list.contains(Integer.valueOf(componentId));
            if (toolbarComponentCheckInterface != null || zContains) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1623330sEi
    public final boolean LIZIZ(int i) {
        Integer numValueOf;
        HashMap map = (HashMap) this.LJ;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = ((AbstractC1622330sD6) ((Map.Entry) it.next()).getKey()).LIZLLL();
            if (toolbarMatchInterfaceLIZLLL != null) {
                numValueOf = Integer.valueOf(toolbarMatchInterfaceLIZLLL.getComponentId());
            } else {
                numValueOf = null;
            }
            arrayList.add(numValueOf);
        }
        return arrayList.contains(Integer.valueOf(i));
    }

    public final List<InterfaceC1622790sDq> LJ(AbstractC1622330sD6 tbComp) {
        Intrinsics.checkNotNullParameter(tbComp, "tbComp");
        ArrayList arrayList = new ArrayList();
        C1622800sDr c1622800sDr = new C1622800sDr(tbComp, this);
        if (((Boolean) new ALambdaS557S0200000_32(tbComp, this, 8).invoke()).booleanValue()) {
            arrayList.add(c1622800sDr);
        }
        C1622800sDr c1622800sDr2 = new C1622800sDr(tbComp, this);
        if (((Boolean) new ALambdaS557S0200000_32(tbComp, this, 9).invoke()).booleanValue()) {
            arrayList.add(c1622800sDr2);
        }
        return arrayList;
    }

    public final Map<AbstractC1622330sD6, ObservableEmitter<AbstractC1622940sE5>> LJFF(int i) {
        Map<AbstractC1622330sD6, ObservableEmitter<AbstractC1622940sE5>> map = this.LJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = ((AbstractC1622330sD6) entry.getKey()).LIZLLL();
            if (toolbarMatchInterfaceLIZLLL != null && toolbarMatchInterfaceLIZLLL.getComponentId() == i) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            ((HashMap) this.LJ).remove(it.next());
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC1623330sEi
    public final void LIZJ(NewToolbarButtonConstants toolbarButton) {
        InterfaceC1621890sCO interfaceC1621890sCOLIZ;
        InterfaceC1621890sCO interfaceC1621890sCOLIZ2;
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        if (InterfaceC1621890sCO.LIZ != null && (interfaceC1621890sCOLIZ2 = C1621880sCN.LIZ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unregister comp filter ");
            sb.append(toolbarButton.getId());
            sb.append('-');
            sb.append(toolbarButton.LIZJ);
            String strRelease = StringBuilderCache.release(sb);
            SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
            simpleAlogArgsBuilder.LIZJ(strRelease);
            interfaceC1621890sCOLIZ2.LIZ(simpleAlogArgsBuilder.LIZIZ());
            interfaceC1621890sCOLIZ2.LIZJ(new C1622240sCx(new C1622230sCw(strRelease)));
        }
        for (Map.Entry entry : ((LinkedHashMap) LJFF(toolbarButton.getId())).entrySet()) {
            if (InterfaceC1621890sCO.LIZ != null && (interfaceC1621890sCOLIZ = C1621880sCN.LIZ()) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("notify fail by unregister comp filter ");
                sb2.append(toolbarButton.getId());
                sb2.append('-');
                sb2.append(toolbarButton.LIZJ);
                String strRelease2 = StringBuilderCache.release(sb2);
                SimpleAlogArgsBuilder simpleAlogArgsBuilder2 = new SimpleAlogArgsBuilder();
                simpleAlogArgsBuilder2.LIZJ(strRelease2);
                interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder2.LIZIZ());
                interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(new C1622230sCw(strRelease2)));
            }
            ((Emitter) entry.getValue()).onError(new Throwable(MiPushClient.COMMAND_UNREGISTER));
        }
        this.LIZLLL.remove(toolbarButton.getId());
    }

    public TbDoubleCheckManager(MiddlewareRoomContext roomContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(NewToolbarButtonConstants.CommerceCart.INSTANCE, C18568078x.LJ, C1931207ad.LJ, C1861807Av.LJ, C1861907Aw.LJ, NewToolbarButtonConstants.LifeGroupon.LJ, C18537077s.LJ, NewToolbarButtonConstants.GamePromote.LJ, NewToolbarButtonConstants.MiniApp.LJ);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listMutableListOf, 10));
        Iterator it = listMutableListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((NewToolbarButtonConstants) it.next()).getId()));
        }
        this.LIZIZ = arrayList;
        List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(C18537077s.LJ, NewToolbarButtonConstants.GamePromote.LJ, NewToolbarButtonConstants.MiniApp.LJ);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listMutableListOf2, 10));
        Iterator it2 = listMutableListOf2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf(((NewToolbarButtonConstants) it2.next()).getId()));
        }
        this.LIZJ = arrayList2;
        this.LIZLLL = new SparseArray<>();
        this.LJ = new HashMap();
    }

    @Override // X.InterfaceC1623330sEi
    public final void LIZ(NewToolbarButtonConstants toolbarButton, ToolbarComponentCheckInterface service) {
        InterfaceC1621890sCO interfaceC1621890sCOLIZ;
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        Intrinsics.checkNotNullParameter(service, "service");
        if (InterfaceC1621890sCO.LIZ != null && (interfaceC1621890sCOLIZ = C1621880sCN.LIZ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register comp filter ");
            sb.append(toolbarButton.getId());
            sb.append('-');
            sb.append(toolbarButton.LIZJ);
            String strRelease = StringBuilderCache.release(sb);
            SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
            simpleAlogArgsBuilder.LIZJ(strRelease);
            interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
            interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(new C1622230sCw(strRelease)));
        }
        this.LIZLLL.put(toolbarButton.getId(), service);
        for (Map.Entry entry : ((LinkedHashMap) LJFF(toolbarButton.getId())).entrySet()) {
            ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = ((AbstractC1622330sD6) entry.getKey()).LIZLLL();
            if (toolbarMatchInterfaceLIZLLL != null) {
                ObservableEmitter observableEmitter = (ObservableEmitter) entry.getValue();
                if (!service.LIZ(toolbarMatchInterfaceLIZLLL, new ALambdaS557S0200000_32(observableEmitter, (ObservableEmitter<AbstractC1622940sE5>) toolbarMatchInterfaceLIZLLL, (ToolbarMatchInterface) 10), new ALambdaS505S0200000_32(observableEmitter, (ObservableEmitter<AbstractC1622940sE5>) toolbarMatchInterfaceLIZLLL, (ToolbarMatchInterface) 37))) {
                    observableEmitter.onNext(C1622980sE9.LIZIZ);
                    observableEmitter.onComplete();
                }
            }
        }
    }
}
