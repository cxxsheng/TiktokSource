package X;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;

/* renamed from: X.12Ua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19804912Ua extends AbstractC19805212Ud {
    public final WindowManager LIZ;
    public final WindowManager.LayoutParams LIZIZ;
    public View LIZJ;
    public int LIZLLL;
    public int LJ;
    public boolean LJFF = true;

    public C19804912Ua(Context context) {
        this.LIZ = (WindowManager) context.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.LIZIZ = layoutParams;
        layoutParams.format = 1;
        layoutParams.flags = 552;
        layoutParams.windowAnimations = 0;
    }

    public final void LIZ(int i, int i2) {
        if (this.LJFF) {
            return;
        }
        WindowManager.LayoutParams layoutParams = this.LIZIZ;
        layoutParams.x = i;
        this.LIZLLL = i;
        layoutParams.y = i2;
        this.LJ = i2;
        this.LIZ.updateViewLayout(this.LIZJ, layoutParams);
    }
}
