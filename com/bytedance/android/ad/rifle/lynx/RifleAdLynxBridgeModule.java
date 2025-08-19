package com.bytedance.android.ad.rifle.lynx;

import X.C1516040pRf;
import X.C1544500qBZ;
import X.RunnableC1508090pEq;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.ad.rifle.RifleAdExecutors;
import com.bytedance.ies.android.base.runtime.depend.IThreadPoolExecutorDepend;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes26.dex */
public final class RifleAdLynxBridgeModule extends LynxModule {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final C1516040pRf Companion;
    public final Lazy bridgeRegistry$delegate;
    public final XContextProviderFactory contextProvider;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0pRf] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RifleAdLynxBridgeModule.class), "bridgeRegistry", "getBridgeRegistry()Lcom/bytedance/android/ad/rifle/lynx/RifleAdLiteBridgeRegistry;");
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Object() { // from class: X.0pRf
        };
    }

    public final RifleAdLiteBridgeRegistry getBridgeRegistry() {
        Lazy lazy = this.bridgeRegistry$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (RifleAdLiteBridgeRegistry) lazy.getValue();
    }

    public RifleAdLynxBridgeModule(Context context, Object obj) {
        super(context, obj);
        this.contextProvider = (XContextProviderFactory) (obj instanceof XContextProviderFactory ? obj : null);
        this.bridgeRegistry$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 4));
    }

    private final void execute(Runnable runnable, boolean z) {
        Executor normalThreadExecutor;
        if (z) {
            RifleAdExecutors.LIZLLL.getClass();
            RifleAdExecutors.LIZJ.execute(runnable);
            return;
        }
        RifleAdExecutors.LIZLLL.getClass();
        IThreadPoolExecutorDepend iThreadPoolExecutorDepend = C1544500qBZ.LJFF;
        if (iThreadPoolExecutorDepend == null || (normalThreadExecutor = iThreadPoolExecutorDepend.getNormalThreadExecutor()) == null) {
            Lazy lazy = RifleAdExecutors.LIZIZ;
            KProperty[] kPropertyArr = RifleAdExecutors.LIZ;
            normalThreadExecutor = (Executor) lazy.getValue();
        }
        normalThreadExecutor.execute(runnable);
    }

    @LynxMethod
    public final void call(String str, ReadableMap readableMap, Callback callback) {
        ReadableMap map;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/android/ad/rifle/lynx/RifleAdLynxBridgeModule", "call", "(Ljava/lang/String;Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"}, str, readableMap, callback)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            lynxBridgeHook.hookReturn(null);
            return;
        }
        if (readableMap.hasKey("data")) {
            map = readableMap.getMap("data");
        } else {
            map = readableMap;
        }
        boolean z = map.getBoolean("useUIThread", true);
        RifleAdLiteBridgeRegistry bridgeRegistry = getBridgeRegistry();
        if (bridgeRegistry != null) {
            bridgeRegistry.flushPendingBridge();
        }
        execute(new RunnableC1508090pEq(this, readableMap, str, callback), z);
        lynxBridgeHook.hookReturn(null);
    }
}
