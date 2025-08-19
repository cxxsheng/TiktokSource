package X;

import Y.AObjectS322S0100000_31;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qhk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1564450qhk<T extends IHybridComponent> extends AbstractC1546330qEW implements InterfaceC1641950sik, InterfaceC1418980mv7 {
    public final T b;
    public C1564460qhl c;
    public final List<Function1<InterfaceC1641160shT, Unit>> d;

    @Override // X.InterfaceC1641950sik
    public final C17NE<?> m8() {
        return C1546280qER.LIZIZ(this.b);
    }

    @Override // X.InterfaceC1641950sik
    public final C17NE<?> qv() {
        C17NE<?> c17neM8 = m8();
        if (c17neM8 != null) {
            return c17neM8;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hybrid component must not be null in container: ");
        sb.append(this.b);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    @Override // X.InterfaceC1641950sik
    public final void A20(Function1<? super InterfaceC1641160shT, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C1564460qhl c1564460qhl = this.c;
        if (c1564460qhl != null) {
            action.invoke(c1564460qhl);
            return;
        }
        ((ArrayList) this.d).add(new AObjectS322S0100000_31(action, 1));
    }

    @Override // X.InterfaceC1418980mv7
    public final void onJSBridgeCreated(IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        C1564460qhl c1564460qhl = new C1564460qhl(manager);
        this.c = c1564460qhl;
        Iterator<Function1<InterfaceC1641160shT, Unit>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().invoke(c1564460qhl);
        }
        ((ArrayList) this.d).clear();
    }

    public AbstractC1564450qhk(T originalContainer, C17ZM model) {
        Intrinsics.checkNotNullParameter(originalContainer, "originalContainer");
        Intrinsics.checkNotNullParameter(model, "model");
        this.b = originalContainer;
        this.d = new ArrayList();
        originalContainer.setJSBridgeListener(this);
    }
}
