package X;

import android.graphics.ComposePathEffect;
import android.graphics.PathEffect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ETh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C369340ETh {
    public static final float LIZ = (float) 0.017453292519943295d;

    public static final long LIZLLL(List<Float> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return C0EX3.LIZ(list.get(0).floatValue(), list.get(1).floatValue());
    }

    public static final int LIZIZ(float f, float f2) {
        boolean z;
        int i = (int) f;
        int i2 = (int) f2;
        int i3 = i / i2;
        if ((i ^ i2) >= 0) {
            z = true;
        } else {
            z = false;
        }
        int i4 = i % i2;
        if (!z && i4 != 0) {
            i3--;
        }
        return i - (i2 * i3);
    }

    public static final void LIZ(InterfaceC369350ETi interfaceC369350ETi, C369400ETn effect) {
        Intrinsics.checkNotNullParameter(interfaceC369350ETi, "<this>");
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (interfaceC369350ETi.LJ() == null) {
            interfaceC369350ETi.LIZLLL(effect);
            return;
        }
        C369420ETp c369420ETp = InterfaceC369410ETo.LIZ;
        InterfaceC369410ETo interfaceC369410EToLJ = interfaceC369350ETi.LJ();
        Intrinsics.checkNotNull(interfaceC369410EToLJ);
        c369420ETp.getClass();
        Intrinsics.checkNotNull(effect, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidPathEffect");
        PathEffect pathEffect = effect.LIZIZ;
        Intrinsics.checkNotNull(interfaceC369410EToLJ, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidPathEffect");
        interfaceC369350ETi.LIZLLL(new C369400ETn(new ComposePathEffect(pathEffect, ((C369400ETn) interfaceC369410EToLJ).LIZIZ)));
    }

    public static final float LIZJ(float f, float f2, float f3, int i) {
        float f4 = (i + (f / 30.0f)) % 12.0f;
        return f3 - ((f2 * Math.min(f3, 1.0f - f3)) * Math.max(-1.0f, Math.min(f4 - 3, Math.min(9 - f4, 1.0f))));
    }
}
