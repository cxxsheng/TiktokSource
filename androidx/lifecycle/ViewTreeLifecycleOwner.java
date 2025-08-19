package androidx.lifecycle;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.AFLambdaS406S0000000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes43.dex */
public final class ViewTreeLifecycleOwner {
    public static final LifecycleOwner get(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return (LifecycleOwner) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.mapNotNull(SequencesKt__SequencesKt.generateSequence(view, AFLambdaS401S0000000_42.get$arr$(0)), AFLambdaS406S0000000_47.get$arr$(0)));
    }

    public static final void LIZ(View view, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setTag(R.id._4ta_res_0x7f0ac7b4, lifecycleOwner);
    }
}
