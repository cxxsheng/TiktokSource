package X;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC868010Xue {
    public final String toString() {
        if (Intrinsics.areEqual(this, new AbstractC868010Xue() { // from class: X.0Xul
        })) {
            return "LimitedFree";
        }
        if (Intrinsics.areEqual(this, C868090Xum.LIZ)) {
            return "NotIaa";
        }
        if (Intrinsics.areEqual(this, C868030Xug.LIZ)) {
            return "NotPreview";
        }
        if (Intrinsics.areEqual(this, C868040Xuh.LIZ)) {
            return "Preview";
        }
        if (Intrinsics.areEqual(this, C868060Xuj.LIZ)) {
            return "PreviewEnd";
        }
        if (Intrinsics.areEqual(this, C868070Xuk.LIZ)) {
            return "PreviewInProgress";
        }
        if (Intrinsics.areEqual(this, C868050Xui.LIZ)) {
            return "Unlocked";
        }
        throw new NoWhenBranchMatchedException();
    }
}
