package X;

import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdHotStartActivityCreateAB;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.InnerService;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18T4, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18T4 implements C18T0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.18Su] */
    /* JADX WARN: Type inference failed for: r4v3 */
    @Override // X.C18T0
    public final C21330518Su LIZ(C21330618Sv interceptorContext) {
        Activity activity;
        boolean z;
        Activity activity2;
        InterfaceC21628319du mainPageAbility;
        Aweme selectedAwemeInCurTab;
        Intrinsics.checkNotNullParameter(interceptorContext, "interceptorContext");
        InnerService innerService = InnerService.LIZIZ;
        WeakReference<Activity> weakReference = innerService.LIZ().LJIIIIZZ;
        T c21330518Su = 0;
        c21330518Su = 0;
        if ((weakReference == null || weakReference.get() == null) && !interceptorContext.LJII) {
            return new C21330518Su(21001, 10014, "main activity null");
        }
        if (interceptorContext.LJFF) {
            if (C1005890cAq.LIZ(interceptorContext.LIZ)) {
                return new C21330518Su(1002, 8, "filter no in  mainPageOnFeed页");
            }
        } else if (!innerService.LIZ().LJI) {
            return new C21330518Su(1002, 8, "filter no in  mainPageOnFeed页");
        }
        if (!interceptorContext.LIZIZ && (mainPageAbility = EzHomePage.INSTANCE.getMainPageAbility()) != null && (selectedAwemeInCurTab = mainPageAbility.getSelectedAwemeInCurTab()) != null && !selectedAwemeInCurTab.isEnableTopView()) {
            return new C21330518Su(1003, 10, "filtercurrentAwemeEnableTopView");
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            C1279030jHO c1279030jHOLIZ = innerService.LIZ();
            if (!c1279030jHOLIZ.LIZIZ) {
                WeakReference<Activity> weakReference2 = c1279030jHOLIZ.LJII;
                if (weakReference2 != null) {
                    activity = weakReference2.get();
                } else {
                    activity = null;
                }
                if (SplashAdHotStartActivityCreateAB.LIZ() && activity == null) {
                    WeakReference<Activity> weakReference3 = c1279030jHOLIZ.LJIIIIZZ;
                    if (weakReference3 != null) {
                        activity2 = weakReference3.get();
                    } else {
                        activity2 = null;
                    }
                    z = activity2 instanceof AppMonitor.IHomeActivity;
                } else {
                    z = activity instanceof AppMonitor.IHomeActivity;
                }
                if (!z) {
                    c21330518Su = new C21330518Su(21002, 10004, "hot start not home activity");
                }
            }
            callResult.value = c21330518Su;
        }
        C21330518Su c21330518Su2 = (C21330518Su) callScope.getCallResult().value;
        if (c21330518Su2 != null) {
            return c21330518Su2;
        }
        return new C21330518Su();
    }
}
