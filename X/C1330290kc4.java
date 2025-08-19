package X;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.widget.FrameLayout;
import com.bytedance.dux.titlebar.DuxContainerTitleBar;
import com.ss.android.ugc.aweme.challenge.ui.title.TitleBarWithBoxWidget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kc4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1330290kc4 {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final /* synthetic */ TitleBarWithBoxWidget LJ;

    public final void LIZ(float f) {
        int iArgb = Color.argb((int) (f * 255), this.LIZIZ, this.LIZJ, this.LIZLLL);
        TitleBarWithBoxWidget titleBarWithBoxWidget = this.LJ;
        FrameLayout frameLayout = null;
        if (titleBarWithBoxWidget.G) {
            DuxContainerTitleBar duxContainerTitleBar = titleBarWithBoxWidget.A;
            if (duxContainerTitleBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDuxTitleBar");
                duxContainerTitleBar = null;
            }
            duxContainerTitleBar.setForeground(new ColorDrawable(iArgb));
        } else {
            FrameLayout frameLayout2 = titleBarWithBoxWidget.q;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBackground");
                frameLayout2 = null;
            }
            frameLayout2.setForeground(new ColorDrawable(iArgb));
        }
        FrameLayout frameLayout3 = titleBarWithBoxWidget.r;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusBar");
        } else {
            frameLayout = frameLayout3;
        }
        frameLayout.setForeground(new ColorDrawable(iArgb));
        this.LJ.LJJII(this.LIZ);
        this.LJ.LJJIII(true);
    }

    public C1330290kc4(TitleBarWithBoxWidget titleBarWithBoxWidget, int i, int i2) {
        this.LJ = titleBarWithBoxWidget;
        this.LIZ = i2;
        this.LIZIZ = Color.red(i);
        this.LIZJ = Color.green(i);
        this.LIZLLL = Color.blue(i);
    }
}
