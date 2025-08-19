package X;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0zsu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1917330zsu {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [X.0zsx, android.view.ViewTreeObserver$OnWindowFocusChangeListener] */
    public static C1917340zsv LIZ(Fragment fragment, Window window, String page) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(page, "page");
        if (!HostServiceUtilsKt.LJJ().LIZIZ(page) || fragment.getView() == null) {
            return null;
        }
        View view = fragment.getView();
        Intrinsics.checkNotNull(view);
        final C1917340zsv c1917340zsv = new C1917340zsv(window, view, page);
        Lifecycle lifecycle = fragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "fragment.lifecycle");
        final View view2 = fragment.getView();
        Intrinsics.checkNotNull(view2);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        final ?? r7 = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: X.0zsx
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                booleanRef.element = z;
                C1917340zsv c1917340zsv2 = c1917340zsv;
                boolean z2 = booleanRef2.element;
                if (z && z2) {
                    c1917340zsv2.LIZLLL.LIZIZ();
                } else {
                    c1917340zsv2.LIZLLL.LIZJ();
                }
            }
        };
        view2.getViewTreeObserver().addOnWindowFocusChangeListener(r7);
        lifecycle.addObserver(new LifecycleEventObserver() { // from class: X.0zst
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                boolean z;
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                Ref.BooleanRef booleanRef3 = booleanRef2;
                if (event == Lifecycle.Event.ON_RESUME) {
                    z = true;
                } else {
                    z = false;
                }
                booleanRef3.element = z;
                C1917340zsv c1917340zsv2 = c1917340zsv;
                if (booleanRef.element && z) {
                    c1917340zsv2.LIZLLL.LIZIZ();
                } else {
                    c1917340zsv2.LIZLLL.LIZJ();
                }
                if (event == Lifecycle.Event.ON_DESTROY) {
                    view2.getViewTreeObserver().removeOnWindowFocusChangeListener(r7);
                }
            }
        });
        return c1917340zsv;
    }
}
