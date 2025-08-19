package X;

import com.bytedance.ies.nle.editor_jni.NLEPlayerPreviewMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniPreviewMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tw2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766950Tw2 {
    public static final NLEPlayerPreviewMode LIZ(InfiniPreviewMode infiniPreviewMode) {
        Intrinsics.checkNotNullParameter(infiniPreviewMode, "<this>");
        if (Intrinsics.areEqual(infiniPreviewMode, InfiniPreviewMode.FILL.INSTANCE)) {
            return NLEPlayerPreviewMode.FILL;
        }
        if (Intrinsics.areEqual(infiniPreviewMode, InfiniPreviewMode.FIT.INSTANCE)) {
            return NLEPlayerPreviewMode.FIT;
        }
        if (Intrinsics.areEqual(infiniPreviewMode, InfiniPreviewMode.STRETCH.INSTANCE)) {
            return NLEPlayerPreviewMode.STRETCH;
        }
        throw new NoWhenBranchMatchedException();
    }
}
