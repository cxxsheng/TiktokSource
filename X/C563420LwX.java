package X;

import com.bytedance.android.accessibilityLib_Core.processor.TraverseFromType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LwX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563420LwX {
    public static final boolean LIZ(TraverseFromType traverseFromType) {
        Intrinsics.checkNotNullParameter(traverseFromType, "<this>");
        if (traverseFromType != TraverseFromType.ActivityCreated_PageIn && traverseFromType != TraverseFromType.FragmentCreated && traverseFromType != TraverseFromType.ActivityPostResumed) {
            return false;
        }
        return true;
    }
}
