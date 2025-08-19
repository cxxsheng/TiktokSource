package com.bytedance.android.livesdk.interactivity.api.publicscreen.utils;

import X.C1589890rMm;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;

/* loaded from: classes27.dex */
public final class PsMsgAggregateABUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(283));

    public static C1589890rMm LIZIZ() {
        return (C1589890rMm) LIZ.getValue();
    }

    @JvmStatic
    public static final boolean LIZ(DataCenter dataCenter) {
        if (!LIZJ(dataCenter) && !LIZLLL(dataCenter)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZJ(DataCenter dataCenter) {
        if (dataCenter == null || !LJ(dataCenter) || LIZIZ().LIZIZ() != 1) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZLLL(DataCenter dataCenter) {
        if (dataCenter != null && LJ(dataCenter) && LIZIZ().LIZIZ() == 2) {
            return true;
        }
        return false;
    }

    public static boolean LJ(DataCenter dataCenter) {
        if (dataCenter != null) {
            IRoom iRoom = DataCenterMiddlewareExKt.LIZ;
            if ((DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false) || (!DataCenterMiddlewareExKt.isMiddlewareMergeVSRoom(dataCenter) && !DataCenterMiddlewareExKt.LIZJ(dataCenter))) && !DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
