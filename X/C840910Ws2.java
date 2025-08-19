package X;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0Ws2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840910Ws2 {
    public static volatile C840910Ws2 LIZ;

    public final synchronized void LIZLLL() {
    }

    public static C840910Ws2 LIZJ() {
        if (LIZ == null) {
            synchronized (C840910Ws2.class) {
                if (LIZ == null) {
                    LIZ = new C840910Ws2();
                }
            }
        }
        return LIZ;
    }

    public final synchronized void LIZ(TextView textView) {
    }

    public final synchronized void LIZIZ(TextView textView, AttributeSet attributeSet) {
        if (textView != null && attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = textView.getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.fontType, R.attr.__res_0x7f0405f3, R.attr.__res_0x7f0405f4});
            boolean z = typedArrayObtainStyledAttributes.getBoolean(1, false);
            typedArrayObtainStyledAttributes.recycle();
            if (!z) {
                textView.setIncludeFontPadding(true);
            }
        }
    }
}
