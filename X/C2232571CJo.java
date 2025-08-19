package X;

import android.os.SystemClock;
import android.view.MenuItem;
import androidx.appcompat.view.menu.CascadingMenuPopup;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;

/* renamed from: X.1CJo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2232571CJo implements C1CJ7 {
    public final /* synthetic */ CascadingMenuPopup a;

    public C2232571CJo(CascadingMenuPopup cascadingMenuPopup) {
        this.a = cascadingMenuPopup;
    }

    @Override // X.C1CJ7
    public final void LIZIZ(C1CJJ c1cjj, MenuItem menuItem) {
        QmiHandler.removeCallbacksAndMessages2(this.a.g, c1cjj);
    }

    @Override // X.C1CJ7
    public final void LIZ(final C1CJJ c1cjj, final C1CJK c1cjk) {
        final C1CK1 c1ck1 = null;
        QmiHandler.removeCallbacksAndMessages2(this.a.g, null);
        int size = ((ArrayList) this.a.i).size();
        for (int i = 0; i < size; i++) {
            if (c1cjj == ((C1CK1) ((ArrayList) this.a.i).get(i)).LIZIZ) {
                if (i != -1) {
                    int i2 = i + 1;
                    if (i2 < ((ArrayList) this.a.i).size()) {
                        c1ck1 = (C1CK1) ((ArrayList) this.a.i).get(i2);
                    }
                    this.a.g.postAtTime(new Runnable() { // from class: X.1CJs
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1CK1 c1ck12 = c1ck1;
                            if (c1ck12 != null) {
                                this.d.a.A = true;
                                c1ck12.LIZIZ.close(false);
                                this.d.a.A = false;
                            }
                            if (c1cjk.isEnabled() && c1cjk.hasSubMenu()) {
                                c1cjj.performItemAction(c1cjk, 4);
                            }
                        }
                    }, c1cjj, SystemClock.uptimeMillis() + 200);
                    return;
                }
                return;
            }
        }
    }
}
