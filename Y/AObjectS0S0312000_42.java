package Y;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.mix.publish.CompilationCollectionListDialog;
import com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog;
import kotlin.jvm.internal.Ref;

/* loaded from: classes38.dex */
public class AObjectS0S0312000_42 implements Observer {
    public final int $t;
    public int i4;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$0(AObjectS0S0312000_42 aObjectS0S0312000_42, Object obj) {
        int peekHeight;
        if (((Boolean) obj).booleanValue()) {
            ((FrameLayout) aObjectS0S0312000_42.l0).getLayoutParams().height = (int) (aObjectS0S0312000_42.i4 * 0.9d);
            CompilationCollectionListDialog.expandedHeight = ((FrameLayout) aObjectS0S0312000_42.l0).getLayoutParams().height;
        } else {
            ViewGroup.LayoutParams layoutParams = ((FrameLayout) aObjectS0S0312000_42.l0).getLayoutParams();
            if (aObjectS0S0312000_42.z3) {
                BottomSheetBehavior<View> bottomSheetBehavior = ((CompilationCollectionListDialog) aObjectS0S0312000_42.l1).duxBottomSheetBehavior;
                if (bottomSheetBehavior != null) {
                    if (bottomSheetBehavior.f) {
                        peekHeight = -1;
                    } else {
                        peekHeight = bottomSheetBehavior.e;
                    }
                } else {
                    peekHeight = aObjectS0S0312000_42.i5;
                }
            } else {
                com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior2 = (com.google.android.material.bottomsheet.BottomSheetBehavior) ((Ref.ObjectRef) aObjectS0S0312000_42.l2).element;
                if (bottomSheetBehavior2 != null) {
                    peekHeight = bottomSheetBehavior2.getPeekHeight();
                } else {
                    peekHeight = aObjectS0S0312000_42.i5;
                }
            }
            layoutParams.height = peekHeight;
        }
        ((FrameLayout) aObjectS0S0312000_42.l0).requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$1(AObjectS0S0312000_42 aObjectS0S0312000_42, Object obj) {
        int peekHeight;
        if (((Boolean) obj).booleanValue()) {
            ((FrameLayout) aObjectS0S0312000_42.l0).getLayoutParams().height = (int) (aObjectS0S0312000_42.i4 * 0.9d);
            JxBatchCollectionListDialog.expandedHeight = ((FrameLayout) aObjectS0S0312000_42.l0).getLayoutParams().height;
        } else {
            ViewGroup.LayoutParams layoutParams = ((FrameLayout) aObjectS0S0312000_42.l0).getLayoutParams();
            if (aObjectS0S0312000_42.z3) {
                BottomSheetBehavior<View> bottomSheetBehavior = ((JxBatchCollectionListDialog) aObjectS0S0312000_42.l1).duxBottomSheetBehavior;
                if (bottomSheetBehavior != null) {
                    if (bottomSheetBehavior.f) {
                        peekHeight = -1;
                    } else {
                        peekHeight = bottomSheetBehavior.e;
                    }
                } else {
                    peekHeight = aObjectS0S0312000_42.i5;
                }
            } else {
                com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior2 = (com.google.android.material.bottomsheet.BottomSheetBehavior) ((Ref.ObjectRef) aObjectS0S0312000_42.l2).element;
                if (bottomSheetBehavior2 != null) {
                    peekHeight = bottomSheetBehavior2.getPeekHeight();
                } else {
                    peekHeight = aObjectS0S0312000_42.i5;
                }
            }
            layoutParams.height = peekHeight;
        }
        ((FrameLayout) aObjectS0S0312000_42.l0).requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObjectS0S0312000_42(Object obj, FrameLayout frameLayout, int i, boolean z, CompilationCollectionListDialog compilationCollectionListDialog, int i2, Ref.ObjectRef<com.google.android.material.bottomsheet.BottomSheetBehavior<View>> objectRef) {
        this.$t = objectRef;
        this.l0 = obj;
        this.i4 = frameLayout;
        this.z3 = i;
        this.l1 = z;
        this.i5 = compilationCollectionListDialog;
        this.l2 = i2;
    }
}
