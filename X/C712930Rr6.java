package X;

import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerFilter;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParamsNewType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rr6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C712930Rr6 {
    public static FilterParamsNewType LIZ(NLERefactoredComposerFilter composerFilter) {
        Intrinsics.checkNotNullParameter(composerFilter, "composerFilter");
        String extra = composerFilter.getExtra("filter_type");
        if (Intrinsics.areEqual(extra, "COLOR")) {
            return FilterParamsNewType.COLOR;
        }
        if (Intrinsics.areEqual(extra, "ADJUSTMENT")) {
            return FilterParamsNewType.ADJUSTMENT;
        }
        return FilterParamsNewType.UNKNOWN;
    }
}
