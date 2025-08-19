package X;

import android.content.Context;
import com.bytedance.android.anniex.ability.service.IAnnieXContextProvider;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pbC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521950pbC {
    public static boolean LIZ(Context context, String bid, String tag) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (C1534980pwD.LIZJ) {
            return true;
        }
        C1534980pwD.LIZJ = true;
        if (IConditionCallKt.enableFlowPageAnnieInitFix()) {
            AnnieX.INSTANCE.getClass();
            IAnnieXContextProvider iAnnieXContextProvider = (IAnnieXContextProvider) AnnieX.LJI(IAnnieXContextProvider.class, bid);
            if ((iAnnieXContextProvider != null || (iAnnieXContextProvider = (IAnnieXContextProvider) ServiceCenter.Companion.instance().get(bid, IAnnieXContextProvider.class)) != null) && iAnnieXContextProvider.LJIIJ(bid)) {
                HybridLogger.INSTANCE.i(tag, "initAnnieXCardBizEnv success or bid != webcast", null, null);
            } else {
                HybridLogger.INSTANCE.i(tag, "initAnnieXCardBizEnv failed", null, null);
                return false;
            }
        }
        if (context == null) {
            HybridLogger.INSTANCE.i(tag, "BulletSdk.ensureDefaultBidReady failed, message = context is null", null, null);
            return false;
        }
        AnnieX.INSTANCE.ensureLynxInitialized(context);
        try {
            BulletSdk.INSTANCE.ensureDefaultBidReady(context);
            HybridLogger.INSTANCE.i(tag, "BulletSdk.ensureDefaultBidReady success", null, null);
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann1.con.ui.ann90", "tryInitAnnieXIfNeed$anniex_release", "java/lang/Throwable", ProfileManager.VERSION);
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BulletSdk.ensureDefaultBidReady failed, message = ");
            sb.append(th.getMessage());
            hybridLogger.i(tag, StringBuilderCache.release(sb), null, null);
            return false;
        }
    }
}
