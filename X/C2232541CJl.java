package X;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.CascadingMenuPopup;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1CJl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2232541CJl {
    public final Context LIZ;
    public final C1CJJ LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public View LJFF;
    public int LJI;
    public boolean LJII;
    public C1CJG LJIIIIZZ;
    public AbstractC2232491CJg LJIIIZ;
    public PopupWindow.OnDismissListener LJIIJ;
    public final C1CK3 LJIIJJI;

    public final boolean LIZIZ() {
        AbstractC2232491CJg abstractC2232491CJg = this.LJIIIZ;
        if (abstractC2232491CJg != null && abstractC2232491CJg.isShowing()) {
            return true;
        }
        return false;
    }

    public void LIZJ() {
        this.LJIIIZ = null;
        PopupWindow.OnDismissListener onDismissListener = this.LJIIJ;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final AbstractC2232491CJg LIZ() {
        AbstractC2232491CJg viewOnKeyListenerC2232521CJj;
        if (this.LJIIIZ == null) {
            Display defaultDisplay = ((WindowManager) this.LIZ.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= this.LIZ.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07001c)) {
                viewOnKeyListenerC2232521CJj = new CascadingMenuPopup(this.LIZ, this.LJFF, this.LIZLLL, this.LJ, this.LIZJ);
            } else {
                Context context = this.LIZ;
                C1CJJ c1cjj = this.LIZIZ;
                viewOnKeyListenerC2232521CJj = new ViewOnKeyListenerC2232521CJj(this.LIZLLL, this.LJ, context, this.LJFF, c1cjj, this.LIZJ);
            }
            viewOnKeyListenerC2232521CJj.LIZ(this.LIZIZ);
            viewOnKeyListenerC2232521CJj.LJI(this.LJIIJJI);
            viewOnKeyListenerC2232521CJj.LIZJ(this.LJFF);
            viewOnKeyListenerC2232521CJj.setCallback(this.LJIIIIZZ);
            viewOnKeyListenerC2232521CJj.LIZLLL(this.LJII);
            viewOnKeyListenerC2232521CJj.LJ(this.LJI);
            this.LJIIIZ = viewOnKeyListenerC2232521CJj;
        }
        return this.LJIIIZ;
    }

    public C2232541CJl(Context context, C1CJJ c1cjj, View view, boolean z) {
        this(R.attr.__res_0x7f040101, 0, context, view, c1cjj, z);
    }

    public final void LIZLLL(int i, int i2, boolean z, boolean z2) {
        AbstractC2232491CJg abstractC2232491CJgLIZ = LIZ();
        abstractC2232491CJgLIZ.LJII(z2);
        if (z) {
            if ((GravityCompat.getAbsoluteGravity(this.LJI, ViewCompat.getLayoutDirection(this.LJFF)) & 7) == 5) {
                i -= this.LJFF.getWidth();
            }
            abstractC2232491CJgLIZ.LJFF(i);
            abstractC2232491CJgLIZ.LJIIIIZZ(i2);
            int i3 = (int) ((this.LIZ.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            abstractC2232491CJgLIZ.a = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        abstractC2232491CJgLIZ.show();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1CK3] */
    public C2232541CJl(int i, int i2, Context context, View view, C1CJJ c1cjj, boolean z) {
        this.LJI = 8388611;
        this.LJIIJJI = new PopupWindow.OnDismissListener() { // from class: X.1CK3
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                this.a.LIZJ();
            }
        };
        this.LIZ = context;
        this.LIZIZ = c1cjj;
        this.LJFF = view;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
