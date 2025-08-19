package X;

import Y.AActionS415S0200000_32;
import android.content.Context;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.AbsPSHighlightComp;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.IPSHighlightCompLifecycle$State;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.TriggerKey;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.trigger.TopicWithoutClickThenDismissTrigger;
import com.bytedance.android.livesdk.interactivity.publicscreen.highlight.PSHighLightContainer;
import com.bytedance.android.livesdk.interactivity.publicscreen.highlight.data.PSHighlightCommonCompLauncher;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposables;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0rUM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1594590rUM extends C1627510sLS implements InterfaceC1594190rTi {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final Context b;
    public final DataCenter c;
    public final MiddlewareRoomContext d;
    public final C951570alE e = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 293));
    public final Lazy g;
    public final Lazy h;

    @Override // X.InterfaceC1594190rTi
    public final DataCenter getDataCenter() {
        return this.c;
    }

    @Override // X.InterfaceC1594190rTi
    public final MiddlewareRoomContext getRoomContext() {
        return this.d;
    }

    @Override // X.InterfaceC1594190rTi
    public final C1594600rUN Wo0() {
        return al1();
    }

    public final InterfaceC1162704Zy<InterfaceC1594630rUQ> Zk1() {
        return (InterfaceC1162704Zy) this.e.LIZ(this, i[0]);
    }

    public final C1594600rUN al1() {
        return (C1594600rUN) this.f.getValue();
    }

    @Override // X.InterfaceC1594190rTi
    public final InterfaceC1594630rUQ getContainer() {
        return Zk1().getValue();
    }

    @Override // X.InterfaceC1594190rTi
    public final C1594170rTg nc0() {
        return (C1594170rTg) this.g.getValue();
    }

    @Override // X.InterfaceC1594190rTi
    public final C1594670rUU zl0() {
        return (C1594670rUU) this.h.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1594590rUM.class, "container", "getContainer()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        i = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC1594190rTi
    public final void release() {
        List<InterfaceC1594680rUV> list;
        C1594600rUN c1594600rUNAl1 = al1();
        ArrayList arrayList = (ArrayList) c1594600rUNAl1.LIZJ;
        if ((!arrayList.isEmpty()) && (list = CollectionsKt___CollectionsKt.toList(arrayList)) != null) {
            for (InterfaceC1594680rUV launcher : list) {
                Intrinsics.checkNotNullParameter(launcher, "launcher");
                if (((ArrayList) c1594600rUNAl1.LIZJ).remove(launcher)) {
                    launcher.onUnload();
                }
            }
        }
        ((ArrayList) ((C1594170rTg) this.g.getValue()).LIZ).clear();
        this.h.getValue().getClass();
        Zk1().setValue(null);
    }

    @Override // X.InterfaceC1594190rTi
    public final void dw0(PSHighLightContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
        Zk1().setValue(container);
    }

    @Override // X.InterfaceC1594190rTi
    public final void n81(AbsPSHighlightComp comp) {
        Intrinsics.checkNotNullParameter(comp, "comp");
        InterfaceC1594630rUQ value = Zk1().getValue();
        if (value != null) {
            value.LIZIZ(comp);
        }
        comp.LJIIIIZZ(IPSHighlightCompLifecycle$State.Destroyed);
    }

    @Override // X.InterfaceC1594190rTi
    public final void yz0(AbsPSHighlightComp comp) {
        Intrinsics.checkNotNullParameter(comp, "comp");
        IPSHighlightCompLifecycle$State iPSHighlightCompLifecycle$State = comp.LJ.c;
        IPSHighlightCompLifecycle$State iPSHighlightCompLifecycle$State2 = IPSHighlightCompLifecycle$State.Created;
        if (!iPSHighlightCompLifecycle$State.isAtLeast(iPSHighlightCompLifecycle$State2)) {
            comp.LJIIIIZZ(iPSHighlightCompLifecycle$State2);
        }
        comp.LJIIIIZZ(IPSHighlightCompLifecycle$State.Started);
        InterfaceC1594630rUQ value = Zk1().getValue();
        if (value != null) {
            value.LIZJ(comp);
        }
    }

    public C1594590rUM(Context context, MiddlewareRoomContext middlewareRoomContext, DataCenter dataCenter) {
        this.b = context;
        this.c = dataCenter;
        this.d = middlewareRoomContext;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(340));
        this.g = lazy;
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(341));
        C1594600rUN c1594600rUNAl1 = al1();
        c1594600rUNAl1.getClass();
        PSHighlightCommonCompLauncher pSHighlightCommonCompLauncher = new PSHighlightCommonCompLauncher();
        if (!((ArrayList) c1594600rUNAl1.LIZJ).contains(pSHighlightCommonCompLauncher)) {
            ((ArrayList) c1594600rUNAl1.LIZJ).add(pSHighlightCommonCompLauncher);
            pSHighlightCommonCompLauncher.LJFF(c1594600rUNAl1.LIZ, c1594600rUNAl1.LIZIZ);
        }
        Intrinsics.checkNotNullExpressionValue(Disposables.LIZ(new AActionS415S0200000_32(c1594600rUNAl1, pSHighlightCommonCompLauncher, 19)), "fromAction(...)");
        C1594170rTg c1594170rTg = (C1594170rTg) lazy.getValue();
        c1594170rTg.getClass();
        InterfaceC1594160rTf interfaceC1594160rTf = new InterfaceC1594160rTf() { // from class: X.0rUP
            @Override // X.InterfaceC1594160rTf
            public final TopicWithoutClickThenDismissTrigger LIZ(DataCenter dataCenter2, C2489709iW trigger) {
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                C079C.LIZ(dataCenter2, false);
                Long l = trigger.b;
                long id = TriggerKey.TopicWithoutClickThenDismiss.getId();
                if (l != null && l.longValue() == id) {
                    return new TopicWithoutClickThenDismissTrigger();
                }
                return null;
            }
        };
        if (!((ArrayList) c1594170rTg.LIZ).contains(interfaceC1594160rTf)) {
            ((ArrayList) c1594170rTg.LIZ).add(interfaceC1594160rTf);
        }
    }
}
