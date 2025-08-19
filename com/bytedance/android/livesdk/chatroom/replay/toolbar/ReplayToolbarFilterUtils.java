package com.bytedance.android.livesdk.chatroom.replay.toolbar;

import X.C1700406eV;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayToolbarFilterUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static Function1 LIZ() {
        return AFLambdaS355S0000000_3.get$arr$(208);
    }

    public static Function1 LJ() {
        return AFLambdaS355S0000000_3.get$arr$(210);
    }

    public static Function1 LIZIZ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new ALambdaS887S0100000_3(dataCenter, 360);
    }

    public static Function1 LIZJ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new ALambdaS887S0100000_3(dataCenter, 361);
    }

    @JvmStatic
    public static final Function1<C1700406eV, Boolean> LIZLLL(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return AFLambdaS355S0000000_3.get$arr$(209);
    }
}
