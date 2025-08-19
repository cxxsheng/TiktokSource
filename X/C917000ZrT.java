package X;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZrT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917000ZrT {
    @JvmStatic
    public static AbstractC917010ZrU LIZ(String str) {
        C916990ZrS c916990ZrS = C916990ZrS.LIZJ;
        if (!Intrinsics.areEqual(str, "default")) {
            C917030ZrW c917030ZrW = C917030ZrW.LIZJ;
            if (!Intrinsics.areEqual(str, "desc_interact_anchor")) {
                C917020ZrV c917020ZrV = C917020ZrV.LIZJ;
                if (!Intrinsics.areEqual(str, "all")) {
                    return null;
                }
                return c917020ZrV;
            }
            return c917030ZrW;
        }
        return c916990ZrS;
    }
}
