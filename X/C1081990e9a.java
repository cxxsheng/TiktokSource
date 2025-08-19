package X;

import android.view.View;
import android.widget.TextView;
import com.im.platform.PlatformAbility;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e9a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081990e9a {
    public static final void LIZ(TextView textView, Float f) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        PlatformAbility.LIZIZ.getShare().resizeTextSizeForLargeFontMode(textView, f);
    }

    public static void LIZIZ(View view, Integer num, Integer num2, Integer num3, int i) {
        Integer num4 = num2;
        Integer num5 = num;
        Integer num6 = null;
        if ((i & 1) != 0) {
            num5 = null;
        }
        if ((i & 2) != 0) {
            num4 = null;
        }
        if ((i & 4) == 0) {
            num6 = num3;
        }
        Intrinsics.checkNotNullParameter(view, "<this>");
        PlatformAbility.LIZIZ.getShare().resizeViewWidthOrHeight(view, num5, num4, num6, false);
    }
}
