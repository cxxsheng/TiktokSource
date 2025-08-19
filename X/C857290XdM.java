package X;

import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.text.style.DynamicDrawableSpan;
import com.airbnb.lottie.LottieDrawable;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XdM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857290XdM {
    public static LottieDrawable LIZ(Spanned spanned) {
        Intrinsics.checkNotNullParameter(spanned, "spanned");
        DynamicDrawableSpan[] dynamicDrawableSpanArr = (DynamicDrawableSpan[]) spanned.getSpans(0, spanned.length(), DynamicDrawableSpan.class);
        if (dynamicDrawableSpanArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DynamicDrawableSpan dynamicDrawableSpan : dynamicDrawableSpanArr) {
            Drawable drawable = dynamicDrawableSpan.getDrawable();
            if ((drawable instanceof LottieDrawable) && drawable != null) {
                arrayList.add(drawable);
            }
        }
        return (LottieDrawable) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
    }
}
