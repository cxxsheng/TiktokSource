package X;

import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03lC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public abstract class AbstractC977503lC<T> implements InterfaceC983603mB<T> {
    public final List<C0O4J<T>> a = new ArrayList();

    @Override // X.InterfaceC983603mB
    public final List<C0O4J<T>> getComponents() {
        return this.a;
    }

    public final void LIZ(C0O4J<T> component) {
        Intrinsics.checkNotNullParameter(component, "component");
        if (this instanceof BaseComponentGroup) {
            ((BaseComponentGroup) this).LIZLLL().getClass();
        }
        ((ArrayList) this.a).add(component);
        component.setParent(this);
    }

    @Override // X.InterfaceC977603lD
    public void init(Object holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            C0O4J c0o4j = (C0O4J) it.next();
            if (c0o4j instanceof InterfaceC977603lD) {
                ((InterfaceC977603lD) c0o4j).init(holder);
            }
        }
    }
}
