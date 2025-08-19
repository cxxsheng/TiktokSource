package X;

import O.O;
import android.R;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: X.1CM2, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CM2 {
    public static ColorStateList LIZLLL(TypedArray typedArray) {
        C1CM4 c1cm4 = new C1CM4(typedArray);
        c1cm4.LIZIZ = new int[typedArray.getIndexCount()][];
        c1cm4.LIZJ = new int[typedArray.getIndexCount()];
        for (int i = 0; i < c1cm4.LIZ.getIndexCount(); i++) {
            int index = c1cm4.LIZ.getIndex(i);
            if (index == 0) {
                c1cm4.LIZ(c1cm4.LIZ, index, R.attr.state_checkable);
            } else if (index == 6) {
                c1cm4.LIZ(c1cm4.LIZ, index, -16842911);
            } else if (index == 1) {
                c1cm4.LIZ(c1cm4.LIZ, index, R.attr.state_checked);
            } else if (index == 7) {
                c1cm4.LIZ(c1cm4.LIZ, index, -16842912);
            } else if (index == 2) {
                c1cm4.LIZ(c1cm4.LIZ, index, R.attr.state_enabled);
            } else if (index == 8) {
                c1cm4.LIZ(c1cm4.LIZ, index, -16842910);
            } else if (index == 5) {
                c1cm4.LIZ(c1cm4.LIZ, index, R.attr.state_selected);
            } else if (index == 11) {
                c1cm4.LIZ(c1cm4.LIZ, index, -16842913);
            } else if (index == 4) {
                c1cm4.LIZ(c1cm4.LIZ, index, R.attr.state_pressed);
            } else if (index == 10) {
                c1cm4.LIZ(c1cm4.LIZ, index, -16842919);
            } else if (index == 3) {
                c1cm4.LIZ(c1cm4.LIZ, index, R.attr.state_focused);
            } else if (index == 9) {
                c1cm4.LIZ(c1cm4.LIZ, index, -16842908);
            }
        }
        return new ColorStateList(c1cm4.LIZIZ, c1cm4.LIZJ);
    }

    public static GradientDrawable LIZ(TypedArray typedArray) {
        boolean z;
        int[] iArr;
        int i;
        C1CM6 c1cm6 = new C1CM6(typedArray);
        GradientDrawable gradientDrawable = new GradientDrawable();
        float[] fArr = new float[8];
        Rect rect = new Rect();
        int i2 = 0;
        int i3 = 0;
        int color = 0;
        int color2 = 0;
        int color3 = 0;
        int color4 = 0;
        int i4 = 0;
        int integer = 0;
        float dimension = 0.0f;
        float dimension2 = 0.0f;
        float dimension3 = 0.0f;
        float dimension4 = 0.0f;
        float f = 0.0f;
        float f2 = 0.0f;
        float dimension5 = -1.0f;
        while (i3 < c1cm6.LIZ.getIndexCount()) {
            int index = c1cm6.LIZ.getIndex(i3);
            if (index == 27) {
                gradientDrawable.setShape(c1cm6.LIZ.getInt(index, i2));
            } else if (index == 30) {
                gradientDrawable.setColor(c1cm6.LIZ.getColor(index, i2));
            } else if (index == 4) {
                gradientDrawable.setCornerRadius(c1cm6.LIZ.getDimension(index, 0.0f));
            } else if (index == 2) {
                fArr[6] = c1cm6.LIZ.getDimension(index, 0.0f);
                fArr[7] = c1cm6.LIZ.getDimension(index, 0.0f);
            } else if (index == 3) {
                fArr[4] = c1cm6.LIZ.getDimension(index, 0.0f);
                fArr[5] = c1cm6.LIZ.getDimension(index, 0.0f);
            } else if (index == 5) {
                fArr[0] = c1cm6.LIZ.getDimension(index, 0.0f);
                fArr[1] = c1cm6.LIZ.getDimension(index, 0.0f);
            } else if (index == 6) {
                fArr[2] = c1cm6.LIZ.getDimension(index, 0.0f);
                fArr[3] = c1cm6.LIZ.getDimension(index, 0.0f);
            } else if (index == 9) {
                integer = c1cm6.LIZ.getInteger(index, 0);
            } else if (index == 11) {
                f2 = c1cm6.LIZ.getFloat(index, -1.0f);
            } else if (index == 12) {
                f = c1cm6.LIZ.getFloat(index, -1.0f);
            } else if (index == 10) {
                color2 = c1cm6.LIZ.getColor(index, 0);
            } else if (index == 13) {
                color4 = c1cm6.LIZ.getColor(index, 0);
            } else if (index == 15) {
                color3 = c1cm6.LIZ.getColor(index, 0);
            } else if (index == 14) {
                gradientDrawable.setGradientRadius(c1cm6.LIZ.getDimension(index, 0.0f));
            } else if (index == 16) {
                i4 = c1cm6.LIZ.getInt(index, 0);
                gradientDrawable.setGradientType(i4);
            } else if (index == 17) {
                gradientDrawable.setUseLevel(c1cm6.LIZ.getBoolean(index, false));
            } else if (index == 19) {
                rect.left = (int) c1cm6.LIZ.getDimension(index, 0.0f);
            } else if (index == 21) {
                rect.top = (int) c1cm6.LIZ.getDimension(index, 0.0f);
            } else if (index == 20) {
                rect.right = (int) c1cm6.LIZ.getDimension(index, 0.0f);
            } else if (index == 18) {
                rect.bottom = (int) c1cm6.LIZ.getDimension(index, 0.0f);
            } else if (index == 29) {
                dimension = c1cm6.LIZ.getDimension(index, 0.0f);
            } else if (index == 28) {
                dimension2 = c1cm6.LIZ.getDimension(index, 0.0f);
            } else if (index == 34) {
                dimension5 = c1cm6.LIZ.getDimension(index, 0.0f);
            } else if (index == 31) {
                color = c1cm6.LIZ.getColor(index, 0);
            } else if (index == 33) {
                dimension3 = c1cm6.LIZ.getDimension(index, 0.0f);
            } else if (index == 32) {
                dimension4 = c1cm6.LIZ.getDimension(index, 0.0f);
            }
            i3++;
            i2 = 0;
        }
        int i5 = 0;
        while (true) {
            if (i5 < 8) {
                if (fArr[i5] != 0.0f) {
                    z = true;
                    break;
                }
                i5++;
            } else {
                z = false;
                break;
            }
        }
        if (z) {
            gradientDrawable.setCornerRadii(fArr);
        }
        if (c1cm6.LIZ.hasValue(29) && c1cm6.LIZ.hasValue(28)) {
            gradientDrawable.setSize((int) dimension, (int) dimension2);
        }
        if (c1cm6.LIZ.hasValue(34)) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (c1cm6.LIZ.hasValue(31)) {
                gradientDrawable.setStroke((int) dimension5, color, dimension3, dimension4);
            } else {
                if (c1cm6.LIZ.hasValue(22) && c1cm6.LIZ.hasValue(39)) {
                    arrayList.add(Integer.valueOf(R.attr.state_pressed));
                    arrayList.add(-16842919);
                    i = 0;
                    arrayList2.add(Integer.valueOf(c1cm6.LIZ.getColor(22, 0)));
                    arrayList2.add(Integer.valueOf(c1cm6.LIZ.getColor(39, 0)));
                } else {
                    i = 0;
                }
                if (c1cm6.LIZ.hasValue(i) && c1cm6.LIZ.hasValue(35)) {
                    arrayList.add(Integer.valueOf(R.attr.state_checkable));
                    arrayList.add(-16842911);
                    arrayList2.add(Integer.valueOf(c1cm6.LIZ.getColor(i, i)));
                    arrayList2.add(Integer.valueOf(c1cm6.LIZ.getColor(35, i)));
                }
                if (c1cm6.LIZ.hasValue(1) && c1cm6.LIZ.hasValue(36)) {
                    arrayList.add(Integer.valueOf(R.attr.state_checked));
                    arrayList.add(-16842912);
                    arrayList2.add(Integer.valueOf(c1cm6.LIZ.getColor(1, i)));
                    arrayList2.add(Integer.valueOf(c1cm6.LIZ.getColor(36, i)));
                }
                if (c1cm6.LIZ.hasValue(7) && c1cm6.LIZ.hasValue(37)) {
                    arrayList.add(Integer.valueOf(R.attr.state_enabled));
                    arrayList.add(-16842910);
                    arrayList2.add(Integer.valueOf(c1cm6.LIZ.getColor(7, i)));
                    arrayList2.add(Integer.valueOf(c1cm6.LIZ.getColor(37, i)));
                }
                if (c1cm6.LIZ.hasValue(25) && c1cm6.LIZ.hasValue(40)) {
                    arrayList.add(Integer.valueOf(R.attr.state_selected));
                    arrayList.add(-16842913);
                    arrayList2.add(Integer.valueOf(c1cm6.LIZ.getColor(25, i)));
                    arrayList2.add(Integer.valueOf(c1cm6.LIZ.getColor(40, i)));
                }
                if (c1cm6.LIZ.hasValue(8) && c1cm6.LIZ.hasValue(38)) {
                    arrayList.add(Integer.valueOf(R.attr.state_focused));
                    arrayList.add(-16842908);
                    arrayList2.add(Integer.valueOf(c1cm6.LIZ.getColor(8, i)));
                    arrayList2.add(Integer.valueOf(c1cm6.LIZ.getColor(38, i)));
                }
                int[][] iArr2 = new int[arrayList.size()][];
                int[] iArr3 = new int[arrayList.size()];
                Iterator it = arrayList.iterator();
                int i6 = 0;
                while (it.hasNext()) {
                    iArr2[i6] = new int[]{((Integer) it.next()).intValue()};
                    iArr3[i6] = ((Integer) arrayList2.get(i6)).intValue();
                    i6++;
                }
                gradientDrawable.setStroke((int) dimension5, new ColorStateList(iArr2, iArr3), dimension3, dimension4);
            }
        }
        if (c1cm6.LIZ.hasValue(11) && c1cm6.LIZ.hasValue(12)) {
            gradientDrawable.setGradientCenter(f2, f);
        }
        if (c1cm6.LIZ.hasValue(15) && c1cm6.LIZ.hasValue(13)) {
            if (c1cm6.LIZ.hasValue(10)) {
                iArr = new int[]{color3, color2, color4};
            } else {
                iArr = new int[]{color3, color4};
            }
            gradientDrawable.setColors(iArr);
        }
        if (i4 == 0 && c1cm6.LIZ.hasValue(9)) {
            int i7 = integer % 360;
            if (i7 % 45 == 0) {
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                if (i7 != 0) {
                    if (i7 != 45) {
                        if (i7 != 90) {
                            if (i7 != 135) {
                                if (i7 != 180) {
                                    if (i7 != 225) {
                                        if (i7 != 270) {
                                            if (i7 == 315) {
                                                orientation = GradientDrawable.Orientation.TL_BR;
                                            }
                                        } else {
                                            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                                        }
                                    } else {
                                        orientation = GradientDrawable.Orientation.TR_BL;
                                    }
                                } else {
                                    orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                                }
                            } else {
                                orientation = GradientDrawable.Orientation.BR_TL;
                            }
                        } else {
                            orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                        }
                    } else {
                        orientation = GradientDrawable.Orientation.BL_TR;
                    }
                }
                gradientDrawable.setOrientation(orientation);
            } else {
                new StringBuilder();
                throw new XmlPullParserException(O.C(c1cm6.LIZ.getPositionDescription(), "<gradient> tag requires 'angle' attribute to be a multiple of 45"));
            }
        }
        if (c1cm6.LIZ.hasValue(19) && c1cm6.LIZ.hasValue(21) && c1cm6.LIZ.hasValue(20) && c1cm6.LIZ.hasValue(18)) {
            try {
                Field field = gradientDrawable.getClass().getField("mPadding");
                field.setAccessible(true);
                field.set(gradientDrawable, rect);
                return gradientDrawable;
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.exv.dra12.GradientDrawableCreator", "c", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return gradientDrawable;
            } catch (NoSuchFieldException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.exv.dra12.GradientDrawableCreator", "c", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        return gradientDrawable;
    }

    public static StateListDrawable LIZJ(TypedArray typedArray, TypedArray typedArray2) {
        C1CM1 c1cm1 = new C1CM1(typedArray, typedArray2);
        StateListDrawable stateListDrawable = new StateListDrawable();
        for (int i = 0; i < c1cm1.LIZIZ.getIndexCount(); i++) {
            int index = c1cm1.LIZIZ.getIndex(i);
            if (index == 0) {
                C1CM1.LIZ(c1cm1.LIZ, c1cm1.LIZIZ, stateListDrawable, index, R.attr.state_checkable);
            } else if (index == 8) {
                C1CM1.LIZ(c1cm1.LIZ, c1cm1.LIZIZ, stateListDrawable, index, -16842911);
            } else if (index == 1) {
                C1CM1.LIZ(c1cm1.LIZ, c1cm1.LIZIZ, stateListDrawable, index, R.attr.state_checked);
            } else if (index == 9) {
                C1CM1.LIZ(c1cm1.LIZ, c1cm1.LIZIZ, stateListDrawable, index, -16842912);
            } else if (index == 2) {
                C1CM1.LIZ(c1cm1.LIZ, c1cm1.LIZIZ, stateListDrawable, index, R.attr.state_enabled);
            } else if (index == 10) {
                C1CM1.LIZ(c1cm1.LIZ, c1cm1.LIZIZ, stateListDrawable, index, -16842910);
            } else if (index == 7) {
                C1CM1.LIZ(c1cm1.LIZ, c1cm1.LIZIZ, stateListDrawable, index, R.attr.state_selected);
            } else if (index == 15) {
                C1CM1.LIZ(c1cm1.LIZ, c1cm1.LIZIZ, stateListDrawable, index, -16842913);
            } else if (index == 6) {
                C1CM1.LIZ(c1cm1.LIZ, c1cm1.LIZIZ, stateListDrawable, index, R.attr.state_pressed);
            } else if (index == 14) {
                C1CM1.LIZ(c1cm1.LIZ, c1cm1.LIZIZ, stateListDrawable, index, -16842919);
            } else if (index == 4) {
                C1CM1.LIZ(c1cm1.LIZ, c1cm1.LIZIZ, stateListDrawable, index, R.attr.state_focused);
            } else if (index == 12) {
                C1CM1.LIZ(c1cm1.LIZ, c1cm1.LIZIZ, stateListDrawable, index, -16842908);
            } else if (index == 5) {
                C1CM1.LIZ(c1cm1.LIZ, c1cm1.LIZIZ, stateListDrawable, index, R.attr.state_hovered);
            } else if (index == 13) {
                C1CM1.LIZ(c1cm1.LIZ, c1cm1.LIZIZ, stateListDrawable, index, -16843623);
            } else if (index == 3) {
                C1CM1.LIZ(c1cm1.LIZ, c1cm1.LIZIZ, stateListDrawable, index, R.attr.state_activated);
            } else if (index == 11) {
                C1CM1.LIZ(c1cm1.LIZ, c1cm1.LIZIZ, stateListDrawable, index, -16843518);
            }
        }
        return stateListDrawable;
    }

    public static StateListDrawable LIZIZ(GradientDrawable gradientDrawable, TypedArray typedArray, TypedArray typedArray2) {
        C1CM5 c1cm5 = new C1CM5(gradientDrawable, typedArray, typedArray2);
        StateListDrawable stateListDrawable = new StateListDrawable();
        for (int i = 0; i < c1cm5.LIZIZ.getIndexCount(); i++) {
            int index = c1cm5.LIZIZ.getIndex(i);
            if (index == 0) {
                int color = c1cm5.LIZIZ.getColor(index, 0);
                GradientDrawable gradientDrawableLIZ = LIZ(c1cm5.LIZJ);
                gradientDrawableLIZ.setColor(color);
                stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawableLIZ);
            } else if (index == 1) {
                c1cm5.LIZ.setColor(c1cm5.LIZIZ.getColor(index, 0));
                stateListDrawable.addState(new int[]{-16842919}, c1cm5.LIZ);
            }
        }
        return stateListDrawable;
    }
}
