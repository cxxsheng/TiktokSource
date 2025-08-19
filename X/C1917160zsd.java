package X;

import android.view.View;
import android.view.Window;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zsd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1917160zsd {
    public final View LIZ;
    public final Window LIZIZ;
    public final String LIZJ;
    public final C1917250zsm LIZLLL;
    public final ViewTreeObserverOnScrollChangedListenerC1917190zsg LJ;

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0zsh, X.0zsm] */
    public C1917160zsd(Window window, final View view, final String page) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(page, "page");
        this.LIZ = view;
        this.LIZIZ = window;
        this.LIZJ = page;
        ?? r4 = new AbstractViewTreeObserverOnWindowAttachListenerC1917200zsh<View>(view, page) { // from class: X.0zsm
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
        ViewTreeObserverOnScrollChangedListenerC1917190zsg viewTreeObserverOnScrollChangedListenerC1917190zsg = new ViewTreeObserverOnScrollChangedListenerC1917190zsg(this.LIZIZ, this.LIZ, this.LIZJ);
        this.LJ = viewTreeObserverOnScrollChangedListenerC1917190zsg;
        r4.b.LLI(window);
        viewTreeObserverOnScrollChangedListenerC1917190zsg.b.LLI(window);
    }
}
