package X;

import android.content.Context;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import com.GlobalProxyLancet;

/* renamed from: X.1CKP, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CKP implements C1CJN {
    public C1CJJ a;
    public C1CJK b;
    public final /* synthetic */ Toolbar c;

    @Override // X.C1CJN
    public final boolean flagActionItems() {
        return false;
    }

    @Override // X.C1CJN
    public final int getId() {
        return 0;
    }

    @Override // X.C1CJN
    public final void onCloseMenu(C1CJJ c1cjj, boolean z) {
    }

    @Override // X.C1CJN
    public final void onRestoreInstanceState(Parcelable parcelable) {
    }

    @Override // X.C1CJN
    public final Parcelable onSaveInstanceState() {
        return null;
    }

    @Override // X.C1CJN
    public final boolean onSubMenuSelected(C1CJL c1cjl) {
        return false;
    }

    public C1CKP(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // X.C1CJN
    public final void updateMenuView(boolean z) {
        if (this.b != null) {
            C1CJJ c1cjj = this.a;
            if (c1cjj != null) {
                int size = c1cjj.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            collapseItemActionView(this.a, this.b);
        }
    }

    @Override // X.C1CJN
    public final void initForMenu(Context context, C1CJJ c1cjj) {
        C1CJK c1cjk;
        C1CJJ c1cjj2 = this.a;
        if (c1cjj2 != null && (c1cjk = this.b) != null) {
            c1cjj2.collapseItemActionView(c1cjk);
        }
        this.a = c1cjj;
    }

    @Override // X.C1CJN
    public final boolean collapseItemActionView(C1CJJ c1cjj, C1CJK c1cjk) {
        KeyEvent.Callback callback = this.c.mExpandedActionView;
        if (callback instanceof InterfaceC2232721CKd) {
            ((InterfaceC2232721CKd) callback).onActionViewCollapsed();
        }
        Toolbar toolbar = this.c;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(toolbar, toolbar.mExpandedActionView);
        Toolbar toolbar2 = this.c;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(toolbar2, toolbar2.mCollapseButtonView);
        Toolbar toolbar3 = this.c;
        toolbar3.mExpandedActionView = null;
        toolbar3.addChildrenForExpandedActionView();
        this.b = null;
        this.c.requestLayout();
        c1cjk.LJJIIJ = false;
        c1cjk.LJIILIIL.onItemsChanged(false);
        return true;
    }

    @Override // X.C1CJN
    public final boolean expandItemActionView(C1CJJ c1cjj, C1CJK c1cjk) {
        this.c.ensureCollapseButtonView();
        ViewParent parent = this.c.mCollapseButtonView.getParent();
        Toolbar toolbar = this.c;
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, toolbar.mCollapseButtonView);
            }
            Toolbar toolbar2 = this.c;
            toolbar2.addView(toolbar2.mCollapseButtonView);
        }
        this.c.mExpandedActionView = c1cjk.getActionView();
        this.b = c1cjk;
        ViewParent parent2 = this.c.mExpandedActionView.getParent();
        Toolbar toolbar3 = this.c;
        if (parent2 != toolbar3) {
            if (parent2 instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent2, toolbar3.mExpandedActionView);
            }
            C1CKS c1cksGenerateDefaultLayoutParams = this.c.generateDefaultLayoutParams();
            Toolbar toolbar4 = this.c;
            c1cksGenerateDefaultLayoutParams.LIZ = (toolbar4.mButtonGravity & 112) | 8388611;
            c1cksGenerateDefaultLayoutParams.LIZIZ = 2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(toolbar4.mExpandedActionView, c1cksGenerateDefaultLayoutParams);
            Toolbar toolbar5 = this.c;
            toolbar5.addView(toolbar5.mExpandedActionView);
        }
        this.c.removeChildrenForExpandedActionView();
        this.c.requestLayout();
        c1cjk.LJJIIJ = true;
        c1cjk.LJIILIIL.onItemsChanged(false);
        KeyEvent.Callback callback = this.c.mExpandedActionView;
        if (callback instanceof InterfaceC2232721CKd) {
            ((InterfaceC2232721CKd) callback).onActionViewExpanded();
        }
        return true;
    }
}
