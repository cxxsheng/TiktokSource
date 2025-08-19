package X;

import android.os.Build;
import android.view.View;
import android.view.WindowInsetsController;

/* renamed from: X.19gq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21646519gq {
    public final C21646719gs LIZ;

    public C21646519gq(WindowInsetsController windowInsetsController) {
        this.LIZ = new C21646619gr(windowInsetsController);
    }

    public C21646519gq(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.LIZ = new C21646619gr(view);
        } else {
            this.LIZ = new C21646719gs(view);
        }
    }
}
