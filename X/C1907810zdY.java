package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ugc.glue.UGCTools;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0zdY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1907810zdY {
    public static final List<AbstractC1907790zdW> LIZ = CollectionsKt__CollectionsKt.mutableListOf(new AbstractC1907790zdW() { // from class: X.0zdU
        @Override // X.AbstractC1907790zdW
        public final boolean LIZ(C1907890zdg c1907890zdg, View view, int i, int i2, int i3, int i4, int i5, int i6, AbstractC1907790zdW abstractC1907790zdW) {
            if (!(view instanceof ViewGroup)) {
                return false;
            }
            if (C1907760zdT.LIZ(view)) {
                return true;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            c1907890zdg.LIZ(i3, i4, i5, i6, C1907760zdT.LIZIZ(viewGroup.getBackground()));
            int childCount = viewGroup.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = viewGroup.getChildAt(i7);
                if (childAt != null) {
                    int left = ((i + childAt.getLeft()) - viewGroup.getScrollX()) + ((int) childAt.getTranslationX());
                    int top = ((i2 + childAt.getTop()) - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(viewGroup)) + ((int) childAt.getTranslationY());
                    int right = ((i + childAt.getRight()) - viewGroup.getScrollX()) + ((int) childAt.getTranslationX());
                    int bottom = ((i2 + childAt.getBottom()) - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(viewGroup)) + ((int) childAt.getTranslationY());
                    if (left < i5 && top < i6 && right > i3 && bottom > i4 && left < right && top < bottom) {
                        List<AbstractC1907790zdW> list = C1907810zdY.LIZ;
                        C1907810zdY.LIZ(c1907890zdg, childAt, left, top, Math.max(i3, left), Math.max(i4, top), Math.min(i5, right), Math.min(i6, bottom), abstractC1907790zdW);
                    }
                }
            }
            return true;
        }
    }, new AbstractC1907780zdV<TextView>() { // from class: X.0zdZ
        @Override // X.AbstractC1907780zdV
        public final View LIZIZ(View view) {
            if (!(view instanceof TextView)) {
                return null;
            }
            return view;
        }

        @Override // X.AbstractC1907780zdV
        public final int LIZJ(View view) {
            String string;
            CharSequence text = ((TextView) view).getText();
            if (text != null) {
                string = text.toString();
            } else {
                string = null;
            }
            return !UGCTools.isEmpty(string) ? 1 : 0;
        }
    }, new AbstractC1907780zdV<ImageView>() { // from class: X.0zdX
        @Override // X.AbstractC1907780zdV
        public final View LIZIZ(View view) {
            if (!(view instanceof ImageView)) {
                return null;
            }
            return view;
        }

        @Override // X.AbstractC1907780zdV
        public final int LIZJ(View view) {
            return C1907760zdT.LIZIZ(((ImageView) view).getDrawable());
        }
    }, new AbstractC1907780zdV<ProgressBar>() { // from class: X.0zda
        @Override // X.AbstractC1907780zdV
        public final View LIZIZ(View view) {
            if (!(view instanceof ProgressBar)) {
                return null;
            }
            return view;
        }

        @Override // X.AbstractC1907780zdV
        public final int LIZJ(View view) {
            return C1907760zdT.LIZIZ(((ProgressBar) view).getProgressDrawable());
        }
    }, new AbstractC1907780zdV<ViewStub>() { // from class: X.0zdc
        @Override // X.AbstractC1907780zdV
        public final /* bridge */ /* synthetic */ int LIZJ(View view) {
            return 0;
        }

        @Override // X.AbstractC1907780zdV
        public final View LIZIZ(View view) {
            if (!(view instanceof ViewStub)) {
                return null;
            }
            return view;
        }
    }, new AbstractC1907780zdV<View>() { // from class: X.0zdb
        @Override // X.AbstractC1907780zdV
        public final int LIZJ(View view) {
            return 0;
        }

        @Override // X.AbstractC1907780zdV
        public final View LIZIZ(View view) {
            if (!view.getClass().isAssignableFrom(View.class)) {
                return null;
            }
            return view;
        }
    }, new AbstractC1907790zdW() { // from class: X.0zdh
        @Override // X.AbstractC1907790zdW
        public final boolean LIZ(C1907890zdg c1907890zdg, View view, int i, int i2, int i3, int i4, int i5, int i6, AbstractC1907790zdW abstractC1907790zdW) {
            return view instanceof C1907940zdl;
        }
    });
    public static final CopyOnWriteArrayList<AbstractC1907790zdW> LIZIZ = new CopyOnWriteArrayList<>();

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(C1907890zdg c1907890zdg, View view, int i, int i2, int i3, int i4, int i5, int i6, AbstractC1907790zdW abstractC1907790zdW) {
        if (abstractC1907790zdW != null && abstractC1907790zdW.LIZ(c1907890zdg, view, i, i2, i3, i4, i5, i6, abstractC1907790zdW)) {
            return;
        }
        if (view instanceof InterfaceC1907920zdj) {
            c1907890zdg.LIZ(i3, i4, i5, i6, ((InterfaceC1907920zdj) view).LIZ());
            return;
        }
        Iterator<AbstractC1907790zdW> it = LIZIZ.iterator();
        while (it.hasNext()) {
            if (it.next().LIZ(c1907890zdg, view, i, i2, i3, i4, i5, i6, abstractC1907790zdW)) {
                return;
            }
        }
        Iterator<AbstractC1907790zdW> it2 = LIZ.iterator();
        while (it2.hasNext() && !it2.next().LIZ(c1907890zdg, view, i, i2, i3, i4, i5, i6, abstractC1907790zdW)) {
        }
    }
}
