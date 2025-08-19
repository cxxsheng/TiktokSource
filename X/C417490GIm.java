package X;

import android.content.Context;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GIm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417490GIm {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T LIZ(Context activity, Function1<? super SingleCreativeCallScope<T>, CallResult<T>> block) {
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(block, "block");
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJIIIZ() && (activity instanceof C0R65) && ((C0R65) activity).LJJJJZI()) {
            z = true;
        } else {
            z = false;
        }
        T value = block.invoke(new SingleCreativeCallScope(z)).getValue();
        if (value != null) {
            return value;
        }
        "single_creation , singleCreationRecordEditMerge call value is null !!!".toString();
        throw new IllegalStateException("single_creation , singleCreationRecordEditMerge call value is null !!!");
    }
}
