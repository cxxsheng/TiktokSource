package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.creativex.mediaimport.view.internal.IMediaSelectDragCloseView$Event;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.view.widget.ViewPagerBottomSheetBehavior;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0lnK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375710lnK {
    public final ViewPagerBottomSheetBehavior<View> LIZ;
    public final PublishSubject<IMediaSelectDragCloseView$Event> LIZIZ;

    public C1375710lnK(final View target, ViewPager viewPager, boolean z) {
        CoordinatorLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        PublishSubject<IMediaSelectDragCloseView$Event> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZIZ = publishSubjectCreate;
        if (z) {
            ViewPagerBottomSheetBehavior<View> viewPagerBottomSheetBehavior = new ViewPagerBottomSheetBehavior<>(target.getContext());
            ViewGroup.LayoutParams layoutParams2 = target.getLayoutParams();
            if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.setBehavior(viewPagerBottomSheetBehavior);
            }
            this.LIZ = viewPagerBottomSheetBehavior;
            TimonTransmit.android_view_View_post(target, new Runnable() { // from class: X.0lnM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ.setPeekHeight(target.getMeasuredHeight());
                }
            });
            viewPagerBottomSheetBehavior.setHideable(true);
            viewPagerBottomSheetBehavior.setupViewPager(viewPager);
            viewPagerBottomSheetBehavior.setBottomSheetCallback(new AbstractC2260801DUd() { // from class: X.0lnL
                @Override // X.AbstractC2260801DUd
                public final void LIZIZ(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // X.AbstractC2260801DUd
                public final void LIZ(View bottomSheet) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    this.LIZ.LIZIZ.onNext(IMediaSelectDragCloseView$Event.PRE_CLOSE);
                }

                @Override // X.AbstractC2260801DUd
                public final void LIZJ(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i != 1) {
                        if (i == 5) {
                            this.LIZ.LIZIZ.onNext(IMediaSelectDragCloseView$Event.CLOSED);
                            return;
                        }
                        return;
                    }
                    this.LIZ.LIZIZ.onNext(IMediaSelectDragCloseView$Event.DRAGGING);
                }
            });
            return;
        }
        this.LIZ = null;
    }
}
