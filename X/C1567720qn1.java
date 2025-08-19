package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qn1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567720qn1 extends BaseBridgeMethod {
    public final String a;

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1567720qn1(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "splashLynxCardClick";
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r8, com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod.IReturn r9) {
        /*
            r7 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "iReturn"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = r7.getContextProviderFactory()
            java.lang.Class<X.0qnG> r0 = X.C1567870qnG.class
            java.lang.Object r0 = r1.provideInstance(r0)
            X.0qnG r0 = (X.C1567870qnG) r0
            r3 = 0
            if (r0 == 0) goto L6e
            boolean r1 = r0.LIZ()
            r0 = 1
            if (r1 != r0) goto L6e
        L20:
            java.lang.String r6 = "clickParams"
            java.lang.String r2 = "no receiver"
            r5 = 0
            if (r0 == 0) goto L74
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = r7.getContextProviderFactory()
            java.lang.Class<X.0qp9> r0 = X.C1569040qp9.class
            java.lang.Object r4 = r1.provideInstance(r0)
            X.0qp9 r4 = (X.C1569040qp9) r4
            if (r4 == 0) goto L70
            androidx.fragment.app.Fragment r1 = r4.LIZLLL()
            if (r1 == 0) goto L70
            java.util.Set<java.lang.String> r0 = X.C1567820qnB.g
            X.0qnB r0 = X.C1567730qn2.LIZ(r1)
            if (r0 == 0) goto L70
            X.0tYA<X.0qvl> r3 = r0.e
            X.0qvl r2 = new X.0qvl
            org.json.JSONObject r1 = r8.optJSONObject(r6)
            if (r1 != 0) goto L52
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
        L52:
            X.18zv r0 = r4.LJ()
            if (r0 == 0) goto L62
            com.bytedance.ies.android.loki_api.model.LokiComponentData r0 = r0.LJIIIZ()
            if (r0 == 0) goto L62
            java.lang.String r5 = r0.getComponentId()
        L62:
            r2.<init>(r1, r5)
            r3.setValue(r2)
            java.lang.String r0 = "success"
            r9.onSuccess(r0)
            return
        L6e:
            r0 = 0
            goto L20
        L70:
            r9.onFailed(r3, r2)
            return
        L74:
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = r7.getContextProviderFactory()
            java.lang.Class<X.0qn6> r0 = X.InterfaceC1567770qn6.class
            java.lang.Object r1 = r1.provideInstance(r0)
            X.0qn6 r1 = (X.InterfaceC1567770qn6) r1
            if (r1 == 0) goto L94
            org.json.JSONObject r0 = r8.optJSONObject(r6)
            if (r0 != 0) goto L8d
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
        L8d:
            r1.LIZ(r0)
            r9.onSuccess(r5)
            return
        L94:
            r9.onFailed(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1567720qn1.handle(org.json.JSONObject, com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod$IReturn):void");
    }
}
