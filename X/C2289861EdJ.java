package X;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MarginLayoutParamsCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.flexbox.FlexContainer;
import com.google.android.flexbox.FlexItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1EdJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2289861EdJ {
    public final FlexContainer LIZ;
    public boolean[] LIZIZ;
    public int[] LIZJ;
    public long[] LIZLLL;
    public long[] LJ;

    public C2289861EdJ(FlexContainer flexContainer) {
        this.LIZ = flexContainer;
    }

    public final void LJIIIIZZ(int i) {
        int[] iArr = this.LIZJ;
        if (iArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.LIZJ = new int[i];
        } else {
            if (iArr.length >= i) {
                return;
            }
            int length = iArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.LIZJ = Arrays.copyOf(iArr, i);
        }
    }

    public final void LJIIIZ(int i) {
        long[] jArr = this.LIZLLL;
        if (jArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.LIZLLL = new long[i];
        } else {
            if (jArr.length >= i) {
                return;
            }
            int length = jArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.LIZLLL = Arrays.copyOf(jArr, i);
        }
    }

    public final void LJIIJ(int i) {
        long[] jArr = this.LJ;
        if (jArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.LJ = new long[i];
        } else {
            if (jArr.length >= i) {
                return;
            }
            int length = jArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.LJ = Arrays.copyOf(jArr, i);
        }
    }

    public final List<C2289891EdM> LJFF(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            FlexItem flexItem = (FlexItem) this.LIZ.getFlexItemAt(i2).getLayoutParams();
            C2289891EdM c2289891EdM = new C2289891EdM();
            c2289891EdM.b = flexItem.getOrder();
            c2289891EdM.a = i2;
            arrayList.add(c2289891EdM);
        }
        return arrayList;
    }

    public final void LJIJJ(int i) {
        int i2;
        View reorderedFlexItemAt;
        if (i >= this.LIZ.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.LIZ.getFlexDirection();
        if (this.LIZ.getAlignItems() == 4) {
            int[] iArr = this.LIZJ;
            if (iArr != null) {
                i2 = iArr[i];
            } else {
                i2 = 0;
            }
            List<C2289871EdK> flexLinesInternal = this.LIZ.getFlexLinesInternal();
            int size = flexLinesInternal.size();
            while (i2 < size) {
                C2289871EdK c2289871EdK = flexLinesInternal.get(i2);
                int i3 = c2289871EdK.LJII;
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = c2289871EdK.LJIILJJIL + i4;
                    if (i4 < this.LIZ.getFlexItemCount() && (reorderedFlexItemAt = this.LIZ.getReorderedFlexItemAt(i5)) != null && reorderedFlexItemAt.getVisibility() != 8) {
                        FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                        if (flexItem.LLFII() == -1 || flexItem.LLFII() == 4) {
                            if (flexDirection != 0 && flexDirection != 1) {
                                if (flexDirection != 2 && flexDirection != 3) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("Invalid flex direction: ");
                                    sb.append(flexDirection);
                                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                                }
                                LJIJ(c2289871EdK.LJI, i5, reorderedFlexItemAt);
                            } else {
                                LJIJI(c2289871EdK.LJI, i5, reorderedFlexItemAt);
                            }
                        }
                    }
                }
                i2++;
            }
            return;
        }
        for (C2289871EdK c2289871EdK2 : this.LIZ.getFlexLinesInternal()) {
            Iterator it = ((ArrayList) c2289871EdK2.LJIILIIL).iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                View reorderedFlexItemAt2 = this.LIZ.getReorderedFlexItemAt(num.intValue());
                if (flexDirection != 0 && flexDirection != 1) {
                    if (flexDirection != 2 && flexDirection != 3) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Invalid flex direction: ");
                        sb2.append(flexDirection);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                    }
                    LJIJ(c2289871EdK2.LJI, num.intValue(), reorderedFlexItemAt2);
                } else {
                    LJIJI(c2289871EdK2.LJI, num.intValue(), reorderedFlexItemAt2);
                }
            }
        }
    }

    public final void LIZLLL(int i, List list) {
        int i2 = this.LIZJ[i];
        if (i2 == -1) {
            i2 = 0;
        }
        for (int size = list.size() - 1; size >= i2; size--) {
            list.remove(size);
        }
        int[] iArr = this.LIZJ;
        int length = iArr.length - 1;
        if (i > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i, length, -1);
        }
        long[] jArr = this.LIZLLL;
        int length2 = jArr.length - 1;
        if (i > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i, length2, 0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(int r6, android.view.View r7) {
        /*
            r5 = this;
            android.view.ViewGroup$LayoutParams r4 = r7.getLayoutParams()
            com.google.android.flexbox.FlexItem r4 = (com.google.android.flexbox.FlexItem) r4
            int r3 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r0 = r4.getMinWidth()
            if (r3 >= r0) goto L47
            int r3 = r4.getMinWidth()
        L18:
            r1 = 1
        L19:
            int r0 = r4.getMinHeight()
            if (r2 >= r0) goto L39
            int r2 = r4.getMinHeight()
        L23:
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r5.LJIJJLI(r6, r1, r0, r7)
            com.google.android.flexbox.FlexContainer r0 = r5.LIZ
            r0.updateViewCache(r6, r7)
        L38:
            return
        L39:
            int r0 = r4.LJJJJLI()
            if (r2 <= r0) goto L44
            int r2 = r4.LJJJJLI()
            goto L23
        L44:
            if (r1 == 0) goto L38
            goto L23
        L47:
            int r0 = r4.getMaxWidth()
            if (r3 <= r0) goto L52
            int r3 = r4.getMaxWidth()
            goto L18
        L52:
            r1 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2289861EdJ.LIZJ(int, android.view.View):void");
    }

    public static List LJ(int i, int i2, List list) {
        int i3 = (i - i2) / 2;
        ArrayList arrayList = new ArrayList();
        C2289871EdK c2289871EdK = new C2289871EdK();
        c2289871EdK.LJI = i3;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (i4 == 0) {
                arrayList.add(c2289871EdK);
            }
            arrayList.add(list.get(i4));
            if (i4 == list.size() - 1) {
                arrayList.add(c2289871EdK);
            }
        }
        return arrayList;
    }

    public static int[] LJIIZILJ(int i, List list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        Iterator it = ((ArrayList) list).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            C2289891EdM c2289891EdM = (C2289891EdM) it.next();
            int i3 = c2289891EdM.a;
            iArr[i2] = i3;
            sparseIntArray.append(i3, c2289891EdM.b);
            i2++;
        }
        return iArr;
    }

    public final int LJIIL(int i, FlexItem flexItem, int i2) {
        FlexContainer flexContainer = this.LIZ;
        int childHeightMeasureSpec = flexContainer.getChildHeightMeasureSpec(i, flexContainer.getPaddingTop() + this.LIZ.getPaddingBottom() + flexItem.getMarginTop() + flexItem.getMarginBottom() + i2, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(childHeightMeasureSpec);
        if (size > flexItem.LJJJJLI()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.LJJJJLI(), View.MeasureSpec.getMode(childHeightMeasureSpec));
        }
        if (size >= flexItem.getMinHeight()) {
            return childHeightMeasureSpec;
        }
        return View.MeasureSpec.makeMeasureSpec(flexItem.getMinHeight(), View.MeasureSpec.getMode(childHeightMeasureSpec));
    }

    public final int LJIILIIL(int i, FlexItem flexItem, int i2) {
        FlexContainer flexContainer = this.LIZ;
        int childWidthMeasureSpec = flexContainer.getChildWidthMeasureSpec(i, flexContainer.getPaddingLeft() + this.LIZ.getPaddingRight() + flexItem.getMarginLeft() + flexItem.getMarginRight() + i2, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(childWidthMeasureSpec);
        if (size > flexItem.getMaxWidth()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.getMaxWidth(), View.MeasureSpec.getMode(childWidthMeasureSpec));
        }
        if (size >= flexItem.getMinWidth()) {
            return childWidthMeasureSpec;
        }
        return View.MeasureSpec.makeMeasureSpec(flexItem.getMinWidth(), View.MeasureSpec.getMode(childWidthMeasureSpec));
    }

    public final void LJIJ(int i, int i2, View view) {
        int measuredHeight;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - flexItem.getMarginLeft()) - flexItem.getMarginRight()) - this.LIZ.getDecorationLengthCrossAxis(view), flexItem.getMinWidth()), flexItem.getMaxWidth());
        long[] jArr = this.LJ;
        if (jArr != null) {
            measuredHeight = (int) (jArr[i2] >> 32);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        LJIJJLI(i2, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        this.LIZ.updateViewCache(i2, view);
    }

    public final void LJIJI(int i, int i2, View view) {
        int measuredWidth;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - flexItem.getMarginTop()) - flexItem.getMarginBottom()) - this.LIZ.getDecorationLengthCrossAxis(view), flexItem.getMinHeight()), flexItem.LJJJJLI());
        long[] jArr = this.LJ;
        if (jArr != null) {
            measuredWidth = (int) jArr[i2];
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        LJIJJLI(i2, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        this.LIZ.updateViewCache(i2, view);
    }

    public final void LJII(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        int flexItemCount = this.LIZ.getFlexItemCount();
        boolean[] zArr = this.LIZIZ;
        int i4 = 0;
        if (zArr == null) {
            if (flexItemCount < 10) {
                flexItemCount = 10;
            }
            this.LIZIZ = new boolean[flexItemCount];
        } else if (zArr.length < flexItemCount) {
            int length = zArr.length * 2;
            if (length >= flexItemCount) {
                flexItemCount = length;
            }
            this.LIZIZ = new boolean[flexItemCount];
        } else {
            Arrays.fill(zArr, false);
        }
        if (i3 >= this.LIZ.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.LIZ.getFlexDirection();
        int flexDirection2 = this.LIZ.getFlexDirection();
        if (flexDirection2 != 0 && flexDirection2 != 1) {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid flex direction: ");
                sb.append(flexDirection);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            int mode = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode != 1073741824) {
                size = this.LIZ.getLargestMainSize();
            }
            paddingLeft = this.LIZ.getPaddingTop();
            paddingRight = this.LIZ.getPaddingBottom();
        } else {
            int mode2 = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            if (mode2 != 1073741824) {
                size = this.LIZ.getLargestMainSize();
            }
            paddingLeft = this.LIZ.getPaddingLeft();
            paddingRight = this.LIZ.getPaddingRight();
        }
        int i5 = paddingLeft + paddingRight;
        int[] iArr = this.LIZJ;
        if (iArr != null) {
            i4 = iArr[i3];
        }
        List<C2289871EdK> flexLinesInternal = this.LIZ.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i4 < size2) {
            C2289871EdK c2289871EdK = flexLinesInternal.get(i4);
            if (c2289871EdK.LJ < size) {
                LJIIJJI(i, i2, c2289871EdK, size, i5, false);
            } else {
                LJIILLIIL(i, i2, c2289871EdK, size, i5, false);
            }
            i4++;
        }
    }

    public final void LJI(int i, int i2, int i3) {
        int mode;
        int size;
        int flexDirection = this.LIZ.getFlexDirection();
        if (flexDirection != 0 && flexDirection != 1) {
            if (flexDirection != 2 && flexDirection != 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid flex direction: ");
                sb.append(flexDirection);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
        } else {
            mode = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
        }
        List<C2289871EdK> flexLinesInternal = this.LIZ.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.LIZ.getSumOfCrossSize() + i3;
            int i4 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).LJI = size - i3;
                return;
            }
            if (flexLinesInternal.size() < 2) {
                return;
            }
            int alignContent = this.LIZ.getAlignContent();
            if (alignContent != 1) {
                if (alignContent != 2) {
                    if (alignContent != 3) {
                        if (alignContent != 4) {
                            if (alignContent != 5 || sumOfCrossSize >= size) {
                                return;
                            }
                            float size2 = (size - sumOfCrossSize) / flexLinesInternal.size();
                            int size3 = flexLinesInternal.size();
                            float f = 0.0f;
                            while (i4 < size3) {
                                C2289871EdK c2289871EdK = flexLinesInternal.get(i4);
                                float f2 = c2289871EdK.LJI + size2;
                                if (i4 == flexLinesInternal.size() - 1) {
                                    f2 += f;
                                    f = 0.0f;
                                }
                                int iRound = Math.round(f2);
                                f += f2 - iRound;
                                if (f > 1.0f) {
                                    iRound++;
                                    f -= 1.0f;
                                } else if (f < -1.0f) {
                                    iRound--;
                                    f += 1.0f;
                                }
                                c2289871EdK.LJI = iRound;
                                i4++;
                            }
                            return;
                        }
                        if (sumOfCrossSize >= size) {
                            this.LIZ.setFlexLines(LJ(size, sumOfCrossSize, flexLinesInternal));
                            return;
                        }
                        int size4 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                        ArrayList arrayList = new ArrayList();
                        C2289871EdK c2289871EdK2 = new C2289871EdK();
                        c2289871EdK2.LJI = size4;
                        for (C2289871EdK c2289871EdK3 : flexLinesInternal) {
                            arrayList.add(c2289871EdK2);
                            arrayList.add(c2289871EdK3);
                            arrayList.add(c2289871EdK2);
                        }
                        this.LIZ.setFlexLines(arrayList);
                        return;
                    }
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList2 = new ArrayList();
                    int size6 = flexLinesInternal.size();
                    float f3 = 0.0f;
                    while (i4 < size6) {
                        arrayList2.add(flexLinesInternal.get(i4));
                        if (i4 != flexLinesInternal.size() - 1) {
                            C2289871EdK c2289871EdK4 = new C2289871EdK();
                            if (i4 == flexLinesInternal.size() - 2) {
                                c2289871EdK4.LJI = Math.round(f3 + size5);
                                f3 = 0.0f;
                            } else {
                                c2289871EdK4.LJI = Math.round(size5);
                            }
                            int i5 = c2289871EdK4.LJI;
                            f3 += size5 - i5;
                            if (f3 > 1.0f) {
                                c2289871EdK4.LJI = i5 + 1;
                                f3 -= 1.0f;
                            } else if (f3 < -1.0f) {
                                c2289871EdK4.LJI = i5 - 1;
                                f3 += 1.0f;
                            }
                            arrayList2.add(c2289871EdK4);
                        }
                        i4++;
                    }
                    this.LIZ.setFlexLines(arrayList2);
                    return;
                }
                this.LIZ.setFlexLines(LJ(size, sumOfCrossSize, flexLinesInternal));
                return;
            }
            C2289871EdK c2289871EdK5 = new C2289871EdK();
            c2289871EdK5.LJI = size - sumOfCrossSize;
            flexLinesInternal.add(0, c2289871EdK5);
        }
    }

    public final void LIZ(List<C2289871EdK> list, C2289871EdK c2289871EdK, int i, int i2) {
        c2289871EdK.LJIIL = i2;
        this.LIZ.onNewFlexLineAdded(c2289871EdK);
        c2289871EdK.LJIILL = i;
        list.add(c2289871EdK);
    }

    public final void LJIJJLI(int i, int i2, int i3, View view) {
        long[] jArr = this.LIZLLL;
        if (jArr != null) {
            jArr[i] = (i2 & 4294967295L) | (i3 << 32);
        }
        long[] jArr2 = this.LJ;
        if (jArr2 != null) {
            jArr2[i] = (view.getMeasuredWidth() & 4294967295L) | (view.getMeasuredHeight() << 32);
        }
    }

    public final void LJIILJJIL(View view, C2289871EdK c2289871EdK, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.LIZ.getAlignItems();
        if (flexItem.LLFII() != -1) {
            alignItems = flexItem.LLFII();
        }
        int i5 = c2289871EdK.LJI;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems != 2) {
                    if (alignItems != 3) {
                        if (alignItems != 4) {
                            return;
                        }
                    } else if (this.LIZ.getFlexWrap() != 2) {
                        int iMax = Math.max(c2289871EdK.LJIIJJI - view.getBaseline(), flexItem.getMarginTop());
                        view.layout(i, i2 + iMax, i3, i4 + iMax);
                        return;
                    } else {
                        int iMax2 = Math.max((c2289871EdK.LJIIJJI - view.getMeasuredHeight()) + view.getBaseline(), flexItem.getMarginBottom());
                        view.layout(i, i2 - iMax2, i3, i4 - iMax2);
                        return;
                    }
                } else {
                    int measuredHeight = (((i5 - view.getMeasuredHeight()) + flexItem.getMarginTop()) - flexItem.getMarginBottom()) / 2;
                    if (this.LIZ.getFlexWrap() != 2) {
                        int i6 = i2 + measuredHeight;
                        view.layout(i, i6, i3, view.getMeasuredHeight() + i6);
                        return;
                    } else {
                        int i7 = i2 - measuredHeight;
                        view.layout(i, i7, i3, view.getMeasuredHeight() + i7);
                        return;
                    }
                }
            } else if (this.LIZ.getFlexWrap() != 2) {
                int i8 = i2 + i5;
                view.layout(i, (i8 - view.getMeasuredHeight()) - flexItem.getMarginBottom(), i3, i8 - flexItem.getMarginBottom());
                return;
            } else {
                view.layout(i, (i2 - i5) + view.getMeasuredHeight() + flexItem.getMarginTop(), i3, (i4 - i5) + view.getMeasuredHeight() + flexItem.getMarginTop());
                return;
            }
        }
        if (this.LIZ.getFlexWrap() != 2) {
            view.layout(i, i2 + flexItem.getMarginTop(), i3, i4 + flexItem.getMarginTop());
        } else {
            view.layout(i, i2 - flexItem.getMarginBottom(), i3, i4 - flexItem.getMarginBottom());
        }
    }

    public final void LJIIJJI(int i, int i2, C2289871EdK c2289871EdK, int i3, int i4, boolean z) {
        int i5;
        double d;
        double d2;
        float f = c2289871EdK.LJIIIZ;
        float f2 = 0.0f;
        if (f > 0.0f && i3 >= (i5 = c2289871EdK.LJ)) {
            float f3 = (i3 - i5) / f;
            c2289871EdK.LJ = i4 + c2289871EdK.LJFF;
            if (!z) {
                c2289871EdK.LJI = Integer.MIN_VALUE;
            }
            int i6 = 0;
            boolean z2 = false;
            int iMax = 0;
            float f4 = 0.0f;
            while (i6 < c2289871EdK.LJII) {
                int i7 = c2289871EdK.LJIILJJIL + i6;
                View reorderedFlexItemAt = this.LIZ.getReorderedFlexItemAt(i7);
                if (reorderedFlexItemAt != null && reorderedFlexItemAt.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                    int flexDirection = this.LIZ.getFlexDirection();
                    if (flexDirection != 0 && flexDirection != 1) {
                        int measuredHeight = reorderedFlexItemAt.getMeasuredHeight();
                        long[] jArr = this.LJ;
                        if (jArr != null) {
                            measuredHeight = (int) (jArr[i7] >> 32);
                        }
                        int measuredWidth = reorderedFlexItemAt.getMeasuredWidth();
                        long[] jArr2 = this.LJ;
                        if (jArr2 != null) {
                            measuredWidth = (int) jArr2[i7];
                        }
                        if (!this.LIZIZ[i7] && flexItem.LJZ() > f2) {
                            float fLJZ = measuredHeight + (flexItem.LJZ() * f3);
                            if (i6 == c2289871EdK.LJII - 1) {
                                fLJZ += f4;
                                f4 = 0.0f;
                            }
                            int iRound = Math.round(fLJZ);
                            if (iRound > flexItem.LJJJJLI()) {
                                iRound = flexItem.LJJJJLI();
                                this.LIZIZ[i7] = true;
                                c2289871EdK.LJIIIZ -= flexItem.LJZ();
                                z2 = true;
                            } else {
                                f4 += fLJZ - iRound;
                                double d3 = f4;
                                if (d3 > 1.0d) {
                                    iRound++;
                                    d2 = d3 - 1.0d;
                                } else if (d3 < -1.0d) {
                                    iRound--;
                                    d2 = d3 + 1.0d;
                                }
                                f4 = (float) d2;
                            }
                            int iLJIILIIL = LJIILIIL(i, flexItem, c2289871EdK.LJIIL);
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                            reorderedFlexItemAt.measure(iLJIILIIL, iMakeMeasureSpec);
                            measuredWidth = reorderedFlexItemAt.getMeasuredWidth();
                            measuredHeight = reorderedFlexItemAt.getMeasuredHeight();
                            LJIJJLI(i7, iLJIILIIL, iMakeMeasureSpec, reorderedFlexItemAt);
                            this.LIZ.updateViewCache(i7, reorderedFlexItemAt);
                        }
                        iMax = Math.max(iMax, measuredWidth + flexItem.getMarginLeft() + flexItem.getMarginRight() + this.LIZ.getDecorationLengthCrossAxis(reorderedFlexItemAt));
                        c2289871EdK.LJ += measuredHeight + flexItem.getMarginTop() + flexItem.getMarginBottom();
                    } else {
                        int measuredWidth2 = reorderedFlexItemAt.getMeasuredWidth();
                        long[] jArr3 = this.LJ;
                        if (jArr3 != null) {
                            measuredWidth2 = (int) jArr3[i7];
                        }
                        int measuredHeight2 = reorderedFlexItemAt.getMeasuredHeight();
                        long[] jArr4 = this.LJ;
                        if (jArr4 != null) {
                            measuredHeight2 = (int) (jArr4[i7] >> 32);
                        }
                        if (!this.LIZIZ[i7] && flexItem.LJZ() > 0.0f) {
                            float fLJZ2 = measuredWidth2 + (flexItem.LJZ() * f3);
                            if (i6 == c2289871EdK.LJII - 1) {
                                fLJZ2 += f4;
                                f4 = 0.0f;
                            }
                            int iRound2 = Math.round(fLJZ2);
                            if (iRound2 > flexItem.getMaxWidth()) {
                                iRound2 = flexItem.getMaxWidth();
                                this.LIZIZ[i7] = true;
                                c2289871EdK.LJIIIZ -= flexItem.LJZ();
                                z2 = true;
                            } else {
                                f4 += fLJZ2 - iRound2;
                                double d4 = f4;
                                if (d4 > 1.0d) {
                                    iRound2++;
                                    d = d4 - 1.0d;
                                } else if (d4 < -1.0d) {
                                    iRound2--;
                                    d = d4 + 1.0d;
                                }
                                f4 = (float) d;
                            }
                            int iLJIIL = LJIIL(i2, flexItem, c2289871EdK.LJIIL);
                            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                            reorderedFlexItemAt.measure(iMakeMeasureSpec2, iLJIIL);
                            measuredWidth2 = reorderedFlexItemAt.getMeasuredWidth();
                            measuredHeight2 = reorderedFlexItemAt.getMeasuredHeight();
                            LJIJJLI(i7, iMakeMeasureSpec2, iLJIIL, reorderedFlexItemAt);
                            this.LIZ.updateViewCache(i7, reorderedFlexItemAt);
                        }
                        iMax = Math.max(iMax, measuredHeight2 + flexItem.getMarginTop() + flexItem.getMarginBottom() + this.LIZ.getDecorationLengthCrossAxis(reorderedFlexItemAt));
                        c2289871EdK.LJ += measuredWidth2 + flexItem.getMarginLeft() + flexItem.getMarginRight();
                    }
                    c2289871EdK.LJI = Math.max(c2289871EdK.LJI, iMax);
                }
                i6++;
                f2 = 0.0f;
            }
            if (z2 && i5 != c2289871EdK.LJ) {
                LJIIJJI(i, i2, c2289871EdK, i3, i4, true);
            }
        }
    }

    public final void LJIILLIIL(int i, int i2, C2289871EdK c2289871EdK, int i3, int i4, boolean z) {
        int i5 = c2289871EdK.LJ;
        float f = c2289871EdK.LJIIJ;
        float f2 = 0.0f;
        if (f > 0.0f && i3 <= i5) {
            float f3 = (i5 - i3) / f;
            c2289871EdK.LJ = i4 + c2289871EdK.LJFF;
            if (!z) {
                c2289871EdK.LJI = Integer.MIN_VALUE;
            }
            int i6 = 0;
            boolean z2 = false;
            int iMax = 0;
            float f4 = 0.0f;
            while (i6 < c2289871EdK.LJII) {
                int i7 = c2289871EdK.LJIILJJIL + i6;
                View reorderedFlexItemAt = this.LIZ.getReorderedFlexItemAt(i7);
                if (reorderedFlexItemAt != null && reorderedFlexItemAt.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                    int flexDirection = this.LIZ.getFlexDirection();
                    if (flexDirection != 0 && flexDirection != 1) {
                        int measuredHeight = reorderedFlexItemAt.getMeasuredHeight();
                        long[] jArr = this.LJ;
                        if (jArr != null) {
                            measuredHeight = (int) (jArr[i7] >> 32);
                        }
                        int measuredWidth = reorderedFlexItemAt.getMeasuredWidth();
                        long[] jArr2 = this.LJ;
                        if (jArr2 != null) {
                            measuredWidth = (int) jArr2[i7];
                        }
                        if (!this.LIZIZ[i7] && flexItem.LLIIIZ() > f2) {
                            float fLLIIIZ = measuredHeight - (flexItem.LLIIIZ() * f3);
                            if (i6 == c2289871EdK.LJII - 1) {
                                fLLIIIZ += f4;
                                f4 = 0.0f;
                            }
                            int iRound = Math.round(fLLIIIZ);
                            if (iRound < flexItem.getMinHeight()) {
                                iRound = flexItem.getMinHeight();
                                this.LIZIZ[i7] = true;
                                c2289871EdK.LJIIJ -= flexItem.LLIIIZ();
                                z2 = true;
                            } else {
                                f4 += fLLIIIZ - iRound;
                                double d = f4;
                                if (d > 1.0d) {
                                    iRound++;
                                    f4 -= 1.0f;
                                } else if (d < -1.0d) {
                                    iRound--;
                                    f4 += 1.0f;
                                }
                            }
                            int iLJIILIIL = LJIILIIL(i, flexItem, c2289871EdK.LJIIL);
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                            reorderedFlexItemAt.measure(iLJIILIIL, iMakeMeasureSpec);
                            measuredWidth = reorderedFlexItemAt.getMeasuredWidth();
                            measuredHeight = reorderedFlexItemAt.getMeasuredHeight();
                            LJIJJLI(i7, iLJIILIIL, iMakeMeasureSpec, reorderedFlexItemAt);
                            this.LIZ.updateViewCache(i7, reorderedFlexItemAt);
                        }
                        iMax = Math.max(iMax, measuredWidth + flexItem.getMarginLeft() + flexItem.getMarginRight() + this.LIZ.getDecorationLengthCrossAxis(reorderedFlexItemAt));
                        c2289871EdK.LJ += measuredHeight + flexItem.getMarginTop() + flexItem.getMarginBottom();
                    } else {
                        int measuredWidth2 = reorderedFlexItemAt.getMeasuredWidth();
                        long[] jArr3 = this.LJ;
                        if (jArr3 != null) {
                            measuredWidth2 = (int) jArr3[i7];
                        }
                        int measuredHeight2 = reorderedFlexItemAt.getMeasuredHeight();
                        long[] jArr4 = this.LJ;
                        if (jArr4 != null) {
                            measuredHeight2 = (int) (jArr4[i7] >> 32);
                        }
                        if (!this.LIZIZ[i7] && flexItem.LLIIIZ() > 0.0f) {
                            float fLLIIIZ2 = measuredWidth2 - (flexItem.LLIIIZ() * f3);
                            if (i6 == c2289871EdK.LJII - 1) {
                                fLLIIIZ2 += f4;
                                f4 = 0.0f;
                            }
                            int iRound2 = Math.round(fLLIIIZ2);
                            if (iRound2 < flexItem.getMinWidth()) {
                                iRound2 = flexItem.getMinWidth();
                                this.LIZIZ[i7] = true;
                                c2289871EdK.LJIIJ -= flexItem.LLIIIZ();
                                z2 = true;
                            } else {
                                f4 += fLLIIIZ2 - iRound2;
                                double d2 = f4;
                                if (d2 > 1.0d) {
                                    iRound2++;
                                    f4 -= 1.0f;
                                } else if (d2 < -1.0d) {
                                    iRound2--;
                                    f4 += 1.0f;
                                }
                            }
                            int iLJIIL = LJIIL(i2, flexItem, c2289871EdK.LJIIL);
                            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                            reorderedFlexItemAt.measure(iMakeMeasureSpec2, iLJIIL);
                            measuredWidth2 = reorderedFlexItemAt.getMeasuredWidth();
                            measuredHeight2 = reorderedFlexItemAt.getMeasuredHeight();
                            LJIJJLI(i7, iMakeMeasureSpec2, iLJIIL, reorderedFlexItemAt);
                            this.LIZ.updateViewCache(i7, reorderedFlexItemAt);
                        }
                        iMax = Math.max(iMax, measuredHeight2 + flexItem.getMarginTop() + flexItem.getMarginBottom() + this.LIZ.getDecorationLengthCrossAxis(reorderedFlexItemAt));
                        c2289871EdK.LJ += measuredWidth2 + flexItem.getMarginLeft() + flexItem.getMarginRight();
                    }
                    c2289871EdK.LJI = Math.max(c2289871EdK.LJI, iMax);
                }
                i6++;
                f2 = 0.0f;
            }
            if (z2 && i5 != c2289871EdK.LJ) {
                LJIILLIIL(i, i2, c2289871EdK, i3, i4, true);
            }
        }
    }

    public final void LJIILL(View view, C2289871EdK c2289871EdK, boolean z, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.LIZ.getAlignItems();
        if (flexItem.LLFII() != -1) {
            alignItems = flexItem.LLFII();
        }
        int i5 = c2289871EdK.LJI;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems != 2) {
                    if (alignItems != 3 && alignItems != 4) {
                        return;
                    }
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    int measuredWidth = (((i5 - view.getMeasuredWidth()) + MarginLayoutParamsCompat.getMarginStart(marginLayoutParams)) - MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams)) / 2;
                    if (!z) {
                        view.layout(i + measuredWidth, i2, i3 + measuredWidth, i4);
                        return;
                    } else {
                        view.layout(i - measuredWidth, i2, i3 - measuredWidth, i4);
                        return;
                    }
                }
            } else if (!z) {
                view.layout(((i + i5) - view.getMeasuredWidth()) - flexItem.getMarginRight(), i2, ((i3 + i5) - view.getMeasuredWidth()) - flexItem.getMarginRight(), i4);
                return;
            } else {
                view.layout((i - i5) + view.getMeasuredWidth() + flexItem.getMarginLeft(), i2, (i3 - i5) + view.getMeasuredWidth() + flexItem.getMarginLeft(), i4);
                return;
            }
        }
        if (!z) {
            view.layout(i + flexItem.getMarginLeft(), i2, i3 + flexItem.getMarginLeft(), i4);
        } else {
            view.layout(i - flexItem.getMarginRight(), i2, i3 - flexItem.getMarginRight(), i4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0073 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0213 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0241  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C2289931EdQ r29, int r30, int r31, int r32, int r33, int r34, java.util.List<X.C2289871EdK> r35) {
        /*
            Method dump skipped, instructions count: 852
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2289861EdJ.LIZIZ(X.1EdQ, int, int, int, int, int, java.util.List):void");
    }
}
