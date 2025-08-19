package X;

import android.animation.FloatEvaluator;
import android.animation.IntEvaluator;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.tools.view.anim.Dimension;
import com.ss.android.ugc.tools.view.anim.Padding;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KMutableProperty1;

/* renamed from: X.0O5S, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O5S {
    public static final void LIZ(C1358330lLI c1358330lLI, View view, float f, float f2) {
        Intrinsics.checkNotNullParameter(c1358330lLI, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        c1358330lLI.LIZIZ(Float.valueOf(f), Float.valueOf(f2), new FloatEvaluator(), new ALambdaS888S0100000_4(view, 809));
    }

    public static final void LIZIZ(C1358330lLI c1358330lLI, View view, MutablePropertyReference1Impl property, int i, int i2) {
        Intrinsics.checkNotNullParameter(c1358330lLI, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(property, "property");
        c1358330lLI.LIZIZ(Integer.valueOf(i), Integer.valueOf(i2), new IntEvaluator(), new ALambdaS487S0200000_14(view, (View) property, (KMutableProperty1<ViewGroup.MarginLayoutParams, Integer>) 99));
    }

    public static final void LIZJ(C1358330lLI c1358330lLI, View view, Padding padding, int i, int i2) {
        Intrinsics.checkNotNullParameter(c1358330lLI, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(padding, "padding");
        c1358330lLI.LIZIZ(Integer.valueOf(i), Integer.valueOf(i2), new IntEvaluator(), new ALambdaS487S0200000_14(padding, view, 100));
    }

    public static final void LIZLLL(C1358330lLI c1358330lLI, View view, Dimension dimension, int i, int i2) {
        Intrinsics.checkNotNullParameter(c1358330lLI, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dimension, "dimension");
        c1358330lLI.LIZIZ(Integer.valueOf(i), Integer.valueOf(i2), new IntEvaluator(), new ALambdaS475S0200000_2(view, dimension, 68));
    }
}
