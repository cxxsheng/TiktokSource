package X;

import android.view.View;
import android.view.Window;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zsv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1917340zsv {
    public final View LIZ;
    public final Window LIZIZ;
    public final String LIZJ;
    public final C1917350zsw LIZLLL;
    public final ViewTreeObserverOnScrollChangedListenerC1917290zsq LJ;

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0zsp, X.0zsw] */
    public C1917340zsv(Window window, final View view, final String page) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(page, "page");
        this.LIZ = view;
        this.LIZIZ = window;
        this.LIZJ = page;
        ?? r4 = new AbstractViewTreeObserverOnWindowAttachListenerC1917280zsp<View>(view, page) { // from class: X.0zsw
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(page, "page");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(page);
                sb.append("_active");
                super(view, StringBuilderCache.release(sb));
            }
        };
        this.LIZLLL = r4;
        ViewTreeObserverOnScrollChangedListenerC1917290zsq viewTreeObserverOnScrollChangedListenerC1917290zsq = new ViewTreeObserverOnScrollChangedListenerC1917290zsq(this.LIZIZ, this.LIZ, this.LIZJ);
        this.LJ = viewTreeObserverOnScrollChangedListenerC1917290zsq;
        r4.b.LLI(window);
        viewTreeObserverOnScrollChangedListenerC1917290zsq.b.LLI(window);
    }
}
