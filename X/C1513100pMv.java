package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pMv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513100pMv extends AbstractC1506610pCS {
    public final String a;
    public IBridgeMethod.Access b;

    @Override // X.AbstractC1506610pCS, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.b = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1513100pMv(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "close";
        this.b = IBridgeMethod.Access.PUBLIC;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00c1  */
    @Override // X.AbstractC1506610pCS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(org.json.JSONObject r8, X.InterfaceC1506690pCa r9) throws org.json.JSONException {
        /*
            r7 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "iReturn"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.bytedance.ies.bullet.core.container.IBulletContainer r0 = r7.getIBulletContainer()
            if (r0 == 0) goto L1c
            com.bytedance.ies.bullet.service.base.IKitViewService r0 = r0.getKitView()
            if (r0 == 0) goto L1c
            com.bytedance.ies.bullet.service.base.utils.KitType r2 = r0.getKitType()
            if (r2 != 0) goto L1e
        L1c:
            com.bytedance.ies.bullet.service.base.utils.KitType r2 = com.bytedance.ies.bullet.service.base.utils.KitType.LYNX
        L1e:
            com.bytedance.ies.bullet.service.base.utils.KitType r0 = com.bytedance.ies.bullet.service.base.utils.KitType.WEB
            r4 = 0
            java.lang.String r1 = "reactId"
            if (r2 == r0) goto L45
            com.bytedance.ies.bullet.service.base.utils.KitType r0 = com.bytedance.ies.bullet.service.base.utils.KitType.LYNX
            if (r2 == r0) goto L45
            java.lang.String r0 = r8.optString(r1)
            android.app.Activity r0 = r7.getActivityById(r0)
            if (r0 == 0) goto L3c
            r0.finish()
            X.0pCU r9 = (X.C1506630pCU) r9
            r9.onSuccess(r4)
            return
        L3c:
            java.lang.String r1 = "the target activity doesn't exist"
            X.0pCU r9 = (X.C1506630pCU) r9
            r0 = -1
            r9.onFailed(r0, r1)
            return
        L45:
            java.lang.String r1 = r8.optString(r1)
            r6 = 0
            r3 = 1
            if (r1 == 0) goto L5c
            int r0 = r1.length()
            if (r0 == 0) goto L5c
            android.app.Activity r0 = r7.getActivityById(r1)
            if (r0 == 0) goto L5c
            r0.finish()
        L5c:
            android.content.Context r5 = r7.getContext()
            boolean r0 = r5 instanceof android.app.Activity
            if (r0 == 0) goto Lc1
            android.app.Activity r5 = (android.app.Activity) r5
            boolean r0 = r5.isFinishing()
            if (r0 != 0) goto Lc1
            com.bytedance.ies.bullet.service.base.utils.KitType r0 = com.bytedance.ies.bullet.service.base.utils.KitType.LYNX
            if (r2 != r0) goto Laa
            com.bytedance.ies.bullet.core.container.IBulletContainer r0 = r7.getIBulletContainer()
            if (r0 == 0) goto L80
            com.bytedance.ies.bullet.service.base.IKitViewService r0 = r0.getKitView()
            if (r0 == 0) goto L80
            int r6 = r0.hashCode()
        L80:
            kotlin.Lazy<com.bytedance.android.ad.bridges.event.BridgeEventCenter> r0 = com.bytedance.android.ad.bridges.event.BridgeEventCenter.LIZIZ
            com.bytedance.android.ad.bridges.event.BridgeEventCenter r4 = X.C1513140pMz.LIZ()
            com.bytedance.android.ad.bridges.event.EventType r2 = com.bytedance.android.ad.bridges.event.EventType.CLOSE
            X.0pN1 r1 = new X.0pN1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r1.<init>(r0)
            boolean r0 = r4.LIZ(r2, r1)
            if (r0 != 0) goto L9a
            r5.finish()
        L9a:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = "code"
            r1.put(r0, r3)
            X.0pCU r9 = (X.C1506630pCU) r9
            r9.onRawSuccess(r1)
            return
        Laa:
            com.bytedance.ies.bullet.core.container.IBulletContainer r0 = r7.getIBulletContainer()
            if (r0 == 0) goto L80
            com.bytedance.ies.bullet.service.base.IKitViewService r0 = r0.getKitView()
            if (r0 == 0) goto L80
            android.view.View r0 = r0.realView()
            if (r0 == 0) goto L80
            int r6 = r0.hashCode()
            goto L80
        Lc1:
            kotlin.Lazy<com.bytedance.android.ad.bridges.event.BridgeEventCenter> r0 = com.bytedance.android.ad.bridges.event.BridgeEventCenter.LIZIZ
            com.bytedance.android.ad.bridges.event.BridgeEventCenter r2 = X.C1513140pMz.LIZ()
            com.bytedance.android.ad.bridges.event.EventType r1 = com.bytedance.android.ad.bridges.event.EventType.CLOSE
            X.0pN1 r0 = new X.0pN1
            r0.<init>(r4)
            r2.LIZ(r1, r0)
            goto L9a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1513100pMv.LIZIZ(org.json.JSONObject, X.0pCa):void");
    }
}
