package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewDebug;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1CS3, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CS3 extends ViewGroup.MarginLayoutParams {

    @ViewDebug.ExportedProperty(category = "layout", indexMapping = {@ViewDebug.IntToString(from = 2, to = "above"), @ViewDebug.IntToString(from = 4, to = "alignBaseline"), @ViewDebug.IntToString(from = 8, to = "alignBottom"), @ViewDebug.IntToString(from = 5, to = "alignLeft"), @ViewDebug.IntToString(from = 12, to = "alignParentBottom"), @ViewDebug.IntToString(from = 9, to = "alignParentLeft"), @ViewDebug.IntToString(from = 11, to = "alignParentRight"), @ViewDebug.IntToString(from = 10, to = "alignParentTop"), @ViewDebug.IntToString(from = 7, to = "alignRight"), @ViewDebug.IntToString(from = 6, to = "alignTop"), @ViewDebug.IntToString(from = 3, to = "below"), @ViewDebug.IntToString(from = 14, to = "centerHorizontal"), @ViewDebug.IntToString(from = 13, to = "center"), @ViewDebug.IntToString(from = 15, to = "centerVertical"), @ViewDebug.IntToString(from = 0, to = "leftOf"), @ViewDebug.IntToString(from = 1, to = "rightOf"), @ViewDebug.IntToString(from = 18, to = "alignStart"), @ViewDebug.IntToString(from = 19, to = "alignEnd"), @ViewDebug.IntToString(from = 20, to = "alignParentStart"), @ViewDebug.IntToString(from = 21, to = "alignParentEnd"), @ViewDebug.IntToString(from = 16, to = "startOf"), @ViewDebug.IntToString(from = MotionEventCompat.AXIS_LTRIGGER, to = "endOf")}, mapping = {@ViewDebug.IntToString(from = -1, to = "true"), @ViewDebug.IntToString(from = 0, to = "false/NO_ID")}, resolveId = true)
    public final int[] LIZ;
    public final int[] LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public boolean LJI;
    public boolean LJII;
    public final boolean LJIIIIZZ;

    @ViewDebug.ExportedProperty(category = "layout")
    public final boolean LJIIIZ;

    public C1CS3(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.LIZ = new int[22];
        this.LIZIZ = new int[22];
    }

    public C1CS3(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.LIZ = new int[22];
        this.LIZIZ = new int[22];
    }

    public C1CS3(C1CS3 c1cs3) {
        super((ViewGroup.MarginLayoutParams) c1cs3);
        int[] iArr = new int[22];
        this.LIZ = iArr;
        int[] iArr2 = new int[22];
        this.LIZIZ = iArr2;
        this.LJIIIIZZ = c1cs3.LJIIIIZZ;
        this.LJII = c1cs3.LJII;
        this.LJIIIZ = c1cs3.LJIIIZ;
        System.arraycopy(c1cs3.LIZ, 0, iArr, 0, 22);
        System.arraycopy(c1cs3.LIZIZ, 0, iArr2, 0, 22);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void resolveLayoutDirection(int r19) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CS3.resolveLayoutDirection(int):void");
    }

    public C1CS3(int i, int i2) {
        super(i, i2);
        this.LIZ = new int[22];
        this.LIZIZ = new int[22];
    }

    public final void LIZ(int i, int i2) {
        if (!this.LJI && ((i == 16 || i == 17 || i == 18 || i == 19 || i == 20 || i == 21) && this.LIZIZ[i] != 0 && i2 == 0)) {
            this.LJI = true;
        }
        this.LIZ[i] = i2;
        this.LIZIZ[i] = i2;
        this.LJII = true;
    }

    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v3 */
    public C1CS3(Context context, AttributeSet attributeSet) {
        boolean z;
        super(context, attributeSet);
        int[] iArr = new int[22];
        this.LIZ = iArr;
        int[] iArr2 = new int[22];
        this.LIZIZ = iArr2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0407cb, R.attr.__res_0x7f0407cc, R.attr.__res_0x7f0407cd, R.attr.__res_0x7f0407ce, R.attr.__res_0x7f0407cf, R.attr.__res_0x7f0407d0, R.attr.__res_0x7f0407d1, R.attr.__res_0x7f0407d2, R.attr.__res_0x7f0407d3, R.attr.__res_0x7f0407d4, R.attr.__res_0x7f0407d5, R.attr.__res_0x7f0407d6, R.attr.__res_0x7f0407d8, R.attr.__res_0x7f0407d9, R.attr.__res_0x7f0407da, R.attr.__res_0x7f0407dd, R.attr.__res_0x7f0407de, R.attr.__res_0x7f0407df, R.attr.__res_0x7f0407e0, R.attr.__res_0x7f04080e, R.attr.__res_0x7f04080f, R.attr.__res_0x7f040810, R.attr.__res_0x7f040811});
        ?? r12 = 1;
        if (context.getApplicationInfo().targetSdkVersion >= 17 && (context.getApplicationInfo().flags & 4194304) == 4194304) {
            z = false;
        } else {
            z = true;
        }
        this.LJIIIIZZ = z;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        int i = 0;
        while (i < indexCount) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 14) {
                this.LJIIIZ = typedArrayObtainStyledAttributes.getBoolean(index, false);
            } else if (index == 20) {
                iArr[0] = typedArrayObtainStyledAttributes.getResourceId(index, 0);
            } else if (index == 21) {
                iArr[r12] = typedArrayObtainStyledAttributes.getResourceId(index, 0);
            } else if (index == 0) {
                iArr[2] = typedArrayObtainStyledAttributes.getResourceId(index, 0);
            } else if (index == 15) {
                iArr[3] = typedArrayObtainStyledAttributes.getResourceId(index, 0);
            } else if (index == r12) {
                iArr[4] = typedArrayObtainStyledAttributes.getResourceId(index, 0);
            } else if (index == 4) {
                iArr[5] = typedArrayObtainStyledAttributes.getResourceId(index, 0);
            } else if (index == 13) {
                iArr[6] = typedArrayObtainStyledAttributes.getResourceId(index, 0);
            } else if (index == 11) {
                iArr[7] = typedArrayObtainStyledAttributes.getResourceId(index, 0);
            } else if (index == 2) {
                iArr[8] = typedArrayObtainStyledAttributes.getResourceId(index, 0);
            } else {
                if (index == 7) {
                    iArr[9] = typedArrayObtainStyledAttributes.getBoolean(index, false) ? -1 : 0;
                } else if (index == 10) {
                    iArr[10] = typedArrayObtainStyledAttributes.getBoolean(index, false) ? -1 : 0;
                } else if (index == 8) {
                    iArr[11] = typedArrayObtainStyledAttributes.getBoolean(index, false) ? -1 : 0;
                } else if (index == 5) {
                    iArr[12] = typedArrayObtainStyledAttributes.getBoolean(index, false) ? -1 : 0;
                } else if (index == 17) {
                    iArr[13] = typedArrayObtainStyledAttributes.getBoolean(index, false) ? -1 : 0;
                } else if (index == 16) {
                    iArr[14] = typedArrayObtainStyledAttributes.getBoolean(index, false) ? -1 : 0;
                } else if (index == 18) {
                    iArr[15] = typedArrayObtainStyledAttributes.getBoolean(index, false) ? -1 : 0;
                } else if (index == 22) {
                    iArr[16] = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                } else if (index == 19) {
                    iArr[17] = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                } else if (index == 12) {
                    iArr[18] = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                } else if (index == 3) {
                    iArr[19] = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                } else if (index == 9) {
                    iArr[20] = typedArrayObtainStyledAttributes.getBoolean(index, false) ? -1 : 0;
                } else if (index == 6) {
                    iArr[21] = typedArrayObtainStyledAttributes.getBoolean(index, false) ? -1 : 0;
                }
            }
            i++;
            r12 = 1;
        }
        this.LJII = r12;
        System.arraycopy(iArr, 0, iArr2, 0, 22);
        typedArrayObtainStyledAttributes.recycle();
    }
}
