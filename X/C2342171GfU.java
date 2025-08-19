package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.ss.android.ugc.aweme.live.msgcenter.MsgCenter;
import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GfU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342171GfU implements InterfaceC1721506hu, IWidgetType, InterfaceC2340621Gcz {
    public final String a;
    public final Context b;
    public final InterfaceC2344361Gj1 c;
    public final BehaviorSubject<IRoomState> d;
    public boolean e;
    public boolean f;
    public final C2342871Ggc g;
    public final C2243901ClN h;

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
        C2342871Ggc c2342871Ggc = this.g;
        C953070ane c953070ane = c2342871Ggc.LIZIZ;
        if (c953070ane != null) {
            c953070ane.LIZIZ();
            View view = c953070ane.d;
            if (view != null) {
                return view;
            }
        }
        return new View(c2342871Ggc.LIZ.b);
    }

    @Override // X.InterfaceC1447650nfM
    public final void onUnload() {
        C2342871Ggc c2342871Ggc = this.g;
        c2342871Ggc.LIZIZ = null;
        c2342871Ggc.LJ = null;
        if (!(c2342871Ggc.LJII instanceof C2342881Ggd)) {
            C2342171GfU c2342171GfU = c2342871Ggc.LIZ;
            c2342171GfU.c.requestDismiss(c2342171GfU);
        }
        c2342871Ggc.LJII = null;
        c2342871Ggc.LJIIIIZZ = null;
        c2342871Ggc.LJIIIZ = null;
        c2342871Ggc.LJIIJ = null;
        c2342871Ggc.LJIIJJI = null;
        this.e = false;
    }

    @Override // X.InterfaceC2340621Gcz
    public final void LIZJ(C2341331Ge8 c2341331Ge8) {
        this.g.LIZJ(c2341331Ge8, this.f);
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewAttached(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        this.f = true;
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewWillAttach(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        C1FZO.LIZ(getView());
    }

    public C2342171GfU(Context context, InterfaceC2344361Gj1 handler, BehaviorSubject roomStateSubject, String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(roomStateSubject, "roomStateSubject");
        this.a = uniqueKey;
        this.b = context;
        this.c = handler;
        this.d = roomStateSubject;
        this.g = new C2342871Ggc(this);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("data_name", "CardHasShow");
        C2243901ClN c2243901ClN = new C2243901ClN("live_life_listen_data", linkedHashMap, new C0JYB() { // from class: X.1GfW
            @Override // X.C0JYB
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Boolean bool;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Object obj = null;
                if (map != null) {
                    obj = map.get("data");
                }
                if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null && bool.booleanValue()) {
                    C2342871Ggc c2342871Ggc = this.LIZ.g;
                    InterfaceC2342211GfY interfaceC2342211GfYLIZ = c2342871Ggc.LJII;
                    if (interfaceC2342211GfYLIZ == null) {
                        interfaceC2342211GfYLIZ = c2342871Ggc.LIZ();
                        c2342871Ggc.LJII = interfaceC2342211GfYLIZ;
                    }
                    interfaceC2342211GfYLIZ.LIZ();
                }
            }
        });
        this.h = c2243901ClN;
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJI(c2243901ClN);
    }
}
