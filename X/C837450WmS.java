package X;

import android.graphics.Color;
import android.util.Property;
import android.view.View;
import android.widget.TextView;

/* renamed from: X.0WmS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837450WmS {
    public static final C837440WmR LIZ;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0WmR] */
    static {
        final Class cls = Integer.TYPE;
        LIZ = new Property<View, Integer>(cls) { // from class: X.0WmR
            @Override // android.util.Property
            public final Integer get(View view) {
                TextView textView;
                View view2 = view;
                if ((view2 instanceof TextView) && (textView = (TextView) view2) != null) {
                    return Integer.valueOf(Color.alpha(textView.getCurrentTextColor()));
                }
                return 255;
            }

            @Override // android.util.Property
            public final void set(View view, Integer num) {
                TextView textView;
                View view2 = view;
                Integer num2 = num;
                if ((view2 instanceof TextView) && (textView = (TextView) view2) != null && num2 != null) {
                    int iIntValue = num2.intValue();
                    int currentTextColor = textView.getCurrentTextColor();
                    textView.setTextColor(Color.argb(iIntValue, Color.red(currentTextColor), Color.green(currentTextColor), Color.blue(currentTextColor)));
                }
            }
        };
    }
}
