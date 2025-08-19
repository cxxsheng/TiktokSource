package com.bytedance.android.atm.impl.log;

import X.C21428418ml;
import X.InterfaceC21430218n3;
import X.InterfaceC21430618n7;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ALogProxyImpl implements InterfaceC21430618n7 {
    public static final ALogProxyImpl LIZJ = new ALogProxyImpl();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(25));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(26));

    public static void LIZ(String tag, String msg) {
        InterfaceC21430218n3 interfaceC21430218n3;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (((Boolean) LIZ.getValue()).booleanValue() && (interfaceC21430218n3 = C21428418ml.LIZIZ) != null) {
            interfaceC21430218n3.error(tag, msg);
        }
    }

    public static void LIZIZ(String tag, String msg) {
        InterfaceC21430218n3 interfaceC21430218n3;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (((Boolean) LIZ.getValue()).booleanValue() && (interfaceC21430218n3 = C21428418ml.LIZIZ) != null) {
            interfaceC21430218n3.info(tag, msg);
        }
    }
}
