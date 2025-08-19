package X;

import android.view.Window;
import com.bytedance.locallife.dito.core.DitoFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ze6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908150ze6 {
    public static final C1908150ze6 LIZ = new C1908150ze6();

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0zss] */
    public final C1917310zss LIZ(final DitoFragment fragment, final Window window, final String page) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(page, "page");
        return new InterfaceC1908160ze7(fragment, window, page) { // from class: X.0zss
            public final C1917340zsv LIZ;

            @Override // X.InterfaceC1908160ze7
            public final void LIZIZ() {
                C1917340zsv c1917340zsv = this.LIZ;
                if (c1917340zsv != null) {
                    c1917340zsv.LJ.LIZIZ();
                }
            }

            @Override // X.InterfaceC1908160ze7
            public final void LIZ(Object value, String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                C1917340zsv c1917340zsv = this.LIZ;
                if (c1917340zsv != null) {
                    C1917350zsw c1917350zsw = c1917340zsv.LIZLLL;
                    c1917350zsw.getClass();
                    c1917350zsw.c.put(key, value);
                    if (c1917350zsw.d) {
                        c1917350zsw.b.LIZ(value, key);
                    }
                    ViewTreeObserverOnScrollChangedListenerC1917290zsq viewTreeObserverOnScrollChangedListenerC1917290zsq = c1917340zsv.LJ;
                    viewTreeObserverOnScrollChangedListenerC1917290zsq.getClass();
                    viewTreeObserverOnScrollChangedListenerC1917290zsq.c.put(key, value);
                    if (viewTreeObserverOnScrollChangedListenerC1917290zsq.d) {
                        viewTreeObserverOnScrollChangedListenerC1917290zsq.b.LIZ(value, key);
                    }
                }
            }

            {
                this.LIZ = C1917330zsu.LIZ(fragment, window, page);
            }
        };
    }
}
