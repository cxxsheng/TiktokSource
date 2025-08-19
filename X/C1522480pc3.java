package X;

import com.bytedance.ies.argus.aspect.eventCenter.BaseEventCenter;
import com.bytedance.ies.argus.bean.ArgusContainerAspect;
import com.bytedance.ies.argus.bean.ArgusContainerType;
import com.bytedance.ies.argus.bean.ArgusJSBCallVerifyReason;
import com.bytedance.ies.argus.bean.AspectContext;
import com.bytedance.ies.argus.repository.ArgusConfigManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthBridgeAccess;
import com.bytedance.sdk.xbridge.cn.protocol.auth.Authenticator;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pc3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522480pc3 implements Authenticator {
    public final C1524450pfE LIZ;

    public C1522480pc3(C1524450pfE authVerifier) {
        Intrinsics.checkNotNullParameter(authVerifier, "authVerifier");
        this.LIZ = authVerifier;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.auth.Authenticator
    public final C1520960pZb doAuth(BaseBridgeCall<?> call, IDLXBridgeMethod method) {
        C1524030peY c1524030peYLIZIZ;
        String str;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(method, "method");
        if (call.LIZJ() == PlatformType.LYNX) {
            String name = method.getName();
            C1518970pWO c1518970pWO = AuthBridgeAccess.Companion;
            String value = method.getAccess().getValue();
            c1518970pWO.getClass();
            AuthBridgeAccess authBridgeAccessLIZ = C1518970pWO.LIZ(value);
            String namespace = call.getNamespace();
            ArgusContainerType argusContainerType = ArgusContainerType.LYNX;
            call.LIZLLL();
            C1522460pc1 c1522460pc1 = new C1522460pc1(name, authBridgeAccessLIZ, namespace, argusContainerType);
            C1524450pfE c1524450pfE = this.LIZ;
            c1524450pfE.getClass();
            Lazy<ArgusConfigManager> lazy = ArgusConfigManager.LJIIJJI;
            ArgusConfigManager argusConfigManagerLIZ = C1522490pc4.LIZ();
            InterfaceC1524380pf7 interfaceC1524380pf7 = ArgusContainerAspect.JSB_CALL;
            String str2 = null;
            if (argusConfigManagerLIZ.LIZ(interfaceC1524380pf7)) {
                c1524030peYLIZIZ = new C1524030peY(null, 3);
                C1524030peY.LJFF(c1524030peYLIZIZ, ArgusJSBCallVerifyReason.RECOVERY_DISABLE_LYNX_JSB_AUTH, null, 6);
            } else {
                BaseEventCenter.VerifyHandler verifyHandlerLJ = c1524450pfE.LJ(interfaceC1524380pf7, c1522460pc1);
                AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext = verifyHandlerLJ.LIZIZ;
                aspectContext.LJ = false;
                AspectContext.Companion.TraceType traceType = AspectContext.Companion.TraceType.ASPECT_VERIFY;
                aspectContext.LIZJ(traceType, AspectContext.Companion.TraceStage.START, null);
                AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext2 = verifyHandlerLJ.LIZIZ;
                verifyHandlerLJ.LIZIZ();
                c1524450pfE.LIZIZ(aspectContext2);
                verifyHandlerLJ.LIZIZ.LIZJ(traceType, AspectContext.Companion.TraceStage.END, null);
                verifyHandlerLJ.LIZ(null);
                c1524030peYLIZIZ = verifyHandlerLJ.LIZIZ();
            }
            if (c1524030peYLIZIZ.LIZIZ()) {
                call.LJIIIZ = -1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("not authorized by LynxAuthenticator, reason: ");
                sb.append(c1524030peYLIZIZ.LIZLLL);
                String strRelease = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                call.LJIIJ = strRelease;
            }
            C1520960pZb c1520960pZb = new C1520960pZb(c1524030peYLIZIZ.LIZJ(), false, null, null, null, 62);
            C1522470pc2 c1522470pc2 = c1524030peYLIZIZ.LIZIZ;
            if (c1522470pc2 != null) {
                str = c1522470pc2.LIZJ;
            } else {
                str = null;
            }
            c1520960pZb.LJIIJJI = str;
            if (c1522470pc2 != null) {
                str2 = c1522470pc2.LIZLLL;
            }
            c1520960pZb.LJIIJ = str2;
            c1520960pZb.LJFF = false;
            return c1520960pZb;
        }
        return new C1520960pZb(true, false, null, null, null, 62);
    }
}
