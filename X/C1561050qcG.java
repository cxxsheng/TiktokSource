package X;

import com.GlobalProxyLancet;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qcG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561050qcG {
    public static String LIZ() {
        GeckoGlobalConfig.ENVType env;
        GeckoGlobalConfig globalConfig = GeckoGlobalManager.inst().getGlobalConfig();
        if (globalConfig == null || (env = globalConfig.getEnv()) == null) {
            env = GeckoGlobalConfig.ENVType.PROD;
        }
        if (env == GeckoGlobalConfig.ENVType.PROD) {
            return "4ab312f7094810afa84659d3dc6cf0fe";
        }
        return "f17765416fe53315ab7d21f1f45db7b7";
    }

    public static String LIZIZ() {
        GeckoGlobalConfig.ENVType env;
        GeckoGlobalConfig globalConfig = GeckoGlobalManager.inst().getGlobalConfig();
        if (globalConfig == null || (env = globalConfig.getEnv()) == null) {
            env = GeckoGlobalConfig.ENVType.PROD;
        }
        if (env == GeckoGlobalConfig.ENVType.PROD) {
            return "491404b69300c14a41ed45abda53bdd9";
        }
        return "55d47dc8aed0b6662779b2afc7697466";
    }

    public static String LIZJ() {
        GeckoGlobalConfig.ENVType env;
        GeckoGlobalConfig globalConfig = GeckoGlobalManager.inst().getGlobalConfig();
        if (globalConfig == null || (env = globalConfig.getEnv()) == null) {
            env = GeckoGlobalConfig.ENVType.PROD;
        }
        if (env == GeckoGlobalConfig.ENVType.PROD) {
            return "2240075df776751327a0f078f51a39e6";
        }
        return "9348182566307a39c7d3b8f71914abae";
    }

    public static GeckoClient LIZLLL(InterfaceC1561150qcQ interfaceC1561150qcQ) {
        GeckoConfig.Builder builderInvoke = interfaceC1561150qcQ.LIZIZ().invoke();
        builderInvoke.accessKey(LIZ(), LIZJ(), LIZIZ());
        builderInvoke.allLocalAccessKeys(LIZ(), LIZJ(), LIZIZ());
        builderInvoke.resRootDir(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(interfaceC1561150qcQ.getContext()), "offlineX"));
        GeckoClient geckoClientCreate = GeckoClient.create(builderInvoke.build());
        Intrinsics.checkNotNullExpressionValue(geckoClientCreate, "create(geckoConfigBuilder.build())");
        return geckoClientCreate;
    }
}
