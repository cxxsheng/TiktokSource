package com.bytedance.android.ec.store.product;

import X.C0NRZ;
import com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;

/* loaded from: classes7.dex */
public final class ECStoreValuePreloader {
    public static final HashMap<Integer, ECStoreValuePreloader> LIZIZ = new HashMap<>();
    public boolean LIZ;

    public ECStoreValuePreloader() {
        new ConcurrentHashMap();
    }

    public final void LIZ() {
        if (this.LIZ) {
            return;
        }
        this.LIZ = true;
        Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
        ECTaskManager eCTaskManagerLIZ = C0NRZ.LIZ();
        AFLambdaS311S0000000_14 aFLambdaS311S0000000_14 = AFLambdaS311S0000000_14.get$arr$(111);
        eCTaskManagerLIZ.getClass();
        ECTaskManager.LIZJ(aFLambdaS311S0000000_14);
    }
}
