package X;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.lynx.hybrid.IKitInitParam;
import com.bytedance.lynx.hybrid.base.HybridKitType;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.lynx.hybrid.bridge.cn.IBridgeInfoRegistry;
import com.bytedance.lynx.hybrid.param.HybridContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBDXBridge;
import com.bytedance.sdk.xbridge.cn.platform.web.WebBDXBridge;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.protocol.auth.AuthPriority;
import com.bytedance.sdk.xbridge.cn.protocol.auth.Authenticator;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewBuilder;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pbD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521960pbD extends C0NBH implements InterfaceC831960Wdb {
    public LynxBDXBridge LIZ;
    public WebBDXBridge LIZIZ;
    public WeakReference<IKitView> LIZJ;
    public final List<MethodFinder> LIZLLL = new ArrayList();

    @Override // X.InterfaceC1563310qfu
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1563400qg3
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC831960Wdb
    @Deprecated(message = "Only for PIA 1.x, will be removed later.", replaceWith = @ReplaceWith(expression = "null", imports = {}))
    public final void LJ() {
    }

    @Override // X.InterfaceC1563400qg3
    public final void LJFF() {
    }

    @Override // X.InterfaceC1563400qg3
    public final void LLJI() {
    }

    @Override // X.C0NBH
    public final LynxBDXBridge LJI() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1563400qg3
    public final void onDestroy() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "HybridBDXBridgeService_onDestroy");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0pbE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LynxBDXBridge lynxBDXBridge = this.a.LIZ;
                if (lynxBDXBridge != null) {
                    lynxBDXBridge.release();
                }
                WebBDXBridge webBDXBridge = this.a.LIZIZ;
                if (webBDXBridge != null) {
                    webBDXBridge.release();
                }
                WeakReference<IKitView> weakReference = this.a.LIZJ;
                if (weakReference != null && weakReference.get() != null) {
                    this.a.getClass();
                }
            }
        }, 100L);
    }

    public static boolean LJII(IKitView iKitView) {
        HybridKitType type;
        HybridContext hybridContext;
        IKitInitParam iKitInitParam;
        if (iKitView != null && (hybridContext = iKitView.getHybridContext()) != null && (iKitInitParam = hybridContext.LIZLLL) != null) {
            type = iKitInitParam.getType();
        } else {
            type = null;
        }
        if (type == HybridKitType.WEB) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC831960Wdb
    public final void sendEvent(String str, Map<String, ? extends Object> map) {
        IKitView iKitView;
        WeakReference<IKitView> weakReference = this.LIZJ;
        if (weakReference != null) {
            iKitView = weakReference.get();
        } else {
            iKitView = null;
        }
        if (LJII(iKitView)) {
            WebBDXBridge webBDXBridge = this.LIZIZ;
            if (webBDXBridge != null) {
                webBDXBridge.sendJSEvent(str, map);
                return;
            }
            return;
        }
        LynxBDXBridge lynxBDXBridge = this.LIZ;
        if (lynxBDXBridge == null) {
            return;
        }
        lynxBDXBridge.sendJSEvent(str, map);
    }

    @Override // X.InterfaceC831960Wdb
    @Deprecated(message = "This method is deprecated", replaceWith = @ReplaceWith(expression = "sendEvent(name: String, params: Map<String, Any?>?)", imports = {}))
    public final void sendEvent(String str, JSONObject jSONObject) {
        IKitView iKitView;
        WeakReference<IKitView> weakReference = this.LIZJ;
        if (weakReference != null) {
            iKitView = weakReference.get();
        } else {
            iKitView = null;
        }
        if (LJII(iKitView)) {
            WebBDXBridge webBDXBridge = this.LIZIZ;
            if (webBDXBridge != null) {
                webBDXBridge.LIZLLL(str, jSONObject);
                return;
            }
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        LynxBDXBridge lynxBDXBridge = this.LIZ;
        if (lynxBDXBridge == null) {
            return;
        }
        lynxBDXBridge.sendJSEvent(str, C785290UkW.LIZIZ(jSONObject));
    }

    @Override // X.InterfaceC1563310qfu
    public final void LIZIZ(Context context, LynxViewBuilder lynxViewBuilder, String str) {
        LynxBDXBridge lynxBDXBridge = new LynxBDXBridge(context, str);
        this.LIZ = lynxBDXBridge;
        lynxBDXBridge.LJI(lynxViewBuilder);
    }

    @Override // X.InterfaceC1563310qfu
    public final void LIZ(Context context, IKitView iKitView, C1521980pbF c1521980pbF) {
        LynxBDXBridge lynxBDXBridge;
        String str;
        if (LJII(iKitView)) {
            if (c1521980pbF == null || (str = c1521980pbF.LIZ) == null) {
                str = "";
            }
            View viewRealView = iKitView.realView();
            if (viewRealView != null) {
                WebView view = (WebView) viewRealView;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(view, "view");
                WebBDXBridge webBDXBridge = new WebBDXBridge(context, str, view, "", null);
                this.LIZIZ = webBDXBridge;
                webBDXBridge.LJFF(new C1519020pWT(""), new C1519000pWR(""), new C1519010pWS(""));
            } else {
                throw new TypeCastException("null cannot be cast to non-null type android.webkit.WebView");
            }
        }
        HybridContext hybridContext = iKitView.getHybridContext();
        hybridContext.putDependency(C0NBH.class, this);
        IBridgeInfoRegistry iBridgeInfoRegistry = (IBridgeInfoRegistry) hybridContext.LIZ(IBridgeInfoRegistry.class);
        if (iBridgeInfoRegistry != null) {
            List<MethodFinder> listLIZ = iBridgeInfoRegistry.LIZ();
            if (listLIZ != null) {
                for (Object obj : listLIZ) {
                    List<MethodFinder> list = this.LIZLLL;
                    if (list != null) {
                        ((ArrayList) list).add(obj);
                    }
                }
            }
            for (Authenticator authenticator : CollectionsKt__CollectionsKt.emptyList()) {
                LynxBDXBridge lynxBDXBridge2 = this.LIZ;
                if (lynxBDXBridge2 != null) {
                    lynxBDXBridge2.addAuthenticator(authenticator, AuthPriority.HIGH);
                }
                WebBDXBridge webBDXBridge2 = this.LIZIZ;
                if (webBDXBridge2 != null) {
                    webBDXBridge2.addAuthenticator(authenticator, AuthPriority.HIGH);
                }
            }
        }
        List<MethodFinder> list2 = this.LIZLLL;
        if (list2 != null) {
            Iterator it = ((ArrayList) list2).iterator();
            while (it.hasNext()) {
                MethodFinder methodFinder = (MethodFinder) it.next();
                LynxBDXBridge lynxBDXBridge3 = this.LIZ;
                if (lynxBDXBridge3 != null) {
                    lynxBDXBridge3.addCustomMethodFinder(methodFinder);
                }
                WebBDXBridge webBDXBridge3 = this.LIZIZ;
                if (webBDXBridge3 != null) {
                    webBDXBridge3.addCustomMethodFinder(methodFinder);
                }
            }
        }
        View viewRealView2 = iKitView.realView();
        if (viewRealView2 == null) {
            Intrinsics.throwNpe();
        }
        if ((viewRealView2 instanceof LynxView) && (lynxBDXBridge = this.LIZ) != null) {
            View viewRealView3 = iKitView.realView();
            if (viewRealView3 == null) {
                Intrinsics.throwNpe();
                throw new TypeCastException("null cannot be cast to non-null type com.lynx.tasm.LynxView");
            }
            lynxBDXBridge.LIZLLL((LynxView) viewRealView3);
        }
        this.LIZJ = new WeakReference<>(iKitView);
    }
}
