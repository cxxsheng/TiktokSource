package X;

import android.util.ArrayMap;
import com.ss.android.ugc.aweme.experiment.ColdCacheLaunchOptAB;
import com.ss.android.ugc.aweme.experiment.IMInitOptAB;
import com.ss.android.ugc.aweme.launch.ColdCacheLaunchHelper;
import com.ss.android.ugc.aweme.launch.DelayWorkManager;
import com.ss.android.ugc.aweme.launch.IMInitOptManager;
import com.ss.android.ugc.aweme.service.IPerfService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iEW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238810iEW {
    @JvmStatic
    public static final void LIZ(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        Object obj3 = null;
        if (z) {
            obj2 = obj;
        } else {
            obj2 = null;
        }
        Lazy lazy = ColdCacheLaunchHelper.LIZ;
        if (((C1238850iEa) ColdCacheLaunchOptAB.LIZIZ.getValue()).LIZIZ()) {
            IPerfService.Companion.getClass();
            if (IPerfService.Companion.LIZ().hasAvailableLaunchCache() && C1238790iEU.LIZ() && Intrinsics.areEqual("homepage_hot", obj2) && ColdCacheLaunchOptAB.LIZLLL(2)) {
                ColdCacheLaunchHelper.LIZ(2, new Runnable() { // from class: X.0iEV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1238790iEU.LIZJ();
                    }
                });
            }
        }
        if (z) {
            obj3 = obj;
        }
        IMInitOptManager iMInitOptManager = IMInitOptManager.LIZ;
        if ((((C1238820iEX) IMInitOptAB.LIZIZ.getValue()).LIZIZ() & 4) > 0 && Intrinsics.areEqual("homepage_hot", obj3)) {
            ArrayMap<Integer, Boolean> arrayMap = IMInitOptManager.LIZIZ;
            Boolean bool = arrayMap.get(1);
            Boolean bool2 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool, bool2)) {
                synchronized (arrayMap) {
                    if (Intrinsics.areEqual(arrayMap.get(1), bool2)) {
                        return;
                    }
                    arrayMap.put(1, bool2);
                    final DelayWorkManager.GroupWork groupWorkLJFF = IMInitOptManager.LIZ().LJFF("config_preload");
                    if (groupWorkLJFF != null) {
                        long jLIZ = IMInitOptAB.LIZ("first_frame");
                        if (jLIZ > 0) {
                            IMInitOptManager.LIZ().LIZJ(jLIZ, new Runnable() { // from class: X.0iEZ
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    IMInitOptManager.LIZ().LJ(groupWorkLJFF);
                                }
                            });
                        } else {
                            IMInitOptManager.LIZ().LJ(groupWorkLJFF);
                        }
                    }
                }
            }
        }
    }
}
