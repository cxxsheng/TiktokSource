package X;

import Y.AObjectS345S0200000_43;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.revenue.platform.api.core.rx.Disposables;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17mw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21174717mw implements C07VH, InterfaceC21154317je {
    public final LinkedHashSet<InterfaceC21157517kA> a = new LinkedHashSet<>();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21154317je
    public final InterfaceC21157517kA LJJIIZ() {
        InterfaceC21157517kA interfaceC21157517kA;
        synchronized (this.a) {
            interfaceC21157517kA = (InterfaceC21157517kA) CollectionsKt___CollectionsKt.lastOrNull(this.a);
        }
        return interfaceC21157517kA;
    }

    @Override // X.InterfaceC21154317je
    public final void LJJLIIIJLJLI(InterfaceC21157517kA context) {
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (this.a) {
            if (this.a.add(context)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("attach recharge panel context: ");
                sb.append(context);
                sb.append(" (");
                sb.append(C21184917oa.LIZ(context));
                sb.append(')');
                C21223317um.LIZ("Recharge/PanelContextManager", StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("recharge panel context already attached: ");
                sb2.append(context);
                sb2.append(" (");
                sb2.append(C21184917oa.LIZ(context));
                sb2.append(')');
                C21223317um.LJ("Recharge/PanelContextManager", StringBuilderCache.release(sb2), null);
            }
        }
        DisposableKt.bind(Disposables.INSTANCE.fromAction(new AObjectS345S0200000_43(this, context, 19)), context.Tg());
    }
}
