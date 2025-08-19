package X;

import android.view.View;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.sdk.xbridge.cn.auth.SecurityContextUtils;
import com.bytedance.sdk.xbridge.cn.service.IContainerInstance;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pXN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519580pXN {
    public static final CallContext LIZ(ContextProviderFactory contextProviderFactory) {
        CallContext callContext;
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        IBulletContainer iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class);
        final IContainerInstance iContainerInstance = (IContainerInstance) contextProviderFactory.provideInstance(IContainerInstance.class);
        if (iBulletContainer != null) {
            callContext = new CallContext();
            final IKitViewService kitView = iBulletContainer.getKitView();
            if (kitView != null) {
                callContext.setHybridView(kitView.realView());
                callContext.setContextDelegate(new InterfaceC1519640pXT() { // from class: X.0pXO
                    @Override // X.InterfaceC1519640pXT
                    public <T> void onSendJsEvent(String eventName, T t2) {
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        kitView.sendEvent(eventName, t2);
                    }
                });
            }
            BulletContext bulletContext = iBulletContainer.getBulletContext();
            if (bulletContext != null) {
                callContext.setContext(bulletContext.getContext());
            }
            callContext.setBizKey("webcast");
            callContext.setUrl(String.valueOf(iBulletContainer.getCurrentUri()));
        } else if (iContainerInstance != null) {
            callContext = new CallContext();
            View view = iContainerInstance.view();
            if (view != null) {
                callContext.setHybridView(view);
                callContext.setContextDelegate(new InterfaceC1519640pXT() { // from class: X.0pXP
                    @Override // X.InterfaceC1519640pXT
                    public <T> void onSendJsEvent(String eventName, T t2) {
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        iContainerInstance.sendEvent(eventName, t2);
                    }
                });
                callContext.setContext(iContainerInstance.context());
            }
            callContext.setBizKey("webcast");
            callContext.setUrl(iContainerInstance.uri().toString());
        } else {
            callContext = new CallContext();
        }
        callContext.setAnnieXCall(true);
        contextProviderFactory.registerHolder(CallContext.class, callContext);
        List<String> list = SecurityContextUtils.LIZ;
        InterfaceC1519570pXM interfaceC1519570pXM = (InterfaceC1519570pXM) contextProviderFactory.provideInstance(InterfaceC1519570pXM.class);
        if (interfaceC1519570pXM != null) {
            C1519610pXQ securityContext = callContext.getSecurityContext();
            securityContext.LIZ = interfaceC1519570pXM.LIZ();
            securityContext.LIZIZ = interfaceC1519570pXM.LIZIZ();
            interfaceC1519570pXM.getAppId();
            interfaceC1519570pXM.getAppVersion();
            interfaceC1519570pXM.getChannel();
            securityContext.LIZLLL = interfaceC1519570pXM.getContainerType();
            securityContext.LIZJ = interfaceC1519570pXM.getMethodName();
        }
        return callContext;
    }
}
