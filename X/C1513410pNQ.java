package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletAbility;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;

/* renamed from: X.0pNQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513410pNQ {
    public static final /* synthetic */ int LIZ = 0;

    public static Context LIZJ(XContextProviderFactory xContextProviderFactory) {
        return (Context) LIZLLL(xContextProviderFactory, Context.class);
    }

    public static Object LIZLLL(XContextProviderFactory xContextProviderFactory, Class cls) {
        Object objProvideInstance;
        if (xContextProviderFactory != null) {
            ContextProviderFactory contextProviderFactory = (ContextProviderFactory) xContextProviderFactory.provideInstance(ContextProviderFactory.class);
            if (contextProviderFactory != null && (objProvideInstance = contextProviderFactory.provideInstance(cls)) != null) {
                return objProvideInstance;
            }
            if (xContextProviderFactory != null) {
                return xContextProviderFactory.provideInstance(cls);
            }
        }
        return null;
    }

    public static Activity LIZIZ(XContextProviderFactory xContextProviderFactory, String str) {
        IBulletContainer iBulletContainer;
        BulletContext bulletContext;
        IBulletAbility iBulletAbility;
        IBulletContainer iBulletContainer2;
        IBulletActivityWrapper activityWrapper;
        if (str != null && (iBulletContainer = (IBulletContainer) LIZLLL(xContextProviderFactory, IBulletContainer.class)) != null && (bulletContext = iBulletContainer.getBulletContext()) != null && (iBulletAbility = bulletContext.getIBulletAbility()) != null && (iBulletContainer2 = iBulletAbility.getIBulletContainer(str)) != null && (activityWrapper = iBulletContainer2.getActivityWrapper()) != null) {
            return activityWrapper.getActivity();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.ies.xbridge.model.context.XContextProviderFactory r4, com.bytedance.ies.xbridge.XBridgePlatformType r5) {
        /*
            android.content.Context r2 = LIZJ(r4)
            boolean r0 = r2 instanceof android.app.Activity
            r3 = 0
            if (r0 == 0) goto L87
            android.app.Activity r2 = (android.app.Activity) r2
            boolean r0 = r2.isFinishing()
            if (r0 != 0) goto L46
            com.bytedance.ies.xbridge.XBridgePlatformType r0 = com.bytedance.ies.xbridge.XBridgePlatformType.LYNX
            if (r5 != r0) goto L47
            java.lang.Class<com.bytedance.ies.bullet.core.container.IBulletContainer> r0 = com.bytedance.ies.bullet.core.container.IBulletContainer.class
            java.lang.Object r0 = LIZLLL(r4, r0)
            com.bytedance.ies.bullet.core.container.IBulletContainer r0 = (com.bytedance.ies.bullet.core.container.IBulletContainer) r0
            if (r0 == 0) goto L85
            com.bytedance.ies.bullet.service.base.IKitViewService r0 = r0.getKitView()
            if (r0 == 0) goto L85
            int r5 = r0.hashCode()
        L29:
            X.0pPz r0 = com.bytedance.ies.android.rifle.utils.RifleEventCenter.LIZLLL
            r0.getClass()
            com.bytedance.ies.android.rifle.utils.RifleEventCenter r4 = X.C1515000pPz.LIZ()
            com.bytedance.ies.android.rifle.initializer.bridge.EventType r3 = com.bytedance.ies.android.rifle.initializer.bridge.EventType.CLOSE
            X.0pNS r1 = new X.0pNS
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r1.<init>(r0)
            boolean r0 = r4.LIZ(r3, r1)
            if (r0 != 0) goto L46
            r2.finish()
        L46:
            return
        L47:
            java.lang.Class<com.bytedance.ies.web.jsbridge.IESJsBridge> r0 = com.bytedance.ies.web.jsbridge.IESJsBridge.class
            java.lang.Object r0 = LIZLLL(r4, r0)
            com.bytedance.ies.web.jsbridge.IESJsBridge r0 = (com.bytedance.ies.web.jsbridge.IESJsBridge) r0
            if (r0 == 0) goto L66
            android.webkit.WebView r0 = r0.getWebView()
            if (r0 == 0) goto L66
            int r0 = r0.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L5f:
            if (r0 == 0) goto L85
            int r5 = r0.intValue()
            goto L29
        L66:
            java.lang.Class<com.bytedance.ies.bullet.core.container.IBulletContainer> r0 = com.bytedance.ies.bullet.core.container.IBulletContainer.class
            java.lang.Object r0 = LIZLLL(r4, r0)
            com.bytedance.ies.bullet.core.container.IBulletContainer r0 = (com.bytedance.ies.bullet.core.container.IBulletContainer) r0
            if (r0 == 0) goto L85
            com.bytedance.ies.bullet.service.base.IKitViewService r0 = r0.getKitView()
            if (r0 == 0) goto L85
            android.view.View r0 = r0.realView()
            if (r0 == 0) goto L85
            int r0 = r0.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L5f
        L85:
            r5 = 0
            goto L29
        L87:
            X.0pPz r0 = com.bytedance.ies.android.rifle.utils.RifleEventCenter.LIZLLL
            r0.getClass()
            com.bytedance.ies.android.rifle.utils.RifleEventCenter r2 = X.C1515000pPz.LIZ()
            com.bytedance.ies.android.rifle.initializer.bridge.EventType r1 = com.bytedance.ies.android.rifle.initializer.bridge.EventType.CLOSE
            X.0pNS r0 = new X.0pNS
            r0.<init>(r3)
            r2.LIZ(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1513410pNQ.LIZ(com.bytedance.ies.xbridge.model.context.XContextProviderFactory, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }
}
