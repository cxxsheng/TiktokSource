package X;

import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0Wyw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C845190Wyw {
    public final LinearLayout LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final LinearLayout.LayoutParams LIZLLL;
    public long LJ;
    public final RunnableC845200Wyx LJFF;

    /* JADX WARN: Type inference failed for: r0v24, types: [X.0Wyx] */
    public C845190Wyw(LinearLayout container, LessonListSourceType sourceType, OrientationType orientationType) {
        int i;
        LinearLayout.LayoutParams layoutParams;
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(orientationType, "orientationType");
        this.LIZ = container;
        boolean zLIZIZ = C844980Wyb.LIZIZ(orientationType, sourceType);
        this.LIZIZ = zLIZIZ;
        if (ViewExtensionsKt.LJI(container)) {
            ViewExtensionsKt.LJII(container);
        }
        if (zLIZIZ) {
            container.setOrientation(0);
            i = R.drawable.__res_0x7f081010;
        } else {
            container.setOrientation(1);
            if (C844980Wyb.LIZ(orientationType)) {
                i = R.drawable.__res_0x7f081011;
            } else {
                i = R.drawable.__res_0x7f08100e;
            }
        }
        this.LIZJ = i;
        if (zLIZIZ) {
            layoutParams = new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 150, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 77, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            iRoundToInt = 0;
        } else {
            layoutParams = new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 230, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        layoutParams.topMargin = iRoundToInt;
        layoutParams.setMarginStart(zLIZIZ ? MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) : 0);
        this.LIZLLL = layoutParams;
        this.LJ = -1L;
        this.LJFF = new Runnable() { // from class: X.0Wyx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                final int iIntValue;
                final int iIntValue2;
                C845190Wyw c845190Wyw = this.a;
                if (c845190Wyw.LJ <= 0) {
                    c845190Wyw.LJ = System.currentTimeMillis();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                C845190Wyw c845190Wyw2 = this.a;
                if (jCurrentTimeMillis - c845190Wyw2.LJ > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                    z = true;
                } else {
                    z = false;
                }
                if (c845190Wyw2.LIZIZ) {
                    if (c845190Wyw2.LIZ.getMeasuredWidth() <= 0 && !z) {
                        if (ViewExtensionsKt.LJI(this.a.LIZ)) {
                            ViewExtensionsKt.LJII(this.a.LIZ);
                        }
                        C845190Wyw c845190Wyw3 = this.a;
                        TimonTransmit.android_view_View_post(c845190Wyw3.LIZ, c845190Wyw3.LJFF);
                        return;
                    }
                    LinearLayout.LayoutParams layoutParams2 = this.a.LIZLLL;
                    Integer numValueOf = Integer.valueOf((int) Math.ceil(r1 / (layoutParams2.width + layoutParams2.getMarginStart())));
                    if (numValueOf.intValue() > 0) {
                        iIntValue2 = numValueOf.intValue();
                    } else {
                        iIntValue2 = 5;
                    }
                    final C845190Wyw c845190Wyw4 = this.a;
                    TimonTransmit.android_view_View_post(c845190Wyw4.LIZ, new Runnable() { // from class: X.0Wyz
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            for (int i2 = 0; i2 < iIntValue2; i2++) {
                                C845190Wyw c845190Wyw5 = c845190Wyw4;
                                c845190Wyw5.getClass();
                                View view = new View(c845190Wyw5.LIZ.getContext());
                                view.setBackgroundResource(c845190Wyw5.LIZJ);
                                C845190Wyw c845190Wyw6 = c845190Wyw4;
                                c845190Wyw6.LIZ.addView(view, c845190Wyw6.LIZLLL);
                            }
                        }
                    });
                    return;
                }
                if (c845190Wyw2.LIZ.getMeasuredHeight() <= 0 && !z) {
                    if (ViewExtensionsKt.LJI(this.a.LIZ)) {
                        ViewExtensionsKt.LJII(this.a.LIZ);
                    }
                    C845190Wyw c845190Wyw5 = this.a;
                    TimonTransmit.android_view_View_post(c845190Wyw5.LIZ, c845190Wyw5.LJFF);
                    return;
                }
                LinearLayout.LayoutParams layoutParams3 = this.a.LIZLLL;
                Integer numValueOf2 = Integer.valueOf((int) Math.ceil(r1 / (layoutParams3.height + layoutParams3.topMargin)));
                if (numValueOf2.intValue() > 0) {
                    iIntValue = numValueOf2.intValue();
                } else {
                    iIntValue = 10;
                }
                final C845190Wyw c845190Wyw6 = this.a;
                TimonTransmit.android_view_View_post(c845190Wyw6.LIZ, new Runnable() { // from class: X.0Wyz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        for (int i2 = 0; i2 < iIntValue; i2++) {
                            C845190Wyw c845190Wyw52 = c845190Wyw6;
                            c845190Wyw52.getClass();
                            View view = new View(c845190Wyw52.LIZ.getContext());
                            view.setBackgroundResource(c845190Wyw52.LIZJ);
                            C845190Wyw c845190Wyw62 = c845190Wyw6;
                            c845190Wyw62.LIZ.addView(view, c845190Wyw62.LIZLLL);
                        }
                    }
                });
            }
        };
    }
}
