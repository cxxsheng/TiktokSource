package X;

import android.graphics.Rect;
import android.view.View;
import androidx.lifecycle.ViewModel;

/* renamed from: X.0tkC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681290tkC extends ViewModel {
    public Rect a;
    public Rect b;

    public final void Yk1() {
        Rect rect = new Rect();
        View viewLJIIJ = C2209831BUc.LJIIJ("PUBLISH");
        if (viewLJIIJ != null) {
            viewLJIIJ.getGlobalVisibleRect(rect);
        }
        this.b = rect;
    }
}
