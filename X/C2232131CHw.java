package X;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.InflateException;
import android.view.animation.AnimationUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: X.1CHw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2232131CHw {
    public static boolean LIZLLL(int i) {
        return i >= 28 && i <= 31;
    }

    public static Keyframe LIZIZ(Keyframe keyframe, float f) {
        if (keyframe.getType() == Float.TYPE) {
            return Keyframe.ofFloat(f);
        }
        if (keyframe.getType() == Integer.TYPE) {
            return Keyframe.ofInt(f);
        }
        return Keyframe.ofObject(f);
    }

    public static PropertyValuesHolder LIZJ(TypedArray typedArray, int i, int i2, int i3, String str) {
        boolean z;
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        C1787006sT c1787006sT;
        int color;
        PropertyValuesHolder propertyValuesHolderOfInt;
        int color2;
        int color3;
        float dimension;
        float dimension2;
        float dimension3;
        int i6 = i;
        TypedValue typedValuePeekValue = typedArray.peekValue(i2);
        if (typedValuePeekValue != null) {
            z = true;
            i4 = typedValuePeekValue.type;
        } else {
            z = false;
            i4 = 0;
        }
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i3);
        if (typedValuePeekValue2 != null) {
            z2 = true;
            i5 = typedValuePeekValue2.type;
        } else {
            z2 = false;
            i5 = 0;
        }
        if (i6 == 4) {
            if ((z && LIZLLL(i4)) || (z2 && LIZLLL(i5))) {
                i6 = 3;
                z3 = false;
            } else {
                i6 = 0;
                z3 = true;
            }
        } else if (i6 != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (i6 == 2) {
            String string = typedArray.getString(i2);
            String string2 = typedArray.getString(i3);
            C1CI0[] c1ci0ArrLIZJ = C2232161CHz.LIZJ(string);
            C1CI0[] c1ci0ArrLIZJ2 = C2232161CHz.LIZJ(string2);
            if (c1ci0ArrLIZJ == null) {
                if (c1ci0ArrLIZJ2 == null) {
                    return null;
                }
                return PropertyValuesHolder.ofObject(str, new TypeEvaluator<C1CI0[]>() { // from class: X.1CHy
                    public C1CI0[] LIZ;

                    @Override // android.animation.TypeEvaluator
                    public final C1CI0[] evaluate(float f, C1CI0[] c1ci0Arr, C1CI0[] c1ci0Arr2) {
                        C1CI0[] c1ci0Arr3 = c1ci0Arr;
                        C1CI0[] c1ci0Arr4 = c1ci0Arr2;
                        if (C2232161CHz.LIZ(c1ci0Arr3, c1ci0Arr4)) {
                            C1CI0[] c1ci0Arr5 = this.LIZ;
                            if (c1ci0Arr5 == null || !C2232161CHz.LIZ(c1ci0Arr5, c1ci0Arr3)) {
                                this.LIZ = C2232161CHz.LJ(c1ci0Arr3);
                            }
                            for (int i7 = 0; i7 < c1ci0Arr3.length; i7++) {
                                C1CI0 c1ci0 = this.LIZ[i7];
                                C1CI0 c1ci02 = c1ci0Arr3[i7];
                                C1CI0 c1ci03 = c1ci0Arr4[i7];
                                c1ci0.getClass();
                                c1ci0.LIZ = c1ci02.LIZ;
                                int i8 = 0;
                                while (true) {
                                    float[] fArr = c1ci02.LIZIZ;
                                    if (i8 < fArr.length) {
                                        c1ci0.LIZIZ[i8] = (fArr[i8] * (1.0f - f)) + (c1ci03.LIZIZ[i8] * f);
                                        i8++;
                                    }
                                }
                            }
                            return this.LIZ;
                        }
                        throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
                    }
                }, c1ci0ArrLIZJ2);
            }
            TypeEvaluator<C1CI0[]> typeEvaluator = new TypeEvaluator<C1CI0[]>() { // from class: X.1CHy
                public C1CI0[] LIZ;

                @Override // android.animation.TypeEvaluator
                public final C1CI0[] evaluate(float f, C1CI0[] c1ci0Arr, C1CI0[] c1ci0Arr2) {
                    C1CI0[] c1ci0Arr3 = c1ci0Arr;
                    C1CI0[] c1ci0Arr4 = c1ci0Arr2;
                    if (C2232161CHz.LIZ(c1ci0Arr3, c1ci0Arr4)) {
                        C1CI0[] c1ci0Arr5 = this.LIZ;
                        if (c1ci0Arr5 == null || !C2232161CHz.LIZ(c1ci0Arr5, c1ci0Arr3)) {
                            this.LIZ = C2232161CHz.LJ(c1ci0Arr3);
                        }
                        for (int i7 = 0; i7 < c1ci0Arr3.length; i7++) {
                            C1CI0 c1ci0 = this.LIZ[i7];
                            C1CI0 c1ci02 = c1ci0Arr3[i7];
                            C1CI0 c1ci03 = c1ci0Arr4[i7];
                            c1ci0.getClass();
                            c1ci0.LIZ = c1ci02.LIZ;
                            int i8 = 0;
                            while (true) {
                                float[] fArr = c1ci02.LIZIZ;
                                if (i8 < fArr.length) {
                                    c1ci0.LIZIZ[i8] = (fArr[i8] * (1.0f - f)) + (c1ci03.LIZIZ[i8] * f);
                                    i8++;
                                }
                            }
                        }
                        return this.LIZ;
                    }
                    throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
                }
            };
            if (c1ci0ArrLIZJ2 != null) {
                if (C2232161CHz.LIZ(c1ci0ArrLIZJ, c1ci0ArrLIZJ2)) {
                    return PropertyValuesHolder.ofObject(str, typeEvaluator, c1ci0ArrLIZJ, c1ci0ArrLIZJ2);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" Can't morph from ");
                sb.append(string);
                sb.append(" to ");
                sb.append(string2);
                throw new InflateException(StringBuilderCache.release(sb));
            }
            return PropertyValuesHolder.ofObject(str, typeEvaluator, c1ci0ArrLIZJ);
        }
        if (i6 == 3) {
            c1787006sT = C1787006sT.LIZ;
        } else {
            c1787006sT = null;
        }
        if (z3) {
            if (z) {
                if (i4 == 5) {
                    dimension2 = typedArray.getDimension(i2, 0.0f);
                } else {
                    dimension2 = typedArray.getFloat(i2, 0.0f);
                }
                if (z2) {
                    if (i5 == 5) {
                        dimension3 = typedArray.getDimension(i3, 0.0f);
                    } else {
                        dimension3 = typedArray.getFloat(i3, 0.0f);
                    }
                    propertyValuesHolderOfInt = PropertyValuesHolder.ofFloat(str, dimension2, dimension3);
                } else {
                    propertyValuesHolderOfInt = PropertyValuesHolder.ofFloat(str, dimension2);
                }
            } else {
                if (i5 == 5) {
                    dimension = typedArray.getDimension(i3, 0.0f);
                } else {
                    dimension = typedArray.getFloat(i3, 0.0f);
                }
                propertyValuesHolderOfInt = PropertyValuesHolder.ofFloat(str, dimension);
            }
        } else if (z) {
            if (i4 == 5) {
                color2 = (int) typedArray.getDimension(i2, 0.0f);
            } else if (LIZLLL(i4)) {
                color2 = typedArray.getColor(i2, 0);
            } else {
                color2 = typedArray.getInt(i2, 0);
            }
            if (z2) {
                if (i5 == 5) {
                    color3 = (int) typedArray.getDimension(i3, 0.0f);
                } else if (LIZLLL(i5)) {
                    color3 = typedArray.getColor(i3, 0);
                } else {
                    color3 = typedArray.getInt(i3, 0);
                }
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2, color3);
            } else {
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2);
            }
        } else {
            if (!z2) {
                return null;
            }
            if (i5 == 5) {
                color = (int) typedArray.getDimension(i3, 0.0f);
            } else if (LIZLLL(i5)) {
                color = typedArray.getColor(i3, 0);
            } else {
                color = typedArray.getInt(i3, 0);
            }
            propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color);
        }
        if (propertyValuesHolderOfInt == null || c1787006sT == null) {
            return propertyValuesHolderOfInt;
        }
        propertyValuesHolderOfInt.setEvaluator(c1787006sT);
        return propertyValuesHolderOfInt;
    }

    public static ValueAnimator LJ(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, XmlPullParser xmlPullParser) {
        PropertyValuesHolder propertyValuesHolderOfFloat;
        PropertyValuesHolder propertyValuesHolderOfFloat2;
        boolean z;
        int i;
        boolean z2;
        int i2;
        ValueAnimator valueAnimator2 = valueAnimator;
        TypedArray typedArrayLJII = C2232091CHs.LJII(resources, theme, attributeSet, C2232141CHx.LJI);
        TypedArray typedArrayLJII2 = C2232091CHs.LJII(resources, theme, attributeSet, C2232141CHx.LJIIJ);
        if (valueAnimator2 == null) {
            valueAnimator2 = new ValueAnimator();
        }
        long jLIZLLL = C2232091CHs.LIZLLL(typedArrayLJII, xmlPullParser, "duration", 1, 300);
        int i3 = 0;
        long jLIZLLL2 = C2232091CHs.LIZLLL(typedArrayLJII, xmlPullParser, "startOffset", 2, 0);
        int iLIZLLL = C2232091CHs.LIZLLL(typedArrayLJII, xmlPullParser, "valueType", 7, 4);
        if (C2232091CHs.LJI(xmlPullParser, "valueFrom") && C2232091CHs.LJI(xmlPullParser, "valueTo")) {
            if (iLIZLLL == 4) {
                TypedValue typedValuePeekValue = typedArrayLJII.peekValue(5);
                if (typedValuePeekValue != null) {
                    z = true;
                    i = typedValuePeekValue.type;
                } else {
                    z = false;
                    i = 0;
                }
                TypedValue typedValuePeekValue2 = typedArrayLJII.peekValue(6);
                if (typedValuePeekValue2 != null) {
                    z2 = true;
                    i2 = typedValuePeekValue2.type;
                } else {
                    z2 = false;
                    i2 = 0;
                }
                if ((z && LIZLLL(i)) || (z2 && LIZLLL(i2))) {
                    iLIZLLL = 3;
                } else {
                    iLIZLLL = 0;
                }
            }
            PropertyValuesHolder propertyValuesHolderLIZJ = LIZJ(typedArrayLJII, iLIZLLL, 5, 6, "");
            if (propertyValuesHolderLIZJ != null) {
                valueAnimator2.setValues(propertyValuesHolderLIZJ);
            }
        }
        valueAnimator2.setDuration(jLIZLLL);
        valueAnimator2.setStartDelay(jLIZLLL2);
        valueAnimator2.setRepeatCount(C2232091CHs.LIZLLL(typedArrayLJII, xmlPullParser, "repeatCount", 3, 0));
        valueAnimator2.setRepeatMode(C2232091CHs.LIZLLL(typedArrayLJII, xmlPullParser, "repeatMode", 4, 1));
        if (typedArrayLJII2 != null) {
            ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator2;
            String strLJFF = C2232091CHs.LJFF(typedArrayLJII2, xmlPullParser, "pathData", 1);
            if (strLJFF != null) {
                String strLJFF2 = C2232091CHs.LJFF(typedArrayLJII2, xmlPullParser, "propertyXName", 2);
                String strLJFF3 = C2232091CHs.LJFF(typedArrayLJII2, xmlPullParser, "propertyYName", 3);
                if (strLJFF2 == null && strLJFF3 == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(typedArrayLJII2.getPositionDescription());
                    sb.append(" propertyXName or propertyYName is needed for PathData");
                    throw new InflateException(StringBuilderCache.release(sb));
                }
                Path pathLIZLLL = C2232161CHz.LIZLLL(strLJFF);
                PathMeasure pathMeasure = new PathMeasure(pathLIZLLL, false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Float.valueOf(0.0f));
                float length = 0.0f;
                do {
                    length += pathMeasure.getLength();
                    arrayList.add(Float.valueOf(length));
                } while (pathMeasure.nextContour());
                PathMeasure pathMeasure2 = new PathMeasure(pathLIZLLL, false);
                int iMin = Math.min(100, ((int) (length / 0.5f)) + 1);
                float[] fArr = new float[iMin];
                float[] fArr2 = new float[iMin];
                float[] fArr3 = new float[2];
                float f = length / (iMin - 1);
                int i4 = 0;
                float f2 = 0.0f;
                while (true) {
                    propertyValuesHolderOfFloat = null;
                    if (i3 >= iMin) {
                        break;
                    }
                    pathMeasure2.getPosTan(f2 - ((Float) arrayList.get(i4)).floatValue(), fArr3, null);
                    fArr[i3] = fArr3[0];
                    fArr2[i3] = fArr3[1];
                    f2 += f;
                    int i5 = i4 + 1;
                    if (i5 < arrayList.size() && f2 > ((Float) arrayList.get(i5)).floatValue()) {
                        pathMeasure2.nextContour();
                        i4 = i5;
                    }
                    i3++;
                }
                if (strLJFF2 != null) {
                    propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat(strLJFF2, fArr);
                } else {
                    propertyValuesHolderOfFloat2 = null;
                }
                if (strLJFF3 != null) {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(strLJFF3, fArr2);
                }
                if (propertyValuesHolderOfFloat2 == null) {
                    i3 = 0;
                    objectAnimator.setValues(propertyValuesHolderOfFloat);
                } else {
                    i3 = 0;
                    if (propertyValuesHolderOfFloat == null) {
                        objectAnimator.setValues(propertyValuesHolderOfFloat2);
                    } else {
                        objectAnimator.setValues(propertyValuesHolderOfFloat2, propertyValuesHolderOfFloat);
                    }
                }
            } else {
                objectAnimator.setPropertyName(C2232091CHs.LJFF(typedArrayLJII2, xmlPullParser, "propertyName", 0));
            }
        }
        int iLJ = C2232091CHs.LJ(typedArrayLJII, xmlPullParser, "interpolator", i3);
        if (iLJ > 0) {
            valueAnimator2.setInterpolator(AnimationUtils.loadInterpolator(context, iLJ));
        }
        typedArrayLJII.recycle();
        if (typedArrayLJII2 != null) {
            typedArrayLJII2.recycle();
        }
        return valueAnimator2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x02c7, code lost:
    
        if (r27 == null) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02c9, code lost:
    
        if (r8 == null) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02cb, code lost:
    
        r4 = new android.animation.Animator[r8.size()];
        r3 = r8.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02d9, code lost:
    
        if (r3.hasNext() == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x02db, code lost:
    
        r4[r2] = r3.next();
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02e5, code lost:
    
        if (r28 != 0) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02e7, code lost:
    
        r27.playTogether(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02ea, code lost:
    
        return r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x02eb, code lost:
    
        r27.playSequentially(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02ee, code lost:
    
        return r13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.animation.Animator LIZ(android.content.Context r22, android.content.res.Resources r23, android.content.res.Resources.Theme r24, org.xmlpull.v1.XmlPullParser r25, android.util.AttributeSet r26, android.animation.AnimatorSet r27, int r28) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 751
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2232131CHw.LIZ(android.content.Context, android.content.res.Resources, android.content.res.Resources$Theme, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.animation.AnimatorSet, int):android.animation.Animator");
    }
}
