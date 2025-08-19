package X;

import android.content.Context;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qY1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1558420qY1 extends AbstractC1221650hmq {
    public IBridgeMethod.Access c;

    @Override // X.AbstractC1221650hmq, X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.c;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.c = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1558420qY1(ContextProviderFactory provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.c = IBridgeMethod.Access.PRIVATE;
    }

    @Override // X.AbstractC1221650hmq
    public final IJavaMethod createIJavaMethod(ContextProviderFactory providerFactory) {
        C1558430qY2 c1558430qY2;
        C1566440qkx c1566440qkx;
        IComponentView iComponentViewLJIIJ;
        Fragment fragmentLIZLLL;
        InterfaceC21510018zv interfaceC21510018zvLJ;
        Aweme awemeLIZIZ;
        IBulletContainer kitContainerApi;
        IKitViewService kitView;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        C1566440qkx c1566440qkx2 = (C1566440qkx) providerFactory.provideInstance(C1566440qkx.class);
        if (c1566440qkx2 != null) {
            return c1566440qkx2;
        }
        Object objProvideInstance = providerFactory.provideInstance(IESJsBridge.class);
        if (objProvideInstance == null && ((kitContainerApi = getKitContainerApi()) == null || (kitView = kitContainerApi.getKitView()) == null || (objProvideInstance = kitView.realView()) == null || !(objProvideInstance instanceof WebView))) {
            objProvideInstance = null;
        }
        Object objProvideInstance2 = providerFactory.provideInstance(Context.class);
        C2078507yO c2078507yO = (C2078507yO) providerFactory.provideInstance(C2078507yO.class);
        C1567870qnG c1567870qnG = (C1567870qnG) getContextProviderFactory().provideInstance(C1567870qnG.class);
        int iHashCode = 0;
        if (c1567870qnG != null && c1567870qnG.LIZ()) {
            C1569040qp9 c1569040qp9 = (C1569040qp9) providerFactory.provideInstance(C1569040qp9.class);
            if (c1569040qp9 != null) {
                fragmentLIZLLL = c1569040qp9.LIZLLL();
                interfaceC21510018zvLJ = c1569040qp9.LJ();
                awemeLIZIZ = c1569040qp9.LIZIZ();
            } else {
                fragmentLIZLLL = null;
                interfaceC21510018zvLJ = null;
                awemeLIZIZ = null;
            }
            c1558430qY2 = new C1558430qY2(fragmentLIZLLL, c1567870qnG, interfaceC21510018zvLJ, awemeLIZIZ);
        } else {
            c1558430qY2 = null;
        }
        if (objProvideInstance != null) {
            c1566440qkx = new C1566440qkx(new WeakReference(objProvideInstance2), null);
            c1566440qkx.c = objProvideInstance.hashCode();
        } else if (c2078507yO != null) {
            c1566440qkx = new C1566440qkx(new WeakReference(objProvideInstance2), null);
            c1566440qkx.LJII(c2078507yO);
        } else {
            c1566440qkx = new C1566440qkx(new WeakReference(objProvideInstance2), c1558430qY2);
            if (c1558430qY2 != null) {
                InterfaceC21510018zv interfaceC21510018zv = c1558430qY2.LIZJ;
                if (interfaceC21510018zv != null && (iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ()) != null) {
                    iHashCode = iComponentViewLJIIJ.hashCode();
                }
                c1566440qkx.c = iHashCode;
            }
        }
        providerFactory.registerWeakHolder(C1566440qkx.class, c1566440qkx);
        return c1566440qkx;
    }
}
