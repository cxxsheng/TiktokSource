package X;

import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostExternalStorageDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDependV2;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostPermissionDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostPureNetworkDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostRouterDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.bytedance.sdk.xbridge.cn.runtime.utils.XDefaultHostNetworkDependImpl;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KVJ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KVJ {
    public static final /* synthetic */ int LIZ = 0;

    public static IHostExternalStorageDepend LIZIZ() {
        XBaseRuntime.INSTANCE.getClass();
        return XBaseRuntime.LJIILL;
    }

    public static IHostNetworkDependV2 LIZLLL() {
        XBaseRuntime.INSTANCE.getClass();
        return XBaseRuntime.LJIIJ;
    }

    public static IHostRouterDepend LJI() {
        XBaseRuntime.INSTANCE.getClass();
        return XBaseRuntime.LJII;
    }

    public static IHostNetworkDepend LIZJ() {
        XBaseRuntime.INSTANCE.getClass();
        IHostNetworkDepend iHostNetworkDepend = XBaseRuntime.LJIIIZ;
        if (iHostNetworkDepend == null) {
            return new XDefaultHostNetworkDependImpl();
        }
        return iHostNetworkDepend;
    }

    public static IHostNetworkDepend LJFF() {
        XBaseRuntime.INSTANCE.getClass();
        IHostPureNetworkDepend iHostPureNetworkDepend = XBaseRuntime.LJIIJJI;
        if (iHostPureNetworkDepend == null) {
            return new XDefaultHostNetworkDependImpl();
        }
        return iHostPureNetworkDepend;
    }

    public static ExecutorService LIZ() {
        XBaseRuntime.INSTANCE.getClass();
        ExecutorService normalThreadExecutor = XBaseRuntime.LIZIZ().getNormalThreadExecutor();
        if (normalThreadExecutor == null) {
            ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
            Intrinsics.checkNotNullExpressionValue(normalExecutor, "getNormalExecutor()");
            return normalExecutor;
        }
        return normalThreadExecutor;
    }

    public static IHostPermissionDepend LJ(IBDXBridgeContext bridgeContext) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        XBaseRuntime.INSTANCE.getClass();
        return XBaseRuntime.LJIIL;
    }

    public static IHostStyleUIDepend LJII(IBDXBridgeContext bridgeContext) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        XBaseRuntime.INSTANCE.getClass();
        return XBaseRuntime.LJI;
    }
}
