package X;

import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.GlobalProxyLancet;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0uR5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707880uR5 {
    public static final void LJI(View view) {
        if (view == null) {
            return;
        }
        view.setVisibility(0);
    }

    public static final void LIZIZ(View view) {
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    public static final void LJ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() != 4) {
            view.setVisibility(4);
        }
    }

    public static final void LJFF(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() != 0) {
            view.setVisibility(0);
        }
    }

    public static final void LIZJ(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (Build.VERSION.SDK_INT >= 29) {
            textView.setBreakStrategy(0);
        } else {
            textView.setBreakStrategy(0);
        }
    }

    public static final void LIZLLL(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() != 8) {
            view.setVisibility(8);
        }
    }

    public static final void LIZ(final View view, final Function1<? super Pair<Integer, Integer>, Unit> block) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        if (view.getWidth() > 0 && view.getHeight() > 0) {
            block.invoke(new Pair(Integer.valueOf(view.getWidth()), Integer.valueOf(view.getHeight())));
        } else {
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.03lM
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    if (view.getWidth() > 0 && view.getHeight() > 0 && !booleanRef.element) {
                        block.invoke(new Pair<>(Integer.valueOf(view.getWidth()), Integer.valueOf(view.getHeight())));
                        booleanRef.element = true;
                    }
                }
            });
        }
    }
}
