package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import java.lang.ref.WeakReference;

/* renamed from: X.070w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18359070w {
    public int LIZIZ;
    public boolean LIZJ;
    public WeakReference<View> LIZ = new WeakReference<>(null);
    public int LIZLLL = 1;

    public final void LIZ() {
        int i;
        View view = this.LIZ.get();
        if (view != null) {
            if (this.LIZJ && (this.LIZLLL == 1 || PadConfigUtils.LIZLLL())) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = this.LIZIZ;
            }
        }
    }
}
