package X;

import com.bytedance.ies.bullet.core.BaseEngineGlobalConfig;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService;
import com.bytedance.ies.bullet.service.base.ICommonConfigService;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pa1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521220pa1 extends BaseEngineGlobalConfig {
    public ILynxGlobalConfigService LIZ;
    public final List<ILynxGlobalConfigService> LIZIZ = new ArrayList();
    public final List<Object> LIZJ = new ArrayList();
    public final List<Object> LIZLLL = new ArrayList();
    public final List<ILynxClientDelegate> LJ = new ArrayList();

    @Override // com.bytedance.ies.bullet.core.BaseEngineGlobalConfig, com.bytedance.ies.bullet.core.IEngineGlobalConfig
    public final void reset() {
        super.reset();
        getBulletLifeCycleListenerList().clear();
        this.LIZ = null;
        ((ArrayList) this.LIZIZ).clear();
        ((ArrayList) this.LIZJ).clear();
        ((ArrayList) this.LIZLLL).clear();
        ((ArrayList) this.LJ).clear();
    }

    @Override // com.bytedance.ies.bullet.core.BaseEngineGlobalConfig, com.bytedance.ies.bullet.core.IEngineGlobalConfig
    public final void updateGlobalProps() {
        String sessionId;
        Map<String, Object> constants;
        super.updateGlobalProps();
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null) {
            sessionId = bulletContext.getSessionId();
        } else {
            sessionId = null;
        }
        ContextProviderFactory contextProviderFactoryLIZ = C1509930pHo.LIZ(sessionId);
        Map<String, Object> globalProps = getGlobalProps();
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            Map<String, Object> constants2 = ((ICommonConfigService) it.next()).getConstants(contextProviderFactoryLIZ);
            if (constants2 != null) {
                globalProps.putAll(constants2);
            }
        }
        ILynxGlobalConfigService iLynxGlobalConfigService = this.LIZ;
        if (iLynxGlobalConfigService != null && (constants = iLynxGlobalConfigService.getConstants(contextProviderFactoryLIZ)) != null) {
            globalProps.putAll(constants);
        }
    }

    @Override // com.bytedance.ies.bullet.core.BaseEngineGlobalConfig, com.bytedance.ies.bullet.core.IEngineGlobalConfig
    public final void config(BulletContext bulletContext, List<String> packageNames) {
        ILynxClientDelegate lynxClient;
        ILynxGlobalConfigService iLynxGlobalConfigService;
        Intrinsics.checkNotNullParameter(bulletContext, "bulletContext");
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        super.config(bulletContext, packageNames);
        ContextProviderFactory contextProviderFactoryLIZ = C1509930pHo.LIZ(bulletContext.getSessionId());
        Iterator<T> it = packageNames.iterator();
        while (it.hasNext()) {
            IBulletService iBulletService = ServiceCenter.Companion.instance().get((String) it.next(), ILynxGlobalConfigService.class);
            if (iBulletService != null && !Intrinsics.areEqual(iBulletService.getBid(), getDefaultBid())) {
                ((ArrayList) this.LIZIZ).add(iBulletService);
            }
        }
        ServiceCenter.Companion companion = ServiceCenter.Companion;
        this.LIZ = (ILynxGlobalConfigService) companion.instance().get(getDefaultBid(), ILynxGlobalConfigService.class);
        if (!Intrinsics.areEqual("default_bid", getDefaultBid()) && (iLynxGlobalConfigService = (ILynxGlobalConfigService) companion.instance().get("default_bid", ILynxGlobalConfigService.class)) != null) {
            List<?> listCreateBehaviors = iLynxGlobalConfigService.createBehaviors(contextProviderFactoryLIZ);
            if (listCreateBehaviors != null) {
                ((ArrayList) this.LIZJ).addAll(listCreateBehaviors);
            }
            ILynxClientDelegate iLynxClientDelegateCreateGlobalClientDelegate = iLynxGlobalConfigService.createGlobalClientDelegate(contextProviderFactoryLIZ);
            if (iLynxClientDelegateCreateGlobalClientDelegate != null) {
                ((ArrayList) this.LJ).add(iLynxClientDelegateCreateGlobalClientDelegate);
            }
        }
        Iterator it2 = ((ArrayList) this.LIZIZ).iterator();
        while (it2.hasNext()) {
            ILynxGlobalConfigService iLynxGlobalConfigService2 = (ILynxGlobalConfigService) it2.next();
            ILynxClientDelegate iLynxClientDelegateCreateGlobalClientDelegate2 = iLynxGlobalConfigService2.createGlobalClientDelegate(contextProviderFactoryLIZ);
            if (iLynxClientDelegateCreateGlobalClientDelegate2 != null) {
                ((ArrayList) this.LJ).add(iLynxClientDelegateCreateGlobalClientDelegate2);
            }
            List<?> listCreateBehaviors2 = iLynxGlobalConfigService2.createBehaviors(contextProviderFactoryLIZ);
            if (listCreateBehaviors2 != null) {
                ((ArrayList) this.LIZJ).addAll(listCreateBehaviors2);
            }
            List<?> listCreateLynxModule = iLynxGlobalConfigService2.createLynxModule(contextProviderFactoryLIZ);
            if (listCreateLynxModule != null) {
                ((ArrayList) this.LIZLLL).addAll(listCreateLynxModule);
            }
            IBulletLoadLifeCycle iBulletLoadLifeCycleCreateKitViewLifecycleDelegate = iLynxGlobalConfigService2.createKitViewLifecycleDelegate(contextProviderFactoryLIZ);
            if (iBulletLoadLifeCycleCreateKitViewLifecycleDelegate != null) {
                getBulletLifeCycleListenerList().add(iBulletLoadLifeCycleCreateKitViewLifecycleDelegate);
            }
        }
        ILynxGlobalConfigService iLynxGlobalConfigService3 = this.LIZ;
        if (iLynxGlobalConfigService3 != null) {
            ILynxClientDelegate iLynxClientDelegateCreateGlobalClientDelegate3 = iLynxGlobalConfigService3.createGlobalClientDelegate(contextProviderFactoryLIZ);
            if (iLynxClientDelegateCreateGlobalClientDelegate3 != null) {
                ((ArrayList) this.LJ).add(iLynxClientDelegateCreateGlobalClientDelegate3);
            }
            List<?> listCreateBehaviors3 = iLynxGlobalConfigService3.createBehaviors(contextProviderFactoryLIZ);
            if (listCreateBehaviors3 != null) {
                ((ArrayList) this.LIZJ).addAll(listCreateBehaviors3);
            }
            List<?> listCreateLynxModule2 = iLynxGlobalConfigService3.createLynxModule(contextProviderFactoryLIZ);
            if (listCreateLynxModule2 != null) {
                ((ArrayList) this.LIZLLL).addAll(listCreateLynxModule2);
            }
            IBulletLoadLifeCycle iBulletLoadLifeCycleCreateKitViewLifecycleDelegate2 = iLynxGlobalConfigService3.createKitViewLifecycleDelegate(contextProviderFactoryLIZ);
            if (iBulletLoadLifeCycleCreateKitViewLifecycleDelegate2 != null) {
                getBulletLifeCycleListenerList().add(iBulletLoadLifeCycleCreateKitViewLifecycleDelegate2);
            }
        }
        Iterator<T> it3 = getBulletLifeCycleListenerList().iterator();
        while (it3.hasNext()) {
            ILynxClientDelegate lynxClient2 = ((IBulletLoadLifeCycle) it3.next()).getLynxClient();
            if (lynxClient2 != null) {
                ((ArrayList) this.LJ).add(lynxClient2);
            }
        }
        IBulletLoadLifeCycle bulletLoadLifeCycleListener = bulletContext.getBulletLoadLifeCycleListener();
        if (bulletLoadLifeCycleListener != null && (lynxClient = bulletLoadLifeCycleListener.getLynxClient()) != null) {
            ((ArrayList) this.LJ).add(lynxClient);
        }
        Object objProvideInstance = contextProviderFactoryLIZ.provideInstance(ILynxClientDelegate.class);
        if (objProvideInstance != null) {
            ((ArrayList) this.LJ).add(objProvideInstance);
        }
        updateBridgeRegister(false, KitType.LYNX);
        bulletContext.getBulletGlobalLifeCycleListenerList().clear();
        bulletContext.setBulletGlobalLifeCycleListenerList(getBulletLifeCycleListenerList());
    }
}
