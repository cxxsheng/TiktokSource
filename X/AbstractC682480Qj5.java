package X;

import X.AbstractC682500Qj7;
import X.InterfaceC383470Ety;
import com.bytedance.als.ui.UIScene;
import com.bytedance.als.ui.UISlotComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qj5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC682480Qj5<T extends InterfaceC383470Ety, U extends AbstractC682500Qj7, SCENE extends UIScene<STATE, ACTION>, STATE, ACTION> extends UISlotComponent<T, SCENE, STATE, ACTION> {
    public final Function1<C682490Qj6<U>, Unit> a;
    public final List<U> b;
    public final C682490Qj6<U> c;

    public abstract void s0();

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public void onCreate() {
        this.a.invoke(this.c);
        ((ArrayList) this.b).clear();
        ((ArrayList) this.b).addAll(this.c.LIZ);
        Iterator<U> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onCreate();
        }
        super.onCreate();
        s0();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC682480Qj5(AbstractC2274651Dts parentScene, Function1<? super C682490Qj6<U>, Unit> init) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(init, "init");
        this.a = init;
        this.b = new ArrayList();
        this.c = new C682490Qj6<>();
    }
}
