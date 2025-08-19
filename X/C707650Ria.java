package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ria, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707650Ria {
    public static final void LIZ(View layout, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("view: ");
        sb.append(layout);
        sb.append(" scale: ");
        sb.append(f);
        sb.append(", x: ");
        sb.append(f2);
        sb.append(", y: ");
        sb.append(f3);
        C1G59.LIZLLL(c1776250wDM, "updateLayoutWithPreviewAnimator", StringBuilderCache.release(sb));
        layout.setPivotX(0.0f);
        layout.setPivotY(0.0f);
        if (!Float.isNaN(f) && !Float.isInfinite(f)) {
            layout.setScaleX(f);
            layout.setScaleY(f);
        }
        layout.setTranslationX(f2);
        layout.setTranslationY(f3);
    }
}
