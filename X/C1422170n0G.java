package X;

import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.method.abs.SendSocketDataResultModel;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n0G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422170n0G extends AbstractC1411270mig<C1422180n0H, SendSocketDataResultModel> {
    public final IHybridComponent a;

    public C1422170n0G(IHybridComponent iHybridComponent) {
        this.a = iHybridComponent;
    }

    public C1422170n0G(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        IHybridComponent iHybridComponent = (IHybridComponent) contextProviderFactory.provideInstance(IHybridComponent.class);
        if (iHybridComponent != null) {
            this.a = iHybridComponent;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c7  */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(java.lang.Object r11, com.bytedance.ies.web.jsbridge2.CallContext r12) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1422170n0G.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }
}
