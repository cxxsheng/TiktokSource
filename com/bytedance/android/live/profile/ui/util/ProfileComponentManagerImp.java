package com.bytedance.android.live.profile.ui.util;

import X.C787350Unq;
import X.C953710aog;
import X.C954580aq5;
import X.C954840aqV;
import X.InterfaceC953360ao7;
import X.InterfaceC955240ar9;
import com.bytedance.android.live.base.model.user.DslTemplate;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileComponentManagerImp {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(417));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(418));

    public static InterfaceC955240ar9 LIZ(InterfaceC953360ao7 host) {
        DslTemplate dslTemplate;
        Integer value;
        String str;
        NewProfileUser newProfileUserI;
        Intrinsics.checkNotNullParameter(host, "host");
        C954840aqV c954840aqVLIZIZ = host.LIZIZ();
        if (c954840aqVLIZIZ != null && (newProfileUserI = c954840aqVLIZIZ.I()) != null) {
            dslTemplate = newProfileUserI.ecomBottomCardDsl;
        } else {
            dslTemplate = null;
        }
        if ((dslTemplate != null && (str = dslTemplate.template) != null && str.length() > 0) || ((value = C787350Unq.LIZ.getValue()) != null && value.intValue() == 1)) {
            return new C954580aq5(host);
        }
        return new C953710aog(host);
    }
}
