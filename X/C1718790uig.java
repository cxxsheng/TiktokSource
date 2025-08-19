package X;

import com.ss.android.ugc.aweme.rips.RipsUI;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718790uig {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T LIZ(RipsUI<?, ?> ripsUI, Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(ripsUI, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        if (!ripsUI.getViewInstalled()) {
            if (ripsUI.getRipsContext().LIZLLL(ripsUI.getClass())) {
                return block.invoke();
            }
            return null;
        }
        return block.invoke();
    }
}
