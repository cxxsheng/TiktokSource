package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ET7, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ET7 implements C1ET9 {
    @Override // X.C1ET9
    public final int LIZ(int i) {
        return i + 1;
    }

    @Override // X.C1ET9
    public final CharSequence LIZIZ(int i, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        return charSequence.subSequence(0, i + 1);
    }
}
