package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;

/* renamed from: X.0pNR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513420pNR extends BaseBridgeMethod {
    public static final String c = C1513450pNU.class.getSimpleName();
    public final String a;
    public IBridgeMethod.Access b;

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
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
        this.b = access;
    }

    public C1513420pNR(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        this.a = "close";
        this.b = IBridgeMethod.Access.PUBLIC;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00b1  */
    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r8, com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod.IReturn r9) throws org.json.JSONException {
        /*
            r7 = this;
            com.bytedance.ies.bullet.service.base.utils.KitType r2 = r7.getHybridType()
            com.bytedance.ies.bullet.service.base.utils.KitType r0 = com.bytedance.ies.bullet.service.base.utils.KitType.WEB
            java.lang.String r1 = "reactId"
            r4 = 0
            if (r2 == r0) goto L27
            com.bytedance.ies.bullet.service.base.utils.KitType r0 = com.bytedance.ies.bullet.service.base.utils.KitType.LYNX
            if (r2 == r0) goto L27
            java.lang.String r0 = r8.optString(r1)
            android.app.Activity r0 = r7.getActivityById(r0)
            if (r0 == 0) goto L20
            r0.finish()
            r9.onSuccess(r4)
            return
        L20:
            r1 = -1
            java.lang.String r0 = "the target activity doesn't exist"
            r9.onFailed(r1, r0)
            return
        L27:
            java.lang.String r1 = r8.optString(r1)
            r6 = 0
            r3 = 1
            if (r1 == 0) goto L3e
            int r0 = r1.length()
            if (r0 == 0) goto L3e
            android.app.Activity r0 = r7.getActivityById(r1)
            if (r0 == 0) goto L3e
            r0.finish()
        L3e:
            android.content.Context r5 = r7.getContext()
            boolean r0 = r5 instanceof android.app.Activity
            if (r0 == 0) goto Lb1
            android.app.Activity r5 = (android.app.Activity) r5
            boolean r0 = r5.isFinishing()
            if (r0 != 0) goto Lb1
            com.bytedance.ies.bullet.service.base.utils.KitType r0 = com.bytedance.ies.bullet.service.base.utils.KitType.LYNX
            if (r2 != r0) goto L8d
            com.bytedance.ies.bullet.core.container.IBulletContainer r0 = r7.getIBulletContainer()
            if (r0 == 0) goto L62
            com.bytedance.ies.bullet.service.base.IKitViewService r0 = r0.getKitView()
            if (r0 == 0) goto L62
            int r6 = r0.hashCode()
        L62:
            X.0pPz r0 = com.bytedance.ies.android.rifle.utils.RifleEventCenter.LIZLLL
            r0.getClass()
            com.bytedance.ies.android.rifle.utils.RifleEventCenter r4 = X.C1515000pPz.LIZ()
            com.bytedance.ies.android.rifle.initializer.bridge.EventType r2 = com.bytedance.ies.android.rifle.initializer.bridge.EventType.CLOSE
            X.0pNS r1 = new X.0pNS
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r1.<init>(r0)
            boolean r0 = r4.LIZ(r2, r1)
            if (r0 != 0) goto L7f
            r5.finish()
        L7f:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = "code"
            r1.put(r0, r3)
            r9.onRawSuccess(r1)
            return
        L8d:
            com.bytedance.ies.web.jsbridge.IESJsBridge r0 = r7.getJsBridge()
            if (r0 == 0) goto L9e
            android.webkit.WebView r0 = r0.getWebView()
            if (r0 == 0) goto L9e
        L99:
            int r6 = r0.hashCode()
            goto L62
        L9e:
            com.bytedance.ies.bullet.core.container.IBulletContainer r0 = r7.getIBulletContainer()
            if (r0 == 0) goto L62
            com.bytedance.ies.bullet.service.base.IKitViewService r0 = r0.getKitView()
            if (r0 == 0) goto L62
            android.view.View r0 = r0.realView()
            if (r0 == 0) goto L62
            goto L99
        Lb1:
            X.0pPz r0 = com.bytedance.ies.android.rifle.utils.RifleEventCenter.LIZLLL
            r0.getClass()
            com.bytedance.ies.android.rifle.utils.RifleEventCenter r2 = X.C1515000pPz.LIZ()
            com.bytedance.ies.android.rifle.initializer.bridge.EventType r1 = com.bytedance.ies.android.rifle.initializer.bridge.EventType.CLOSE
            X.0pNS r0 = new X.0pNS
            r0.<init>(r4)
            boolean r0 = r2.LIZ(r1, r0)
            if (r0 != 0) goto L7f
            java.lang.String r1 = X.C1513420pNR.c
            java.lang.String r0 = "TAG"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            X.C0KZV.LIZ(r1)
            goto L7f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1513420pNR.handle(org.json.JSONObject, com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod$IReturn):void");
    }
}
