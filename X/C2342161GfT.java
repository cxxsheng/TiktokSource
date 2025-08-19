package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.locallife.live.msgcenter.MsgCenter;
import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GfT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342161GfT implements InterfaceC1721506hu, IWidgetType, InterfaceC2340601Gcx {
    public final String a;
    public final Context b;
    public final InterfaceC2344361Gj1 c;
    public final BehaviorSubject<IRoomState> d;
    public boolean e;
    public boolean f;
    public final C2342861Ggb g;
    public final C2243891ClM h;

    @Override // X.InterfaceC1447650nfM
    public final void onLoad() {
        this.e = true;
    }

    @Override // X.InterfaceC1447650nfM
    public final void onShow() {
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewDetached() {
        this.f = false;
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewWillDetach() {
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType
    public final IWidgetType.ExternalWidgetType LIZLLL() {
        return IWidgetType.ExternalWidgetType.LOCAL_LIFE_PROPERTY_COMPONENTS;
    }

    @Override // X.InterfaceC1447650nfM
    public final View getView() {
        C2342861Ggb c2342861Ggb = this.g;
        C953040anb c953040anb = c2342861Ggb.LIZIZ;
        if (c953040anb != null) {
            c953040anb.LIZIZ();
            View view = c953040anb.d;
            if (view != null) {
                return view;
            }
        }
        return new View(c2342861Ggb.LIZ.b);
    }

    @Override // X.InterfaceC1447650nfM
    public final void onUnload() {
        C2342861Ggb c2342861Ggb = this.g;
        c2342861Ggb.LIZIZ = null;
        c2342861Ggb.LJ = null;
        if (!(c2342861Ggb.LJII instanceof C2342891Gge)) {
            C2342161GfT c2342161GfT = c2342861Ggb.LIZ;
            c2342161GfT.c.requestDismiss(c2342161GfT);
        }
        c2342861Ggb.LJII = null;
        c2342861Ggb.LJIIIIZZ = null;
        c2342861Ggb.LJIIIZ = null;
        c2342861Ggb.LJIIJ = null;
        c2342861Ggb.LJIIJJI = null;
        this.e = false;
    }

    @Override // X.InterfaceC2340601Gcx
    public final void LIZJ(C2341321Ge7 c2341321Ge7) {
        this.g.LIZJ(c2341321Ge7, this.f);
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewAttached(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        this.f = true;
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewWillAttach(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        C2321321Fmx.LIZ(getView());
    }

    public C2342161GfT(Context context, InterfaceC2344361Gj1 handler, BehaviorSubject roomStateSubject, String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(roomStateSubject, "roomStateSubject");
        this.a = uniqueKey;
        this.b = context;
        this.c = handler;
        this.d = roomStateSubject;
        this.g = new C2342861Ggb(this);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("data_name", "CardHasShow");
        C2243891ClM c2243891ClM = new C2243891ClM("live_life_listen_data", linkedHashMap, new C0JY8() { // from class: X.1GfV
            @Override // X.C0JY8
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Boolean bool;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Object obj = null;
                if (map != null) {
                    obj = map.get("data");
                }
                if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null && bool.booleanValue()) {
                    C2342861Ggb c2342861Ggb = this.LIZ.g;
                    InterfaceC2342201GfX interfaceC2342201GfXLIZ = c2342861Ggb.LJII;
                    if (interfaceC2342201GfXLIZ == null) {
                        interfaceC2342201GfXLIZ = c2342861Ggb.LIZ();
                        c2342861Ggb.LJII = interfaceC2342201GfXLIZ;
                    }
                    interfaceC2342201GfXLIZ.LIZ();
                }
            }
        });
        this.h = c2243891ClM;
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJI(c2243891ClM);
    }
}
