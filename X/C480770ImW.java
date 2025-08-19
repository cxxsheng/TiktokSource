package X;

import com.bytedance.bdp.app.interactgame.biz.control.usecase.InteractIndependentStartUseCase;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ImW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480770ImW {
    public static InteractIndependentStartUseCase LIZ(WeakReference weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "<this>");
        InteractIndependentStartUseCase interactIndependentStartUseCase = (InteractIndependentStartUseCase) weakReference.get();
        if (interactIndependentStartUseCase != null && !interactIndependentStartUseCase.b.isReleased()) {
            return interactIndependentStartUseCase;
        }
        return null;
    }
}
