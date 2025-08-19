package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WwE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843510WwE extends AbstractC843600WwN {
    public static final C843510WwE LIZ = new C843510WwE();

    @Override // X.AbstractC843600WwN
    public final boolean LIZ(C843460Ww9 currentTip, C843460Ww9 newTip) {
        Intrinsics.checkNotNullParameter(currentTip, "currentTip");
        Intrinsics.checkNotNullParameter(newTip, "newTip");
        if (!C843500WwD.LIZ.LIZ(currentTip, newTip) && currentTip.LIZIZ != newTip.LIZIZ) {
            return false;
        }
        return true;
    }
}
