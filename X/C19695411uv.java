package X;

import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11uv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19695411uv {
    public final HashMap<String, WeakReference<C19697811vJ>> LIZ = new HashMap<>();
    public final HashMap<String, WeakReference<C19726811zz>> LIZIZ = new HashMap<>();

    public final void LIZ() {
        if (this.LIZ.size() >= 200) {
            Iterator<Map.Entry<String, WeakReference<C19697811vJ>>> it = this.LIZ.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue().get() == null) {
                    it.remove();
                }
            }
        }
        if (this.LIZIZ.size() >= 200) {
            Iterator<Map.Entry<String, WeakReference<C19697811vJ>>> it2 = this.LIZ.entrySet().iterator();
            while (it2.hasNext()) {
                if (it2.next().getValue().get() == null) {
                    it2.remove();
                }
            }
        }
    }

    public final void LIZJ(View moduleView) {
        C19697811vJ c19697811vJ;
        Intrinsics.checkNotNullParameter(moduleView, "moduleView");
        WeakReference<C19697811vJ> weakReferenceRemove = this.LIZ.remove(String.valueOf(moduleView.hashCode()));
        if (weakReferenceRemove != null && (c19697811vJ = weakReferenceRemove.get()) != null) {
            c19697811vJ.LIZ();
        }
    }

    public final void LIZLLL(View moduleView) {
        C19726811zz c19726811zz;
        Intrinsics.checkNotNullParameter(moduleView, "moduleView");
        WeakReference<C19726811zz> weakReferenceRemove = this.LIZIZ.remove(String.valueOf(moduleView.hashCode()));
        if (weakReferenceRemove != null && (c19726811zz = weakReferenceRemove.get()) != null) {
            c19726811zz.LIZIZ();
        }
    }

    public final void LIZIZ(View moduleView, float f, boolean z, boolean z2, Rect rect, Function2<? super Boolean, ? super Float, Unit> observer) {
        C19697811vJ c19697811vJ;
        Intrinsics.checkNotNullParameter(moduleView, "moduleView");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZ();
        String strValueOf = String.valueOf(moduleView.hashCode());
        WeakReference<C19697811vJ> weakReference = this.LIZ.get(strValueOf);
        if (weakReference != null && (c19697811vJ = weakReference.get()) != null) {
            WeakReference<View> weakReference2 = c19697811vJ.h;
            if (weakReference2 != null && weakReference2.get() != null && c19697811vJ.n) {
                if (z2 && c19697811vJ.j) {
                    c19697811vJ.LJIIIIZZ(false);
                }
                c19697811vJ.i = observer;
                if (z2 && c19697811vJ.j) {
                    c19697811vJ.LJIIIIZZ(true);
                    return;
                }
                return;
            }
            c19697811vJ.LIZ();
        }
        C19697811vJ c19697811vJ2 = new C19697811vJ(0L, false, f, z, rect, 19);
        c19697811vJ2.LIZIZ(moduleView, observer);
        this.LIZ.put(strValueOf, new WeakReference<>(c19697811vJ2));
    }
}
