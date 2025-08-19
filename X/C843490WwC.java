package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WwC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843490WwC extends AbstractC843600WwN {
    public static final C843490WwC LIZ = new C843490WwC();

    @Override // X.AbstractC843600WwN
    public final boolean LIZ(C843460Ww9 currentTip, C843460Ww9 newTip) {
        Intrinsics.checkNotNullParameter(currentTip, "currentTip");
        Intrinsics.checkNotNullParameter(newTip, "newTip");
        if (currentTip.LIZIZ.getPriority() >= newTip.LIZIZ.getPriority()) {
            return true;
        }
        return false;
    }
}
