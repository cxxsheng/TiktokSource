package androidx.core.view;

import X.C1EUB;
import android.view.View;
import android.view.ViewParent;
import com.GlobalProxyLancet;

/* loaded from: classes46.dex */
public class NestedScrollingChildHelper {
    public boolean mIsNestedScrollingEnabled;
    public ViewParent mNestedScrollingParentNonTouch;
    public ViewParent mNestedScrollingParentTouch;
    public int[] mTempNestedScrollConsumed;
    public final View mView;

    public boolean isNestedScrollingEnabled() {
        return this.mIsNestedScrollingEnabled;
    }

    public boolean hasNestedScrollingParent() {
        return hasNestedScrollingParent(0);
    }

    public void onDetachedFromWindow() {
        ViewCompat.stopNestedScroll(this.mView);
    }

    public void stopNestedScroll() {
        stopNestedScroll(0);
    }

    private int[] getTempNestedScrollConsumed() {
        if (this.mTempNestedScrollConsumed == null) {
            this.mTempNestedScrollConsumed = new int[2];
        }
        return this.mTempNestedScrollConsumed;
    }

    public NestedScrollingChildHelper(View view) {
        this.mView = view;
    }

    public void onStopNestedScroll(View view) {
        ViewCompat.stopNestedScroll(this.mView);
    }

    public boolean startNestedScroll(int i) {
        return startNestedScroll(i, 0);
    }

    private ViewParent getNestedScrollingParentForType(int i) {
        if (i != 0) {
            if (i != 1) {
                return null;
            }
            return this.mNestedScrollingParentNonTouch;
        }
        return this.mNestedScrollingParentTouch;
    }

    public boolean hasNestedScrollingParent(int i) {
        if (getNestedScrollingParentForType(i) != null) {
            return true;
        }
        return false;
    }

    public void setNestedScrollingEnabled(boolean z) {
        if (this.mIsNestedScrollingEnabled) {
            ViewCompat.stopNestedScroll(this.mView);
        }
        this.mIsNestedScrollingEnabled = z;
    }

    public void stopNestedScroll(int i) {
        ViewParent nestedScrollingParentForType = getNestedScrollingParentForType(i);
        if (nestedScrollingParentForType != null) {
            View view = this.mView;
            if (nestedScrollingParentForType instanceof NestedScrollingParent2) {
                ((NestedScrollingParent2) nestedScrollingParentForType).onStopNestedScroll(view, i);
            } else if (i == 0) {
                try {
                    C1EUB.LJI(nestedScrollingParentForType, view);
                } catch (AbstractMethodError unused) {
                }
            }
            setNestedScrollingParentForType(i, null);
        }
    }

    private void setNestedScrollingParentForType(int i, ViewParent viewParent) {
        if (i != 0) {
            if (i == 1) {
                this.mNestedScrollingParentNonTouch = viewParent;
                return;
            }
            return;
        }
        this.mNestedScrollingParentTouch = viewParent;
    }

    public boolean dispatchNestedPreFling(float f, float f2) {
        ViewParent nestedScrollingParentForType;
        if (!isNestedScrollingEnabled() || (nestedScrollingParentForType = getNestedScrollingParentForType(0)) == null) {
            return false;
        }
        try {
            return C1EUB.LIZIZ(nestedScrollingParentForType, this.mView, f, f2);
        } catch (AbstractMethodError unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0049 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean startNestedScroll(int r8, int r9) {
        /*
            r7 = this;
            boolean r0 = r7.hasNestedScrollingParent(r9)
            r6 = 1
            if (r0 == 0) goto L8
            return r6
        L8:
            boolean r0 = r7.isNestedScrollingEnabled()
            r5 = 0
            if (r0 == 0) goto L4f
            android.view.View r0 = r7.mView
            android.view.ViewParent r4 = r0.getParent()
            android.view.View r3 = r7.mView
        L17:
            if (r4 == 0) goto L4f
            android.view.View r2 = r7.mView
            boolean r1 = r4 instanceof androidx.core.view.NestedScrollingParent2
            if (r1 == 0) goto L3b
            r0 = r4
            androidx.core.view.NestedScrollingParent2 r0 = (androidx.core.view.NestedScrollingParent2) r0
            boolean r0 = r0.onStartNestedScroll(r3, r2, r8, r9)
        L26:
            if (r0 == 0) goto L42
            r7.setNestedScrollingParentForType(r9, r4)
            android.view.View r0 = r7.mView
            if (r1 == 0) goto L35
            androidx.core.view.NestedScrollingParent2 r4 = (androidx.core.view.NestedScrollingParent2) r4
            r4.onNestedScrollAccepted(r3, r0, r8, r9)
        L34:
            return r6
        L35:
            if (r9 != 0) goto L34
            X.C1EUB.LJ(r4, r3, r0, r8)     // Catch: java.lang.AbstractMethodError -> L34
            goto L4e
        L3b:
            if (r9 != 0) goto L42
            boolean r0 = X.C1EUB.LJFF(r4, r3, r2, r8)     // Catch: java.lang.AbstractMethodError -> L42
            goto L26
        L42:
            boolean r0 = r4 instanceof android.view.View
            if (r0 == 0) goto L49
            r3 = r4
            android.view.View r3 = (android.view.View) r3
        L49:
            android.view.ViewParent r4 = r4.getParent()
            goto L17
        L4e:
            return r6
        L4f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.NestedScrollingChildHelper.startNestedScroll(int, int):boolean");
    }

    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        ViewParent nestedScrollingParentForType;
        if (!isNestedScrollingEnabled() || (nestedScrollingParentForType = getNestedScrollingParentForType(0)) == null) {
            return false;
        }
        try {
            return C1EUB.LIZ(nestedScrollingParentForType, this.mView, f, f2, z);
        } catch (AbstractMethodError unused) {
            return false;
        }
    }

    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return dispatchNestedPreScroll(i, i2, iArr, iArr2, 0);
    }

    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return dispatchNestedScrollInternal(i, i2, i3, i4, iArr, 0, null);
    }

    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent nestedScrollingParentForType;
        int i4;
        int i5;
        int[] tempNestedScrollConsumed = iArr;
        if (!isNestedScrollingEnabled() || (nestedScrollingParentForType = getNestedScrollingParentForType(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
            }
        } else {
            if (iArr2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.mView, iArr2);
                i4 = iArr2[0];
                i5 = iArr2[1];
            } else {
                i4 = 0;
                i5 = 0;
            }
            if (tempNestedScrollConsumed == null) {
                tempNestedScrollConsumed = getTempNestedScrollConsumed();
            }
            tempNestedScrollConsumed[0] = 0;
            tempNestedScrollConsumed[1] = 0;
            View view = this.mView;
            if (nestedScrollingParentForType instanceof NestedScrollingParent2) {
                ((NestedScrollingParent2) nestedScrollingParentForType).onNestedPreScroll(view, i, i2, tempNestedScrollConsumed, i3);
            } else if (i3 == 0) {
                try {
                    C1EUB.LIZJ(nestedScrollingParentForType, view, i, i2, tempNestedScrollConsumed);
                } catch (AbstractMethodError unused) {
                }
            }
            if (iArr2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.mView, iArr2);
                iArr2[0] = iArr2[0] - i4;
                iArr2[1] = iArr2[1] - i5;
            }
            if (tempNestedScrollConsumed[0] != 0 || tempNestedScrollConsumed[1] != 0) {
                return true;
            }
        }
        return false;
    }

    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return dispatchNestedScrollInternal(i, i2, i3, i4, iArr, i5, null);
    }

    public void dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        dispatchNestedScrollInternal(i, i2, i3, i4, iArr, i5, iArr2);
    }

    private boolean dispatchNestedScrollInternal(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent nestedScrollingParentForType;
        int i6;
        int i7;
        int[] tempNestedScrollConsumed = iArr2;
        if (!isNestedScrollingEnabled() || (nestedScrollingParentForType = getNestedScrollingParentForType(i5)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.mView, iArr);
            i6 = iArr[0];
            i7 = iArr[1];
        } else {
            i6 = 0;
            i7 = 0;
        }
        if (tempNestedScrollConsumed == null) {
            tempNestedScrollConsumed = getTempNestedScrollConsumed();
            tempNestedScrollConsumed[0] = 0;
            tempNestedScrollConsumed[1] = 0;
        }
        View view = this.mView;
        if (nestedScrollingParentForType instanceof NestedScrollingParent3) {
            ((NestedScrollingParent3) nestedScrollingParentForType).onNestedScroll(view, i, i2, i3, i4, i5, tempNestedScrollConsumed);
        } else {
            tempNestedScrollConsumed[0] = tempNestedScrollConsumed[0] + i3;
            tempNestedScrollConsumed[1] = tempNestedScrollConsumed[1] + i4;
            if (nestedScrollingParentForType instanceof NestedScrollingParent2) {
                ((NestedScrollingParent2) nestedScrollingParentForType).onNestedScroll(view, i, i2, i3, i4, i5);
            } else if (i5 == 0) {
                try {
                    C1EUB.LIZLLL(nestedScrollingParentForType, view, i, i2, i3, i4);
                } catch (AbstractMethodError unused) {
                }
            }
        }
        if (iArr != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.mView, iArr);
            iArr[0] = iArr[0] - i6;
            iArr[1] = iArr[1] - i7;
        }
        return true;
    }
}
