package X;

import android.R;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.TextView;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLargeFontModelAB;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Kd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2140808Kd {
    public static final void LIZ(TextView textView, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (attributeSet != null && SearchLargeFontModelAB.LIZ()) {
            TypedArray typedArrayObtainStyledAttributes = textView.getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.textSize});
            try {
                TypedValue typedValue = new TypedValue();
                if (typedArrayObtainStyledAttributes.getValue(0, typedValue)) {
                    Pair pair = new Pair(Float.valueOf(TypedValue.complexToFloat(typedValue.data)), Integer.valueOf(typedValue.getComplexUnit()));
                    textView.setTextSize(((Number) pair.getSecond()).intValue(), ((Number) pair.getFirst()).floatValue());
                }
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }
}
