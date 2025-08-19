package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.tools.infosticker.view.internal.IInfoStickerDragCloseView$Event;
import com.ss.android.ugc.tools.view.widget.ViewPagerBottomSheetBehavior;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lnI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375690lnI {
    public final ViewPagerBottomSheetBehavior<View> LIZ;
    public final PublishSubject<IInfoStickerDragCloseView$Event> LIZIZ;

    public final void LIZ(boolean z) {
        int i;
        ViewPagerBottomSheetBehavior<View> viewPagerBottomSheetBehavior = this.LIZ;
        if (viewPagerBottomSheetBehavior != null) {
            if (z) {
                i = 3;
            } else {
                i = 5;
            }
            viewPagerBottomSheetBehavior.setState(i);
        }
    }

    public C1375690lnI(View target, ViewPager viewPager, boolean z) {
        CoordinatorLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        PublishSubject<IInfoStickerDragCloseView$Event> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZIZ = publishSubjectCreate;
        if (z) {
            ViewPagerBottomSheetBehavior<View> viewPagerBottomSheetBehavior = new ViewPagerBottomSheetBehavior<>(target.getContext());
            this.LIZ = viewPagerBottomSheetBehavior;
            viewPagerBottomSheetBehavior.setPeekHeight(0);
            viewPagerBottomSheetBehavior.setHideable(true);
            ViewGroup.LayoutParams layoutParams2 = target.getLayoutParams();
            if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.setBehavior(viewPagerBottomSheetBehavior);
            }
            viewPagerBottomSheetBehavior.setupViewPager(viewPager);
            viewPagerBottomSheetBehavior.setBottomSheetCallback(new AbstractC2260801DUd() { // from class: X.0ln5
                @Override // X.AbstractC2260801DUd
                public final void LIZIZ(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // X.AbstractC2260801DUd
                public final void LIZJ(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i != 1) {
                        if (i == 4) {
                            this.LIZ.LIZIZ.onNext(IInfoStickerDragCloseView$Event.CLOSE);
                            return;
                        }
                        return;
                    }
                    this.LIZ.LIZIZ.onNext(IInfoStickerDragCloseView$Event.DRAGGING);
                }
            });
            return;
        }
        this.LIZ = null;
    }
}
