package X;

import com.ss.android.ugc.aweme.view.DuxMultiStylePrompt;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m3W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385750m3W {
    public final C0S0W LIZ;
    public final C716280RwV LIZIZ;
    public final DuxMultiStylePrompt.Style LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1385750m3W) {
            return CheckNpe.checkEqual(((C1385750m3W) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExitDialogUiState:%s,%s,%s", LIZIZ());
    }

    public C1385750m3W(C0S0W duxMultiStylePromptConfig, C716280RwV duxPopoverPromptConfig, DuxMultiStylePrompt.Style style) {
        Intrinsics.checkNotNullParameter(duxMultiStylePromptConfig, "duxMultiStylePromptConfig");
        Intrinsics.checkNotNullParameter(duxPopoverPromptConfig, "duxPopoverPromptConfig");
        Intrinsics.checkNotNullParameter(style, "style");
        this.LIZ = duxMultiStylePromptConfig;
        this.LIZIZ = duxPopoverPromptConfig;
        this.LIZJ = style;
    }

    public static C1385750m3W LIZ(C1385750m3W c1385750m3W, C0S0W duxMultiStylePromptConfig, C716280RwV duxPopoverPromptConfig, DuxMultiStylePrompt.Style style, int i) {
        if ((i & 1) != 0) {
            duxMultiStylePromptConfig = c1385750m3W.LIZ;
        }
        if ((i & 2) != 0) {
            duxPopoverPromptConfig = c1385750m3W.LIZIZ;
        }
        if ((i & 4) != 0) {
            style = c1385750m3W.LIZJ;
        }
        c1385750m3W.getClass();
        Intrinsics.checkNotNullParameter(duxMultiStylePromptConfig, "duxMultiStylePromptConfig");
        Intrinsics.checkNotNullParameter(duxPopoverPromptConfig, "duxPopoverPromptConfig");
        Intrinsics.checkNotNullParameter(style, "style");
        return new C1385750m3W(duxMultiStylePromptConfig, duxPopoverPromptConfig, style);
    }
}
