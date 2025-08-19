package com.bytedance.android.livesdk.arch.context;

import X.AbstractC1622330sD6;
import X.C1621960sCV;
import X.C1621980sCX;
import X.C1817706xQ;
import X.C1888507Lc;
import X.C1941007cD;
import X.InterfaceC1616940s4P;
import X.InterfaceC1618680s7D;
import X.InterfaceC1621950sCU;
import X.InterfaceC1622060sCf;
import X.InterfaceC1622720sDj;
import X.InterfaceC1623330sEi;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CompactToolbarLoaderProxy implements InterfaceC1618680s7D {
    public final MiddlewareRoomContext a;
    public final DataCenter b;
    public final Function0<InterfaceC1616940s4P> c;
    public final Lazy d;

    public final InterfaceC1622060sCf LIZ() {
        C1817706xQ c1817706xQ = InterfaceC1622060sCf.LLJIJIL;
        MiddlewareRoomContext middlewareRoomContext = this.a;
        DataCenter dataCenter = this.b;
        c1817706xQ.getClass();
        return C1817706xQ.LIZ(middlewareRoomContext, dataCenter);
    }

    @Override // X.InterfaceC1618680s7D
    public final InterfaceC1623330sEi z6() {
        return (InterfaceC1623330sEi) this.d.getValue();
    }

    @Override // X.InterfaceC1618680s7D
    public final int E7() {
        InterfaceC1621950sCU<AbstractC1622330sD6> interfaceC1621950sCUL40;
        InterfaceC1622060sCf interfaceC1622060sCfLIZ = LIZ();
        if (interfaceC1622060sCfLIZ != null && (interfaceC1621950sCUL40 = interfaceC1622060sCfLIZ.l40(C1621960sCV.LIZJ)) != null) {
            return interfaceC1621950sCUL40.LIZIZ(3);
        }
        return -1;
    }

    @Override // X.InterfaceC1618680s7D
    public final List<Integer> F50() {
        InterfaceC1622720sDj<AbstractC1622330sD6> interfaceC1622720sDjLX0;
        Iterable iterableLLILLL;
        Integer numValueOf;
        InterfaceC1622060sCf interfaceC1622060sCfLIZ = LIZ();
        if (interfaceC1622060sCfLIZ != null && (interfaceC1622720sDjLX0 = interfaceC1622060sCfLIZ.LX0(C1621960sCV.LIZJ)) != null && (iterableLLILLL = interfaceC1622720sDjLX0.LLILLL()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = iterableLLILLL.iterator();
            while (it.hasNext()) {
                ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = ((AbstractC1622330sD6) it.next()).LIZLLL();
                if (toolbarMatchInterfaceLIZLLL != null && (numValueOf = Integer.valueOf(toolbarMatchInterfaceLIZLLL.getComponentId())) != null) {
                    arrayList.add(numValueOf);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC1618680s7D
    public final void H1(int i) {
        InterfaceC1616940s4P interfaceC1616940s4PInvoke = this.c.invoke();
        if (interfaceC1616940s4PInvoke != null) {
            interfaceC1616940s4PInvoke.H1(i);
        }
    }

    @Override // X.InterfaceC1618680s7D
    public final boolean oe(int i) {
        InterfaceC1622720sDj<AbstractC1622330sD6> interfaceC1622720sDjLX0;
        Collection collectionLLILLL;
        InterfaceC1622060sCf interfaceC1622060sCfLIZ = LIZ();
        if (interfaceC1622060sCfLIZ == null || (interfaceC1622720sDjLX0 = interfaceC1622060sCfLIZ.LX0(C1621960sCV.LIZJ)) == null || (collectionLLILLL = interfaceC1622720sDjLX0.LLILLL()) == null || collectionLLILLL.isEmpty()) {
            return false;
        }
        Iterator it = collectionLLILLL.iterator();
        while (it.hasNext()) {
            ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = ((AbstractC1622330sD6) it.next()).LIZLLL();
            if (toolbarMatchInterfaceLIZLLL != null && toolbarMatchInterfaceLIZLLL.getComponentId() == i) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1618680s7D
    public final C1888507Lc Ga(int i) {
        Object next;
        List<C1888507Lc> value = this.a.ql1().getValue();
        if (value == null) {
            value = CollectionsKt__CollectionsKt.emptyList();
        }
        List<C1888507Lc> value2 = this.a.ul1().getValue();
        if (value2 == null) {
            value2 = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator it = CollectionsKt___CollectionsKt.plus((Collection) value, (Iterable) value2).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1888507Lc) next).LIZ == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C1888507Lc) next;
    }

    @Override // X.InterfaceC1618680s7D
    public final List<ToolbarButton> ki(Boolean bool) {
        Iterable iterableEmptyList;
        Collection collectionEmptyList;
        ToolbarButton toolbarButtonLIZ;
        InterfaceC1622720sDj<AbstractC1622330sD6> interfaceC1622720sDjLX0;
        InterfaceC1622720sDj<AbstractC1622330sD6> interfaceC1622720sDjLX02;
        InterfaceC1622060sCf interfaceC1622060sCfLIZ = LIZ();
        if (interfaceC1622060sCfLIZ == null || (interfaceC1622720sDjLX02 = interfaceC1622060sCfLIZ.LX0(C1621960sCV.LIZJ)) == null || (iterableEmptyList = interfaceC1622720sDjLX02.LJIIIIZZ()) == null) {
            iterableEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        InterfaceC1622060sCf interfaceC1622060sCfLIZ2 = LIZ();
        if (interfaceC1622060sCfLIZ2 == null || (interfaceC1622720sDjLX0 = interfaceC1622060sCfLIZ2.LX0(C1621980sCX.LIZJ)) == null || (collectionEmptyList = interfaceC1622720sDjLX0.LLILLL()) == null) {
            collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List listPlus = CollectionsKt___CollectionsKt.plus(collectionEmptyList, iterableEmptyList);
        ArrayList arrayList = new ArrayList();
        Iterator it = listPlus.iterator();
        while (it.hasNext()) {
            ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = ((AbstractC1622330sD6) it.next()).LIZLLL();
            if (toolbarMatchInterfaceLIZLLL != null && (toolbarButtonLIZ = C1941007cD.LIZ(toolbarMatchInterfaceLIZLLL.getComponentId(), Intrinsics.areEqual(bool, Boolean.TRUE), true)) != null) {
                arrayList.add(toolbarButtonLIZ);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC1618680s7D
    public final int v1(int i) {
        InterfaceC1622720sDj<AbstractC1622330sD6> interfaceC1622720sDjLX0;
        Iterable iterableLLILLL;
        Object next;
        ToolbarMatchInterface toolbarMatchInterfaceLIZLLL;
        InterfaceC1622060sCf interfaceC1622060sCfLIZ = LIZ();
        if (interfaceC1622060sCfLIZ != null && (interfaceC1622720sDjLX0 = interfaceC1622060sCfLIZ.LX0(C1621960sCV.LIZJ)) != null && (iterableLLILLL = interfaceC1622720sDjLX0.LLILLL()) != null) {
            Iterator it = iterableLLILLL.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    ToolbarMatchInterface toolbarMatchInterfaceLIZLLL2 = ((AbstractC1622330sD6) next).LIZLLL();
                    if (toolbarMatchInterfaceLIZLLL2 != null && toolbarMatchInterfaceLIZLLL2.getComponentGroupId() == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AbstractC1622330sD6 abstractC1622330sD6 = (AbstractC1622330sD6) next;
            if (abstractC1622330sD6 != null && (toolbarMatchInterfaceLIZLLL = abstractC1622330sD6.LIZLLL()) != null) {
                return toolbarMatchInterfaceLIZLLL.getComponentId();
            }
            return -1;
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CompactToolbarLoaderProxy(MiddlewareRoomContext roomContext, DataCenter dataCenter, Function0<? extends InterfaceC1616940s4P> dataPsProvider) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(dataPsProvider, "dataPsProvider");
        this.a = roomContext;
        this.b = dataCenter;
        this.c = dataPsProvider;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 62));
    }
}
