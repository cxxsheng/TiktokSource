package androidx.compose.foundation;

import X.C388180F3t;
import X.InterfaceC387190Ezy;
import android.os.Build;
import kotlin.jvm.internal.AFLambdaS472S0000000_8;

/* loaded from: classes54.dex */
public final class AndroidOverscroll_androidKt {
    public static final InterfaceC387190Ezy LIZ;

    static {
        InterfaceC387190Ezy interfaceC387190EzyLIZ;
        if (Build.VERSION.SDK_INT >= 31) {
            interfaceC387190EzyLIZ = C388180F3t.LIZ(C388180F3t.LIZ(InterfaceC387190Ezy.LIZ, AFLambdaS472S0000000_8.get$arr$(0)), AFLambdaS472S0000000_8.get$arr$(1));
        } else {
            interfaceC387190EzyLIZ = InterfaceC387190Ezy.LIZ;
        }
        LIZ = interfaceC387190EzyLIZ;
    }
}
