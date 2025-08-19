package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WwD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843500WwD extends AbstractC843600WwN {
    public static final C843500WwD LIZ = new C843500WwD();

    @Override // X.AbstractC843600WwN
    public final boolean LIZ(C843460Ww9 currentTip, C843460Ww9 newTip) {
        Intrinsics.checkNotNullParameter(currentTip, "currentTip");
        Intrinsics.checkNotNullParameter(newTip, "newTip");
        if (newTip.LIZIZ.getPriority() > currentTip.LIZIZ.getPriority()) {
            return true;
        }
        return false;
    }
}
