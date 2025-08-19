package com.bytedance.android.livesdk.chatroom.helper;

import X.C1627510sLS;
import X.C951570alE;
import X.InterfaceC1702406ep;
import com.bytedance.live.datacontext.ConstantMemberConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DataContextExtKt {
    public static final <T> C951570alE<InterfaceC1702406ep<T>> LIZ(C1627510sLS c1627510sLS, String name, Function1<? super ConstantMemberConfig<T>, Unit> config) {
        Intrinsics.checkNotNullParameter(c1627510sLS, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(config, "config");
        ConstantMemberConfig constantMemberConfig = new ConstantMemberConfig(c1627510sLS.Yk1(), AFLambdaS330S0000000_32.get$arr$(59));
        config.invoke(constantMemberConfig);
        return new C951570alE<>(new LazyConstantNullable(name, constantMemberConfig));
    }
}
