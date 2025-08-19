package androidx.core.view;

import X.C1CVG;
import android.content.Context;
import android.os.Build;
import android.view.PointerIcon;

/* loaded from: classes43.dex */
public final class PointerIconCompat {
    public final PointerIcon LIZ;

    public PointerIconCompat(PointerIcon pointerIcon) {
        this.LIZ = pointerIcon;
    }

    public static PointerIconCompat getSystemIcon(Context context, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new PointerIconCompat(C1CVG.LIZIZ(context, i));
        }
        return new PointerIconCompat(null);
    }
}
