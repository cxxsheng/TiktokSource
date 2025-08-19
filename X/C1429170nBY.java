package X;

import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nBY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429170nBY {
    public final Collection<BaseJSBridgeMethodFactory> LIZ;
    public final ConcurrentHashMap<BaseJSBridgeMethodFactory, Map<String, Object>> LIZIZ;
    public final ConcurrentHashMap<String, Object> LIZJ;
    public boolean LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C1429170nBY(Collection<? extends BaseJSBridgeMethodFactory> mFactoryCollection) {
        Intrinsics.checkNotNullParameter(mFactoryCollection, "mFactoryCollection");
        this.LIZ = mFactoryCollection;
        this.LIZIZ = new ConcurrentHashMap<>();
        this.LIZJ = new ConcurrentHashMap<>();
    }

    public final void LIZIZ(BaseJSBridgeMethodFactory baseJSBridgeMethodFactory, Map<String, ? extends Object> map) {
        if (IConditionCallKt.enableAnnieXLiveMethodFactoryMapFix()) {
            this.LIZJ.putAll(map);
            return;
        }
        if (!this.LIZIZ.containsKey(baseJSBridgeMethodFactory)) {
            this.LIZIZ.put(baseJSBridgeMethodFactory, new LinkedHashMap());
        }
        Map<String, Object> map2 = this.LIZIZ.get(baseJSBridgeMethodFactory);
        if (map2 == null) {
            return;
        }
        map2.putAll(map);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0080 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod LIZ(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.String r0 = "contextProviderFactory"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "methodName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Class<com.bytedance.android.annie.bridge.JSBridgeManager> r0 = com.bytedance.android.annie.bridge.JSBridgeManager.class
            java.lang.Object r3 = r6.provideInstance(r0)
            com.bytedance.android.annie.bridge.JSBridgeManager r3 = (com.bytedance.android.annie.bridge.JSBridgeManager) r3
            boolean r0 = r3 instanceof com.bytedance.android.annie.bridge.JSBridgeManager
            r4 = 0
            if (r0 == 0) goto L22
            com.bytedance.android.annie.xbridge.mix.DefaultMixMethodCache r0 = r3.LJIJJLI
            if (r0 == 0) goto L22
            com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod r0 = r0.LIZ(r6, r7)
            if (r0 == 0) goto L22
            return r0
        L22:
            boolean r0 = r5.LIZLLL
            if (r0 != 0) goto L6a
            if (r3 == 0) goto L67
            java.util.Collection<com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory> r0 = r5.LIZ
            java.util.Iterator r2 = r0.iterator()
        L2e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L67
            java.lang.Object r1 = r2.next()
            com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory r1 = (com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory) r1
            if (r1 == 0) goto L2e
            java.util.Map r0 = r1.provideLegacySpecifiedMethods(r3)
            r5.LIZIZ(r1, r0)
            java.util.Map r0 = r1.provideLegacyMethods(r3)
            r5.LIZIZ(r1, r0)
            java.util.Map r0 = r1.provideStatefulSpecifiedMethods(r3)
            r5.LIZIZ(r1, r0)
            java.util.Map r0 = r1.provideStatefulMethods(r3)
            r5.LIZIZ(r1, r0)
            java.util.Map r0 = r1.provideStatelessSpecifiedMethods(r3)
            r5.LIZIZ(r1, r0)
            java.util.Map r0 = r1.provideStatelessMethods(r3)
            r5.LIZIZ(r1, r0)
            goto L2e
        L67:
            r0 = 1
            r5.LIZLLL = r0
        L6a:
            boolean r0 = com.bytedance.ies.bullet.service.base.IConditionCallKt.enableAnnieXLiveMethodFactoryMapFix()
            if (r0 == 0) goto L81
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r5.LIZJ
            java.lang.Object r1 = r0.get(r7)
            if (r1 == 0) goto Laa
            com.bytedance.android.annie.xbridge.mix.XBridgeMixRevealManager r0 = com.bytedance.android.annie.xbridge.mix.XBridgeMixRevealManager.INSTANCE
            com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod r0 = r0.getRealIDLBridgeMethod(r7, r1, r6)
        L7e:
            if (r0 == 0) goto Laa
            return r0
        L81:
            java.util.concurrent.ConcurrentHashMap<com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory, java.util.Map<java.lang.String, java.lang.Object>> r0 = r5.LIZIZ
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L8b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Laa
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r1 = r0.get(r7)
            if (r1 == 0) goto L8b
            com.bytedance.android.annie.xbridge.mix.XBridgeMixRevealManager r0 = com.bytedance.android.annie.xbridge.mix.XBridgeMixRevealManager.INSTANCE
            com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod r0 = r0.getRealIDLBridgeMethod(r7, r1, r6)
            goto L7e
        Laa:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1429170nBY.LIZ(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory, java.lang.String):com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod");
    }
}
