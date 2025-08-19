package X;

import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0nD3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1430100nD3 extends BaseStatefulMethod<JSONObject, Object> {
    public final JSBridgeManager a;
    public final ContextProviderFactory b;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    public C1430100nD3(JSBridgeManager jSBridgeManager) {
        this.a = jSBridgeManager;
    }

    public C1430100nD3(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.b = contextProviderFactory;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(org.json.JSONObject r8, com.bytedance.ies.web.jsbridge2.CallContext r9) throws org.json.JSONException {
        /*
            r7 = this;
            org.json.JSONObject r8 = (org.json.JSONObject) r8
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "method"
            java.lang.String r5 = r8.optString(r0)
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            com.bytedance.android.annie.bridge.JSBridgeManager r0 = r7.a
            r3 = 1
            if (r0 == 0) goto L36
            java.util.concurrent.ConcurrentLinkedQueue<java.lang.String> r0 = r0.LJ
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r0)
            if (r0 == 0) goto L8e
            boolean r0 = r0.contains(r5)
            if (r0 != r3) goto L8e
        L2d:
            java.lang.String r0 = "isAvailable"
            r4.put(r0, r3)
            r7.finishWithResult(r4)
            return
        L36:
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r0 = r7.b
            if (r0 == 0) goto L8e
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r6 = r7.b
            if (r6 == 0) goto L8e
            com.bytedance.ies.bullet.service.base.impl.ServiceCenter$Companion r0 = com.bytedance.ies.bullet.service.base.impl.ServiceCenter.Companion
            com.bytedance.ies.bullet.service.base.api.IServiceCenter r2 = r0.instance()
            java.lang.String r1 = "default_bid"
            java.lang.Class<com.bytedance.ies.bullet.core.kit.service.IBridgeService> r0 = com.bytedance.ies.bullet.core.kit.service.IBridgeService.class
            com.bytedance.ies.bullet.service.base.api.IBulletService r0 = r2.get(r1, r0)
            com.bytedance.ies.bullet.core.kit.service.IBridgeService r0 = (com.bytedance.ies.bullet.core.kit.service.IBridgeService) r0
            if (r0 == 0) goto L8e
            java.util.List r2 = r0.createMethodFinder(r6)
            if (r2 == 0) goto L8e
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.bytedance.android.annie.xbridge.mix.StateMethodFinder r0 = new com.bytedance.android.annie.xbridge.mix.StateMethodFinder
            r0.<init>(r6)
            r1.add(r0)
            r1.addAll(r2)
            com.bytedance.sdk.xbridge.cn.protocol.XBridge3MethodFinder r0 = new com.bytedance.sdk.xbridge.cn.protocol.XBridge3MethodFinder
            r0.<init>()
            r1.add(r0)
            java.util.Iterator r2 = r1.iterator()
        L72:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L8e
            java.lang.Object r1 = r2.next()
            com.bytedance.sdk.xbridge.cn.protocol.MethodFinder r1 = (com.bytedance.sdk.xbridge.cn.protocol.MethodFinder) r1
            boolean r0 = r1 instanceof com.bytedance.android.annie.xbridge.mix.StateMethodFinder
            if (r0 == 0) goto L8b
            java.lang.String r0 = "webcast"
        L84:
            com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod r0 = r1.findMethod(r0, r5)
            if (r0 == 0) goto L72
            goto L2d
        L8b:
            java.lang.String r0 = ""
            goto L84
        L8e:
            r3 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1430100nD3.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }
}
