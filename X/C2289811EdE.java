package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MarginLayoutParamsCompat;
import com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem;
import com.bytedance.android.live.broadcast.utils.flexlayout.FlexboxLayoutManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1EdE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2289811EdE {
    public final InterfaceC2289941EdR LIZ;
    public boolean[] LIZIZ;
    public int[] LIZJ;
    public long[] LIZLLL;
    public long[] LJ;

    public C2289811EdE(InterfaceC2289941EdR interfaceC2289941EdR) {
        this.LIZ = interfaceC2289941EdR;
    }

    public final void LJFF(int i) {
        int[] iArr = this.LIZJ;
        if (iArr == null) {
            this.LIZJ = new int[Math.max(i, 10)];
        } else {
            if (iArr.length >= i) {
                return;
            }
            this.LIZJ = Arrays.copyOf(this.LIZJ, Math.max(iArr.length * 2, i));
        }
    }

    public final void LJI(int i) {
        long[] jArr = this.LIZLLL;
        if (jArr == null) {
            this.LIZLLL = new long[Math.max(i, 10)];
        } else {
            if (jArr.length >= i) {
                return;
            }
            this.LIZLLL = Arrays.copyOf(this.LIZLLL, Math.max(jArr.length * 2, i));
        }
    }

    public final void LJII(int i) {
        long[] jArr = this.LJ;
        if (jArr == null) {
            this.LJ = new long[Math.max(i, 10)];
        } else {
            if (jArr.length >= i) {
                return;
            }
            this.LJ = Arrays.copyOf(this.LJ, Math.max(jArr.length * 2, i));
        }
    }

    public final void LJIILLIIL(int i) {
        int i2;
        View flexItemAt;
        if (i >= ((FlexboxLayoutManager) this.LIZ).getFlexItemCount()) {
            return;
        }
        InterfaceC2289941EdR interfaceC2289941EdR = this.LIZ;
        int i3 = ((FlexboxLayoutManager) interfaceC2289941EdR).a;
        if (((FlexboxLayoutManager) interfaceC2289941EdR).c == 4) {
            int[] iArr = this.LIZJ;
            if (iArr != null) {
                i2 = iArr[i];
            } else {
                i2 = 0;
            }
            List<C2289841EdH> list = ((FlexboxLayoutManager) interfaceC2289941EdR).g;
            int size = list.size();
            while (i2 < size) {
                C2289841EdH c2289841EdH = list.get(i2);
                int i4 = c2289841EdH.LIZLLL;
                for (int i5 = 0; i5 < i4; i5++) {
                    int i6 = c2289841EdH.LJIIJ + i5;
                    if (i5 < ((FlexboxLayoutManager) this.LIZ).getFlexItemCount() && (flexItemAt = ((FlexboxLayoutManager) this.LIZ).getFlexItemAt(i6)) != null && flexItemAt.getVisibility() != 8) {
                        FlexItem flexItem = (FlexItem) flexItemAt.getLayoutParams();
                        if (flexItem.LLFII() == -1 || flexItem.LLFII() == 4) {
                            if (i3 != 0 && i3 != 1) {
                                if (i3 != 2 && i3 != 3) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("Invalid flex direction: ");
                                    sb.append(i3);
                                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                                }
                                LJIILJJIL(c2289841EdH.LIZJ, i6, flexItemAt);
                            } else {
                                LJIILL(c2289841EdH.LIZJ, i6, flexItemAt);
                            }
                        }
                    }
                }
                i2++;
            }
            return;
        }
        for (C2289841EdH c2289841EdH2 : ((FlexboxLayoutManager) interfaceC2289941EdR).g) {
            Iterator it = ((ArrayList) c2289841EdH2.LJIIIZ).iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                View flexItemAt2 = ((FlexboxLayoutManager) this.LIZ).getFlexItemAt(num.intValue());
                if (i3 != 0 && i3 != 1) {
                    if (i3 != 2 && i3 != 3) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Invalid flex direction: ");
                        sb2.append(i3);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                    }
                    LJIILJJIL(c2289841EdH2.LIZJ, num.intValue(), flexItemAt2);
                } else {
                    LJIILL(c2289841EdH2.LIZJ, num.intValue(), flexItemAt2);
                }
            }
        }
    }

    public final void LIZLLL(int i, List list) {
        int i2 = this.LIZJ[i];
        if (i2 == -1) {
            i2 = 0;
        }
        if (list.size() > i2) {
            list.subList(i2, list.size()).clear();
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

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(int r6, android.view.View r7) {
        /*
            r5 = this;
            android.view.ViewGroup$LayoutParams r4 = r7.getLayoutParams()
            com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem r4 = (com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem) r4
            int r3 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r0 = r4.getMinWidth()
            if (r3 >= r0) goto L49
            int r3 = r4.getMinWidth()
        L18:
            r1 = 1
        L19:
            int r0 = r4.getMinHeight()
            if (r2 >= r0) goto L3b
            int r2 = r4.getMinHeight()
        L23:
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r5.LJIIZILJ(r6, r1, r0, r7)
            X.1EdR r0 = r5.LIZ
            com.bytedance.android.live.broadcast.utils.flexlayout.FlexboxLayoutManager r0 = (com.bytedance.android.live.broadcast.utils.flexlayout.FlexboxLayoutManager) r0
            r0.updateViewCache(r6, r7)
        L3a:
            return
        L3b:
            int r0 = r4.LJJJJLI()
            if (r2 <= r0) goto L46
            int r2 = r4.LJJJJLI()
            goto L23
        L46:
            if (r1 == 0) goto L3a
            goto L23
        L49:
            int r0 = r4.getMaxWidth()
            if (r3 <= r0) goto L54
            int r3 = r4.getMaxWidth()
            goto L18
        L54:
            r1 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2289811EdE.LIZJ(int, android.view.View):void");
    }

    public final int LJIIIZ(int i, FlexItem flexItem, int i2) {
        InterfaceC2289941EdR interfaceC2289941EdR = this.LIZ;
        int childHeightMeasureSpec = ((FlexboxLayoutManager) interfaceC2289941EdR).getChildHeightMeasureSpec(i, interfaceC2289941EdR.getPaddingTop() + this.LIZ.getPaddingBottom() + flexItem.getMarginTop() + flexItem.getMarginBottom() + i2, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(childHeightMeasureSpec);
        if (size > flexItem.LJJJJLI()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.LJJJJLI(), View.MeasureSpec.getMode(childHeightMeasureSpec));
        }
        if (size >= flexItem.getMinHeight()) {
            return childHeightMeasureSpec;
        }
        return View.MeasureSpec.makeMeasureSpec(flexItem.getMinHeight(), View.MeasureSpec.getMode(childHeightMeasureSpec));
    }

    public final int LJIIJ(int i, FlexItem flexItem, int i2) {
        InterfaceC2289941EdR interfaceC2289941EdR = this.LIZ;
        int childWidthMeasureSpec = ((FlexboxLayoutManager) interfaceC2289941EdR).getChildWidthMeasureSpec(i, interfaceC2289941EdR.getPaddingLeft() + this.LIZ.getPaddingRight() + flexItem.getMarginLeft() + flexItem.getMarginRight() + i2, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(childWidthMeasureSpec);
        if (size > flexItem.getMaxWidth()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.getMaxWidth(), View.MeasureSpec.getMode(childWidthMeasureSpec));
        }
        if (size >= flexItem.getMinWidth()) {
            return childWidthMeasureSpec;
        }
        return View.MeasureSpec.makeMeasureSpec(flexItem.getMinWidth(), View.MeasureSpec.getMode(childWidthMeasureSpec));
    }

    public final void LJIILJJIL(int i, int i2, View view) {
        int measuredHeight;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - flexItem.getMarginLeft()) - flexItem.getMarginRight()) - ((FlexboxLayoutManager) this.LIZ).getDecorationLengthCrossAxis(view), flexItem.getMinWidth()), flexItem.getMaxWidth());
        long[] jArr = this.LJ;
        if (jArr != null) {
            measuredHeight = (int) (jArr[i2] >> 32);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        LJIIZILJ(i2, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        ((FlexboxLayoutManager) this.LIZ).updateViewCache(i2, view);
    }

    public final void LJIILL(int i, int i2, View view) {
        int measuredWidth;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - flexItem.getMarginTop()) - flexItem.getMarginBottom()) - ((FlexboxLayoutManager) this.LIZ).getDecorationLengthCrossAxis(view), flexItem.getMinHeight()), flexItem.LJJJJLI());
        long[] jArr = this.LJ;
        if (jArr != null) {
            measuredWidth = (int) jArr[i2];
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        LJIIZILJ(i2, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        ((FlexboxLayoutManager) this.LIZ).updateViewCache(i2, view);
    }

    public final void LJ(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        int flexItemCount = ((FlexboxLayoutManager) this.LIZ).getFlexItemCount();
        boolean[] zArr = this.LIZIZ;
        int i4 = 0;
        if (zArr == null) {
            this.LIZIZ = new boolean[Math.max(flexItemCount, 10)];
        } else if (zArr.length < flexItemCount) {
            this.LIZIZ = new boolean[Math.max(zArr.length * 2, flexItemCount)];
        } else {
            Arrays.fill(zArr, false);
        }
        if (i3 >= ((FlexboxLayoutManager) this.LIZ).getFlexItemCount()) {
            return;
        }
        InterfaceC2289941EdR interfaceC2289941EdR = this.LIZ;
        int i5 = ((FlexboxLayoutManager) interfaceC2289941EdR).a;
        int i6 = ((FlexboxLayoutManager) interfaceC2289941EdR).a;
        if (i6 != 0 && i6 != 1) {
            if (i6 != 2 && i6 != 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid flex direction: ");
                sb.append(i5);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            int mode = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode != 1073741824) {
                size = ((FlexboxLayoutManager) this.LIZ).getLargestMainSize();
            }
            paddingLeft = this.LIZ.getPaddingTop();
            paddingRight = this.LIZ.getPaddingBottom();
        } else {
            int mode2 = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int largestMainSize = ((FlexboxLayoutManager) this.LIZ).getLargestMainSize();
            if (mode2 != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.LIZ.getPaddingLeft();
            paddingRight = this.LIZ.getPaddingRight();
        }
        int i7 = paddingLeft + paddingRight;
        int[] iArr = this.LIZJ;
        if (iArr != null) {
            i4 = iArr[i3];
        }
        List<C2289841EdH> list = ((FlexboxLayoutManager) this.LIZ).g;
        int size2 = list.size();
        while (i4 < size2) {
            C2289841EdH c2289841EdH = list.get(i4);
            int i8 = c2289841EdH.LIZ;
            if (i8 < size && c2289841EdH.LJIIL) {
                LJIIIIZZ(i, i2, c2289841EdH, size, i7, false);
            } else if (i8 > size && c2289841EdH.LJIILIIL) {
                LJIILIIL(i, i2, c2289841EdH, size, i7, false);
            }
            i4++;
        }
    }

    public final void LIZ(List<C2289841EdH> list, C2289841EdH c2289841EdH, int i, int i2) {
        c2289841EdH.LJIIIIZZ = i2;
        this.LIZ.getClass();
        c2289841EdH.LJIIJJI = i;
        list.add(c2289841EdH);
    }

    public final void LJIIZILJ(int i, int i2, int i3, View view) {
        long[] jArr = this.LIZLLL;
        if (jArr != null) {
            jArr[i] = (i2 & 4294967295L) | (i3 << 32);
        }
        long[] jArr2 = this.LJ;
        if (jArr2 != null) {
            jArr2[i] = (view.getMeasuredWidth() & 4294967295L) | (view.getMeasuredHeight() << 32);
        }
    }

    public final void LJIIJJI(View view, C2289841EdH c2289841EdH, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iLLFII = ((FlexboxLayoutManager) this.LIZ).c;
        if (flexItem.LLFII() != -1) {
            iLLFII = flexItem.LLFII();
        }
        int i5 = c2289841EdH.LIZJ;
        if (iLLFII != 0) {
            if (iLLFII != 1) {
                if (iLLFII != 2) {
                    if (iLLFII != 3) {
                        if (iLLFII != 4) {
                            return;
                        }
                    } else if (((FlexboxLayoutManager) this.LIZ).b != 2) {
                        int iMax = Math.max(c2289841EdH.LJII - view.getBaseline(), flexItem.getMarginTop());
                        view.layout(i, i2 + iMax, i3, i4 + iMax);
                        return;
                    } else {
                        int iMax2 = Math.max((c2289841EdH.LJII - view.getMeasuredHeight()) + view.getBaseline(), flexItem.getMarginBottom());
                        view.layout(i, i2 - iMax2, i3, i4 - iMax2);
                        return;
                    }
                } else {
                    int measuredHeight = (((i5 - view.getMeasuredHeight()) + flexItem.getMarginTop()) - flexItem.getMarginBottom()) / 2;
                    if (((FlexboxLayoutManager) this.LIZ).b != 2) {
                        int i6 = i2 + measuredHeight;
                        view.layout(i, i6, i3, view.getMeasuredHeight() + i6);
                        return;
                    } else {
                        int i7 = i2 - measuredHeight;
                        view.layout(i, i7, i3, view.getMeasuredHeight() + i7);
                        return;
                    }
                }
            } else if (((FlexboxLayoutManager) this.LIZ).b != 2) {
                int i8 = i2 + i5;
                view.layout(i, (i8 - view.getMeasuredHeight()) - flexItem.getMarginBottom(), i3, i8 - flexItem.getMarginBottom());
                return;
            } else {
                view.layout(i, (i2 - i5) + view.getMeasuredHeight() + flexItem.getMarginTop(), i3, (i4 - i5) + view.getMeasuredHeight() + flexItem.getMarginTop());
                return;
            }
        }
        if (((FlexboxLayoutManager) this.LIZ).b != 2) {
            view.layout(i, i2 + flexItem.getMarginTop(), i3, i4 + flexItem.getMarginTop());
        } else {
            view.layout(i, i2 - flexItem.getMarginBottom(), i3, i4 - flexItem.getMarginBottom());
        }
    }

    public final void LJIIIIZZ(int i, int i2, C2289841EdH c2289841EdH, int i3, int i4, boolean z) {
        int i5;
        double d;
        double d2;
        float f = c2289841EdH.LJFF;
        float f2 = 0.0f;
        if (f > 0.0f && i3 >= (i5 = c2289841EdH.LIZ)) {
            float f3 = (i3 - i5) / f;
            c2289841EdH.LIZ = i4 + c2289841EdH.LIZIZ;
            if (!z) {
                c2289841EdH.LIZJ = Integer.MIN_VALUE;
            }
            int i6 = 0;
            boolean z2 = false;
            int iMax = 0;
            float f4 = 0.0f;
            while (i6 < c2289841EdH.LIZLLL) {
                int i7 = c2289841EdH.LJIIJ + i6;
                View flexItemAt = ((FlexboxLayoutManager) this.LIZ).getFlexItemAt(i7);
                if (flexItemAt != null && flexItemAt.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) flexItemAt.getLayoutParams();
                    int i8 = ((FlexboxLayoutManager) this.LIZ).a;
                    if (i8 != 0 && i8 != 1) {
                        int measuredHeight = flexItemAt.getMeasuredHeight();
                        long[] jArr = this.LJ;
                        if (jArr != null) {
                            measuredHeight = (int) (jArr[i7] >> 32);
                        }
                        int measuredWidth = flexItemAt.getMeasuredWidth();
                        long[] jArr2 = this.LJ;
                        if (jArr2 != null) {
                            measuredWidth = (int) jArr2[i7];
                        }
                        if (!this.LIZIZ[i7] && flexItem.LJZ() > f2) {
                            float fLJZ = measuredHeight + (flexItem.LJZ() * f3);
                            if (i6 == c2289841EdH.LIZLLL - 1) {
                                fLJZ += f4;
                                f4 = 0.0f;
                            }
                            int iRound = Math.round(fLJZ);
                            if (iRound > flexItem.LJJJJLI()) {
                                iRound = flexItem.LJJJJLI();
                                this.LIZIZ[i7] = true;
                                c2289841EdH.LJFF -= flexItem.LJZ();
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
                            int iLJIIJ = LJIIJ(i, flexItem, c2289841EdH.LJIIIIZZ);
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                            flexItemAt.measure(iLJIIJ, iMakeMeasureSpec);
                            measuredWidth = flexItemAt.getMeasuredWidth();
                            measuredHeight = flexItemAt.getMeasuredHeight();
                            LJIIZILJ(i7, iLJIIJ, iMakeMeasureSpec, flexItemAt);
                            ((FlexboxLayoutManager) this.LIZ).updateViewCache(i7, flexItemAt);
                        }
                        iMax = Math.max(iMax, measuredWidth + flexItem.getMarginLeft() + flexItem.getMarginRight() + ((FlexboxLayoutManager) this.LIZ).getDecorationLengthCrossAxis(flexItemAt));
                        c2289841EdH.LIZ += measuredHeight + flexItem.getMarginTop() + flexItem.getMarginBottom();
                    } else {
                        int measuredWidth2 = flexItemAt.getMeasuredWidth();
                        long[] jArr3 = this.LJ;
                        if (jArr3 != null) {
                            measuredWidth2 = (int) jArr3[i7];
                        }
                        int measuredHeight2 = flexItemAt.getMeasuredHeight();
                        long[] jArr4 = this.LJ;
                        if (jArr4 != null) {
                            measuredHeight2 = (int) (jArr4[i7] >> 32);
                        }
                        if (!this.LIZIZ[i7] && flexItem.LJZ() > 0.0f) {
                            float fLJZ2 = measuredWidth2 + (flexItem.LJZ() * f3);
                            if (i6 == c2289841EdH.LIZLLL - 1) {
                                fLJZ2 += f4;
                                f4 = 0.0f;
                            }
                            int iRound2 = Math.round(fLJZ2);
                            if (iRound2 > flexItem.getMaxWidth()) {
                                iRound2 = flexItem.getMaxWidth();
                                this.LIZIZ[i7] = true;
                                c2289841EdH.LJFF -= flexItem.LJZ();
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
                            int iLJIIIZ = LJIIIZ(i2, flexItem, c2289841EdH.LJIIIIZZ);
                            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                            flexItemAt.measure(iMakeMeasureSpec2, iLJIIIZ);
                            measuredWidth2 = flexItemAt.getMeasuredWidth();
                            measuredHeight2 = flexItemAt.getMeasuredHeight();
                            LJIIZILJ(i7, iMakeMeasureSpec2, iLJIIIZ, flexItemAt);
                            ((FlexboxLayoutManager) this.LIZ).updateViewCache(i7, flexItemAt);
                        }
                        iMax = Math.max(iMax, measuredHeight2 + flexItem.getMarginTop() + flexItem.getMarginBottom() + ((FlexboxLayoutManager) this.LIZ).getDecorationLengthCrossAxis(flexItemAt));
                        c2289841EdH.LIZ += measuredWidth2 + flexItem.getMarginLeft() + flexItem.getMarginRight();
                    }
                    c2289841EdH.LIZJ = Math.max(c2289841EdH.LIZJ, iMax);
                }
                i6++;
                f2 = 0.0f;
            }
            if (z2 && i5 != c2289841EdH.LIZ) {
                LJIIIIZZ(i, i2, c2289841EdH, i3, i4, true);
            }
        }
    }

    public final void LJIILIIL(int i, int i2, C2289841EdH c2289841EdH, int i3, int i4, boolean z) {
        int i5 = c2289841EdH.LIZ;
        float f = c2289841EdH.LJI;
        float f2 = 0.0f;
        if (f > 0.0f && i3 <= i5) {
            float f3 = (i5 - i3) / f;
            c2289841EdH.LIZ = i4 + c2289841EdH.LIZIZ;
            if (!z) {
                c2289841EdH.LIZJ = Integer.MIN_VALUE;
            }
            int i6 = 0;
            boolean z2 = false;
            int iMax = 0;
            float f4 = 0.0f;
            while (i6 < c2289841EdH.LIZLLL) {
                int i7 = c2289841EdH.LJIIJ + i6;
                View flexItemAt = ((FlexboxLayoutManager) this.LIZ).getFlexItemAt(i7);
                if (flexItemAt != null && flexItemAt.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) flexItemAt.getLayoutParams();
                    int i8 = ((FlexboxLayoutManager) this.LIZ).a;
                    if (i8 != 0 && i8 != 1) {
                        int measuredHeight = flexItemAt.getMeasuredHeight();
                        long[] jArr = this.LJ;
                        if (jArr != null) {
                            measuredHeight = (int) (jArr[i7] >> 32);
                        }
                        int measuredWidth = flexItemAt.getMeasuredWidth();
                        long[] jArr2 = this.LJ;
                        if (jArr2 != null) {
                            measuredWidth = (int) jArr2[i7];
                        }
                        if (!this.LIZIZ[i7] && flexItem.LLIIIZ() > f2) {
                            float fLLIIIZ = measuredHeight - (flexItem.LLIIIZ() * f3);
                            if (i6 == c2289841EdH.LIZLLL - 1) {
                                fLLIIIZ += f4;
                                f4 = 0.0f;
                            }
                            int iRound = Math.round(fLLIIIZ);
                            if (iRound < flexItem.getMinHeight()) {
                                iRound = flexItem.getMinHeight();
                                this.LIZIZ[i7] = true;
                                c2289841EdH.LJI -= flexItem.LLIIIZ();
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
                            int iLJIIJ = LJIIJ(i, flexItem, c2289841EdH.LJIIIIZZ);
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                            flexItemAt.measure(iLJIIJ, iMakeMeasureSpec);
                            measuredWidth = flexItemAt.getMeasuredWidth();
                            measuredHeight = flexItemAt.getMeasuredHeight();
                            LJIIZILJ(i7, iLJIIJ, iMakeMeasureSpec, flexItemAt);
                            ((FlexboxLayoutManager) this.LIZ).updateViewCache(i7, flexItemAt);
                        }
                        iMax = Math.max(iMax, measuredWidth + flexItem.getMarginLeft() + flexItem.getMarginRight() + ((FlexboxLayoutManager) this.LIZ).getDecorationLengthCrossAxis(flexItemAt));
                        c2289841EdH.LIZ += measuredHeight + flexItem.getMarginTop() + flexItem.getMarginBottom();
                    } else {
                        int measuredWidth2 = flexItemAt.getMeasuredWidth();
                        long[] jArr3 = this.LJ;
                        if (jArr3 != null) {
                            measuredWidth2 = (int) jArr3[i7];
                        }
                        int measuredHeight2 = flexItemAt.getMeasuredHeight();
                        long[] jArr4 = this.LJ;
                        if (jArr4 != null) {
                            measuredHeight2 = (int) (jArr4[i7] >> 32);
                        }
                        if (!this.LIZIZ[i7] && flexItem.LLIIIZ() > 0.0f) {
                            float fLLIIIZ2 = measuredWidth2 - (flexItem.LLIIIZ() * f3);
                            if (i6 == c2289841EdH.LIZLLL - 1) {
                                fLLIIIZ2 += f4;
                                f4 = 0.0f;
                            }
                            int iRound2 = Math.round(fLLIIIZ2);
                            if (iRound2 < flexItem.getMinWidth()) {
                                iRound2 = flexItem.getMinWidth();
                                this.LIZIZ[i7] = true;
                                c2289841EdH.LJI -= flexItem.LLIIIZ();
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
                            int iLJIIIZ = LJIIIZ(i2, flexItem, c2289841EdH.LJIIIIZZ);
                            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                            flexItemAt.measure(iMakeMeasureSpec2, iLJIIIZ);
                            measuredWidth2 = flexItemAt.getMeasuredWidth();
                            measuredHeight2 = flexItemAt.getMeasuredHeight();
                            LJIIZILJ(i7, iMakeMeasureSpec2, iLJIIIZ, flexItemAt);
                            ((FlexboxLayoutManager) this.LIZ).updateViewCache(i7, flexItemAt);
                        }
                        iMax = Math.max(iMax, measuredHeight2 + flexItem.getMarginTop() + flexItem.getMarginBottom() + ((FlexboxLayoutManager) this.LIZ).getDecorationLengthCrossAxis(flexItemAt));
                        c2289841EdH.LIZ += measuredWidth2 + flexItem.getMarginLeft() + flexItem.getMarginRight();
                    }
                    c2289841EdH.LIZJ = Math.max(c2289841EdH.LIZJ, iMax);
                }
                i6++;
                f2 = 0.0f;
            }
            if (z2 && i5 != c2289841EdH.LIZ) {
                LJIILIIL(i, i2, c2289841EdH, i3, i4, true);
            }
        }
    }

    public final void LJIIL(View view, C2289841EdH c2289841EdH, boolean z, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iLLFII = ((FlexboxLayoutManager) this.LIZ).c;
        if (flexItem.LLFII() != -1) {
            iLLFII = flexItem.LLFII();
        }
        int i5 = c2289841EdH.LIZJ;
        if (iLLFII != 0) {
            if (iLLFII != 1) {
                if (iLLFII != 2) {
                    if (iLLFII != 3 && iLLFII != 4) {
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

    /* JADX WARN: Removed duplicated region for block: B:102:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0275 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0075 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0242  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C2289951EdS r28, int r29, int r30, int r31, int r32, int r33, java.util.List<X.C2289841EdH> r34) {
        /*
            Method dump skipped, instructions count: 997
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2289811EdE.LIZIZ(X.1EdS, int, int, int, int, int, java.util.List):void");
    }
}
