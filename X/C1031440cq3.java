package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cq3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031440cq3 extends AbstractC1506330pC0 {
    public final String a;
    public String b;
    public JSONObject c;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1031440cq3(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "setMegaObject";
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    @Override // X.AbstractC1506330pC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r6, X.InterfaceC537170KvI r7) throws org.json.JSONException {
        /*
            r5 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "iReturn"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "id"
            java.lang.String r0 = r6.optString(r0)
            r5.b = r0
            java.lang.String r0 = "object"
            org.json.JSONObject r0 = r6.optJSONObject(r0)
            r5.c = r0
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            java.lang.String r3 = r5.b
            java.lang.String r2 = "code"
            if (r3 == 0) goto L35
            org.json.JSONObject r1 = r5.c
            if (r1 == 0) goto L3d
            java.util.HashMap<java.lang.String, org.json.JSONObject> r0 = X.C337610D5g.LIZ
            r0.put(r3, r1)
        L2e:
            r0 = 0
            org.json.JSONObject r0 = r4.put(r2, r0)
            if (r0 != 0) goto L39
        L35:
            r0 = 1
            r4.put(r2, r0)
        L39:
            r7.onRawSuccess(r4)
            return
        L3d:
            java.util.HashMap<java.lang.String, org.json.JSONObject> r0 = X.C337610D5g.LIZ
            r0.remove(r3)
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1031440cq3.handle(org.json.JSONObject, X.0KvI):void");
    }
}
