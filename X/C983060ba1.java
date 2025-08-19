package X;

import android.content.ContextWrapper;
import android.util.TypedValue;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.DslExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ba1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983060ba1 {
    public static final float LIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return TypedValue.applyDimension(1, number.floatValue(), ((ContextWrapper) DslExtKt.LIZ.getValue()).getResources().getDisplayMetrics()) + 0.5f;
    }

    public static final int LIZIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) (TypedValue.applyDimension(1, number.floatValue(), ((ContextWrapper) DslExtKt.LIZ.getValue()).getResources().getDisplayMetrics()) + 0.5f);
    }
}
