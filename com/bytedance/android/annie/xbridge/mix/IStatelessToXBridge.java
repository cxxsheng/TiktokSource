package com.bytedance.android.annie.xbridge.mix;

import X.C1423100n1l;
import X.C1428070n9m;
import X.C1429320nBn;
import X.C1519580pXN;
import X.InterfaceC1429310nBm;
import X.InterfaceC1429400nBv;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.xbridge.mix.Jsb2TerminateException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public abstract class IStatelessToXBridge extends BaseA2BBridgeMethod {
    public BaseStatelessMethod<Object, Object> a;
    public final boolean b;
    public IBridgeMethod.Access c;

    public abstract BaseStatelessMethod<?, ?> LIZ(ContextProviderFactory contextProviderFactory);

    @Override // com.bytedance.android.annie.xbridge.mix.BaseA2BBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1429360nBr, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @Override // X.AbstractC1429360nBr, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.c;
    }

    @Override // com.bytedance.android.annie.xbridge.mix.BaseA2BBridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final boolean getNeedCallback() {
        return this.b;
    }

    @Override // X.AbstractC1429360nBr
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.c = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IStatelessToXBridge(ContextProviderFactory contextProviderFactory) {
        IBridgeMethod.Access access;
        PermissionGroup permission;
        int i;
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.b = true;
        if (this.a == null) {
            this.a = LIZ(getContextProviderFactory());
        }
        BaseStatelessMethod<Object, Object> baseStatelessMethod = this.a;
        if (baseStatelessMethod != null && (permission = baseStatelessMethod.getPermission()) != null && (i = C1423100n1l.LIZ[permission.ordinal()]) != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        access = IBridgeMethod.Access.SECURE;
                    } else {
                        access = IBridgeMethod.Access.PRIVATE;
                    }
                } else {
                    access = IBridgeMethod.Access.PUBLIC;
                }
            } else {
                access = IBridgeMethod.Access.PROTECT;
            }
        } else {
            access = IBridgeMethod.Access.PRIVATE;
        }
        this.c = access;
    }

    @Override // com.bytedance.android.annie.xbridge.mix.BaseA2BBridgeMethod
    public final void handle(JSONObject params, final InterfaceC1429310nBm iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        if (this.a == null) {
            this.a = LIZ(getContextProviderFactory());
        }
        if (this.a == null) {
            iReturn.onFailed(new Throwable("stateless method null"));
        }
        try {
            BaseStatelessMethod<Object, Object> baseStatelessMethod = this.a;
            if (baseStatelessMethod != null) {
                baseStatelessMethod.setProxy(new InterfaceC1429400nBv() { // from class: X.0nBs
                    @Override // X.InterfaceC1429400nBv
                    public final void LIZ() {
                        iReturn.onFailed(new Jsb2TerminateException(0));
                    }
                });
                C1428070n9m c1428070n9m = C1429320nBn.LIZ;
                iReturn.LIZ(baseStatelessMethod.invoke(C1429320nBn.LIZIZ(C1429320nBn.LIZLLL(baseStatelessMethod)[0], params), C1519580pXN.LIZ(getContextProviderFactory())));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.xb.mix1.ist2", "h", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stateless handle error: ");
            sb.append(th.getMessage());
            iReturn.onFailed(new Throwable(StringBuilderCache.release(sb)));
        }
    }
}
