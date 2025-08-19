package com.bytedance.android.livesdk.chatroom.utils.uhdLogin;

import X.C1724206iL;
import X.C2407881J7v;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class UhdLoginManager {
    public static final HashMap<Integer, C2407881J7v> LIZ = new HashMap<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(191));
    public static final C1724206iL LIZJ;

    static {
        Object value = SettingKeyUtils.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZJ = (C1724206iL) value;
    }

    @JvmStatic
    public static final void LIZ() {
        ALogger.i("UhdLoginTimerManager", "Release all timers when manager is destroyed");
        Collection<C2407881J7v> collectionValues = LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        LIZ.clear();
    }
}
