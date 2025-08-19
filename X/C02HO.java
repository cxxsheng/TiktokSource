package X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.02HO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02HO {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZ(float f, Function0 function0) {
        if (Float.isNaN(f) || Float.isInfinite(f)) {
            return ((Number) function0.invoke()).floatValue();
        }
        return f;
    }
}
