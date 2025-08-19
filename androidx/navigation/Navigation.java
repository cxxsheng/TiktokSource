package androidx.navigation;

import android.app.Activity;
import android.view.View;
import androidx.core.app.ActivityCompat;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.AFLambdaS406S0000000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes43.dex */
public final class Navigation {
    public static final Navigation LIZ = new Navigation();

    @JvmStatic
    public static final NavController findNavController(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        LIZ.getClass();
        NavController navController = (NavController) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.mapNotNull(SequencesKt__SequencesKt.generateSequence(view, AFLambdaS367S0000000_13.get$arr$(0)), AFLambdaS406S0000000_47.get$arr$(1)));
        if (navController != null) {
            return navController;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("View ");
        sb.append(view);
        sb.append(" does not have a NavController set");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final NavController findNavController(Activity activity, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewRequireViewById = ActivityCompat.requireViewById(activity, i);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById<View>(activity, viewId)");
        LIZ.getClass();
        NavController navController = (NavController) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.mapNotNull(SequencesKt__SequencesKt.generateSequence(viewRequireViewById, AFLambdaS367S0000000_13.get$arr$(0)), AFLambdaS406S0000000_47.get$arr$(1)));
        if (navController != null) {
            return navController;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Activity ");
        sb.append(activity);
        sb.append(" does not have a NavController set on ");
        sb.append(i);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }
}
