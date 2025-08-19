package com.bytedance.android.annie.xbridge.mix;

import X.C1423090n1k;
import X.C1428070n9m;
import X.C1429320nBn;
import X.C1429350nBq;
import X.C1519580pXN;
import X.InterfaceC1429310nBm;
import X.InterfaceC1429380nBt;
import X.InterfaceC1429410nBw;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public abstract class IStatefulToXBridge extends BaseA2BBridgeMethod {
    public IBridgeMethod.Access access;
    public IBridgeMethod.Access bridgeAccess;
    public ConcurrentLinkedQueue<BaseStatefulMethod<Object, Object>> methods;
    public volatile BaseStatefulMethod<Object, Object> tempMethod;

    public abstract BaseStatefulMethod<?, ?> createStatefulMethod(ContextProviderFactory contextProviderFactory);

    @Override // com.bytedance.android.annie.xbridge.mix.BaseA2BBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1429360nBr, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public IBridgeMethod.Access getAccess() {
        return this.access;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0nBq] */
    private final C1429350nBq getInvokeCallBack() {
        return new InterfaceC1429380nBt() { // from class: X.0nBq
            @Override // X.InterfaceC1429380nBt
            public final void LIZ(BaseStatefulMethod<Object, Object> baseStatefulMethod) {
                this.LIZ.methods.remove(baseStatefulMethod);
            }
        };
    }

    private final IBridgeMethod.Access getMethodProcess() {
        IBridgeMethod.Access access = this.bridgeAccess;
        if (access == null) {
            this.tempMethod = createStatefulMethod(getContextProviderFactory());
            IBridgeMethod.Access methodAccess = getMethodAccess(this.tempMethod);
            this.bridgeAccess = methodAccess;
            if (methodAccess == null) {
                return IBridgeMethod.Access.PRIVATE;
            }
            return methodAccess;
        }
        return access;
    }

    @Override // X.AbstractC1429360nBr, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public void release() {
        Iterator<BaseStatefulMethod<Object, Object>> it = this.methods.iterator();
        while (it.hasNext()) {
            BaseStatefulMethod<Object, Object> next = it.next();
            if (next != null) {
                next.terminateActualProxy();
            }
        }
        this.methods.clear();
        BaseStatefulMethod<Object, Object> baseStatefulMethod = this.tempMethod;
        if (baseStatefulMethod != null) {
            baseStatefulMethod.terminateActualProxy();
        }
        this.tempMethod = null;
    }

    @Override // X.AbstractC1429360nBr
    public void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.access = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IStatefulToXBridge(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.methods = new ConcurrentLinkedQueue<>();
        this.access = getMethodProcess();
    }

    private final IBridgeMethod.Access getMethodAccess(BaseStatefulMethod<Object, Object> baseStatefulMethod) {
        PermissionGroup permission;
        if (baseStatefulMethod != null && (permission = baseStatefulMethod.getPermission()) != null) {
            int i = C1423090n1k.LIZ[permission.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            return IBridgeMethod.Access.SECURE;
                        }
                    } else {
                        return IBridgeMethod.Access.PUBLIC;
                    }
                } else {
                    return IBridgeMethod.Access.PROTECT;
                }
            } else {
                return IBridgeMethod.Access.PRIVATE;
            }
        }
        return IBridgeMethod.Access.PRIVATE;
    }

    @Override // com.bytedance.android.annie.xbridge.mix.BaseA2BBridgeMethod
    public void handle(JSONObject params, final InterfaceC1429310nBm iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        final BaseStatefulMethod<?, ?> baseStatefulMethodCreateStatefulMethod = this.tempMethod;
        if (baseStatefulMethodCreateStatefulMethod == null) {
            baseStatefulMethodCreateStatefulMethod = createStatefulMethod(getContextProviderFactory());
        }
        this.tempMethod = null;
        if (baseStatefulMethodCreateStatefulMethod == null) {
            iReturn.onFailed(new Throwable("stateful method null"));
        }
        try {
            final CallContext callContext = C1519580pXN.LIZ(getContextProviderFactory());
            this.methods.add(baseStatefulMethodCreateStatefulMethod);
            if (baseStatefulMethodCreateStatefulMethod != null) {
                final C1429350nBq callBack = getInvokeCallBack();
                Intrinsics.checkNotNullParameter(callBack, "callBack");
                Intrinsics.checkNotNullParameter(callContext, "callContext");
                baseStatefulMethodCreateStatefulMethod.setProxy(new InterfaceC1429410nBw<Object>() { // from class: X.0nBo
                    @Override // X.InterfaceC1429410nBw
                    public final CallContext LIZ() {
                        return callContext;
                    }

                    @Override // X.InterfaceC1429410nBw
                    public final C1429340nBp getCallBack() {
                        return new C1429340nBp(iReturn, callBack, baseStatefulMethodCreateStatefulMethod);
                    }
                });
                C1428070n9m c1428070n9m = C1429320nBn.LIZ;
                baseStatefulMethodCreateStatefulMethod.invokeProxy(C1429320nBn.LIZIZ(C1429320nBn.LIZLLL(baseStatefulMethodCreateStatefulMethod)[0], params), callContext);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.xb.mix1.ist", "h", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stateful handle error: ");
            sb.append(th.getMessage());
            iReturn.onFailed(new Throwable(StringBuilderCache.release(sb)));
        }
    }
}
