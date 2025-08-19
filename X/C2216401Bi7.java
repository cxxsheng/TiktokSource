package X;

import android.view.View;
import com.dragon.reader.lib.dispatcher.raw.IRawDataObservable;
import com.dragon.reader.lib.pager.AbsFrameController;
import com.dragon.reader.lib.pager.FramePager;
import com.dragon.reader.lib.util.ReaderUtils;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;

/* renamed from: X.1Bi7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216401Bi7 {
    public final HashMap<View, Integer[]> LIZ = new HashMap<>();
    public final FramePager LIZIZ;

    public C2216401Bi7(FramePager framePager) {
        this.LIZIZ = framePager;
    }

    public final void LIZ(final int i, AbsFrameController absFrameController) {
        final boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        final boolean z5;
        final boolean z6;
        final boolean z7 = true;
        if (ReaderUtils.LIZLLL(i)) {
            IRawDataObservable rawDataObservable = absFrameController.getClient().getRawDataObservable();
            final View currentView = absFrameController.getCurrentView();
            rawDataObservable.dispatch(new Object(currentView, i, z7, z7) { // from class: X.01GH
                public final int LIZ;
                public final View LIZIZ;
                public final boolean LIZJ;
                public final boolean LIZLLL;

                public final Object[] LIZ() {
                    return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof C01GH) {
                        return CheckNpe.checkEqual(((C01GH) obj).LIZ(), LIZ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZ());
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("PageLocationArgs:%s,%s,%s,%s", LIZ());
                }

                {
                    this.LIZ = i;
                    this.LIZIZ = currentView;
                    this.LIZJ = z7;
                    this.LIZLLL = z7;
                }
            });
            return;
        }
        final View previousView = absFrameController.getPreviousView();
        if (previousView != null) {
            Integer[] numArr = this.LIZ.get(previousView);
            if (numArr == null) {
                this.LIZ.put(previousView, new Integer[]{Integer.valueOf(previousView.getTop()), Integer.valueOf(previousView.getBottom())});
                return;
            }
            if ((numArr[0].intValue() >= this.LIZIZ.getTop() && previousView.getTop() <= this.LIZIZ.getTop()) || (numArr[0].intValue() <= this.LIZIZ.getTop() && previousView.getTop() >= this.LIZIZ.getTop())) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((numArr[1].intValue() >= this.LIZIZ.getBottom() && previousView.getBottom() <= this.LIZIZ.getBottom()) || (numArr[1].intValue() <= this.LIZIZ.getBottom() && previousView.getBottom() >= this.LIZIZ.getBottom())) {
                z6 = true;
            } else {
                z6 = false;
            }
            numArr[0] = Integer.valueOf(previousView.getTop());
            numArr[1] = Integer.valueOf(previousView.getBottom());
            if (z5 || z6) {
                absFrameController.getClient().getRawDataObservable().dispatch(new Object(previousView, i, z5, z6) { // from class: X.01GH
                    public final int LIZ;
                    public final View LIZIZ;
                    public final boolean LIZJ;
                    public final boolean LIZLLL;

                    public final Object[] LIZ() {
                        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (obj instanceof C01GH) {
                            return CheckNpe.checkEqual(((C01GH) obj).LIZ(), LIZ());
                        }
                        return false;
                    }

                    public final int hashCode() {
                        return Objects.hash(LIZ());
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("PageLocationArgs:%s,%s,%s,%s", LIZ());
                    }

                    {
                        this.LIZ = i;
                        this.LIZIZ = previousView;
                        this.LIZJ = z5;
                        this.LIZLLL = z6;
                    }
                });
            }
        }
        final View currentView2 = absFrameController.getCurrentView();
        if (currentView2 != null) {
            Integer[] numArr2 = this.LIZ.get(currentView2);
            if (numArr2 == null) {
                this.LIZ.put(currentView2, new Integer[]{Integer.valueOf(currentView2.getTop()), Integer.valueOf(currentView2.getBottom())});
                return;
            }
            if ((numArr2[0].intValue() >= this.LIZIZ.getTop() && currentView2.getTop() <= this.LIZIZ.getTop()) || (numArr2[0].intValue() <= this.LIZIZ.getTop() && currentView2.getTop() >= this.LIZIZ.getTop())) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((numArr2[1].intValue() >= this.LIZIZ.getBottom() && currentView2.getBottom() <= this.LIZIZ.getBottom()) || (numArr2[1].intValue() <= this.LIZIZ.getBottom() && currentView2.getBottom() >= this.LIZIZ.getBottom())) {
                z4 = true;
            } else {
                z4 = false;
            }
            numArr2[0] = Integer.valueOf(currentView2.getTop());
            numArr2[1] = Integer.valueOf(currentView2.getBottom());
            if (z3 || z4) {
                absFrameController.getClient().getRawDataObservable().dispatch(new Object(currentView2, i, z3, z4) { // from class: X.01GH
                    public final int LIZ;
                    public final View LIZIZ;
                    public final boolean LIZJ;
                    public final boolean LIZLLL;

                    public final Object[] LIZ() {
                        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (obj instanceof C01GH) {
                            return CheckNpe.checkEqual(((C01GH) obj).LIZ(), LIZ());
                        }
                        return false;
                    }

                    public final int hashCode() {
                        return Objects.hash(LIZ());
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("PageLocationArgs:%s,%s,%s,%s", LIZ());
                    }

                    {
                        this.LIZ = i;
                        this.LIZIZ = currentView2;
                        this.LIZJ = z3;
                        this.LIZLLL = z4;
                    }
                });
            }
        }
        final View nextView = absFrameController.getNextView();
        if (nextView == null) {
            return;
        }
        Integer[] numArr3 = this.LIZ.get(nextView);
        if (numArr3 == null) {
            this.LIZ.put(nextView, new Integer[]{Integer.valueOf(nextView.getTop()), Integer.valueOf(nextView.getBottom())});
            return;
        }
        if ((numArr3[0].intValue() >= this.LIZIZ.getTop() && nextView.getTop() <= this.LIZIZ.getTop()) || (numArr3[0].intValue() <= this.LIZIZ.getTop() && nextView.getTop() >= this.LIZIZ.getTop())) {
            z = true;
        } else {
            z = false;
        }
        if ((numArr3[1].intValue() >= this.LIZIZ.getBottom() && nextView.getBottom() <= this.LIZIZ.getBottom()) || (numArr3[1].intValue() <= this.LIZIZ.getBottom() && nextView.getBottom() >= this.LIZIZ.getBottom())) {
            z2 = true;
        } else {
            z2 = false;
        }
        numArr3[0] = Integer.valueOf(nextView.getTop());
        numArr3[1] = Integer.valueOf(nextView.getBottom());
        if (!z && !z2) {
            return;
        }
        absFrameController.getClient().getRawDataObservable().dispatch(new Object(nextView, i, z, z2) { // from class: X.01GH
            public final int LIZ;
            public final View LIZIZ;
            public final boolean LIZJ;
            public final boolean LIZLLL;

            public final Object[] LIZ() {
                return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C01GH) {
                    return CheckNpe.checkEqual(((C01GH) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("PageLocationArgs:%s,%s,%s,%s", LIZ());
            }

            {
                this.LIZ = i;
                this.LIZIZ = nextView;
                this.LIZJ = z;
                this.LIZLLL = z2;
            }
        });
    }
}
