package X;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WqL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C839860WqL {
    public static final /* synthetic */ int LIZ = 0;

    public static ColorStateList LIZJ(int i, String str, String str2) {
        Integer numLIZIZ;
        Integer numLIZIZ2;
        if (str != null && (numLIZIZ = C2325861FuH.LIZIZ(str)) != null) {
            int iIntValue = numLIZIZ.intValue();
            if (str2 != null && (numLIZIZ2 = C2325861FuH.LIZIZ(str2)) != null) {
                return new ColorStateList(new int[][]{new int[]{-16842919}, new int[]{R.attr.state_pressed}}, new int[]{iIntValue, numLIZIZ2.intValue()});
            }
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(iIntValue);
            Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
            return colorStateListValueOf;
        }
        ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(i);
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf2, "valueOf(...)");
        return colorStateListValueOf2;
    }

    public static Drawable LIZIZ(String str, List list, float[] fArr) {
        Integer numLIZIZ;
        GradientDrawable gradientDrawable = null;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Integer numLIZIZ2 = C2325861FuH.LIZIZ((String) it.next());
                if (numLIZIZ2 != null) {
                    arrayList.add(numLIZIZ2);
                }
            }
            Integer numValueOf = Integer.valueOf(arrayList.size());
            if (numValueOf != null) {
                if (numValueOf.intValue() == 1) {
                    Integer num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                    if (num != null) {
                        int iIntValue = num.intValue();
                        gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{iIntValue, iIntValue});
                        if (str != null && (numLIZIZ = C2325861FuH.LIZIZ(str)) != null) {
                            gradientDrawable.setStroke(C047S.LIZ(1), numLIZIZ.intValue());
                        }
                        if (fArr != null && fArr.length == 4) {
                            float f = fArr[0];
                            float f2 = fArr[1];
                            float f3 = fArr[2];
                            float f4 = fArr[3];
                            gradientDrawable.setCornerRadii(new float[]{TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())});
                        }
                    }
                } else if (numValueOf.intValue() == 2 || numValueOf.intValue() == 3) {
                    gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, CollectionsKt___CollectionsKt.toIntArray(arrayList));
                    if (str != null) {
                        gradientDrawable.setStroke(C047S.LIZ(1), numLIZIZ.intValue());
                    }
                    if (fArr != null) {
                        float f5 = fArr[0];
                        float f22 = fArr[1];
                        float f32 = fArr[2];
                        float f42 = fArr[3];
                        gradientDrawable.setCornerRadii(new float[]{TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())});
                    }
                }
            }
        }
        return gradientDrawable;
    }

    public static Drawable LIZ(List list, float[] fArr, String str, List list2, String str2) {
        Drawable drawableLIZIZ = LIZIZ(str, list, fArr);
        Drawable drawableLIZIZ2 = LIZIZ(str2, list2, fArr);
        if (drawableLIZIZ2 != null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{-16842919}, drawableLIZIZ);
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawableLIZIZ2);
            return stateListDrawable;
        }
        return drawableLIZIZ;
    }
}
