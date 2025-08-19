package androidx.appcompat.view.menu;

import X.AbstractC2232491CJg;
import X.C1CJ0;
import X.C1CJ6;
import X.C1CJA;
import X.C1CJG;
import X.C1CJJ;
import X.C1CJL;
import X.C1CK1;
import X.C2232571CJo;
import X.ViewOnAttachStateChangeListenerC2232651CJw;
import X.ViewTreeObserverOnGlobalLayoutListenerC2232561CJn;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.CascadingMenuPopup;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes43.dex */
public final class CascadingMenuPopup extends AbstractC2232491CJg implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public boolean A;
    public final Context b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;
    public final TransmitHandler g;
    public View o;
    public View p;
    public int q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f5046t;
    public int u;
    public boolean w;
    public C1CJG x;
    public ViewTreeObserver y;
    public PopupWindow.OnDismissListener z;
    public final List<C1CJJ> h = new ArrayList();
    public final List<C1CK1> i = new ArrayList();
    public final ViewTreeObserverOnGlobalLayoutListenerC2232561CJn j = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1CJn
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            if (this.a.isShowing() && ((ArrayList) this.a.i).size() > 0 && !((C1CK1) ((ArrayList) this.a.i).get(0)).LIZ.x) {
                View view = this.a.p;
                if (view != null && view.isShown()) {
                    Iterator it = ((ArrayList) this.a.i).iterator();
                    while (it.hasNext()) {
                        ((C1CK1) it.next()).LIZ.show();
                    }
                    return;
                }
                this.a.dismiss();
            }
        }
    };
    public final ViewOnAttachStateChangeListenerC2232651CJw k = new View.OnAttachStateChangeListener() { // from class: X.1CJw
        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = this.a.y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    this.a.y = view.getViewTreeObserver();
                }
                CascadingMenuPopup cascadingMenuPopup = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeGlobalOnLayoutListener(cascadingMenuPopup.y, cascadingMenuPopup.j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    };
    public final C2232571CJo l = new C2232571CJo(this);

    /* renamed from: m, reason: collision with root package name */
    public int f5045m = 0;
    public int n = 0;
    public boolean v = false;

    @Override // X.C1CJN
    public final boolean flagActionItems() {
        return false;
    }

    @Override // X.C1CJN
    public final void onRestoreInstanceState(Parcelable parcelable) {
    }

    @Override // X.C1CJN
    public final Parcelable onSaveInstanceState() {
        return null;
    }

    @Override // X.C1CK5
    public final boolean isShowing() {
        if (((ArrayList) this.i).size() <= 0 || !((C1CK1) ((ArrayList) this.i).get(0)).LIZ.isShowing()) {
            return false;
        }
        return true;
    }

    @Override // X.C1CK5
    public final C1CJ0 LJIJI() {
        if (((ArrayList) this.i).isEmpty()) {
            return null;
        }
        return ((C1CK1) ((ArrayList) this.i).get(r1.size() - 1)).LIZ.c;
    }

    @Override // X.C1CK5
    public final void dismiss() {
        int size = ((ArrayList) this.i).size();
        if (size > 0) {
            C1CK1[] c1ck1Arr = (C1CK1[]) ((ArrayList) this.i).toArray(new C1CK1[size]);
            for (int i = size - 1; i >= 0; i--) {
                C1CK1 c1ck1 = c1ck1Arr[i];
                if (c1ck1.LIZ.isShowing()) {
                    c1ck1.LIZ.dismiss();
                }
            }
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        int size = ((ArrayList) this.i).size();
        for (int i = 0; i < size; i++) {
            C1CK1 c1ck1 = (C1CK1) ((ArrayList) this.i).get(i);
            if (!c1ck1.LIZ.isShowing()) {
                c1ck1.LIZIZ.close(false);
                return;
            }
        }
    }

    @Override // X.C1CK5
    public final void show() throws Throwable {
        boolean z;
        if (isShowing()) {
            return;
        }
        Iterator it = ((ArrayList) this.h).iterator();
        while (it.hasNext()) {
            LJIIJ((C1CJJ) it.next());
        }
        ((ArrayList) this.h).clear();
        View view = this.o;
        this.p = view;
        if (view != null) {
            if (this.y == null) {
                z = true;
            } else {
                z = false;
            }
            this.y = view.getViewTreeObserver();
            if (z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.y, this.j);
            }
            this.p.addOnAttachStateChangeListener(this.k);
        }
    }

    @Override // X.AbstractC2232491CJg
    public final void LIZLLL(boolean z) {
        this.v = z;
    }

    @Override // X.AbstractC2232491CJg
    public final void LJI(PopupWindow.OnDismissListener onDismissListener) {
        this.z = onDismissListener;
    }

    @Override // X.AbstractC2232491CJg
    public final void LJII(boolean z) {
        this.w = z;
    }

    @Override // X.C1CJN
    public final void setCallback(C1CJG c1cjg) {
        this.x = c1cjg;
    }

    @Override // X.AbstractC2232491CJg
    public final void LJFF(int i) {
        this.r = true;
        this.f5046t = i;
    }

    @Override // X.AbstractC2232491CJg
    public final void LJIIIIZZ(int i) {
        this.s = true;
        this.u = i;
    }

    @Override // X.AbstractC2232491CJg
    public final void LIZ(C1CJJ c1cjj) throws Throwable {
        c1cjj.addMenuPresenter(this, this.b);
        if (isShowing()) {
            LJIIJ(c1cjj);
        } else {
            ((ArrayList) this.h).add(c1cjj);
        }
    }

    @Override // X.AbstractC2232491CJg
    public final void LIZJ(View view) {
        if (this.o != view) {
            this.o = view;
            this.n = GravityCompat.getAbsoluteGravity(this.f5045m, ViewCompat.getLayoutDirection(view));
        }
    }

    @Override // X.AbstractC2232491CJg
    public final void LJ(int i) {
        if (this.f5045m != i) {
            this.f5045m = i;
            this.n = GravityCompat.getAbsoluteGravity(i, ViewCompat.getLayoutDirection(this.o));
        }
    }

    @Override // X.C1CJN
    public final boolean onSubMenuSelected(C1CJL c1cjl) {
        Iterator it = ((ArrayList) this.i).iterator();
        while (it.hasNext()) {
            C1CK1 c1ck1 = (C1CK1) it.next();
            if (c1cjl == c1ck1.LIZIZ) {
                c1ck1.LIZ.c.requestFocus();
                return true;
            }
        }
        if (c1cjl.hasVisibleItems()) {
            LIZ(c1cjl);
            C1CJG c1cjg = this.x;
            if (c1cjg != null) {
                c1cjg.LIZ(c1cjl);
            }
            return true;
        }
        return false;
    }

    @Override // X.C1CJN
    public final void updateMenuView(boolean z) {
        Iterator it = ((ArrayList) this.i).iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((C1CK1) it.next()).LIZ.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((C1CJA) adapter).notifyDataSetChanged();
        }
    }

    public final void LJIIJ(C1CJJ c1cjj) throws Throwable {
        C1CK1 c1ck1;
        Rect rect;
        C1CJA c1cja;
        int headersCount;
        int firstVisiblePosition;
        View childAt;
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.b);
        C1CJA c1cja2 = new C1CJA(c1cjj, layoutInflaterFrom, this.f, R.layout.__res_0x7f0d00ac);
        if (!isShowing() && this.v) {
            c1cja2.c = true;
        } else if (isShowing()) {
            c1cja2.c = AbstractC2232491CJg.LJIIIZ(c1cjj);
        }
        int iLIZIZ = AbstractC2232491CJg.LIZIZ(c1cja2, this.b, this.c);
        C1CJ6 c1cj6 = new C1CJ6(this.b, this.d, this.e);
        c1cj6.C = this.l;
        c1cj6.p = this;
        c1cj6.y.setOnDismissListener(this);
        c1cj6.o = this.o;
        c1cj6.l = this.n;
        c1cj6.x = true;
        c1cj6.y.setFocusable(true);
        c1cj6.y.setInputMethodMode(2);
        c1cj6.W8(c1cja2);
        c1cj6.LIZLLL(iLIZIZ);
        c1cj6.l = this.n;
        if (((ArrayList) this.i).size() > 0) {
            ArrayList arrayList = (ArrayList) this.i;
            c1ck1 = (C1CK1) arrayList.get(arrayList.size() - 1);
            C1CJJ c1cjj2 = c1ck1.LIZIZ;
            int size = c1cjj2.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    break;
                }
                MenuItem item = c1cjj2.getItem(i5);
                if (item.hasSubMenu() && c1cjj == item.getSubMenu()) {
                    C1CJ0 c1cj0 = c1ck1.LIZ.c;
                    ListAdapter adapter = c1cj0.getAdapter();
                    if (adapter instanceof HeaderViewListAdapter) {
                        HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                        headersCount = headerViewListAdapter.getHeadersCount();
                        c1cja = (C1CJA) headerViewListAdapter.getWrappedAdapter();
                    } else {
                        c1cja = (C1CJA) adapter;
                        headersCount = 0;
                    }
                    int count = c1cja.getCount();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= count) {
                            break;
                        }
                        if (item == c1cja.getItem(i6)) {
                            if (i6 == -1 || (firstVisiblePosition = (i6 + headersCount) - c1cj0.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= c1cj0.getChildCount() || (childAt = c1cj0.getChildAt(firstVisiblePosition)) == null) {
                                break;
                            }
                            if (Build.VERSION.SDK_INT <= 28) {
                                Method method = C1CJ6.D;
                                if (method != null) {
                                    try {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, c1cj6.y, new Object[]{Boolean.FALSE});
                                    } catch (Exception unused) {
                                    }
                                }
                            } else {
                                c1cj6.y.setTouchModal(false);
                            }
                            c1cj6.y.setEnterTransition(null);
                            ArrayList arrayList2 = (ArrayList) this.i;
                            C1CJ0 c1cj02 = ((C1CK1) arrayList2.get(arrayList2.size() - 1)).LIZ.c;
                            int[] iArr = new int[2];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c1cj02, iArr);
                            Rect rect2 = new Rect();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(this.p, rect2);
                            if (this.q != 1 ? iArr[0] - iLIZIZ >= 0 : iArr[0] + c1cj02.getWidth() + iLIZIZ > rect2.right) {
                                i = 0;
                                z = false;
                            } else {
                                i = 1;
                                z = true;
                            }
                            this.q = i;
                            if (Build.VERSION.SDK_INT >= 26) {
                                c1cj6.o = childAt;
                                i3 = 0;
                                i2 = 0;
                            } else {
                                int[] iArr2 = new int[2];
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.o, iArr2);
                                int[] iArr3 = new int[2];
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(childAt, iArr3);
                                if ((this.n & 7) == 5) {
                                    iArr2[0] = iArr2[0] + this.o.getWidth();
                                    iArr3[0] = iArr3[0] + childAt.getWidth();
                                }
                                i2 = iArr3[0] - iArr2[0];
                                i3 = iArr3[1] - iArr2[1];
                            }
                            if ((this.n & 5) == 5) {
                                if (!z) {
                                    iLIZIZ = childAt.getWidth();
                                    i4 = i2 - iLIZIZ;
                                }
                                i4 = i2 + iLIZIZ;
                            } else {
                                if (z) {
                                    iLIZIZ = childAt.getWidth();
                                    i4 = i2 + iLIZIZ;
                                }
                                i4 = i2 - iLIZIZ;
                            }
                            c1cj6.f = i4;
                            c1cj6.k = true;
                            c1cj6.j = true;
                            c1cj6.Q8(i3);
                        } else {
                            i6++;
                        }
                    }
                } else {
                    i5++;
                }
            }
        } else {
            c1ck1 = null;
        }
        if (this.r) {
            c1cj6.f = this.f5046t;
        }
        if (this.s) {
            c1cj6.Q8(this.u);
        }
        Rect rect3 = this.a;
        if (rect3 != null) {
            rect = new Rect(rect3);
        } else {
            rect = null;
        }
        c1cj6.w = rect;
        ((ArrayList) this.i).add(new C1CK1(c1cj6, c1cjj, this.q));
        c1cj6.show();
        C1CJ0 c1cj03 = c1cj6.c;
        c1cj03.setOnKeyListener(this);
        if (c1ck1 == null && this.w && c1cjj.getHeaderTitle() != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d00b3, c1cj03, false);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, android.R.id.title);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setEnabled(false);
            textView.setText(c1cjj.getHeaderTitle());
            c1cj03.addHeaderView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, null, false);
            c1cj6.show();
        }
    }

    @Override // X.C1CJN
    public final void onCloseMenu(C1CJJ c1cjj, boolean z) {
        int i;
        int size = ((ArrayList) this.i).size();
        for (int i2 = 0; i2 < size; i2++) {
            if (c1cjj == ((C1CK1) ((ArrayList) this.i).get(i2)).LIZIZ) {
                if (i2 >= 0) {
                    int i3 = i2 + 1;
                    if (i3 < ((ArrayList) this.i).size()) {
                        ((C1CK1) ((ArrayList) this.i).get(i3)).LIZIZ.close(false);
                    }
                    C1CK1 c1ck1 = (C1CK1) ((ArrayList) this.i).remove(i2);
                    c1ck1.LIZIZ.removeMenuPresenter(this);
                    if (this.A) {
                        c1ck1.LIZ.y.setExitTransition(null);
                        c1ck1.LIZ.y.setAnimationStyle(0);
                    }
                    c1ck1.LIZ.dismiss();
                    int size2 = ((ArrayList) this.i).size();
                    if (size2 > 0) {
                        this.q = ((C1CK1) ((ArrayList) this.i).get(size2 - 1)).LIZJ;
                    } else {
                        if (ViewCompat.getLayoutDirection(this.o) == 1) {
                            i = 0;
                        } else {
                            i = 1;
                        }
                        this.q = i;
                        if (size2 == 0) {
                            dismiss();
                            C1CJG c1cjg = this.x;
                            if (c1cjg != null) {
                                c1cjg.onCloseMenu(c1cjj, true);
                            }
                            ViewTreeObserver viewTreeObserver = this.y;
                            if (viewTreeObserver != null) {
                                if (viewTreeObserver.isAlive()) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeGlobalOnLayoutListener(this.y, this.j);
                                }
                                this.y = null;
                            }
                            this.p.removeOnAttachStateChangeListener(this.k);
                            this.z.onDismiss();
                            return;
                        }
                    }
                    if (z) {
                        ((C1CK1) ((ArrayList) this.i).get(0)).LIZIZ.close(false);
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i == 82) {
            dismiss();
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1CJn] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1CJw] */
    public CascadingMenuPopup(Context context, View view, int i, int i2, boolean z) {
        this.b = context;
        this.o = view;
        this.d = i;
        this.e = i2;
        this.f = z;
        this.q = ViewCompat.getLayoutDirection(view) != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.__res_0x7f0700b0));
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "CascadingMenuPopup_<init>_mSubMenuHoverHandler");
        this.g = transmitHandler;
    }
}
