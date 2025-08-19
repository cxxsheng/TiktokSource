package X;

import android.view.View;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;

/* renamed from: X.0qOZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1552560qOZ extends AbstractC2281641ECh {
    public final /* synthetic */ BottomSheetBehavior LIZ;

    public C1552560qOZ(BottomSheetBehavior bottomSheetBehavior) {
        this.LIZ = bottomSheetBehavior;
    }

    @Override // X.AbstractC2281641ECh
    public final void LIZ(int i, View view) {
        BottomSheetBehavior bottomSheetBehavior = this.LIZ;
        if (bottomSheetBehavior.y > 0 && view != null && !bottomSheetBehavior.f7565J.isEmpty()) {
            for (int i2 = 0; i2 < this.LIZ.f7565J.size(); i2++) {
                this.LIZ.f7565J.get(i2).onBottomSheetChangeMarginTop(view, i);
            }
        }
    }

    @Override // X.AbstractC2281641ECh
    public final boolean LIZIZ(int i, View view) {
        BottomSheetBehavior bottomSheetBehavior = this.LIZ;
        if (bottomSheetBehavior.y <= 0) {
            return false;
        }
        if (i < 0) {
            if (bottomSheetBehavior.s - (view.getHeight() - i) > this.LIZ.y) {
                return false;
            }
            return true;
        }
        int height = view.getHeight() - i;
        BottomSheetBehavior bottomSheetBehavior2 = this.LIZ;
        if (height < bottomSheetBehavior2.s - bottomSheetBehavior2.y) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC2281641ECh
    public final void LIZJ(View view, int i, int i2) {
        BottomSheetBehavior bottomSheetBehavior = this.LIZ;
        if (bottomSheetBehavior.y > 0 && bottomSheetBehavior.A == 3 && i2 > 0) {
            bottomSheetBehavior.setStateInternal(1);
        }
        this.LIZ.dispatchOnSlide(i);
        BottomSheetBehavior bottomSheetBehavior2 = this.LIZ;
        if (bottomSheetBehavior2.x && view != null && !bottomSheetBehavior2.f7565J.isEmpty()) {
            for (int i3 = 0; i3 < bottomSheetBehavior2.f7565J.size(); i3++) {
                bottomSheetBehavior2.f7565J.get(i3).onBottomSheetSizeChanged(view);
            }
        }
    }
}
