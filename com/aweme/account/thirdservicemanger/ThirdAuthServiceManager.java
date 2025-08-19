package com.aweme.account.thirdservicemanger;

import X.C0VA4;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ThirdAuthServiceManager {
    public static final Lazy<ThirdAuthServiceManager> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS317S0000000_19.get$arr$(4));
    public static boolean LIZJ;
    public final ConcurrentHashMap<String, C0VA4> LIZ = new ConcurrentHashMap<>();

    static {
        if (!LIZJ) {
            LIZJ = true;
            ServiceManager.get();
            Set setCom_aweme_account_thirdservicemanger_BundleActivator = MonsterSingleTon.com_aweme_account_thirdservicemanger_BundleActivator(false);
            Intrinsics.checkExpressionValueIsNotNull(setCom_aweme_account_thirdservicemanger_BundleActivator, "ServiceManager.get().getServices(T::class.java)");
            Iterator it = setCom_aweme_account_thirdservicemanger_BundleActivator.iterator();
            while (it.hasNext()) {
                ((BundleActivator) it.next()).onStart();
            }
        }
    }

    public final boolean LIZ(String thirdPlatform) {
        Intrinsics.checkNotNullParameter(thirdPlatform, "thirdPlatform");
        if (LIZIZ(thirdPlatform) == null) {
            return false;
        }
        return true;
    }

    public final C0VA4 LIZIZ(String thirdPlatform) {
        Intrinsics.checkNotNullParameter(thirdPlatform, "thirdPlatform");
        if (this.LIZ.containsKey(thirdPlatform)) {
            return this.LIZ.get(thirdPlatform);
        }
        return null;
    }

    public final void LIZJ(String thirdPlatform, C0VA4 impl) {
        Intrinsics.checkNotNullParameter(thirdPlatform, "thirdPlatform");
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.LIZ.put(thirdPlatform, impl);
    }
}
