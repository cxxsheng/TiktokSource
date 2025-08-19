package X;

import android.view.View;
import com.bytedance.android.ec.model.sku.IHalfPageFloatContainerListener;
import java.lang.ref.WeakReference;

/* renamed from: X.0DkC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C351930DkC {
    public WeakReference<View> LIZ;
    public final C351920DkB LIZIZ = new IHalfPageFloatContainerListener() { // from class: X.0DkB
        @Override // com.bytedance.android.ec.model.sku.IHalfPageFloatContainerListener
        public final void showResult(boolean z) {
            View view;
            View view2;
            if (z) {
                WeakReference<View> weakReference = this.LIZ.LIZ;
                if (weakReference != null && (view2 = weakReference.get()) != null) {
                    view2.setVisibility(0);
                    return;
                }
                return;
            }
            WeakReference<View> weakReference2 = this.LIZ.LIZ;
            if (weakReference2 == null || (view = weakReference2.get()) == null) {
                return;
            }
            view.setVisibility(8);
        }
    };
    public boolean LIZJ;
}
