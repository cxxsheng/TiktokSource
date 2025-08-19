package X;

import androidx.viewpager.widget.ViewPager;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0leh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1370360leh implements InterfaceC1355070lG2 {
    public final PublishSubject<Boolean> LIZ;

    @Override // X.InterfaceC1355070lG2
    public final Observable<Boolean> LIZ() {
        Observable<Boolean> observableHide = this.LIZ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public C1370360leh(final ViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZ = publishSubjectCreate;
        viewPager.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0lei
            public int a;

            /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onPageScrollStateChanged(int r5) {
                /*
                    r4 = this;
                    androidx.viewpager.widget.ViewPager r0 = r1
                    androidx.viewpager.widget.PagerAdapter r0 = r0.getAdapter()
                    if (r0 == 0) goto L26
                    int r3 = r0.getCount()
                    androidx.viewpager.widget.ViewPager r0 = r1
                    int r2 = r0.getCurrentItem()
                    int r1 = r4.a
                    r0 = 1
                    if (r1 != r0) goto L27
                    if (r5 != 0) goto L24
                    if (r2 != 0) goto L2b
                    X.0leh r0 = r2
                    io.reactivex.subjects.PublishSubject<java.lang.Boolean> r1 = r0.LIZ
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    r1.onNext(r0)
                L24:
                    r4.a = r5
                L26:
                    return
                L27:
                    if (r1 != r0) goto L24
                    if (r5 != 0) goto L24
                L2b:
                    int r3 = r3 - r0
                    if (r2 != r3) goto L24
                    X.0leh r0 = r2
                    io.reactivex.subjects.PublishSubject<java.lang.Boolean> r1 = r0.LIZ
                    java.lang.Boolean r0 = java.lang.Boolean.FALSE
                    r1.onNext(r0)
                    goto L24
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1370370lei.onPageScrollStateChanged(int):void");
            }
        });
    }
}
