package X;

import com.ss.android.ugc.aweme.flow.RefactorStage;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RjI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708090RjI extends RefactorStage {
    public static final C708090RjI LIZ = new C708090RjI();

    public static void LIZ(AbstractC708130RjM pageAction) {
        Intrinsics.checkNotNullParameter(pageAction, "pageAction");
        if (pageAction instanceof C708110RjK) {
            C708110RjK c708110RjK = (C708110RjK) pageAction;
            c708110RjK.LIZ.LIZ(c708110RjK.LIZIZ);
        } else {
            if (pageAction instanceof C708120RjL) {
                ((C708120RjL) pageAction).LIZ.LIZIZ();
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
