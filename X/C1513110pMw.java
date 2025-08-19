package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pMw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513110pMw {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZIZ(XContextProviderFactory xContextProviderFactory, Class clz) {
        Object objProvideInstance;
        Intrinsics.checkNotNullParameter(clz, "clz");
        if (xContextProviderFactory != null) {
            ContextProviderFactory contextProviderFactory = (ContextProviderFactory) xContextProviderFactory.provideInstance(ContextProviderFactory.class);
            if (contextProviderFactory != null && (objProvideInstance = contextProviderFactory.provideInstance(clz)) != null) {
                return objProvideInstance;
            }
            if (xContextProviderFactory != null) {
                return xContextProviderFactory.provideInstance(clz);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.ies.xbridge.model.context.XContextProviderFactory r5, com.bytedance.ies.xbridge.XBridgePlatformType r6) {
        /*
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Object r4 = LIZIZ(r5, r0)
            android.content.Context r4 = (android.content.Context) r4
            boolean r0 = r4 instanceof android.app.Activity
            if (r0 == 0) goto L7e
            android.app.Activity r4 = (android.app.Activity) r4
            boolean r0 = r4.isFinishing()
            if (r0 != 0) goto L4b
            com.bytedance.ies.xbridge.XBridgePlatformType r0 = com.bytedance.ies.xbridge.XBridgePlatformType.LYNX
            if (r6 != r0) goto L4c
            java.lang.Class<com.bytedance.ies.bullet.core.container.IBulletContainer> r0 = com.bytedance.ies.bullet.core.container.IBulletContainer.class
            java.lang.Object r0 = LIZIZ(r5, r0)
            com.bytedance.ies.bullet.core.container.IBulletContainer r0 = (com.bytedance.ies.bullet.core.container.IBulletContainer) r0
            if (r0 == 0) goto L7c
            com.bytedance.ies.bullet.service.base.IKitViewService r0 = r0.getKitView()
            if (r0 == 0) goto L7c
            int r5 = r0.hashCode()
        L31:
            kotlin.Lazy<com.bytedance.android.ad.bridges.event.BridgeEventCenter> r0 = com.bytedance.android.ad.bridges.event.BridgeEventCenter.LIZIZ
            com.bytedance.android.ad.bridges.event.BridgeEventCenter r3 = X.C1513140pMz.LIZ()
            com.bytedance.android.ad.bridges.event.EventType r2 = com.bytedance.android.ad.bridges.event.EventType.CLOSE
            X.0pN1 r1 = new X.0pN1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r1.<init>(r0)
            boolean r0 = r3.LIZ(r2, r1)
            if (r0 != 0) goto L4b
            r4.finish()
        L4b:
            return
        L4c:
            java.lang.Class<com.bytedance.ies.web.jsbridge.IESJsBridge> r0 = com.bytedance.ies.web.jsbridge.IESJsBridge.class
            java.lang.Object r0 = LIZIZ(r5, r0)
            com.bytedance.ies.web.jsbridge.IESJsBridge r0 = (com.bytedance.ies.web.jsbridge.IESJsBridge) r0
            if (r0 == 0) goto L61
            android.webkit.WebView r0 = r0.getWebView()
            if (r0 == 0) goto L61
            int r5 = r0.hashCode()
            goto L31
        L61:
            java.lang.Class<com.bytedance.ies.bullet.core.container.IBulletContainer> r0 = com.bytedance.ies.bullet.core.container.IBulletContainer.class
            java.lang.Object r0 = LIZIZ(r5, r0)
            com.bytedance.ies.bullet.core.container.IBulletContainer r0 = (com.bytedance.ies.bullet.core.container.IBulletContainer) r0
            if (r0 == 0) goto L7c
            com.bytedance.ies.bullet.service.base.IKitViewService r0 = r0.getKitView()
            if (r0 == 0) goto L7c
            android.view.View r0 = r0.realView()
            if (r0 == 0) goto L7c
            int r5 = r0.hashCode()
            goto L31
        L7c:
            r5 = 0
            goto L31
        L7e:
            kotlin.Lazy<com.bytedance.android.ad.bridges.event.BridgeEventCenter> r0 = com.bytedance.android.ad.bridges.event.BridgeEventCenter.LIZIZ
            com.bytedance.android.ad.bridges.event.BridgeEventCenter r3 = X.C1513140pMz.LIZ()
            com.bytedance.android.ad.bridges.event.EventType r2 = com.bytedance.android.ad.bridges.event.EventType.CLOSE
            X.0pN1 r1 = new X.0pN1
            r0 = 0
            r1.<init>(r0)
            r3.LIZ(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1513110pMw.LIZ(com.bytedance.ies.xbridge.model.context.XContextProviderFactory, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }
}
