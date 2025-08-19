package X;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BSp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209441BSp extends C1AK9<C1016980cSj> {
    @Override // X.C1AK9
    public final boolean LIZIZ(C1016980cSj c1016980cSj, C1016980cSj c1016980cSj2) {
        C1016980cSj old = c1016980cSj;
        C1016980cSj c1016980cSj3 = c1016980cSj2;
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(c1016980cSj3, "new");
        Bundle bundle = c1016980cSj3.LIZJ;
        if ((bundle == null || !bundle.getBoolean("forceNotifyObserver")) && Intrinsics.areEqual(old.LIZ, c1016980cSj3.LIZ) && Intrinsics.areEqual(old.LIZIZ, c1016980cSj3.LIZIZ)) {
            return true;
        }
        return false;
    }
}
