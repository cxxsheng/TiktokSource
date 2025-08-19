package X;

import com.ss.android.ugc.aweme.im.sdk.module.session.rips.IMModifyConLifeExperiment;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yFb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1854520yFb {
    public static final void LIZ(Function0 block, boolean z) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (z) {
            if (IMModifyConLifeExperiment.LIZIZ()) {
                block.invoke();
            }
        } else {
            if (!IMModifyConLifeExperiment.LIZIZ() && !((Boolean) IMModifyConLifeExperiment.LIZJ.getValue()).booleanValue()) {
                return;
            }
            block.invoke();
        }
    }

    @Deprecated(message = "实验全量后不再执行")
    public static final void LIZIZ(Function0 block, boolean z) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (z) {
            if (!IMModifyConLifeExperiment.LIZIZ()) {
                block.invoke();
            }
        } else {
            if (IMModifyConLifeExperiment.LIZIZ() || ((Boolean) IMModifyConLifeExperiment.LIZJ.getValue()).booleanValue()) {
                return;
            }
            block.invoke();
        }
    }
}
