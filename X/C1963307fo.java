package X;

import com.bytedance.android.livesdk.utils.ManyAnimator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07fo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1963307fo {
    public static final void LIZ(ManyAnimator.Controller controller) {
        Intrinsics.checkNotNullParameter(controller, "<this>");
        controller.LIZ();
        controller.LIZJ();
    }

    public static final ManyAnimator.Controller LIZIZ(Function1 init, boolean z) {
        Intrinsics.checkNotNullParameter(init, "init");
        ManyAnimator manyAnimator = new ManyAnimator(z);
        init.invoke(manyAnimator);
        return new ManyAnimator.Controller(manyAnimator);
    }
}
