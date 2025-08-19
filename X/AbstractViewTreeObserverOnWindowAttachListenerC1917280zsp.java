package X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zsp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractViewTreeObserverOnWindowAttachListenerC1917280zsp<T extends View> implements ViewTreeObserver.OnWindowAttachListener {
    public final T a;
    public final InterfaceC1916920zsF b;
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

    public AbstractViewTreeObserverOnWindowAttachListenerC1917280zsp(T view, String scene) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = view;
        this.b = HostServiceUtilsKt.LJJ().LIZ(scene);
        this.c = new LinkedHashMap();
        view.getViewTreeObserver().addOnWindowAttachListener(this);
    }
}
