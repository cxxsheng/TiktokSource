package X;

import X.C1CKR;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.g$e;
import androidx.appcompat.view.WindowCallbackWrapper;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import t.TimonTransmit;

/* renamed from: X.1CKR, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CKR extends ActionBar {
    public final C1CKQ LIZ;
    public boolean LIZIZ;
    public final g$e LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final ArrayList<InterfaceC2232711CKc> LJFF = new ArrayList<>();
    public final C1CKU LJI = new Runnable() { // from class: X.1CKU
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C1CJJ c1cjj;
            C1CKR c1ckr = this.a;
            Menu menuLJIIZILJ = c1ckr.LJIIZILJ();
            if (menuLJIIZILJ instanceof C1CJJ) {
                c1cjj = (C1CJJ) menuLJIIZILJ;
                if (c1cjj != null) {
                    c1cjj.stopDispatchingItemsChanged();
                }
            } else {
                c1cjj = null;
            }
            try {
                menuLJIIZILJ.clear();
                if (!c1ckr.LIZJ.onCreatePanelMenu(0, menuLJIIZILJ) || !c1ckr.LIZJ.onPreparePanel(0, null, menuLJIIZILJ)) {
                    menuLJIIZILJ.clear();
                }
            } finally {
                if (c1cjj != null) {
                    c1cjj.startDispatchingItemsChanged();
                }
            }
        }
    };

    @Override // androidx.appcompat.app.ActionBar
    public final void LJI() {
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void LJIIJJI(boolean z) {
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void LJIILJJIL(boolean z) {
    }

    @Override // androidx.appcompat.app.ActionBar
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // androidx.appcompat.app.ActionBar
    public final int LIZLLL() {
        return this.LIZ.LIZIZ;
    }

    @Override // androidx.appcompat.app.ActionBar
    public final Context LJ() {
        return this.LIZ.getContext();
    }

    @Override // androidx.appcompat.app.ActionBar
    public final boolean LJIIJ() {
        return this.LIZ.LIZIZ();
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void hide() {
        this.LIZ.setVisibility(8);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void LJII() {
        TimonTransmit.android_view_View_removeCallbacks(this.LIZ.LIZ, this.LJI);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final boolean LIZIZ() {
        if (this.LIZ.LLLFFI()) {
            this.LIZ.collapseActionView();
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.ActionBar
    public final boolean LJFF() {
        TimonTransmit.android_view_View_removeCallbacks(this.LIZ.LIZ, this.LJI);
        ViewCompat.postOnAnimation(this.LIZ.LIZ, this.LJI);
        return true;
    }

    public final Menu LJIIZILJ() {
        if (!this.LIZLLL) {
            C1CKQ c1ckq = this.LIZ;
            c1ckq.LIZ.setMenuCallbacks(new C1CJG() { // from class: X.1CKW
                public boolean a;

                @Override // X.C1CJG
                public final boolean LIZ(C1CJJ c1cjj) {
                    g$e g_e = this.b.LIZJ;
                    if (g_e != null) {
                        g_e.onMenuOpened(108, c1cjj);
                        return true;
                    }
                    return false;
                }

                @Override // X.C1CJG
                public final void onCloseMenu(C1CJJ c1cjj, boolean z) {
                    if (this.a) {
                        return;
                    }
                    this.a = true;
                    this.b.LIZ.LLLIIIIL();
                    g$e g_e = this.b.LIZJ;
                    if (g_e != null) {
                        g_e.onPanelClosed(108, c1cjj);
                    }
                    this.a = false;
                }
            }, new C1CJP() { // from class: X.1CKV
                @Override // X.C1CJP
                public final boolean onMenuItemSelected(C1CJJ c1cjj, MenuItem menuItem) {
                    return false;
                }

                @Override // X.C1CJP
                public final void onMenuModeChange(C1CJJ c1cjj) {
                    C1CKR c1ckr = this.a;
                    if (c1ckr.LIZJ != null) {
                        if (c1ckr.LIZ.LIZLLL()) {
                            onPanelClosed(108, c1cjj);
                        } else {
                            if (!onPreparePanel(0, null, c1cjj)) {
                                return;
                            }
                            onMenuOpened(108, c1cjj);
                        }
                    }
                }
            });
            this.LIZLLL = true;
        }
        return this.LIZ.LIZ.getMenu();
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void LJIIL(int i) {
        this.LIZ.LLLII(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void LJIILIIL(Drawable drawable) {
        this.LIZ.LLLFF(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void LJIILL(CharSequence charSequence) {
        this.LIZ.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void setSubtitle(CharSequence charSequence) {
        this.LIZ.LLLIIII(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void setTitle(CharSequence charSequence) {
        this.LIZ.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final boolean LJIIIZ(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            LJIIJ();
        }
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void LIZJ(boolean z) {
        if (z == this.LJ) {
            return;
        }
        this.LJ = z;
        int size = this.LJFF.size();
        for (int i = 0; i < size; i++) {
            this.LJFF.get(i).LIZ();
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void setDisplayHomeAsUpEnabled(boolean z) {
        int i;
        if (z) {
            i = 4;
        } else {
            i = 0;
        }
        C1CKQ c1ckq = this.LIZ;
        c1ckq.LLLI((i & 4) | ((-5) & c1ckq.LIZIZ));
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void setDisplayShowTitleEnabled(boolean z) {
        int i;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        C1CKQ c1ckq = this.LIZ;
        c1ckq.LLLI((i & 8) | ((-9) & c1ckq.LIZIZ));
    }

    @Override // androidx.appcompat.app.ActionBar
    public final boolean LJIIIIZZ(int i, KeyEvent keyEvent) {
        int deviceId;
        Menu menuLJIIZILJ = LJIIZILJ();
        if (menuLJIIZILJ == null) {
            return false;
        }
        if (keyEvent != null) {
            deviceId = keyEvent.getDeviceId();
        } else {
            deviceId = -1;
        }
        int keyboardType = KeyCharacterMap.load(deviceId).getKeyboardType();
        boolean z = true;
        if (keyboardType == 1) {
            z = false;
        }
        menuLJIIZILJ.setQwertyMode(z);
        return menuLJIIZILJ.performShortcut(i, keyEvent, 0);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1CKU] */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.Window$Callback, androidx.appcompat.app.g$e] */
    public C1CKR(Toolbar toolbar, CharSequence charSequence, final C2232781CKj c2232781CKj) {
        Toolbar.OnMenuItemClickListener onMenuItemClickListener = new Toolbar.OnMenuItemClickListener() { // from class: X.1CKZ
            @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return onMenuItemSelected(0, menuItem);
            }
        };
        C1CKQ c1ckq = new C1CKQ(toolbar, false);
        this.LIZ = c1ckq;
        ?? r0 = new WindowCallbackWrapper(c2232781CKj) { // from class: androidx.appcompat.app.g$e
            @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
            public final View onCreatePanelView(int i) {
                if (i == 0) {
                    return new View(this.a.LIZ.getContext());
                }
                return super.onCreatePanelView(i);
            }

            @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
            public final boolean onPreparePanel(int i, View view, Menu menu) {
                boolean zOnPreparePanel = super.onPreparePanel(i, view, menu);
                if (zOnPreparePanel) {
                    C1CKR c1ckr = this.a;
                    if (!c1ckr.LIZIZ) {
                        c1ckr.LIZ.LJIIL = true;
                        c1ckr.LIZIZ = true;
                    }
                }
                return zOnPreparePanel;
            }
        };
        this.LIZJ = r0;
        c1ckq.LJIIJJI = r0;
        toolbar.setOnMenuItemClickListener(onMenuItemClickListener);
        c1ckq.setWindowTitle(charSequence);
    }
}
