package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.settings.EnableAdComponentShouldLoadCacheAB;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aBM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C929330aBM {
    public static boolean LIZIZ(InterfaceC929340aBN interfaceC929340aBN) {
        String componentName = interfaceC929340aBN.toString();
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        try {
            HashMap<String, Boolean> map = C2007007mr.LIZ;
            if (map.containsKey(componentName)) {
                Boolean bool = map.get(componentName);
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            }
            boolean zContains = ComponentTraceConfig.LIZ().LJFF().contains(componentName);
            map.put(componentName, Boolean.valueOf(zContains));
            return zContains;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ba.com3.com268", "gcom2shorec", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LIZ(InterfaceC929340aBN interfaceC929340aBN, C146D provider) {
        Object objCreateFailure;
        boolean zShouldLoadFromDataProvider;
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (((Number) EnableAdComponentShouldLoadCacheAB.LIZ.getValue()).intValue() == 1) {
            try {
                Aweme aweme = provider.getAweme();
                if (aweme != null) {
                    Boolean bool = interfaceC929340aBN.getShouldLoadStatusCache().get(aweme);
                    if (bool == null) {
                        zShouldLoadFromDataProvider = interfaceC929340aBN.shouldLoadFromDataProvider(provider);
                        interfaceC929340aBN.getShouldLoadStatusCache().put(aweme, Boolean.valueOf(zShouldLoadFromDataProvider));
                    } else {
                        zShouldLoadFromDataProvider = bool.booleanValue();
                    }
                } else {
                    zShouldLoadFromDataProvider = interfaceC929340aBN.shouldLoadFromDataProvider(provider);
                }
                objCreateFailure = Boolean.valueOf(zShouldLoadFromDataProvider);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ba.com3.iad", "sholo", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = Boolean.valueOf(interfaceC929340aBN.shouldLoadFromDataProvider(provider));
            }
            return ((Boolean) objCreateFailure).booleanValue();
        }
        return interfaceC929340aBN.shouldLoadFromDataProvider(provider);
    }
}
