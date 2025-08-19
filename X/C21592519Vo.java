package X;

import android.os.Build;
import android.view.View;
import android.widget.Magnifier;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Vo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21592519Vo {
    public final View LIZ;
    public final Magnifier LIZIZ;

    public C21592519Vo(View view) {
        Magnifier magnifier;
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            if (i >= 29) {
                magnifier = new Magnifier.Builder(view).build();
            } else {
                magnifier = new Magnifier(view);
            }
            this.LIZIZ = magnifier;
        }
    }
}
