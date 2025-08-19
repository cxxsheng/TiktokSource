package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GVS, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GVS {
    public final Function0<Unit> LIZ;

    public C1GVS(Function0<Unit> successCallback) {
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        this.LIZ = successCallback;
    }
}
