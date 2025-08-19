package X;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18zY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21507718zY {
    public static void LIZ(InterfaceC21506818zP interfaceC21506818zP, Function2<? super Boolean, ? super String, Unit> resultCallback) {
        Intrinsics.checkNotNullParameter(interfaceC21506818zP, "this");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
    }

    public static void LIZJ(InterfaceC21506818zP interfaceC21506818zP, Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(interfaceC21506818zP, "this");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public static void LIZLLL(InterfaceC21506818zP interfaceC21506818zP, String businessData) {
        Intrinsics.checkNotNullParameter(interfaceC21506818zP, "this");
        Intrinsics.checkNotNullParameter(businessData, "businessData");
    }

    public static boolean LIZIZ(InterfaceC21506818zP interfaceC21506818zP, String str) {
        Intrinsics.checkNotNullParameter(interfaceC21506818zP, "this");
        return Intrinsics.areEqual(interfaceC21506818zP.getType(), str);
    }
}
