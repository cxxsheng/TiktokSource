package X;

import android.view.View;
import com.bytedance.ies.argus.aspect.eventCenter.BaseRuntimeContext;
import java.lang.ref.WeakReference;

/* renamed from: X.0pcC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1522570pcC<T extends View> extends BaseRuntimeContext {
    public WeakReference<T> LIZLLL;
    public String LJ;
    public C1522360pbr LJFF;

    @Override // com.bytedance.ies.argus.aspect.eventCenter.BaseRuntimeContext
    public final String LJIIIIZZ() {
        return "view";
    }

    public final T LJIIIZ() {
        WeakReference<T> weakReference = this.LIZLLL;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }
}
