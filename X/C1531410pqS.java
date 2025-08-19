package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.env.api.AccessKeyType;
import com.bytedance.env.api.EnvManager;
import com.bytedance.env.api.GeckoConfig;
import com.bytedance.forest.Forest;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.model.ForestEnvData;
import com.bytedance.forest.model.ForestEnvType;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0pqS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531410pqS {
    public static final ForestEnvData LIZIZ(C1531300pqH c1531300pqH) {
        ForestEnvType forestEnvType;
        int i = C1531440pqV.LIZIZ[c1531300pqH.LIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                forestEnvType = ForestEnvType.PPE;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            forestEnvType = ForestEnvType.BOE;
        }
        return new ForestEnvData(forestEnvType, c1531300pqH.LIZIZ);
    }

    public static final String LIZ(String str) {
        AccessKeyType accessKeyType;
        int i;
        ForestEnvData forestEnvData;
        Intrinsics.checkNotNullParameter(str, "<this>");
        ForestEnvData forestEnvDataLIZIZ = null;
        if (StringsKt__StringsJVMKt.startsWith$default(str, "http://", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null)) {
            ResourceLoader resourceLoader = ResourceLoader.INSTANCE;
            if (resourceLoader.isDebug()) {
                try {
                    GeckoConfig geckoConfigLIZ = C1223200hpL.LIZ();
                    if (geckoConfigLIZ != null) {
                        accessKeyType = geckoConfigLIZ.getAccessKeyType();
                    } else {
                        accessKeyType = null;
                    }
                    if (accessKeyType == null) {
                        i = -1;
                    } else {
                        i = C1531440pqV.LIZ[accessKeyType.ordinal()];
                    }
                    if (i != -1) {
                        if (i != 1) {
                            if (i == 2) {
                                forestEnvData = new ForestEnvData(ForestEnvType.BOE, EnvManager.Companion.getService().getGeckoConfig().getEnvLane());
                            }
                        } else {
                            forestEnvData = new ForestEnvData(ForestEnvType.PPE, EnvManager.Companion.getService().getGeckoConfig().getEnvLane());
                        }
                        forestEnvDataLIZIZ = forestEnvData;
                    } else {
                        C1531300pqH resourceLoaderEnvData = resourceLoader.getResourceLoaderEnvData();
                        if (resourceLoaderEnvData != null) {
                            forestEnvDataLIZIZ = LIZIZ(resourceLoaderEnvData);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.for2.for68", "aenvpfocdnmulve", "java/lang/Throwable", ProfileManager.VERSION);
                    C1531300pqH resourceLoaderEnvData2 = ResourceLoader.INSTANCE.getResourceLoaderEnvData();
                    if (resourceLoaderEnvData2 != null) {
                        forestEnvDataLIZIZ = LIZIZ(resourceLoaderEnvData2);
                    }
                }
                Forest.Companion.injectEnv(forestEnvDataLIZIZ);
                return GeckoXAdapter.Companion.addCommonParamsForCDNMultiVersionURL(str);
            }
        }
        return str;
    }
}
