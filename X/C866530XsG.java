package X;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XsG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C866530XsG {
    public static final void LIZ(TextView textView, boolean z) {
        Typeface typefaceDefaultFromStyle;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (Build.VERSION.SDK_INT >= 28) {
            if (z) {
                typefaceDefaultFromStyle = Typeface.create(null, LivePhotoEditExperiments.DEFAULT, false);
            } else {
                typefaceDefaultFromStyle = Typeface.create(null, 400, false);
            }
        } else if (z) {
            typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
        } else {
            typefaceDefaultFromStyle = Typeface.defaultFromStyle(0);
        }
        textView.setTypeface(typefaceDefaultFromStyle);
    }
}
