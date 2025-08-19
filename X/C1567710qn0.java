package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qn0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567710qn0 extends BaseBridgeMethod {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "unsubscribeDeviceShake";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1567710qn0(ContextProviderFactory providerFactory) {
        super(providerFactory);
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r6, com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod.IReturn r7) {
        /*
            r5 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "iReturn"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = r5.getContextProviderFactory()
            java.lang.Class<X.0qnG> r0 = X.C1567870qnG.class
            java.lang.Object r0 = r1.provideInstance(r0)
            X.0qnG r0 = (X.C1567870qnG) r0
            r4 = 0
            if (r0 == 0) goto L4f
            boolean r1 = r0.LIZ()
            r0 = 1
            if (r1 != r0) goto L4f
        L20:
            java.lang.String r3 = "success"
            if (r0 == 0) goto L57
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = r5.getContextProviderFactory()
            java.lang.Class<X.0qp9> r0 = X.C1569040qp9.class
            java.lang.Object r0 = r1.provideInstance(r0)
            X.0qp9 r0 = (X.C1569040qp9) r0
            if (r0 == 0) goto L51
            androidx.fragment.app.Fragment r1 = r0.LIZLLL()
            if (r1 == 0) goto L51
            java.util.Set<java.lang.String> r0 = X.C1567820qnB.g
            X.0qnB r0 = X.C1567730qn2.LIZ(r1)
            r2 = 0
            if (r0 == 0) goto L51
            X.0tYA<X.0qvl> r1 = r0.c
            X.0qvl r0 = new X.0qvl
            r0.<init>(r6, r2)
            r1.setValue(r0)
            r7.onSuccess(r3)
            return
        L4f:
            r0 = 0
            goto L20
        L51:
            java.lang.String r0 = "loki fragment is null"
            r7.onFailed(r4, r0)
            return
        L57:
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = r5.getContextProviderFactory()
            java.lang.Class<X.0qn5> r0 = X.InterfaceC1567760qn5.class
            java.lang.Object r0 = r1.provideInstance(r0)
            X.0qn5 r0 = (X.InterfaceC1567760qn5) r0
            if (r0 == 0) goto L68
            r0.close()
        L68:
            r7.onSuccess(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1567710qn0.handle(org.json.JSONObject, com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod$IReturn):void");
    }
}
