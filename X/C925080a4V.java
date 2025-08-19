package X;

import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.animation.LinearInterpolator;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.ss.android.ugc.aweme.feed.widget.widgetgroup.PreviewLayerRootAreaWidget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a4V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925080a4V {
    public static final C916790Zr8 LIZ;
    public static final C916790Zr8 LIZIZ;
    public static final LayoutTransition LIZJ;

    static {
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        LIZ = new C916790Zr8(0L, 200L, fValueOf, fValueOf2, fValueOf2, null, 224);
        LIZIZ = new C916790Zr8(0L, 200L, fValueOf2, fValueOf2, fValueOf2, null, 224);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setAnimator(2, ObjectAnimator.ofPropertyValuesHolder(null, PropertyValuesHolder.ofFloat("alpha", 0.0f, 1.0f)));
        layoutTransition.setAnimator(3, ObjectAnimator.ofPropertyValuesHolder(null, PropertyValuesHolder.ofFloat("alpha", 1.0f, 0.0f)));
        layoutTransition.setInterpolator(2, new LinearInterpolator());
        layoutTransition.setInterpolator(3, new LinearInterpolator());
        layoutTransition.setDuration(300L);
        LIZJ = layoutTransition;
    }

    public static void LIZ(PreviewLayerRootAreaWidget widget, boolean z, long j) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        C916790Zr8 c916790Zr8 = new C916790Zr8(0L, j, fValueOf, fValueOf2, fValueOf2, null, 224);
        C916790Zr8 c916790Zr82 = new C916790Zr8(0L, j, fValueOf2, fValueOf2, fValueOf2, null, 224);
        if (j == 0) {
            c916790Zr8 = null;
            c916790Zr82 = null;
        }
        if (z) {
            VHWidget.Mh(widget, C916660Zqv.class, c916790Zr82, 4);
            VHWidget.Mh(widget, C916640Zqt.class, c916790Zr82, 4);
        } else {
            VHWidget.si(widget, C916660Zqv.class, c916790Zr8, 4);
            VHWidget.si(widget, C916640Zqt.class, c916790Zr8, 4);
        }
    }
}
