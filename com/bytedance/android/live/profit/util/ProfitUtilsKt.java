package com.bytedance.android.live.profit.util;

import X.C1486800ogV;
import X.C17PT;
import X.C21397418hl;
import X.C658270Pl8;
import X.InterfaceC1486810ogW;
import Y.AFunctionS474S0100000_42;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.ALambdaS40S0500000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes39.dex */
public final class ProfitUtilsKt {
    public static final Observable<Integer> LIZIZ(String anchorId) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        C17PT c17pt = (C17PT) C658270Pl8.LIZ(C17PT.class);
        IBaseUser currentUser = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser();
        Ref.LongRef longRef = new Ref.LongRef();
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        HashMap map = new HashMap();
        map.put("target_uid", currentUser.getIdString());
        map.put("request_from", "short_touch_temp_status");
        map.put("sec_target_uid", currentUser.getSecUid());
        map.put("anchor_id", anchorId);
        ObservableCompat observableCompat = ObservableCompat.LIZ;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        observableCompat.getClass();
        Observable observableFlatMap = ObservableCompat.LIZJ(2L, timeUnit).flatMap(new AFunctionS474S0100000_42(new ALambdaS40S0500000_42(c17pt, (C17PT) map, (HashMap<String, String>) intRef, (Ref.IntRef) longRef, (Ref.LongRef) intRef2, (Ref.IntRef) 0), 1));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return RxUtilKt.LJ(observableFlatMap);
    }

    public static C21397418hl LIZ(Function0 onStart, Function0 onEnd, boolean z, int i) {
        boolean z2;
        if ((i & 1) != 0) {
            onStart = AFLambdaS341S0000000_43.get$arr$(57);
        }
        if ((i & 2) != 0) {
            onEnd = AFLambdaS341S0000000_43.get$arr$(58);
        }
        if ((i & 4) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        return new C21397418hl(onStart, onEnd, z2, z);
    }
}
