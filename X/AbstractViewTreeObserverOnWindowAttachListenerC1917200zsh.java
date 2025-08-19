package X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zsh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractViewTreeObserverOnWindowAttachListenerC1917200zsh<T extends View> implements ViewTreeObserver.OnWindowAttachListener {
    public final T a;
    public final FpsMonitor b;
    public final Map<String, Object> c;
    public boolean d;

    @Override // android.view.ViewTreeObserver.OnWindowAttachListener
    public final void onWindowAttached() {
    }

    public void LIZ() {
        LIZJ();
        this.a.getViewTreeObserver().removeOnWindowAttachListener(this);
    }

    public void LIZJ() {
        if (!this.d) {
            return;
        }
        this.b.stop();
        this.d = false;
    }

    @Override // android.view.ViewTreeObserver.OnWindowAttachListener
    public final void onWindowDetached() {
        LIZ();
        this.b.LLI(null);
    }

    public void LIZIZ() {
        if (this.d) {
            return;
        }
        for (Map.Entry entry : ((LinkedHashMap) this.c).entrySet()) {
            this.b.LIZ(entry.getValue(), (String) entry.getKey());
        }
        this.b.start();
        this.d = true;
    }

    public AbstractViewTreeObserverOnWindowAttachListenerC1917200zsh(T view, String scene) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = view;
        this.b = FpsMonitorFactory.Companion.create(scene);
        this.c = new LinkedHashMap();
        view.getViewTreeObserver().addOnWindowAttachListener(this);
    }
}
