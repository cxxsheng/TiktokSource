package X;

import Y.AObjectS17S0000000_8;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;

/* renamed from: X.0EUd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C369560EUd {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(46));

    public static final boolean LIZ(JsonElement jsonElement) {
        boolean z;
        if (jsonElement != null && !(jsonElement instanceof JsonNull)) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }
}
