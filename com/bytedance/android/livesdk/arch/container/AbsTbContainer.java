package com.bytedance.android.livesdk.arch.container;

import X.AbstractC1622330sD6;
import X.C1622070sCg;
import X.C1622180sCr;
import X.C1817706xQ;
import X.InterfaceC1621920sCR;
import X.InterfaceC1621950sCU;
import X.InterfaceC1622060sCf;
import X.InterfaceC1622170sCq;
import X.InterfaceC1622720sDj;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.arch.lifecycle.ITbLifecycle;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* loaded from: classes27.dex */
public abstract class AbsTbContainer implements InterfaceC1621950sCU<AbstractC1622330sD6> {
    public final InterfaceC1621920sCR LIZ;
    public final ViewGroup LIZIZ;
    public DataCenter LIZJ;
    public MiddlewareRoomContext LIZLLL;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 60));
    public final Map<AbstractC1622330sD6, C1622180sCr> LJFF = new ConcurrentHashMap();

    public abstract InterfaceC1622170sCq LJI();

    @Override // X.InterfaceC1621950sCU
    public final void onUnload() {
        InterfaceC1622720sDj<AbstractC1622330sD6> interfaceC1622720sDjLX0;
        ((InterfaceC1622170sCq) this.LJ.getValue()).onDestroy();
        ((ConcurrentHashMap) this.LJFF).clear();
        C1817706xQ c1817706xQ = InterfaceC1622060sCf.LLJIJIL;
        MiddlewareRoomContext middlewareRoomContext = this.LIZLLL;
        DataCenter dataCenter = this.LIZJ;
        c1817706xQ.getClass();
        InterfaceC1622060sCf interfaceC1622060sCfLIZ = C1817706xQ.LIZ(middlewareRoomContext, dataCenter);
        if (interfaceC1622060sCfLIZ != null && (interfaceC1622720sDjLX0 = interfaceC1622060sCfLIZ.LX0(getType())) != null) {
            List listPlus = CollectionsKt___CollectionsKt.plus((Collection) interfaceC1622720sDjLX0.LLILLL(), interfaceC1622720sDjLX0.LJIIIIZZ());
            interfaceC1622720sDjLX0.LIZLLL();
            Iterator it = listPlus.iterator();
            while (it.hasNext()) {
                ((AbstractC1622330sD6) it.next()).LIZIZ();
            }
        }
    }

    @Override // X.InterfaceC1621950sCU
    public final /* bridge */ /* synthetic */ void LIZ(C1622070sCg c1622070sCg) {
        LJII(false, c1622070sCg);
    }

    @Override // X.InterfaceC1621950sCU
    public final void LJ(C1622070sCg comp) {
        Intrinsics.checkNotNullParameter(comp, "comp");
        LJII(false, comp);
        ((ConcurrentHashMap) this.LJFF).remove(comp);
    }

    @Override // X.InterfaceC1621950sCU
    public final View LIZLLL(AbstractC1622330sD6 comp) {
        Intrinsics.checkNotNullParameter(comp, "comp");
        if (((ConcurrentHashMap) this.LJFF).get(comp) == null) {
            ((InterfaceC1622170sCq) this.LJ.getValue()).LIZIZ(comp, this.LIZIZ);
            C1622180sCr c1622180sCr = (C1622180sCr) ((ConcurrentHashMap) this.LJFF).get(comp);
            if (c1622180sCr != null) {
                return c1622180sCr.LIZ;
            }
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC1621950sCU
    public final void LJFF(AbstractC1622330sD6 comp) {
        View view;
        Intrinsics.checkNotNullParameter(comp, "comp");
        C1622180sCr c1622180sCr = (C1622180sCr) ((ConcurrentHashMap) this.LJFF).get(comp);
        if (c1622180sCr != null) {
            view = c1622180sCr.LIZ;
        } else {
            view = null;
        }
        if (view != null) {
            LJII(true, comp);
        } else {
            ((InterfaceC1622170sCq) this.LJ.getValue()).LIZIZ(comp, this.LIZIZ);
            LJII(true, comp);
        }
    }

    @Override // X.InterfaceC1621950sCU
    public final int LIZIZ(int i) {
        C1622180sCr c1622180sCr;
        int i2;
        Object next;
        ViewGroup viewGroup;
        Sequence<View> sequenceLJII;
        Iterator it = ((ConcurrentHashMap) this.LJFF).entrySet().iterator();
        while (true) {
            c1622180sCr = null;
            i2 = 0;
            if (it.hasNext()) {
                next = it.next();
                ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = ((AbstractC1622330sD6) ((Map.Entry) next).getKey()).LIZLLL();
                if (toolbarMatchInterfaceLIZLLL != null && toolbarMatchInterfaceLIZLLL.getComponentId() == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            c1622180sCr = (C1622180sCr) entry.getValue();
        }
        if (c1622180sCr != null && (viewGroup = this.LIZIZ) != null && (sequenceLJII = UtilityKotlinExtentionsKt.LJII(viewGroup)) != null) {
            for (View view : sequenceLJII) {
                if (Intrinsics.areEqual(c1622180sCr.LIZ, view)) {
                    return i2;
                }
                if (view.getVisibility() == 0) {
                    i2++;
                }
            }
        }
        return -1;
    }

    public AbsTbContainer(InterfaceC1621920sCR interfaceC1621920sCR, ViewGroup viewGroup) {
        this.LIZ = interfaceC1621920sCR;
        this.LIZIZ = viewGroup;
    }

    @Override // X.InterfaceC1621950sCU
    public final void LIZJ(RoomContext roomContext, DataCenter dataCenter) {
        this.LIZJ = dataCenter;
        this.LIZLLL = roomContext;
        InterfaceC1622060sCf.LLJIJIL.getClass();
        InterfaceC1622060sCf interfaceC1622060sCfLIZ = C1817706xQ.LIZ(roomContext, dataCenter);
        if (interfaceC1622060sCfLIZ != null) {
            interfaceC1622060sCfLIZ.fe0(getType(), this);
        }
    }

    public final void LJII(boolean z, AbstractC1622330sD6 comp) {
        View view;
        boolean z2;
        InterfaceC1621920sCR interfaceC1621920sCR;
        int componentId;
        Intrinsics.checkNotNullParameter(comp, "comp");
        C1622180sCr c1622180sCr = (C1622180sCr) ((ConcurrentHashMap) this.LJFF).get(comp);
        if (c1622180sCr != null && (view = c1622180sCr.LIZ) != null) {
            if (view.getVisibility() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                UtilityKotlinExtentionsKt.LJIL(view);
            } else {
                UtilityKotlinExtentionsKt.LJIJI(view);
            }
            if (z2 != z && (interfaceC1621920sCR = this.LIZ) != null) {
                ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = comp.LIZLLL();
                if (toolbarMatchInterfaceLIZLLL != null) {
                    componentId = toolbarMatchInterfaceLIZLLL.getComponentId();
                } else {
                    componentId = -1;
                }
                interfaceC1621920sCR.onChildViewChanged(z, componentId, view);
            }
        }
        if (z) {
            if (!comp.LJI()) {
                comp.LIZ(ITbLifecycle.State.Showed);
            }
        } else {
            if (!comp.LJI()) {
                return;
            }
            comp.LIZ(ITbLifecycle.State.Hidden);
        }
    }
}
