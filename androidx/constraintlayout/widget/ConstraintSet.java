package androidx.constraintlayout.widget;

import X.C2347961Gop;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes48.dex */
public class ConstraintSet {
    public static final int[] LIZIZ = {0, 4, 8};
    public static final SparseIntArray LIZJ;
    public final HashMap<Integer, Constraint> LIZ = new HashMap<>();

    public static String LJIJ(int i) {
        switch (i) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    public final void LJIILJJIL() {
        LJIIJ(R.id.swm).LJJJJLI = 180.0f;
    }

    public static class Constraint {
        public boolean LIZ;
        public int LIZIZ;
        public int LIZJ;
        public int LIZLLL;
        public int LJ;
        public int LJFF;
        public float LJI;
        public int LJII;
        public int LJIIIIZZ;
        public int LJIIIZ;
        public int LJIIJ;
        public int LJIIJJI;
        public int LJIIL;
        public int LJIILIIL;
        public int LJIILJJIL;
        public int LJIILL;
        public int LJIILLIIL;
        public int LJIIZILJ;
        public int LJIJ;
        public int LJIJI;
        public float LJIJJ;
        public float LJIJJLI;
        public String LJIL;
        public int LJJ;
        public int LJJI;
        public float LJJIFFI;
        public int LJJII;
        public int LJJIII;
        public int LJJIIJ;
        public int LJJIIJZLJL;
        public int LJJIIZ;
        public int LJJIIZI;
        public int LJJIJ;
        public int LJJIJIIJI;
        public int LJJIJIIJIL;
        public int LJJIJIL;
        public int LJJIJL;
        public int LJJIJLIJ;
        public int LJJIL;
        public int LJJIZ;
        public int LJJJ;
        public int LJJJI;
        public float LJJJIL;
        public float LJJJJ;
        public int LJJJJI;
        public int LJJJJIZL;
        public float LJJJJJ;
        public boolean LJJJJJL;
        public float LJJJJL;
        public float LJJJJLI;
        public float LJJJJLL;
        public float LJJJJZ;
        public float LJJJJZI;
        public float LJJJLIIL;
        public float LJJJLL;
        public float LJJJLZIJ;
        public float LJJJZ;
        public float LJJL;
        public float LJJLI;
        public boolean LJJLIIIIJ;
        public boolean LJJLIIIJ;
        public int LJJLIIIJILLIZJL;
        public int LJJLIIIJJI;
        public int LJJLIIIJJIZ;
        public int LJJLIIIJL;
        public int LJJLIIIJLJLI;
        public int LJJLIIIJLLLLLLLZ;
        public float LJJLIIJ;
        public float LJJLIL;
        public boolean LJJLJ;
        public int LJJLJLI;
        public int LJJLL;
        public int[] LJJZ;
        public String LJJZZI;

        public Constraint() {
            this.LJ = -1;
            this.LJFF = -1;
            this.LJI = -1.0f;
            this.LJII = -1;
            this.LJIIIIZZ = -1;
            this.LJIIIZ = -1;
            this.LJIIJ = -1;
            this.LJIIJJI = -1;
            this.LJIIL = -1;
            this.LJIILIIL = -1;
            this.LJIILJJIL = -1;
            this.LJIILL = -1;
            this.LJIILLIIL = -1;
            this.LJIIZILJ = -1;
            this.LJIJ = -1;
            this.LJIJI = -1;
            this.LJIJJ = 0.5f;
            this.LJIJJLI = 0.5f;
            this.LJJ = -1;
            this.LJJII = -1;
            this.LJJIII = -1;
            this.LJJIIJ = -1;
            this.LJJIIJZLJL = -1;
            this.LJJIIZ = -1;
            this.LJJIIZI = -1;
            this.LJJIJ = -1;
            this.LJJIJIIJI = -1;
            this.LJJIJIIJIL = -1;
            this.LJJIJL = -1;
            this.LJJIJLIJ = -1;
            this.LJJIL = -1;
            this.LJJIZ = -1;
            this.LJJJ = -1;
            this.LJJJI = -1;
            this.LJJJJJ = 1.0f;
            this.LJJJJZI = 1.0f;
            this.LJJJLIIL = 1.0f;
            this.LJJJLL = Float.NaN;
            this.LJJJLZIJ = Float.NaN;
            this.LJJLIIIJJIZ = -1;
            this.LJJLIIIJL = -1;
            this.LJJLIIIJLJLI = -1;
            this.LJJLIIIJLLLLLLLZ = -1;
            this.LJJLIIJ = 1.0f;
            this.LJJLIL = 1.0f;
            this.LJJLJLI = -1;
            this.LJJLL = -1;
        }

        public final Object clone() {
            Constraint constraint = new Constraint();
            constraint.LIZ = this.LIZ;
            constraint.LIZIZ = this.LIZIZ;
            constraint.LIZJ = this.LIZJ;
            constraint.LJ = this.LJ;
            constraint.LJFF = this.LJFF;
            constraint.LJI = this.LJI;
            constraint.LJII = this.LJII;
            constraint.LJIIIIZZ = this.LJIIIIZZ;
            constraint.LJIIIZ = this.LJIIIZ;
            constraint.LJIIJ = this.LJIIJ;
            constraint.LJIIJJI = this.LJIIJJI;
            constraint.LJIIL = this.LJIIL;
            constraint.LJIILIIL = this.LJIILIIL;
            constraint.LJIILJJIL = this.LJIILJJIL;
            constraint.LJIILL = this.LJIILL;
            constraint.LJIILLIIL = this.LJIILLIIL;
            constraint.LJIIZILJ = this.LJIIZILJ;
            constraint.LJIJ = this.LJIJ;
            constraint.LJIJI = this.LJIJI;
            constraint.LJIJJ = this.LJIJJ;
            constraint.LJIJJLI = this.LJIJJLI;
            constraint.LJIL = this.LJIL;
            constraint.LJJII = this.LJJII;
            constraint.LJJIII = this.LJJIII;
            constraint.LJIJJ = this.LJIJJ;
            constraint.LJIJJ = this.LJIJJ;
            constraint.LJIJJ = this.LJIJJ;
            constraint.LJIJJ = this.LJIJJ;
            constraint.LJIJJ = this.LJIJJ;
            constraint.LJJIIJ = this.LJJIIJ;
            constraint.LJJIIJZLJL = this.LJJIIJZLJL;
            constraint.LJJIIZ = this.LJJIIZ;
            constraint.LJJIIZI = this.LJJIIZI;
            constraint.LJJIJ = this.LJJIJ;
            constraint.LJJIJIIJI = this.LJJIJIIJI;
            constraint.LJJIJIIJIL = this.LJJIJIIJIL;
            constraint.LJJIJIL = this.LJJIJIL;
            constraint.LJJIJL = this.LJJIJL;
            constraint.LJJIJLIJ = this.LJJIJLIJ;
            constraint.LJJIL = this.LJJIL;
            constraint.LJJIZ = this.LJJIZ;
            constraint.LJJJ = this.LJJJ;
            constraint.LJJJI = this.LJJJI;
            constraint.LJJJIL = this.LJJJIL;
            constraint.LJJJJ = this.LJJJJ;
            constraint.LJJJJI = this.LJJJJI;
            constraint.LJJJJIZL = this.LJJJJIZL;
            constraint.LJJJJJ = this.LJJJJJ;
            constraint.LJJJJJL = this.LJJJJJL;
            constraint.LJJJJL = this.LJJJJL;
            constraint.LJJJJLI = this.LJJJJLI;
            constraint.LJJJJLL = this.LJJJJLL;
            constraint.LJJJJZ = this.LJJJJZ;
            constraint.LJJJJZI = this.LJJJJZI;
            constraint.LJJJLIIL = this.LJJJLIIL;
            constraint.LJJJLL = this.LJJJLL;
            constraint.LJJJLZIJ = this.LJJJLZIJ;
            constraint.LJJJZ = this.LJJJZ;
            constraint.LJJL = this.LJJL;
            constraint.LJJLI = this.LJJLI;
            constraint.LJJLIIIIJ = this.LJJLIIIIJ;
            constraint.LJJLIIIJ = this.LJJLIIIJ;
            constraint.LJJLIIIJILLIZJL = this.LJJLIIIJILLIZJL;
            constraint.LJJLIIIJJI = this.LJJLIIIJJI;
            constraint.LJJLIIIJJIZ = this.LJJLIIIJJIZ;
            constraint.LJJLIIIJL = this.LJJLIIIJL;
            constraint.LJJLIIIJLJLI = this.LJJLIIIJLJLI;
            constraint.LJJLIIIJLLLLLLLZ = this.LJJLIIIJLLLLLLLZ;
            constraint.LJJLIIJ = this.LJJLIIJ;
            constraint.LJJLIL = this.LJJLIL;
            constraint.LJJLJLI = this.LJJLJLI;
            constraint.LJJLL = this.LJJLL;
            int[] iArr = this.LJJZ;
            if (iArr != null) {
                constraint.LJJZ = Arrays.copyOf(iArr, iArr.length);
            }
            constraint.LJJ = this.LJJ;
            constraint.LJJI = this.LJJI;
            constraint.LJJIFFI = this.LJJIFFI;
            constraint.LJJLJ = this.LJJLJ;
            return constraint;
        }

        public /* synthetic */ Constraint(int i) {
            this();
        }

        public final void LIZ(ConstraintLayout.LayoutParams layoutParams) {
            layoutParams.leftToLeft = this.LJII;
            layoutParams.leftToRight = this.LJIIIIZZ;
            layoutParams.rightToLeft = this.LJIIIZ;
            layoutParams.rightToRight = this.LJIIJ;
            layoutParams.topToTop = this.LJIIJJI;
            layoutParams.topToBottom = this.LJIIL;
            layoutParams.bottomToTop = this.LJIILIIL;
            layoutParams.bottomToBottom = this.LJIILJJIL;
            layoutParams.baselineToBaseline = this.LJIILL;
            layoutParams.startToEnd = this.LJIILLIIL;
            layoutParams.startToStart = this.LJIIZILJ;
            layoutParams.endToStart = this.LJIJ;
            layoutParams.endToEnd = this.LJIJI;
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = this.LJJIIJZLJL;
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = this.LJJIIZ;
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.LJJIIZI;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = this.LJJIJ;
            layoutParams.goneStartMargin = this.LJJJI;
            layoutParams.goneEndMargin = this.LJJJ;
            layoutParams.horizontalBias = this.LJIJJ;
            layoutParams.verticalBias = this.LJIJJLI;
            layoutParams.circleConstraint = this.LJJ;
            layoutParams.circleRadius = this.LJJI;
            layoutParams.circleAngle = this.LJJIFFI;
            layoutParams.dimensionRatio = this.LJIL;
            layoutParams.editorAbsoluteX = this.LJJII;
            layoutParams.editorAbsoluteY = this.LJJIII;
            layoutParams.verticalWeight = this.LJJJIL;
            layoutParams.horizontalWeight = this.LJJJJ;
            layoutParams.verticalChainStyle = this.LJJJJIZL;
            layoutParams.horizontalChainStyle = this.LJJJJI;
            layoutParams.constrainedWidth = this.LJJLIIIIJ;
            layoutParams.constrainedHeight = this.LJJLIIIJ;
            layoutParams.matchConstraintDefaultWidth = this.LJJLIIIJILLIZJL;
            layoutParams.matchConstraintDefaultHeight = this.LJJLIIIJJI;
            layoutParams.matchConstraintMaxWidth = this.LJJLIIIJJIZ;
            layoutParams.matchConstraintMaxHeight = this.LJJLIIIJL;
            layoutParams.matchConstraintMinWidth = this.LJJLIIIJLJLI;
            layoutParams.matchConstraintMinHeight = this.LJJLIIIJLLLLLLLZ;
            layoutParams.matchConstraintPercentWidth = this.LJJLIIJ;
            layoutParams.matchConstraintPercentHeight = this.LJJLIL;
            layoutParams.orientation = this.LJJIIJ;
            layoutParams.guidePercent = this.LJI;
            layoutParams.guideBegin = this.LJ;
            layoutParams.guideEnd = this.LJFF;
            ((ViewGroup.MarginLayoutParams) layoutParams).width = this.LIZIZ;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = this.LIZJ;
            layoutParams.setMarginStart(this.LJJIJIIJIL);
            layoutParams.setMarginEnd(this.LJJIJIIJI);
            layoutParams.validate();
        }

        public final void LIZJ(int i, C2347961Gop c2347961Gop) {
            LIZIZ(i, c2347961Gop);
            this.LJJJJJ = c2347961Gop.LIZ;
            this.LJJJJLI = c2347961Gop.LIZLLL;
            this.LJJJJLL = c2347961Gop.LJ;
            this.LJJJJZ = c2347961Gop.LJFF;
            this.LJJJJZI = c2347961Gop.LJI;
            this.LJJJLIIL = c2347961Gop.LJII;
            this.LJJJLL = c2347961Gop.LJIIIIZZ;
            this.LJJJLZIJ = c2347961Gop.LJIIIZ;
            this.LJJJZ = c2347961Gop.LJIIJ;
            this.LJJL = c2347961Gop.LJIIJJI;
            this.LJJLI = 0.0f;
            this.LJJJJL = c2347961Gop.LIZJ;
            this.LJJJJJL = c2347961Gop.LIZIZ;
        }

        public final void LIZIZ(int i, ConstraintLayout.LayoutParams layoutParams) {
            this.LIZLLL = i;
            this.LJII = layoutParams.leftToLeft;
            this.LJIIIIZZ = layoutParams.leftToRight;
            this.LJIIIZ = layoutParams.rightToLeft;
            this.LJIIJ = layoutParams.rightToRight;
            this.LJIIJJI = layoutParams.topToTop;
            this.LJIIL = layoutParams.topToBottom;
            this.LJIILIIL = layoutParams.bottomToTop;
            this.LJIILJJIL = layoutParams.bottomToBottom;
            this.LJIILL = layoutParams.baselineToBaseline;
            this.LJIILLIIL = layoutParams.startToEnd;
            this.LJIIZILJ = layoutParams.startToStart;
            this.LJIJ = layoutParams.endToStart;
            this.LJIJI = layoutParams.endToEnd;
            this.LJIJJ = layoutParams.horizontalBias;
            this.LJIJJLI = layoutParams.verticalBias;
            this.LJIL = layoutParams.dimensionRatio;
            this.LJJ = layoutParams.circleConstraint;
            this.LJJI = layoutParams.circleRadius;
            this.LJJIFFI = layoutParams.circleAngle;
            this.LJJII = layoutParams.editorAbsoluteX;
            this.LJJIII = layoutParams.editorAbsoluteY;
            this.LJJIIJ = layoutParams.orientation;
            this.LJI = layoutParams.guidePercent;
            this.LJ = layoutParams.guideBegin;
            this.LJFF = layoutParams.guideEnd;
            this.LIZIZ = ((ViewGroup.MarginLayoutParams) layoutParams).width;
            this.LIZJ = ((ViewGroup.MarginLayoutParams) layoutParams).height;
            this.LJJIIJZLJL = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            this.LJJIIZ = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            this.LJJIIZI = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            this.LJJIJ = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            this.LJJJIL = layoutParams.verticalWeight;
            this.LJJJJ = layoutParams.horizontalWeight;
            this.LJJJJIZL = layoutParams.verticalChainStyle;
            this.LJJJJI = layoutParams.horizontalChainStyle;
            boolean z = layoutParams.constrainedWidth;
            this.LJJLIIIJ = layoutParams.constrainedHeight;
            this.LJJLIIIJILLIZJL = layoutParams.matchConstraintDefaultWidth;
            this.LJJLIIIJJI = layoutParams.matchConstraintDefaultHeight;
            this.LJJLIIIIJ = z;
            this.LJJLIIIJJIZ = layoutParams.matchConstraintMaxWidth;
            this.LJJLIIIJL = layoutParams.matchConstraintMaxHeight;
            this.LJJLIIIJLJLI = layoutParams.matchConstraintMinWidth;
            this.LJJLIIIJLLLLLLLZ = layoutParams.matchConstraintMinHeight;
            this.LJJLIIJ = layoutParams.matchConstraintPercentWidth;
            this.LJJLIL = layoutParams.matchConstraintPercentHeight;
            this.LJJIJIIJI = layoutParams.getMarginEnd();
            this.LJJIJIIJIL = layoutParams.getMarginStart();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        LIZJ = sparseIntArray;
        sparseIntArray.append(50, 25);
        sparseIntArray.append(51, 26);
        sparseIntArray.append(52, 29);
        sparseIntArray.append(53, 30);
        sparseIntArray.append(57, 36);
        sparseIntArray.append(56, 35);
        sparseIntArray.append(39, 4);
        sparseIntArray.append(38, 3);
        sparseIntArray.append(32, 1);
        sparseIntArray.append(78, 6);
        sparseIntArray.append(79, 7);
        sparseIntArray.append(33, 17);
        sparseIntArray.append(64, 18);
        sparseIntArray.append(44, 19);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(54, 32);
        sparseIntArray.append(55, 33);
        sparseIntArray.append(43, 10);
        sparseIntArray.append(42, 9);
        sparseIntArray.append(34, 13);
        sparseIntArray.append(35, 16);
        sparseIntArray.append(66, 14);
        sparseIntArray.append(73, 11);
        sparseIntArray.append(63, 15);
        sparseIntArray.append(69, 12);
        sparseIntArray.append(67, 40);
        sparseIntArray.append(49, 39);
        sparseIntArray.append(48, 41);
        sparseIntArray.append(59, 42);
        sparseIntArray.append(47, 20);
        sparseIntArray.append(58, 37);
        sparseIntArray.append(41, 5);
        sparseIntArray.append(75, 75);
        sparseIntArray.append(77, 75);
        sparseIntArray.append(76, 75);
        sparseIntArray.append(74, 75);
        sparseIntArray.append(72, 75);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(60, 54);
        sparseIntArray.append(61, 55);
        sparseIntArray.append(65, 56);
        sparseIntArray.append(45, 57);
        sparseIntArray.append(68, 58);
        sparseIntArray.append(36, 59);
        sparseIntArray.append(70, 61);
        sparseIntArray.append(40, 62);
        sparseIntArray.append(71, 63);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(62, 69);
        sparseIntArray.append(46, 70);
        sparseIntArray.append(30, 71);
        sparseIntArray.append(27, 72);
        sparseIntArray.append(29, 73);
        sparseIntArray.append(28, 74);
    }

    public void applyTo(ConstraintLayout constraintLayout) {
        LIZ(constraintLayout);
        constraintLayout.setConstraintSet(null);
    }

    public Constraint getParameters(int i) {
        return LJIIJ(i);
    }

    public final void LIZJ(int i) {
        LIZIZ(i, 0, 6, 0, 7);
    }

    public final void LJIILIIL(int i) {
        LJIIJ(i).LJJJJ = 1.0f;
    }

    public final void LJIILL(int i) {
        Constraint constraintLJIIJ = LJIIJ(i);
        constraintLJIIJ.LJJJZ = 0.0f;
        constraintLJIIJ.LJJL = 0.0f;
    }

    public void clear(int i) {
        this.LIZ.remove(Integer.valueOf(i));
    }

    public final Constraint LJIIJ(int i) {
        if (!this.LIZ.containsKey(Integer.valueOf(i))) {
            this.LIZ.put(Integer.valueOf(i), new Constraint(0));
        }
        return this.LIZ.get(Integer.valueOf(i));
    }

    public void clone(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.LIZ.clear();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (id != -1) {
                if (!this.LIZ.containsKey(Integer.valueOf(id))) {
                    this.LIZ.put(Integer.valueOf(id), new Constraint(i));
                }
                Constraint constraint = this.LIZ.get(Integer.valueOf(id));
                constraint.LIZIZ(id, layoutParams);
                constraint.LJJIJIL = childAt.getVisibility();
                constraint.LJJJJJ = childAt.getAlpha();
                constraint.LJJJJLI = childAt.getRotation();
                constraint.LJJJJLL = childAt.getRotationX();
                constraint.LJJJJZ = childAt.getRotationY();
                constraint.LJJJJZI = childAt.getScaleX();
                constraint.LJJJLIIL = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    constraint.LJJJLL = pivotX;
                    constraint.LJJJLZIJ = pivotY;
                }
                constraint.LJJJZ = childAt.getTranslationX();
                constraint.LJJL = childAt.getTranslationY();
                constraint.LJJLI = childAt.getTranslationZ();
                if (constraint.LJJJJJL) {
                    constraint.LJJJJL = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    constraint.LJJLJ = barrier.h.LJJLIIIJL;
                    constraint.LJJZ = barrier.getReferencedIds();
                    constraint.LJJLJLI = barrier.getType();
                }
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    public final void LIZ(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.LIZ.keySet());
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (id != -1) {
                if (this.LIZ.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    Constraint constraint = this.LIZ.get(Integer.valueOf(id));
                    if (childAt instanceof Barrier) {
                        constraint.LJJLL = 1;
                    }
                    int i2 = constraint.LJJLL;
                    if (i2 != -1 && i2 == 1) {
                        Barrier barrier = (Barrier) childAt;
                        barrier.setId(id);
                        SceneContextHookUtil.setViewInvokePoint(barrier, "androidx.constraintlayout.widget.ConstraintSet.applyToInternal()");
                        barrier.setType(constraint.LJJLJLI);
                        barrier.setAllowsGoneWidget(constraint.LJJLJ);
                        int[] iArr = constraint.LJJZ;
                        if (iArr != null) {
                            barrier.setReferencedIds(iArr);
                        } else {
                            String str = constraint.LJJZZI;
                            if (str != null) {
                                int[] iArrLJIIIIZZ = LJIIIIZZ(barrier, str);
                                constraint.LJJZ = iArrLJIIIIZZ;
                                barrier.setReferencedIds(iArrLJIIIIZZ);
                            }
                        }
                    }
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                    constraint.LIZ(layoutParams);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, layoutParams);
                    childAt.setVisibility(constraint.LJJIJIL);
                    childAt.setAlpha(constraint.LJJJJJ);
                    childAt.setRotation(constraint.LJJJJLI);
                    childAt.setRotationX(constraint.LJJJJLL);
                    childAt.setRotationY(constraint.LJJJJZ);
                    childAt.setScaleX(constraint.LJJJJZI);
                    childAt.setScaleY(constraint.LJJJLIIL);
                    if (!Float.isNaN(constraint.LJJJLL)) {
                        childAt.setPivotX(constraint.LJJJLL);
                    }
                    if (!Float.isNaN(constraint.LJJJLZIJ)) {
                        childAt.setPivotY(constraint.LJJJLZIJ);
                    }
                    childAt.setTranslationX(constraint.LJJJZ);
                    childAt.setTranslationY(constraint.LJJL);
                    childAt.setTranslationZ(constraint.LJJLI);
                    if (constraint.LJJJJJL) {
                        childAt.setElevation(constraint.LJJJJL);
                    }
                }
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            Constraint constraint2 = this.LIZ.get(num);
            int i3 = constraint2.LJJLL;
            if (i3 != -1 && i3 == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                SceneContextHookUtil.setViewInvokePoint(barrier2, "androidx.constraintlayout.widget.ConstraintSet.applyToInternal()");
                int[] iArr2 = constraint2.LJJZ;
                if (iArr2 != null) {
                    barrier2.setReferencedIds(iArr2);
                } else {
                    String str2 = constraint2.LJJZZI;
                    if (str2 != null) {
                        int[] iArrLJIIIIZZ2 = LJIIIIZZ(barrier2, str2);
                        constraint2.LJJZ = iArrLJIIIIZZ2;
                        barrier2.setReferencedIds(iArrLJIIIIZZ2);
                    }
                }
                barrier2.setType(constraint2.LJJLJLI);
                ConstraintLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                barrier2.LJ();
                constraint2.LIZ(layoutParamsGenerateDefaultLayoutParams);
                constraintLayout.addView(barrier2, layoutParamsGenerateDefaultLayoutParams);
            }
            if (constraint2.LIZ) {
                View guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                SceneContextHookUtil.setViewInvokePoint(guideline, "androidx.constraintlayout.widget.ConstraintSet.applyToInternal()");
                ConstraintLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                constraint2.LIZ(layoutParamsGenerateDefaultLayoutParams2);
                constraintLayout.addView(guideline, layoutParamsGenerateDefaultLayoutParams2);
            }
        }
    }

    public final void LJFF(int i, int i2) {
        LJIIJ(i).LJJLIIIJJIZ = i2;
    }

    public final void LJI(int i, int i2) {
        LJIIJ(i).LJJLIIIJLLLLLLLZ = i2;
    }

    public final void LJII(int i, int i2) {
        LJIIJ(i).LJJLIIIJLJLI = i2;
    }

    public final void LJIILLIIL(float f, int i) {
        LJIIJ(i).LJJJZ = f;
    }

    public final void LJIIZILJ(int i, int i2) {
        LJIIJ(i).LJJIJIL = i2;
    }

    public void constrainDefaultWidth(int i, int i2) {
        LJIIJ(i).LJJLIIIJILLIZJL = i2;
    }

    public void constrainHeight(int i, int i2) {
        LJIIJ(i).LIZJ = i2;
    }

    public void constrainMaxHeight(int i, int i2) {
        LJIIJ(i).LJJLIIIJL = i2;
    }

    public void constrainPercentWidth(int i, float f) {
        LJIIJ(i).LJJLIIJ = f;
    }

    public void constrainWidth(int i, int i2) {
        LJIIJ(i).LIZIZ = i2;
    }

    public void setDimensionRatio(int i, String str) {
        LJIIJ(i).LJIL = str;
    }

    public void setHorizontalBias(int i, float f) {
        LJIIJ(i).LJIJJ = f;
    }

    public void setHorizontalChainStyle(int i, int i2) {
        LJIIJ(i).LJJJJI = i2;
    }

    public void setVerticalChainStyle(int i, int i2) {
        LJIIJ(i).LJJJJIZL = i2;
    }

    public final void LJ(int i, Context context) {
        clone((ConstraintLayout) LayoutInflater.from(context).inflate(i, (ViewGroup) null));
    }

    public final void LIZLLL(int i, int i2) {
        if (i2 == 0) {
            LIZIZ(i, 0, 3, 0, 4);
        } else {
            LIZIZ(i, i2, 4, i2, 3);
        }
    }

    public void centerHorizontally(int i, int i2) {
        if (i2 == 0) {
            LIZIZ(i, 0, 1, 0, 2);
        } else {
            LIZIZ(i, i2, 2, i2, 1);
        }
    }

    public void setGuidelineEnd(int i, int i2) {
        LJIIJ(i).LJFF = i2;
        LJIIJ(i).LJ = -1;
        LJIIJ(i).LJI = -1.0f;
    }

    public static int[] LJIIIIZZ(Barrier barrier, String str) throws IllegalAccessException, IllegalArgumentException {
        int iIntValue;
        Object designInformation;
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        Context context = barrier.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            String strTrim = strArrSplit[i].trim();
            try {
                iIntValue = R$id.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) barrier.getParent()).getDesignInformation(0, strTrim)) != null && (designInformation instanceof Integer)) {
                iIntValue = ((Integer) designInformation).intValue();
            }
            iArr[i2] = iIntValue;
            i++;
            i2++;
        }
        if (i2 != strArrSplit.length) {
            return Arrays.copyOf(iArr, i2);
        }
        return iArr;
    }

    public final void LJIIJJI(int i, Context context) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType != 0) {
                    if (eventType == 2) {
                        String name = xml.getName();
                        Constraint constraintLJIIIZ = LJIIIZ(context, Xml.asAttributeSet(xml));
                        if (name.equalsIgnoreCase("Guideline")) {
                            constraintLJIIIZ.LIZ = true;
                        }
                        this.LIZ.put(Integer.valueOf(constraintLJIIIZ.LIZLLL), constraintLJIIIZ);
                    } else {
                        continue;
                    }
                } else {
                    xml.getName();
                }
            }
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (XmlPullParserException e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public void clear(int i, int i2) {
        if (this.LIZ.containsKey(Integer.valueOf(i))) {
            Constraint constraint = this.LIZ.get(Integer.valueOf(i));
            switch (i2) {
                case 1:
                    constraint.LJIIIIZZ = -1;
                    constraint.LJII = -1;
                    constraint.LJJIIJZLJL = -1;
                    constraint.LJJIJL = -1;
                    return;
                case 2:
                    constraint.LJIIJ = -1;
                    constraint.LJIIIZ = -1;
                    constraint.LJJIIZ = -1;
                    constraint.LJJIL = -1;
                    return;
                case 3:
                    constraint.LJIIL = -1;
                    constraint.LJIIJJI = -1;
                    constraint.LJJIIZI = -1;
                    constraint.LJJIJLIJ = -1;
                    return;
                case 4:
                    constraint.LJIILIIL = -1;
                    constraint.LJIILJJIL = -1;
                    constraint.LJJIJ = -1;
                    constraint.LJJIZ = -1;
                    return;
                case 5:
                    constraint.LJIILL = -1;
                    return;
                case 6:
                    constraint.LJIILLIIL = -1;
                    constraint.LJIIZILJ = -1;
                    constraint.LJJIJIIJIL = -1;
                    constraint.LJJJI = -1;
                    return;
                case 7:
                    constraint.LJIJ = -1;
                    constraint.LJIJI = -1;
                    constraint.LJJIJIIJI = -1;
                    constraint.LJJJ = -1;
                    return;
                default:
                    throw new IllegalArgumentException("unknown constraint");
            }
        }
    }

    public static Constraint LJIIIZ(Context context, AttributeSet attributeSet) {
        int i = 0;
        Constraint constraint = new Constraint(i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{android.R.attr.orientation, android.R.attr.id, android.R.attr.visibility, android.R.attr.layout_width, android.R.attr.layout_height, android.R.attr.layout_marginLeft, android.R.attr.layout_marginTop, android.R.attr.layout_marginRight, android.R.attr.layout_marginBottom, android.R.attr.maxWidth, android.R.attr.maxHeight, android.R.attr.minWidth, android.R.attr.minHeight, android.R.attr.alpha, android.R.attr.transformPivotX, android.R.attr.transformPivotY, android.R.attr.translationX, android.R.attr.translationY, android.R.attr.scaleX, android.R.attr.scaleY, android.R.attr.rotation, android.R.attr.rotationX, android.R.attr.rotationY, android.R.attr.layout_marginStart, android.R.attr.layout_marginEnd, android.R.attr.translationZ, android.R.attr.elevation, R.attr.barrierDirection, R.attr.__res_0x7f0401a7, R.attr.constraint_referenced_ids, R.attr.__res_0x7f04031d, R.attr.__res_0x7f040603, R.attr.__res_0x7f040613, R.attr.__res_0x7f040619, R.attr.__res_0x7f040622, R.attr.__res_0x7f040624, R.attr.__res_0x7f04063a, R.attr.layout_constrainedWidth, R.attr.layout_constraintBottom_toBottomOf, R.attr.layout_constraintBottom_toTopOf, R.attr.__res_0x7f040667, R.attr.__res_0x7f040668, R.attr.layout_constraintEnd_toEndOf, R.attr.__res_0x7f04066a, R.attr.layout_constraintGuide_percent, R.attr.__res_0x7f04066f, R.attr.__res_0x7f040671, R.attr.__res_0x7f040672, R.attr.layout_constraintHorizontal_chainStyle, R.attr.__res_0x7f040674, R.attr.layout_constraintLeft_toLeftOf, R.attr.layout_constraintLeft_toRightOf, R.attr.layout_constraintRight_toLeftOf, R.attr.layout_constraintRight_toRightOf, R.attr.__res_0x7f04067b, R.attr.layout_constraintStart_toStartOf, R.attr.layout_constraintTop_toBottomOf, R.attr.layout_constraintTop_toTopOf, R.attr.layout_constraintVertical_bias, R.attr.layout_constraintVertical_chainStyle, R.attr.layout_constraintWidth_default, R.attr.__res_0x7f040685, R.attr.layout_constraintWidth_percent, R.attr.__res_0x7f040697, R.attr.__res_0x7f04069b, R.attr.__res_0x7f04069d, R.attr.__res_0x7f04069e, R.attr.__res_0x7f0406a1, R.attr.__res_0x7f0406a9, R.attr.__res_0x7f0406b1, R.attr.__res_0x7f040777, R.attr.__res_0x7f040778, R.attr.__res_0x7f0407e5, R.attr.__res_0x7f0407e6, R.attr.__res_0x7f0407e7, R.attr.__res_0x7f0407e8, R.attr.__res_0x7f0407e9, R.attr.__res_0x7f0407ea, R.attr.__res_0x7f0407f4, R.attr.__res_0x7f0407f5});
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        while (i < indexCount) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            int i2 = LIZJ.get(index);
            if (i2 != 69) {
                if (i2 != 70) {
                    switch (i2) {
                        case 1:
                            constraint.LJIILL = LJIIL(typedArrayObtainStyledAttributes, index, constraint.LJIILL);
                            break;
                        case 2:
                            constraint.LJJIJ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.LJJIJ);
                            break;
                        case 3:
                            constraint.LJIILJJIL = LJIIL(typedArrayObtainStyledAttributes, index, constraint.LJIILJJIL);
                            break;
                        case 4:
                            constraint.LJIILIIL = LJIIL(typedArrayObtainStyledAttributes, index, constraint.LJIILIIL);
                            break;
                        case 5:
                            constraint.LJIL = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            constraint.LJJII = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, constraint.LJJII);
                            break;
                        case 7:
                            constraint.LJJIII = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, constraint.LJJIII);
                            break;
                        case 8:
                            constraint.LJJIJIIJI = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.LJJIJIIJI);
                            break;
                        case 9:
                            constraint.LJIJI = LJIIL(typedArrayObtainStyledAttributes, index, constraint.LJIJI);
                            break;
                        case 10:
                            constraint.LJIJ = LJIIL(typedArrayObtainStyledAttributes, index, constraint.LJIJ);
                            break;
                        case 11:
                            constraint.LJJIZ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.LJJIZ);
                            break;
                        case 12:
                            constraint.LJJJ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.LJJJ);
                            break;
                        case 13:
                            constraint.LJJIJL = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.LJJIJL);
                            break;
                        case 14:
                            constraint.LJJIL = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.LJJIL);
                            break;
                        case 15:
                            constraint.LJJJI = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.LJJJI);
                            break;
                        case 16:
                            constraint.LJJIJLIJ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.LJJIJLIJ);
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            constraint.LJ = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, constraint.LJ);
                            break;
                        case 18:
                            constraint.LJFF = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, constraint.LJFF);
                            break;
                        case 19:
                            constraint.LJI = typedArrayObtainStyledAttributes.getFloat(index, constraint.LJI);
                            break;
                        case 20:
                            constraint.LJIJJ = typedArrayObtainStyledAttributes.getFloat(index, constraint.LJIJJ);
                            break;
                        case 21:
                            constraint.LIZJ = typedArrayObtainStyledAttributes.getLayoutDimension(index, constraint.LIZJ);
                            break;
                        case MotionEventCompat.AXIS_GAS /* 22 */:
                            constraint.LJJIJIL = LIZIZ[typedArrayObtainStyledAttributes.getInt(index, constraint.LJJIJIL)];
                            break;
                        case MotionEventCompat.AXIS_BRAKE /* 23 */:
                            constraint.LIZIZ = typedArrayObtainStyledAttributes.getLayoutDimension(index, constraint.LIZIZ);
                            break;
                        case 24:
                            constraint.LJJIIJZLJL = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.LJJIIJZLJL);
                            break;
                        case MotionEventCompat.AXIS_TILT /* 25 */:
                            constraint.LJII = LJIIL(typedArrayObtainStyledAttributes, index, constraint.LJII);
                            break;
                        case 26:
                            constraint.LJIIIIZZ = LJIIL(typedArrayObtainStyledAttributes, index, constraint.LJIIIIZZ);
                            break;
                        case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                            constraint.LJJIIJ = typedArrayObtainStyledAttributes.getInt(index, constraint.LJJIIJ);
                            break;
                        case 28:
                            constraint.LJJIIZ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.LJJIIZ);
                            break;
                        case 29:
                            constraint.LJIIIZ = LJIIL(typedArrayObtainStyledAttributes, index, constraint.LJIIIZ);
                            break;
                        case 30:
                            constraint.LJIIJ = LJIIL(typedArrayObtainStyledAttributes, index, constraint.LJIIJ);
                            break;
                        case 31:
                            constraint.LJJIJIIJIL = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.LJJIJIIJIL);
                            break;
                        case 32:
                            constraint.LJIILLIIL = LJIIL(typedArrayObtainStyledAttributes, index, constraint.LJIILLIIL);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                            constraint.LJIIZILJ = LJIIL(typedArrayObtainStyledAttributes, index, constraint.LJIIZILJ);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                            constraint.LJJIIZI = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.LJJIIZI);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                            constraint.LJIIL = LJIIL(typedArrayObtainStyledAttributes, index, constraint.LJIIL);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                            constraint.LJIIJJI = LJIIL(typedArrayObtainStyledAttributes, index, constraint.LJIIJJI);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                            constraint.LJIJJLI = typedArrayObtainStyledAttributes.getFloat(index, constraint.LJIJJLI);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                            constraint.LIZLLL = typedArrayObtainStyledAttributes.getResourceId(index, constraint.LIZLLL);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                            constraint.LJJJJ = typedArrayObtainStyledAttributes.getFloat(index, constraint.LJJJJ);
                            break;
                        case 40:
                            constraint.LJJJIL = typedArrayObtainStyledAttributes.getFloat(index, constraint.LJJJIL);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                            constraint.LJJJJI = typedArrayObtainStyledAttributes.getInt(index, constraint.LJJJJI);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                            constraint.LJJJJIZL = typedArrayObtainStyledAttributes.getInt(index, constraint.LJJJJIZL);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                            constraint.LJJJJJ = typedArrayObtainStyledAttributes.getFloat(index, constraint.LJJJJJ);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                            constraint.LJJJJJL = true;
                            constraint.LJJJJL = typedArrayObtainStyledAttributes.getDimension(index, constraint.LJJJJL);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                            constraint.LJJJJLL = typedArrayObtainStyledAttributes.getFloat(index, constraint.LJJJJLL);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                            constraint.LJJJJZ = typedArrayObtainStyledAttributes.getFloat(index, constraint.LJJJJZ);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                            constraint.LJJJJZI = typedArrayObtainStyledAttributes.getFloat(index, constraint.LJJJJZI);
                            break;
                        case 48:
                            constraint.LJJJLIIL = typedArrayObtainStyledAttributes.getFloat(index, constraint.LJJJLIIL);
                            break;
                        case 49:
                            constraint.LJJJLL = typedArrayObtainStyledAttributes.getFloat(index, constraint.LJJJLL);
                            break;
                        case 50:
                            constraint.LJJJLZIJ = typedArrayObtainStyledAttributes.getFloat(index, constraint.LJJJLZIJ);
                            break;
                        case 51:
                            constraint.LJJJZ = typedArrayObtainStyledAttributes.getDimension(index, constraint.LJJJZ);
                            break;
                        case 52:
                            constraint.LJJL = typedArrayObtainStyledAttributes.getDimension(index, constraint.LJJL);
                            break;
                        case 53:
                            constraint.LJJLI = typedArrayObtainStyledAttributes.getDimension(index, constraint.LJJLI);
                            break;
                        default:
                            switch (i2) {
                                case 60:
                                    constraint.LJJJJLI = typedArrayObtainStyledAttributes.getFloat(index, constraint.LJJJJLI);
                                    break;
                                case 61:
                                    constraint.LJJ = LJIIL(typedArrayObtainStyledAttributes, index, constraint.LJJ);
                                    break;
                                case BaseNotice.CREATOR /* 62 */:
                                    constraint.LJJI = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.LJJI);
                                    break;
                                case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                                    constraint.LJJIFFI = typedArrayObtainStyledAttributes.getFloat(index, constraint.LJJIFFI);
                                    break;
                                default:
                                    switch (i2) {
                                        case 72:
                                            constraint.LJJLJLI = typedArrayObtainStyledAttributes.getInt(index, constraint.LJJLJLI);
                                            break;
                                        case 73:
                                            constraint.LJJZZI = typedArrayObtainStyledAttributes.getString(index);
                                            break;
                                        case 74:
                                            constraint.LJJLJ = typedArrayObtainStyledAttributes.getBoolean(index, constraint.LJJLJ);
                                            break;
                                    }
                            }
                    }
                } else {
                    constraint.LJJLIL = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                }
            } else {
                constraint.LJJLIIJ = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
            }
            i++;
        }
        typedArrayObtainStyledAttributes.recycle();
        return constraint;
    }

    public static int LJIIL(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        if (resourceId == -1) {
            return typedArray.getInt(i, -1);
        }
        return resourceId;
    }

    public void setGoneMargin(int i, int i2, int i3) {
        Constraint constraintLJIIJ = LJIIJ(i);
        switch (i2) {
            case 1:
                constraintLJIIJ.LJJIJL = i3;
                return;
            case 2:
                constraintLJIIJ.LJJIL = i3;
                return;
            case 3:
                constraintLJIIJ.LJJIJLIJ = i3;
                return;
            case 4:
                constraintLJIIJ.LJJIZ = i3;
                return;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                constraintLJIIJ.LJJJI = i3;
                return;
            case 7:
                constraintLJIIJ.LJJJ = i3;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void setMargin(int i, int i2, int i3) {
        Constraint constraintLJIIJ = LJIIJ(i);
        switch (i2) {
            case 1:
                constraintLJIIJ.LJJIIJZLJL = i3;
                return;
            case 2:
                constraintLJIIJ.LJJIIZ = i3;
                return;
            case 3:
                constraintLJIIJ.LJJIIZI = i3;
                return;
            case 4:
                constraintLJIIJ.LJJIJ = i3;
                return;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                constraintLJIIJ.LJJIJIIJIL = i3;
                return;
            case 7:
                constraintLJIIJ.LJJIJIIJI = i3;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void connect(int i, int i2, int i3, int i4) {
        if (!this.LIZ.containsKey(Integer.valueOf(i))) {
            this.LIZ.put(Integer.valueOf(i), new Constraint(0));
        }
        Constraint constraint = this.LIZ.get(Integer.valueOf(i));
        switch (i2) {
            case 1:
                if (i4 == 1) {
                    constraint.LJII = i3;
                    constraint.LJIIIIZZ = -1;
                    return;
                } else if (i4 == 2) {
                    constraint.LJIIIIZZ = i3;
                    constraint.LJII = -1;
                    return;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("left to ");
                    sb.append(LJIJ(i4));
                    sb.append(" undefined");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            case 2:
                if (i4 == 1) {
                    constraint.LJIIIZ = i3;
                    constraint.LJIIJ = -1;
                    return;
                } else if (i4 == 2) {
                    constraint.LJIIJ = i3;
                    constraint.LJIIIZ = -1;
                    return;
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("right to ");
                    sb2.append(LJIJ(i4));
                    sb2.append(" undefined");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                }
            case 3:
                if (i4 == 3) {
                    constraint.LJIIJJI = i3;
                    constraint.LJIIL = -1;
                    constraint.LJIILL = -1;
                    return;
                } else if (i4 == 4) {
                    constraint.LJIIL = i3;
                    constraint.LJIIJJI = -1;
                    constraint.LJIILL = -1;
                    return;
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("right to ");
                    sb3.append(LJIJ(i4));
                    sb3.append(" undefined");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb3));
                }
            case 4:
                if (i4 == 4) {
                    constraint.LJIILJJIL = i3;
                    constraint.LJIILIIL = -1;
                    constraint.LJIILL = -1;
                    return;
                } else if (i4 == 3) {
                    constraint.LJIILIIL = i3;
                    constraint.LJIILJJIL = -1;
                    constraint.LJIILL = -1;
                    return;
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("right to ");
                    sb4.append(LJIJ(i4));
                    sb4.append(" undefined");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb4));
                }
            case 5:
                if (i4 == 5) {
                    constraint.LJIILL = i3;
                    constraint.LJIILJJIL = -1;
                    constraint.LJIILIIL = -1;
                    constraint.LJIIJJI = -1;
                    constraint.LJIIL = -1;
                    return;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("right to ");
                sb5.append(LJIJ(i4));
                sb5.append(" undefined");
                throw new IllegalArgumentException(StringBuilderCache.release(sb5));
            case 6:
                if (i4 == 6) {
                    constraint.LJIIZILJ = i3;
                    constraint.LJIILLIIL = -1;
                    return;
                } else if (i4 == 7) {
                    constraint.LJIILLIIL = i3;
                    constraint.LJIIZILJ = -1;
                    return;
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("right to ");
                    sb6.append(LJIJ(i4));
                    sb6.append(" undefined");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb6));
                }
            case 7:
                if (i4 == 7) {
                    constraint.LJIJI = i3;
                    constraint.LJIJ = -1;
                    return;
                } else if (i4 == 6) {
                    constraint.LJIJ = i3;
                    constraint.LJIJI = -1;
                    return;
                } else {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("right to ");
                    sb7.append(LJIJ(i4));
                    sb7.append(" undefined");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb7));
                }
            default:
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(LJIJ(i2));
                sb8.append(" to ");
                sb8.append(LJIJ(i4));
                sb8.append(" unknown");
                throw new IllegalArgumentException(StringBuilderCache.release(sb8));
        }
    }

    public final void LIZIZ(int i, int i2, int i3, int i4, int i5) {
        if (i3 != 1 && i3 != 2) {
            if (i3 != 6 && i3 != 7) {
                connect(i, 3, i2, i3, 0);
                connect(i, 4, i4, i5, 0);
                this.LIZ.get(Integer.valueOf(i)).LJIJJLI = 0.5f;
                return;
            } else {
                connect(i, 6, i2, i3, 0);
                connect(i, 7, i4, i5, 0);
                this.LIZ.get(Integer.valueOf(i)).LJIJJ = 0.5f;
                return;
            }
        }
        connect(i, 1, i2, i3, 0);
        connect(i, 2, i4, i5, 0);
        this.LIZ.get(Integer.valueOf(i)).LJIJJ = 0.5f;
    }

    public void connect(int i, int i2, int i3, int i4, int i5) {
        if (!this.LIZ.containsKey(Integer.valueOf(i))) {
            this.LIZ.put(Integer.valueOf(i), new Constraint(0));
        }
        Constraint constraint = this.LIZ.get(Integer.valueOf(i));
        switch (i2) {
            case 1:
                if (i4 == 1) {
                    constraint.LJII = i3;
                    constraint.LJIIIIZZ = -1;
                } else if (i4 == 2) {
                    constraint.LJIIIIZZ = i3;
                    constraint.LJII = -1;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Left to ");
                    sb.append(LJIJ(i4));
                    sb.append(" undefined");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                constraint.LJJIIJZLJL = i5;
                return;
            case 2:
                if (i4 == 1) {
                    constraint.LJIIIZ = i3;
                    constraint.LJIIJ = -1;
                } else if (i4 == 2) {
                    constraint.LJIIJ = i3;
                    constraint.LJIIIZ = -1;
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("right to ");
                    sb2.append(LJIJ(i4));
                    sb2.append(" undefined");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                }
                constraint.LJJIIZ = i5;
                return;
            case 3:
                if (i4 == 3) {
                    constraint.LJIIJJI = i3;
                    constraint.LJIIL = -1;
                    constraint.LJIILL = -1;
                } else if (i4 == 4) {
                    constraint.LJIIL = i3;
                    constraint.LJIIJJI = -1;
                    constraint.LJIILL = -1;
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("right to ");
                    sb3.append(LJIJ(i4));
                    sb3.append(" undefined");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb3));
                }
                constraint.LJJIIZI = i5;
                return;
            case 4:
                if (i4 == 4) {
                    constraint.LJIILJJIL = i3;
                    constraint.LJIILIIL = -1;
                    constraint.LJIILL = -1;
                } else if (i4 == 3) {
                    constraint.LJIILIIL = i3;
                    constraint.LJIILJJIL = -1;
                    constraint.LJIILL = -1;
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("right to ");
                    sb4.append(LJIJ(i4));
                    sb4.append(" undefined");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb4));
                }
                constraint.LJJIJ = i5;
                return;
            case 5:
                if (i4 == 5) {
                    constraint.LJIILL = i3;
                    constraint.LJIILJJIL = -1;
                    constraint.LJIILIIL = -1;
                    constraint.LJIIJJI = -1;
                    constraint.LJIIL = -1;
                    return;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("right to ");
                sb5.append(LJIJ(i4));
                sb5.append(" undefined");
                throw new IllegalArgumentException(StringBuilderCache.release(sb5));
            case 6:
                if (i4 == 6) {
                    constraint.LJIIZILJ = i3;
                    constraint.LJIILLIIL = -1;
                } else if (i4 == 7) {
                    constraint.LJIILLIIL = i3;
                    constraint.LJIIZILJ = -1;
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("right to ");
                    sb6.append(LJIJ(i4));
                    sb6.append(" undefined");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb6));
                }
                constraint.LJJIJIIJIL = i5;
                return;
            case 7:
                if (i4 == 7) {
                    constraint.LJIJI = i3;
                    constraint.LJIJ = -1;
                } else if (i4 == 6) {
                    constraint.LJIJ = i3;
                    constraint.LJIJI = -1;
                } else {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("right to ");
                    sb7.append(LJIJ(i4));
                    sb7.append(" undefined");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb7));
                }
                constraint.LJJIJIIJI = i5;
                return;
            default:
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(LJIJ(i2));
                sb8.append(" to ");
                sb8.append(LJIJ(i4));
                sb8.append(" unknown");
                throw new IllegalArgumentException(StringBuilderCache.release(sb8));
        }
    }

    public void createHorizontalChain(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5) {
        if (iArr.length >= 2) {
            if (fArr != null && fArr.length != iArr.length) {
                throw new IllegalArgumentException("must have 2 or more widgets in a chain");
            }
            if (fArr != null) {
                LJIIJ(iArr[0]).LJJJJ = fArr[0];
            }
            LJIIJ(iArr[0]).LJJJJI = i5;
            connect(iArr[0], 1, i, i2, -1);
            for (int i6 = 1; i6 < iArr.length; i6++) {
                int i7 = i6 - 1;
                connect(iArr[i6], 1, iArr[i7], 2, -1);
                connect(iArr[i7], 2, iArr[i6], 1, -1);
                if (fArr != null) {
                    LJIIJ(iArr[i6]).LJJJJ = fArr[i6];
                }
            }
            connect(iArr[iArr.length - 1], 2, i3, i4, -1);
            return;
        }
        throw new IllegalArgumentException("must have 2 or more widgets in a chain");
    }
}
