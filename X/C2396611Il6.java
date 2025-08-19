package X;

import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Il6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396611Il6 implements InterfaceC2396631Il8 {
    public static final C2396611Il6 LIZ = new C2396611Il6();
    public static final List<InterfaceC2396631Il8> LIZIZ = new ArrayList();

    @Override // X.InterfaceC2396631Il8
    public final void onActivityCreated(DialogFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Iterator<InterfaceC2396631Il8> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onActivityCreated(fragment);
        }
    }

    @Override // X.InterfaceC2396631Il8
    public final void onCreate(DialogFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Iterator<InterfaceC2396631Il8> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onCreate(fragment);
        }
    }

    @Override // X.InterfaceC2396631Il8
    public final void onDestroy(DialogFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Iterator<InterfaceC2396631Il8> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onDestroy(fragment);
        }
    }

    @Override // X.InterfaceC2396631Il8
    public final void onDestroyView(DialogFragment fragment, FrameLayout rootView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Iterator<InterfaceC2396631Il8> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onDestroyView(fragment, rootView);
        }
    }

    @Override // X.InterfaceC2396631Il8
    public final void onDismiss(DialogFragment fragment, FrameLayout rootView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Iterator<InterfaceC2396631Il8> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(fragment, rootView);
        }
    }

    @Override // X.InterfaceC2396631Il8
    public final void onPause(DialogFragment fragment, FrameLayout rootView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Iterator<InterfaceC2396631Il8> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onPause(fragment, rootView);
        }
    }

    @Override // X.InterfaceC2396631Il8
    public final void onResume(DialogFragment fragment, FrameLayout rootView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Iterator<InterfaceC2396631Il8> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onResume(fragment, rootView);
        }
    }

    @Override // X.InterfaceC2396631Il8
    public final void onStart(DialogFragment fragment, FrameLayout rootView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Iterator<InterfaceC2396631Il8> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onStart(fragment, rootView);
        }
    }

    @Override // X.InterfaceC2396631Il8
    public final void onStop(DialogFragment fragment, FrameLayout rootView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Iterator<InterfaceC2396631Il8> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onStop(fragment, rootView);
        }
    }

    @Override // X.InterfaceC2396631Il8
    public final void onViewCreated(DialogFragment fragment, FrameLayout rootView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Iterator<InterfaceC2396631Il8> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onViewCreated(fragment, rootView);
        }
    }
}
