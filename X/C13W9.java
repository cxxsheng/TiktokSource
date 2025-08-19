package X;

import com.bytedance.aweme.smart_client_api.SmartClientLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;

/* renamed from: X.13W9, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13W9 {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;

    /* JADX WARN: Type inference failed for: r0v8, types: [T, kotlin.Unit] */
    public static void LIZ() {
        if (LIZ) {
            return;
        }
        LIZ = true;
        SmartClientLog.INSTANCE.i("BusinessTasks", "beforeSetup");
        ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
        if (iCommerceServiceCreateICommerceServicebyMonsterPlugin != null) {
            iCommerceServiceCreateICommerceServicebyMonsterPlugin.registerPitayaPredictEnterMall();
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin2 = CommerceService.createICommerceServicebyMonsterPlugin(false);
        if (iCommerceServiceCreateICommerceServicebyMonsterPlugin2 != null) {
            iCommerceServiceCreateICommerceServicebyMonsterPlugin2.registerPitayaGrassEvent();
        }
        FamiliarTabService.INSTANCE.getLandingService().registerFamiliarPitayaCenter();
    }

    public static void LIZIZ(boolean z) {
        if (LJ) {
            return;
        }
        LJ = true;
        SmartClientLog smartClientLog = SmartClientLog.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSetup success = ");
        sb.append(z);
        smartClientLog.i("BusinessTasks", StringBuilderCache.release(sb));
    }
}
