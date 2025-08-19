package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.ug.sdk.luckycat.impl.xbridge.BridgeScheduleStrategy;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fyb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1152060fyb extends AbstractC1151130fx6 implements StatefulMethod {
    public final InterfaceC1152050fya LIZIZ() {
        InterfaceC1152050fya interfaceC1152050fya = (InterfaceC1152050fya) provideContext(InterfaceC1152050fya.class);
        if (interfaceC1152050fya != null) {
            return interfaceC1152050fya;
        }
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
        if (contextProviderFactory != null) {
            return (InterfaceC1152050fya) contextProviderFactory.provideInstance(InterfaceC1152050fya.class);
        }
        return null;
    }

    public final InterfaceC1151290fxM LIZJ() {
        InterfaceC1151290fxM interfaceC1151290fxM = (InterfaceC1151290fxM) provideContext(InterfaceC1151290fxM.class);
        if (interfaceC1151290fxM != null) {
            return interfaceC1151290fxM;
        }
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
        if (contextProviderFactory != null) {
            return (InterfaceC1151290fxM) contextProviderFactory.provideInstance(InterfaceC1151290fxM.class);
        }
        return null;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod
    public boolean canRunInBackground() {
        List<String> listLIZ;
        C541650L6a strategySettings = BridgeScheduleStrategy.INSTANCE.getStrategySettings();
        if (strategySettings != null && (listLIZ = strategySettings.LIZ()) != null) {
            return listLIZ.contains(getName());
        }
        return super.canRunInBackground();
    }

    public final boolean LIZLLL() {
        IContextProvider provider;
        IBulletContainer iBulletContainer;
        BulletContext bulletContext;
        String bid;
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
        if (contextProviderFactory != null && (provider = contextProviderFactory.getProvider(IBulletContainer.class)) != null && (iBulletContainer = (IBulletContainer) provider.provideInstance()) != null && (bulletContext = iBulletContainer.getBulletContext()) != null && (bid = bulletContext.getBid()) != null && Intrinsics.areEqual(C1155410g40.b.getBid(), bid)) {
            return true;
        }
        return false;
    }

    public final Activity getCurActivity() {
        Context context;
        Context context2 = (Context) provideContext(Context.class);
        if (context2 instanceof Activity) {
            return (Activity) context2;
        }
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
        if (contextProviderFactory != null) {
            context = (Context) contextProviderFactory.provideInstance(Context.class);
        } else {
            context = null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("context is not Activity, context = ");
        sb.append(context);
        C1160410gC4.LIZJ("LuckycatXBridge", StringBuilderCache.release(sb));
        return LifecycleSDK.getTopActivity();
    }
}
