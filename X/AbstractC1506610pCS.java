package X;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.ui.common.bridge.ContainerBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pCS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1506610pCS extends ContainerBridgeMethod implements StatefulMethod, ByteXGenericLifecycleObserver {
    public void LIZIZ(JSONObject params, InterfaceC1506690pCa iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final IBulletContainer getIBulletContainer() {
        return (IBulletContainer) getContextProviderFactory().provideInstance(IBulletContainer.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1506610pCS(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    public final Activity getActivityById(String str) {
        IBulletContainer iBulletContainer;
        IBulletActivityWrapper activityWrapper;
        if (str == null || (iBulletContainer = (IBulletContainer) getContextProviderFactory().provideInstance(IBulletContainer.class)) == null || (activityWrapper = iBulletContainer.getActivityWrapper()) == null) {
            return null;
        }
        return activityWrapper.getActivity();
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
    public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
        List<IBridgeMethod> listLIZ;
        Object next;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1506630pCU c1506630pCU = new C1506630pCU(callback);
        try {
            InterfaceC1506620pCT interfaceC1506620pCT = (InterfaceC1506620pCT) getContextProviderFactory().provideInstance(InterfaceC1506620pCT.class);
            if (interfaceC1506620pCT != null && (listLIZ = interfaceC1506620pCT.LIZ()) != null) {
                Iterator<T> it = listLIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((IBridgeMethod) next).getName(), getName())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                IBridgeMethod iBridgeMethod = (IBridgeMethod) next;
                if (iBridgeMethod != null) {
                    if (iBridgeMethod instanceof AbstractC1506610pCS) {
                        ((AbstractC1506610pCS) iBridgeMethod).LIZIZ(params, c1506630pCU);
                    } else {
                        iBridgeMethod.handle(params, callback);
                    }
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.br.ba.sif2", "gneehobr", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZIZ(params, c1506630pCU);
    }
}
